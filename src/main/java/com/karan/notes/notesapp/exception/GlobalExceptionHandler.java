package com.karan.notes.notesapp.exception;

import com.karan.notes.notesapp.dto.ExceptionResponseDto;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ExceptionResponseDto> handleResourceNotFoundException(ResourceNotFoundException ex, HttpServletRequest request){
        ExceptionResponseDto exceptionResponseDto = new ExceptionResponseDto();

        exceptionResponseDto.setMessage(ex.getMessage());
        exceptionResponseDto.setTimestamp(LocalDateTime.now());
        exceptionResponseDto.setStatusCode(HttpStatus.NOT_FOUND.value());
        exceptionResponseDto.setPath(request.getRequestURI());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exceptionResponseDto);
    }
}
