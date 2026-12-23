package com.Patryk1726.medicalclinic.service;

import com.Patryk1726.medicalclinic.dto.PatientRequest;
import com.Patryk1726.medicalclinic.dto.PatientResponse;
import com.Patryk1726.medicalclinic.model.Patient;
import org.mapstruct.Mapper;
import org.springframework.web.bind.annotation.Mapping;

@Mapper(componentModel = "spring")
public interface PatientMapper {

    Patient toEntity(PatientRequest request);

    PatientResponse toResponse(Patient patient);

}
