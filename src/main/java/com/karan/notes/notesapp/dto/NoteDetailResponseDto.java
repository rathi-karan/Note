package com.karan.notes.notesapp.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
public class NoteDetailResponseDto {

    private UUID id;
    private String title;
    private String content;
    private boolean trashed;
    private boolean archived;
    private boolean favorite;
    private boolean pinned;
    private boolean shared;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
