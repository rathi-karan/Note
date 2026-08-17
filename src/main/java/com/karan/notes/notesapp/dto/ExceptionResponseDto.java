package com.karan.notes.notesapp.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ExceptionResponseDto {
    private LocalDateTime timestamp;
    private int statusCode;
    private String message;
    private String path;
}
