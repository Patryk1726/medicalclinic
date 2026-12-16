package com.mojanazwagithub.medicalclinic.controller;

import com.mojanazwagithub.medicalclinic.model.Patient;
import com.mojanazwagithub.medicalclinic.service.PatientService;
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
    public Patient findPatientByEmail(@PathVariable String email) {
        return patientService.findPatientByEmail(email);
    }

    // pobiera wszystkich pacjentow z repo
    @GetMapping
    public List<Patient> findAll() {
        return patientService.findAll();
    }

    // tworzy nowego pacjenta
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Patient createPatient(@RequestBody Patient patient) {
        return patientService.createPatient(patient);
    }

    // usuwa pacjenta z repo po emailu
    @DeleteMapping("/{email}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePatient(@PathVariable String email) {
        patientService.deletePatient(email);
    }

    // aktualizuje dane pacjenta po emailu
    @PutMapping("/{email}")
    public Patient updatePatient(@RequestBody Patient patient, @PathVariable String email) {
        return patientService.updatePatientByEmail(patient, email);
    }
}
