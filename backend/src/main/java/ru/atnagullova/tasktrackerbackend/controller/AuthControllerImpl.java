package ru.atnagullova.tasktrackerbackend.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.RestController;
import ru.atnagullova.tasktrackerbackend.dto.jwt_dto.JwtAuthDto;
import ru.atnagullova.tasktrackerbackend.dto.user_dto.UserCredentialsDto;
import ru.atnagullova.tasktrackerbackend.dto.user_dto.UserResponseDto;
import ru.atnagullova.tasktrackerbackend.dto.user_dto.UserSignUpDto;
import ru.atnagullova.tasktrackerbackend.service.AuthService;

@RestController
@RequiredArgsConstructor
public class AuthControllerImpl implements AuthController {

    private final AuthService authService;

    @Override
    public ResponseEntity<Void> signUp(UserSignUpDto signUpDto) {

        HttpHeaders headers = new HttpHeaders();
        JwtAuthDto jwtAuthDto = authService.signUp(signUpDto);
        headers.set(HttpHeaders.AUTHORIZATION, "Bearer " + jwtAuthDto.token());

        return ResponseEntity.ok().headers(headers).build();
    }

    @Override
    public ResponseEntity<Void> signIn(UserCredentialsDto userCredentialsDto) {

        HttpHeaders headers = new HttpHeaders();
        JwtAuthDto jwtAuthDto = authService.signIn(userCredentialsDto);
        headers.set(HttpHeaders.AUTHORIZATION, "Bearer " + jwtAuthDto.token());

        return ResponseEntity.ok().headers(headers).build();
    }

    @Override
    public ResponseEntity<UserResponseDto> getCurrentUser(Authentication authentication) {
        return ResponseEntity.ok(authService.getCurrentUser(authentication));
    }

}
