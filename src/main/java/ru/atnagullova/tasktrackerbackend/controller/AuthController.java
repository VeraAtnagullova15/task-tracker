package ru.atnagullova.tasktrackerbackend.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import ru.atnagullova.tasktrackerbackend.dto.user_dto.UserCredentialsDto;
import ru.atnagullova.tasktrackerbackend.dto.user_dto.UserResponseDto;
import ru.atnagullova.tasktrackerbackend.dto.user_dto.UserSignUpDto;

public interface AuthController {

    @PostMapping("/user")
    ResponseEntity<Void> signUp(@Valid @RequestBody UserSignUpDto signUpDto);

    @PostMapping("/auth/login")
    ResponseEntity<Void> signIn(@Valid @RequestBody UserCredentialsDto userCredentialsDto);

    @GetMapping("/user")
    ResponseEntity<UserResponseDto> getCurrentUser(Authentication authentication);

}
