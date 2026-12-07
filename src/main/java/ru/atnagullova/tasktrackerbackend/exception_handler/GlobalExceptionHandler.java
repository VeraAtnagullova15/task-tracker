package ru.atnagullova.tasktrackerbackend.exception_handler;

import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.validation.BindException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.ServletRequestBindingException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.multipart.support.MissingServletRequestPartException;
import org.springframework.web.servlet.resource.NoResourceFoundException;
import ru.atnagullova.tasktrackerbackend.exception.*;
import ru.atnagullova.tasktrackerbackend.util.IdValidationUtil;

@ControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler
    public ResponseEntity<ErrorMessage> handleException(AuthenticationException authenticationException) {

        log.error("Error while authenticated", authenticationException);
        ErrorMessage errorMessage = new ErrorMessage("Error while authenticated");

        return new ResponseEntity<>(errorMessage, HttpStatus.UNAUTHORIZED);
    }


    @ExceptionHandler
    public ResponseEntity<ErrorMessage> handleException(InvalidJwtException invalidJwtException) {

        log.error("Invalid JWT", invalidJwtException);
        ErrorMessage errorMessage = new ErrorMessage(invalidJwtException.getMessage());

        return new ResponseEntity<>(errorMessage, HttpStatus.UNAUTHORIZED);
    }


    @ExceptionHandler
    public ResponseEntity<ErrorMessage> handleException(UsernameNotFoundException usernameNotFoundException) {

        log.error("User wasn't found", usernameNotFoundException);
        ErrorMessage errorMessage = new ErrorMessage("User not found");

        return new ResponseEntity<>(errorMessage, HttpStatus.NOT_FOUND);
    }


    @ExceptionHandler
    public ResponseEntity<ErrorMessage> handleException(BadDataRequestException badDataRequestException) {

        log.error("Wrong data from user", badDataRequestException);
        ErrorMessage errorMessage = new ErrorMessage(badDataRequestException.getMessage());

        return new ResponseEntity<>(errorMessage, HttpStatus.BAD_REQUEST);
    }


    @ExceptionHandler
    public ResponseEntity<ErrorMessage> handleException(UsernameAlreadyExistsException usernameAlreadyExistsException) {

        log.error("Username/email already taken", usernameAlreadyExistsException);
        ErrorMessage errorMessage = new ErrorMessage(usernameAlreadyExistsException.getMessage());

        return new ResponseEntity<>(errorMessage, HttpStatus.CONFLICT);
    }

    @ExceptionHandler
    public ResponseEntity<ErrorMessage> handleException(TaskNotFoundException taskNotFoundException) {

        log.error("Task not found", taskNotFoundException);
        ErrorMessage errorMessage = new ErrorMessage(taskNotFoundException.getMessage());

        return new ResponseEntity<>(errorMessage, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler
    public ResponseEntity<ErrorMessage> handleException(NoResourceFoundException noResourceFoundException) {

        log.error("Path not found", noResourceFoundException);
        ErrorMessage errorMessage = new ErrorMessage("Path not found");

        return new ResponseEntity<>(errorMessage, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler
    public ResponseEntity<ErrorMessage> handleException(InvalidIdException invalidIdException) {

        log.error("Invalid id", invalidIdException);
        ErrorMessage errorMessage = new ErrorMessage(invalidIdException.getMessage());

        return new ResponseEntity<>(errorMessage, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler({MissingServletRequestParameterException.class, HttpMessageNotReadableException.class,
            BindException.class, MethodArgumentTypeMismatchException.class, MissingServletRequestPartException.class,
            ServletRequestBindingException.class, ConstraintViolationException.class,
            HandlerMethodValidationException.class})
    public ResponseEntity<ErrorMessage> handleBadRequestException(Exception exception) {

        log.error("Bad request", exception);
        ErrorMessage errorMessage = new ErrorMessage();
        errorMessage.setMessage("Bad request");

        return new ResponseEntity<>(errorMessage, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler
    public ResponseEntity<ErrorMessage> handleException(Exception e) {

        log.error("Unexpected error", e);
        ErrorMessage errorMessage = new ErrorMessage("Unexpected error");

        return new ResponseEntity<>(errorMessage, HttpStatus.INTERNAL_SERVER_ERROR);
    }



}
