package com.karan.notes.notesapp.controller;


import com.karan.notes.notesapp.dto.UserRequestDto;
import com.karan.notes.notesapp.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;


    @PostMapping
    public ResponseEntity<?> createUser( @Valid @RequestBody UserRequestDto userRequestDto){

        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(userRequestDto));
    }

}
