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
    private final PatientMapper mapper;

    public PatientResponse getPatient(String email) {
        Patient patient = findPatientByEmail(email);
        return mapper.toResponse(patient);
    }

    public List<PatientResponse> findAll() {
        return patientRepository.findAll().stream()
                .map(mapper::toResponse)
                .toList();
    }

    public PatientResponse createPatient(PatientRequest patientRequest) {
        Patient req = mapper.toEntity(patientRequest);
        Patient entityPatient = patientRepository.createPatient(req);
        return mapper.toResponse(entityPatient);
    }

    public void deletePatient(String email) {
        findPatientByEmail(email);
        patientRepository.deletePatient(email);

    }

    public PatientResponse updatePatientByEmail(PatientRequest patientRequest, String email) {
        Patient existingPatient = findPatientByEmail(email);
        Patient requestEntity = mapper.toEntity(patientRequest);
        existingPatient.update(requestEntity);
        return mapper.toResponse(existingPatient);
    }

    public PatientResponse updatePassword(ChangePasswordCommand changePassword, String email) {
        Patient existingPatient = findPatientByEmail(email);
        existingPatient.changePassword(changePassword.getPassword());
        return mapper.toResponse(existingPatient);
    }

    private Patient findPatientByEmail(String email) {
        return patientRepository.findPatientByEmail(email)
                .orElseThrow(() -> new PatientNotFoundException(email));
    }

}
