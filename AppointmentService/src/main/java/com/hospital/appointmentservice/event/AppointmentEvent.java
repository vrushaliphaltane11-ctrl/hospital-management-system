package com.hospital.appointmentservice.event;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class AppointmentEvent {

    private Long appointmentId;
    private Long patientId;
    private Long doctorId;
    private String status;
}
