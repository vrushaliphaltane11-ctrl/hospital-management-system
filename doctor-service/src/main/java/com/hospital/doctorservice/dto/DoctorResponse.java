package com.hospital.doctorservice.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DoctorResponse {

    private Long id;
    private String name;
    private String specialization;
    private Integer experience;
    private String qualification;
    private String email;
    private String phone;
    private Double consultationFee;
}