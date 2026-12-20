package com.Patryk1726.medicalclinic.controller;

import com.Patryk1726.medicalclinic.dto.ChangePasswordCommand;
import com.Patryk1726.medicalclinic.dto.PatientRequest;
import com.Patryk1726.medicalclinic.model.Patient;
import com.Patryk1726.medicalclinic.dto.PatientResponse;
import com.Patryk1726.medicalclinic.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;

    // pobiera jednego pacjenta po emailu
    @GetMapping("/{email}")
    public PatientResponse findPatientByEmail(@PathVariable String email) {
        return patientService.getPatient(email);
    }

    // pobiera wszystkich pacjentow z repo
    @GetMapping
    public List<Patient> findAll() {
        return patientService.findAll();
    }

    // tworzy nowego pacjenta
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PatientResponse createPatient(@RequestBody PatientRequest patientRequest) {
        return patientService.createPatient(patientRequest);
    }

    // usuwa pacjenta z repo po emailu
    @DeleteMapping("/{email}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePatient(@PathVariable String email) {
        patientService.deletePatient(email);
    }

    // aktualizuje dane pacjenta po emailu
    @PutMapping("/{email}")
    public PatientResponse updatePatient(@RequestBody PatientRequest patientRequest, @PathVariable String email) {
        return patientService.updatePatientByEmail(patientRequest, email);
    }

    @PatchMapping("/{email}")
    public PatientResponse updatePassword(@RequestBody ChangePasswordCommand changePassword, @PathVariable String email) {
        return patientService.updatePassword(changePassword, email);
    }
}
