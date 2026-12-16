package com.Patryk1726.medicalclinic.repository;

import com.Patryk1726.medicalclinic.model.ChangePasswordCommand;
import com.Patryk1726.medicalclinic.model.Patient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

import static java.util.Objects.nonNull;

@Repository
@RequiredArgsConstructor
public class PatientRepository {

    private final List<Patient> patients;

    public Optional<Patient> findPatientByEmail(String email) {
        return patients.stream()
                .filter(patient -> nonNull(email) && email.equals(patient.getEmail()))
                .findFirst();
    }

    public List<Patient> findAll() {
        return List.copyOf(patients);
    }

    public Patient createPatient(Patient patient) {
        patients.add(patient);
        return patient;
    }
    //poprawic
    public void deletePatient(String email) {
        patients.removeIf(patient -> patient.getEmail().equals(email));
    }

    public void updatePassword(ChangePasswordCommand changePassword, Patient existingPatient){
        existingPatient.setPassword(changePassword.getPassword());
    }

}
