package com.hospital.doctorservice.service;

import com.hospital.doctorservice.dto.DoctorRequest;
import com.hospital.doctorservice.dto.DoctorResponse;

import java.util.List;

public interface DoctorService {

    DoctorResponse saveDoctor(DoctorRequest request);

    DoctorResponse getDoctorById(Long id);

    List<DoctorResponse> getAllDoctors();

    DoctorResponse updateDoctor(Long id, DoctorRequest request);

    void deleteDoctor(Long id);
}