package com.Patryk1726.medicalclinic.error;


public class PatientNotFoundException extends RuntimeException {
    private final String email;

    public PatientNotFoundException(String email) {
        super("Patient with email: " + email + " not found.");
        this.email = email;
    }
}
