package com.mojanazwagithub.medicalclinic.error;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ExceptionHandler {
    @org.springframework.web.bind.annotation.ExceptionHandler(PatientNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorDto PatientNotFoundException(PatientNotFoundException exc) {
        return new ErrorDto("Patient with email: " + exc.getEmail() + " not found.");
    }

    record ErrorDto(String message) {
    }

    ;
}
