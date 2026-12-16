package com.Patryk1726.medicalclinic.service;

import com.Patryk1726.medicalclinic.error.PatientNotFoundException;
import com.Patryk1726.medicalclinic.model.ChangePasswordCommand;
import com.Patryk1726.medicalclinic.model.Patient;
import com.Patryk1726.medicalclinic.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    public Patient findPatientByEmail(String email) {
        return patientRepository.findPatientByEmail(email)
                .orElseThrow(() -> new PatientNotFoundException(email));
    }

    public List<Patient> findAll() {
        return patientRepository.findAll();
    }

    public Patient createPatient(Patient patient) {
        return patientRepository.createPatient(patient);
    }

    public void deletePatient(String email) { // poprawic bo nawet jak nie istnieje to jest 204 ok
        findPatientByEmail(email);
        patientRepository.deletePatient(email);

    }

    // dodac metode update w Patient
    public Patient updatePatientByEmail(Patient patient, String email) {
        Patient existingPatient = findPatientByEmail(email);
        existingPatient.update(patient);
        return existingPatient;
    }

    public Patient updatePassword(ChangePasswordCommand changePassword, String email) {
        Patient existingPatient = findPatientByEmail(email);
        patientRepository.updatePassword(changePassword, existingPatient);
        return existingPatient;
    }

}
