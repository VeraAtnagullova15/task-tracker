package ru.atnagullova.tasktrackerbackend.util;

import lombok.experimental.UtilityClass;

@UtilityClass
public class IdValidationUtil {

    public boolean isIdValid(String id){
        return id != null && !id.isBlank() && id.matches("[1-9]\\d*");
    }
}
