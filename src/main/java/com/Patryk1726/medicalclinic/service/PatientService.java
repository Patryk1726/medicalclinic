package com.Patryk1726.medicalclinic.service;

import com.Patryk1726.medicalclinic.dto.PatientRequest;
import com.Patryk1726.medicalclinic.error.PatientNotFoundException;
import com.Patryk1726.medicalclinic.dto.ChangePasswordCommand;
import com.Patryk1726.medicalclinic.model.Patient;
import com.Patryk1726.medicalclinic.dto.PatientResponse;
import com.Patryk1726.medicalclinic.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    private Patient findPatientByEmail(String email) {
        return patientRepository.findPatientByEmail(email)
                .orElseThrow(() -> new PatientNotFoundException(email));
    }

    public PatientResponse getPatient(String email) {
        Patient patient = findPatientByEmail(email);
        PatientResponse response = new PatientResponse(patient.getEmail(), patient.getFirstName(),
                patient.getLastName(), patient.getPhoneNumber(), patient.getBirthday());
        return response;
    }

    public List<Patient> findAll() {
        return patientRepository.findAll();
    }

    public PatientResponse createPatient(PatientRequest patientRequest) {
        Patient req = new Patient(patientRequest.getEmail(), patientRequest.getPassword(), patientRequest.getIdCardNo(), patientRequest.getFirstName(),
                patientRequest.getLastName(), patientRequest.getPhoneNumber(), patientRequest.getBirthday());

        Patient entityPatient = patientRepository.createPatient(req);

        PatientResponse responsePatient = new PatientResponse(entityPatient.getEmail(), entityPatient.getFirstName(),
                entityPatient.getLastName(), entityPatient.getPhoneNumber(), entityPatient.getBirthday());

        return responsePatient;
    }

    public void deletePatient(String email) { // poprawic bo nawet jak nie istnieje to jest 204 ok
        findPatientByEmail(email);
        patientRepository.deletePatient(email);

    }

    public PatientResponse updatePatientByEmail(PatientRequest patientRequest, String email) {
        Patient existingPatient = findPatientByEmail(email);
        Patient req = new Patient(patientRequest.getEmail(), patientRequest.getPassword(), patientRequest.getIdCardNo(),
                patientRequest.getFirstName(), patientRequest.getLastName(), patientRequest.getPhoneNumber(), patientRequest.getBirthday());
        existingPatient.update(req);
        PatientResponse response = new PatientResponse(existingPatient.getEmail(), existingPatient.getFirstName(), existingPatient.getLastName(),
                existingPatient.getPhoneNumber(), existingPatient.getBirthday());
        return response;
    }

    public PatientResponse updatePassword(ChangePasswordCommand changePassword, String email) {
        Patient existingPatient = findPatientByEmail(email);
        existingPatient.changePassword(changePassword.getPassword());
        PatientResponse response = new PatientResponse(existingPatient.getEmail(), existingPatient.getFirstName(),
                existingPatient.getLastName(), existingPatient.getPhoneNumber(), existingPatient.getBirthday());
        return response;
    }

}
