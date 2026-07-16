package com.hospital.patientservice.service;

import com.hospital.patientservice.dto.PatientRequest;
import com.hospital.patientservice.dto.PatientResponse;

import java.util.List;

public interface PatientService {

    PatientResponse savePatient(PatientRequest request);

    PatientResponse getPatientById(Long id);

    List<PatientResponse> getAllPatients();

    PatientResponse updatePatient(Long id, PatientRequest request);

    void deletePatient(Long id);

}