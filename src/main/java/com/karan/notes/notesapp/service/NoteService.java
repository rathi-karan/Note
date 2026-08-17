package com.karan.notes.notesapp.service;


import com.karan.notes.notesapp.dto.NoteDetailResponseDto;
import com.karan.notes.notesapp.dto.NoteListResponseDto;
import com.karan.notes.notesapp.dto.NoteRequestDto;
import com.karan.notes.notesapp.entity.Note;
import com.karan.notes.notesapp.entity.User;
import com.karan.notes.notesapp.exception.ResourceNotFoundException;
import com.karan.notes.notesapp.repository.NoteRepository;
import com.karan.notes.notesapp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class NoteService {

    private final NoteRepository noteRepository;
    private final UserRepository userRepository;

    // create a new note
    public NoteDetailResponseDto createNote(UUID ownerId, NoteRequestDto noteRequestDto){
        User owner = userRepository.findById(ownerId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Note note = new Note();

        note.setTitle(noteRequestDto.getTitle());
        note.setContent(noteRequestDto.getContent());
        note.setOwner(owner);
        Note saved = noteRepository.save(note);
        return convertToDetailDto(saved);
    }

    // get single note
    public NoteDetailResponseDto getNoteById(UUID noteId, UUID ownerId){

        Note note = noteRepository.findByIdAndOwnerId(noteId, ownerId)
                .orElseThrow(()-> new ResourceNotFoundException("Note not found") );

        return convertToDetailDto(note);

    }

    // update note
    public NoteDetailResponseDto updateNote(UUID noteId, UUID ownerId, NoteRequestDto noteRequestDto){
        Note note = noteRepository.findByIdAndOwnerId(noteId, ownerId)
                .orElseThrow(()->new ResourceNotFoundException("Note not found"));

        note.setTitle(noteRequestDto.getTitle());
        if(noteRequestDto.getContent()!=null)
            note.setContent(noteRequestDto.getContent());

        Note updated = noteRepository.save(note);
        return convertToDetailDto(updated);
    }

    //soft delete the note (move to trash)
    public void softDeleteNote(UUID noteId, UUID ownerId){
        Note note = noteRepository.findByIdAndOwnerId(noteId,ownerId)
                .orElseThrow(()->new ResourceNotFoundException("Note not found"));

        note.setTrashed(true);

        noteRepository.save(note);
    }

    // restore from trash.
    public void restoreNote(UUID noteId, UUID ownerId){
        Note note = noteRepository.findByIdAndOwnerId(noteId,ownerId)
                .orElseThrow(()->new ResourceNotFoundException("Note not found"));

        if(!note.isTrashed()){
            throw new ResourceNotFoundException("Note is not in trash");
        }
        note.setTrashed(false);
        noteRepository.save(note);
    }


    // Get all notes
    public Page<NoteListResponseDto> getAllActiveNotes(UUID ownerId, Pageable pageable){
        return noteRepository.findByOwnerIdAndTrashedFalse(ownerId,pageable).map(this::convertToListDto);
    }

    // Get Trashed Notes
    public Page<NoteListResponseDto> getTrashedNotes(UUID ownerId, Pageable pageable){
        return noteRepository.findByOwnerIdAndTrashedTrue(ownerId,pageable).map(this::convertToListDto);
    }


    // Search notes by title
    public Page<NoteListResponseDto> searchByTitle(UUID ownerId, String title, Pageable pageable){
        return noteRepository.findByOwnerIdAndTrashedFalseAndTitleContainingIgnoreCase(ownerId,title,pageable).map(this::convertToListDto);
    }

    // Search notes by content
    public Page<NoteListResponseDto> searchByContent(UUID ownerId, String content, Pageable pageable){
        return noteRepository.findByOwnerIdAndTrashedFalseAndContentContainingIgnoreCase(ownerId,content,pageable).map(this::convertToListDto);
    }


    // Enable Sharing
    public NoteDetailResponseDto enableSharing(UUID noteId, UUID ownerId){
        Note note = noteRepository.findByIdAndOwnerId(noteId,ownerId)
                .orElseThrow(()->new ResourceNotFoundException("Note not found"));

        if(!note.isShared()){
            note.setShared(true);
            note.setShareToken(UUID.randomUUID().toString());
            noteRepository.save(note);
        }
        return convertToDetailDto(note);
    }

    // Disable Sharing
    public NoteDetailResponseDto disableSharing(UUID noteId, UUID ownerId){
        Note note = noteRepository.findByIdAndOwnerId(noteId,ownerId)
                .orElseThrow(()->new ResourceNotFoundException("Note not found"));

        if(note.isShared()){
            note.setShared(false);
            note.setShareToken(null);
            noteRepository.save(note);
        }
        return convertToDetailDto(note);
    }

    public NoteDetailResponseDto getPublicNote(String shareToken){
        Note note = noteRepository.findByShareTokenAndSharedTrue(shareToken)
                .orElseThrow(()->new ResourceNotFoundException("Note not found"));

        return convertToDetailDto(note);
    }
    private NoteListResponseDto convertToListDto(Note note) {

        String snippet = note.getContent()!=null && note.getContent().length() >150
                ? note.getContent().substring(0,150) + "...."
                : (note.getContent()!=null ? note.getContent() : "");
        return new NoteListResponseDto(
                note.getId(),
                note.getTitle(),
                snippet,
                note.isTrashed(),
                note.isArchived(),
                note.isFavorite(),
                note.isPinned(),
                note.isShared(),
                note.getUpdatedAt()
                );
    }

    // convert note to dto
    private NoteDetailResponseDto convertToDetailDto(Note note){

        return new NoteDetailResponseDto(
                note.getId(),
                note.getTitle(),
                note.getContent()!=null ? note.getContent() : "",
                note.isTrashed(),
                note.isArchived(),
                note.isFavorite(),
                note.isPinned(),
                note.isShared(),
                note.getCreatedAt(),
                note.getUpdatedAt()
        );
    }


}
