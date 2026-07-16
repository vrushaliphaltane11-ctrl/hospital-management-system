package com.hospital.appointmentservice.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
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