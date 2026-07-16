package com.hospital.appointmentservice.kafka;

import com.hospital.appointmentservice.event.AppointmentEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class AppointmentProducer {

    private static final String TOPIC = "appointment-events";

    private final KafkaTemplate<String, AppointmentEvent> kafkaTemplate;

    public AppointmentProducer(
            KafkaTemplate<String, AppointmentEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishAppointmentCreated(
            AppointmentEvent event) {

        kafkaTemplate.send(
                TOPIC,
                event.getAppointmentId().toString(),
                event
        );

        System.out.println(
                "Published appointment event: "
                        + event.getAppointmentId()
        );
    }
}