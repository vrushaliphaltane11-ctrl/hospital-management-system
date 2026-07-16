package com.hospital.notificationservice.kafka;

import com.hospital.notificationservice.event.AppointmentEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class AppointmentConsumer {

    @KafkaListener(
            topics = "appointment-events",
            groupId = "notification-group"
    )
    public void consumeAppointmentEvent(AppointmentEvent event) {

        System.out.println("Appointment notification received");
        System.out.println("Appointment ID: " + event.getAppointmentId());
        System.out.println("Patient ID: " + event.getPatientId());
        System.out.println("Doctor ID: " + event.getDoctorId());
        System.out.println("Status: " + event.getStatus());

        System.out.println(
                "Notification sent for appointment "
                        + event.getAppointmentId()
        );
    }
}