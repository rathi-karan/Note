package com.karan.notes.notesapp.controlelr;


import com.karan.notes.notesapp.dto.NoteDetailResponseDto;
import com.karan.notes.notesapp.dto.NoteListResponseDto;
import com.karan.notes.notesapp.dto.NoteRequestDto;
import com.karan.notes.notesapp.service.NoteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/notes")
@RequiredArgsConstructor
public class NoteController {

    private final NoteService noteService;

    // create note
    @PostMapping
    public ResponseEntity<NoteDetailResponseDto> createNote(
            @RequestParam UUID ownerId,
            @Valid @RequestBody NoteRequestDto noteRequestDto
            ){
      NoteDetailResponseDto noteDetailResponseDto=noteService.createNote(ownerId,noteRequestDto);
      return ResponseEntity.status(HttpStatus.CREATED).body(noteDetailResponseDto);
    }

    // get list of active notes
    @GetMapping
    public ResponseEntity<Page<NoteListResponseDto>>getActiveNotes(
            @RequestParam UUID ownerId,
            Pageable pageable
    ){
        return ResponseEntity.ok(noteService.getAllActiveNotes(ownerId,pageable));
    }

    // get single note by id
    @GetMapping("/{noteId}")
    public ResponseEntity<NoteDetailResponseDto> getNoteById(
            @PathVariable UUID noteId,
            @RequestParam UUID ownerId
    ){
        return ResponseEntity.ok(noteService.getNoteById(noteId,ownerId));
    }

    //update note
    @PutMapping("/{noteId}")
    public ResponseEntity<NoteDetailResponseDto> updateNote(
            @PathVariable UUID noteId,
            @RequestParam UUID ownerId,
            @Valid @RequestBody NoteRequestDto noteRequestDto
    ){
    return ResponseEntity.ok(noteService.updateNote(noteId,ownerId, noteRequestDto));
    }

    // soft Delete Note
    @DeleteMapping("/{noteId}")
    public ResponseEntity<Void> softDeleteNote(
            @PathVariable UUID noteId,
            @RequestParam UUID ownerId
    ){
        noteService.softDeleteNote(noteId,ownerId);
        return ResponseEntity.noContent().build();
    }

    // Restore Note
    @PatchMapping("/{noteId}/restore")
    public ResponseEntity<Void> restoreNote(
            @PathVariable UUID noteId,
            @RequestParam UUID ownerId
    )
    {
        noteService.restoreNote(noteId,ownerId);
        return ResponseEntity.noContent().build();
    }

    // Get trashed notes
    @GetMapping("/trash")
    public ResponseEntity<Page<NoteListResponseDto>> getTrashedNotes(
            @RequestParam UUID ownerId,
            Pageable pageable
    ){
        return ResponseEntity.ok(noteService.getTrashedNotes(ownerId,pageable));
    }

    // search by title
    @GetMapping("/search/title")
    public ResponseEntity<Page<NoteListResponseDto>> searchByTitle(
            @RequestParam UUID ownerId,
            @RequestParam String search,
            Pageable pageable
    )
    {
       return ResponseEntity.ok(noteService.searchByTitle(ownerId,search,pageable));
    }

    // search by content
    @GetMapping("/search/content")
    public ResponseEntity<Page<NoteListResponseDto>> searchByContent(
            @RequestParam UUID ownerId,
            @RequestParam String search,
            Pageable pageable
    ){
        return ResponseEntity.ok(noteService.searchByContent(ownerId,search,pageable));
    }

    // enable sharing
    @PatchMapping("/{noteId}/share")
    public ResponseEntity<NoteDetailResponseDto> enableSharing(
            @PathVariable UUID noteId,
            @RequestParam UUID ownerId
    ){
        return ResponseEntity.ok(noteService.enableSharing(noteId,ownerId));
    }

    // disable Sharing
    @PatchMapping("/{noteId}/unshare")
    public ResponseEntity<NoteDetailResponseDto> disableSharing(
            @PathVariable UUID noteId,
            @RequestParam UUID ownerId
    )
    {
        return ResponseEntity.ok(noteService.disableSharing(noteId,ownerId));
    }


}
