package com.Patryk1726.medicalclinic.model;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
public class ChangePasswordCommand {
    private final String password;
}
