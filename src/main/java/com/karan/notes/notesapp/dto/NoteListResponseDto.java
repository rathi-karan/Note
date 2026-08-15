package com.karan.notes.notesapp.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
public class NoteListResponseDto {

    private UUID id;
    private String title;
    private String snippet;
    private boolean trashed;
    private boolean archived;
    private boolean favorite;
    private boolean pinned;
    private boolean shared;
    private LocalDateTime updatedAt;
}
