package ru.atnagullova.tasktrackerbackend.service;

import org.springframework.security.core.Authentication;
import ru.atnagullova.tasktrackerbackend.dto.jwt_dto.JwtAuthDto;
import ru.atnagullova.tasktrackerbackend.dto.user_dto.UserCredentialsDto;
import ru.atnagullova.tasktrackerbackend.dto.user_dto.UserResponseDto;
import ru.atnagullova.tasktrackerbackend.dto.user_dto.UserSignUpDto;

public interface AuthService {

    JwtAuthDto signUp(UserSignUpDto signUpDto);

    JwtAuthDto signIn(UserCredentialsDto userCredentialsDto);

    UserResponseDto getCurrentUser(Authentication authentication);


}
