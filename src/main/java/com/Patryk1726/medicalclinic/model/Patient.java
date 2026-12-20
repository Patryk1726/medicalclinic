package com.Patryk1726.medicalclinic.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Patient {
    private String email;
    private String password;
    private String idCardNo;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private LocalDate birthday;

    public void update(Patient patient) {
        this.setEmail(patient.getEmail());
        this.setPassword(patient.getPassword());
        this.setIdCardNo(patient.getIdCardNo());
        this.setFirstName(patient.getFirstName());
        this.setLastName(patient.getLastName());
        this.setPhoneNumber(patient.getPhoneNumber());
        this.setBirthday(patient.getBirthday());
    }

    public void changePassword(String password) {
        this.password = password;
    }
}
