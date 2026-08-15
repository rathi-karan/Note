package com.karan.notes.notesapp.controlelr;


import com.karan.notes.notesapp.dto.NoteDetailResponseDto;
import com.karan.notes.notesapp.service.NoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/public/notes")
@RequiredArgsConstructor
public class PublicNoteController {
    private final NoteService noteService;


    @GetMapping("/{shareToken}")
    public ResponseEntity<NoteDetailResponseDto> getPublicNote(@PathVariable String shareToken){
        return ResponseEntity.ok(noteService.getPublicNote(shareToken));
    }
}
