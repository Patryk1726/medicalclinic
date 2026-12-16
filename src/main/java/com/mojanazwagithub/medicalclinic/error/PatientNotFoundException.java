package com.mojanazwagithub.medicalclinic.error;

import lombok.Value;

@Value
public class PatientNotFoundException extends RuntimeException {
    String email;
}
