package com.karan.notes.notesapp.service;


import com.karan.notes.notesapp.dto.UserRequestDto;
import com.karan.notes.notesapp.entity.User;
import com.karan.notes.notesapp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;


    public String createUser(UserRequestDto userRequestDto){
        if(userRepository.existsByEmail(userRequestDto.getEmail())){
            throw new IllegalArgumentException("Email already exists");
        }
        if(userRepository.existsByUserName(userRequestDto.getUserName())){
            throw new IllegalArgumentException("Username already exists");
        }

        User user = new User();
        user.setUserName(userRequestDto.getUserName());;
        user.setEmail(userRequestDto.getEmail());;
        user.setPassword(userRequestDto.getPassword());
        user.setCreatedAt(LocalDateTime.now());

       User savedUser =  userRepository.save(user);

        return savedUser.getId().toString() ;
    }
}
