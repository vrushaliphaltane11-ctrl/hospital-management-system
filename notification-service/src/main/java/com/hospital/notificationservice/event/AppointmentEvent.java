package com.hospital.notificationservice.event;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AppointmentEvent {

    private Long appointmentId;
    private Long patientId;
    private Long doctorId;
    private String status;
}