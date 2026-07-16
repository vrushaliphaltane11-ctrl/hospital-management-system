package com.hospital.appointmentservice.service.impl;

import com.hospital.appointmentservice.client.DoctorClient;
import com.hospital.appointmentservice.client.PatientClient;
import com.hospital.appointmentservice.dto.AppointmentRequest;
import com.hospital.appointmentservice.dto.AppointmentResponse;
import com.hospital.appointmentservice.dto.DoctorResponse;
import com.hospital.appointmentservice.dto.PatientResponse;
import com.hospital.appointmentservice.entity.Appointment;
import com.hospital.appointmentservice.event.AppointmentEvent;
import com.hospital.appointmentservice.kafka.AppointmentProducer;
import com.hospital.appointmentservice.repository.AppointmentRepository;
import com.hospital.appointmentservice.service.AppointmentService;
import feign.FeignException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientClient patientClient;
    private final DoctorClient doctorClient;
    private final AppointmentProducer appointmentProducer;

    public AppointmentServiceImpl(
            AppointmentRepository appointmentRepository,
            PatientClient patientClient,
            DoctorClient doctorClient,
            AppointmentProducer appointmentProducer
    ) {
        this.appointmentRepository = appointmentRepository;
        this.patientClient = patientClient;
        this.doctorClient = doctorClient;
        this.appointmentProducer = appointmentProducer;
    }

    @Override
    public AppointmentResponse saveAppointment(AppointmentRequest request) {

        PatientResponse patient =
                validateAndGetPatient(request.getPatientId());

        DoctorResponse doctor =
                validateAndGetDoctor(request.getDoctorId());

        String status = request.getStatus();

        if (status == null || status.isBlank()) {
            status = "BOOKED";
        }

        Appointment appointment = Appointment.builder()
                .patientId(patient.getId())
                .doctorId(doctor.getId())
                .appointmentDate(request.getAppointmentDate())
                .appointmentTime(request.getAppointmentTime())
                .status(status)
                .remarks(request.getRemarks())
                .build();

        Appointment savedAppointment =
                appointmentRepository.save(appointment);

        AppointmentEvent event = AppointmentEvent.builder()
                .appointmentId(savedAppointment.getId())
                .patientId(savedAppointment.getPatientId())
                .doctorId(savedAppointment.getDoctorId())
                .status(savedAppointment.getStatus())
                .build();

        appointmentProducer.publishAppointmentCreated(event);

        return mapToResponse(savedAppointment);
    }

    @Override
    public AppointmentResponse getAppointmentById(Long id) {

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Appointment not found with ID: " + id
                ));

        return mapToResponse(appointment);
    }

    @Override
    public List<AppointmentResponse> getAllAppointments() {

        return appointmentRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public AppointmentResponse updateAppointment(
            Long id,
            AppointmentRequest request
    ) {

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Appointment not found with ID: " + id
                ));

        PatientResponse patient =
                validateAndGetPatient(request.getPatientId());

        DoctorResponse doctor =
                validateAndGetDoctor(request.getDoctorId());

        String status = request.getStatus();

        if (status == null || status.isBlank()) {
            status = appointment.getStatus();
        }

        appointment.setPatientId(patient.getId());
        appointment.setDoctorId(doctor.getId());
        appointment.setAppointmentDate(request.getAppointmentDate());
        appointment.setAppointmentTime(request.getAppointmentTime());
        appointment.setStatus(status);
        appointment.setRemarks(request.getRemarks());

        Appointment updatedAppointment =
                appointmentRepository.save(appointment);

        return mapToResponse(updatedAppointment);
    }

    @Override
    public void deleteAppointment(Long id) {

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Appointment not found with ID: " + id
                ));

        appointmentRepository.delete(appointment);
    }

    private PatientResponse validateAndGetPatient(Long patientId) {

        if (patientId == null) {
            throw new IllegalArgumentException(
                    "Patient ID is required"
            );
        }

        try {
            return patientClient.getPatientById(patientId);

        } catch (FeignException.NotFound exception) {
            throw new RuntimeException(
                    "Patient not found with ID: " + patientId,
                    exception
            );

        } catch (FeignException exception) {
            throw new RuntimeException(
                    "Patient Service returned HTTP "
                            + exception.status()
                            + ". Response: "
                            + exception.contentUTF8(),
                    exception
            );
        }
    }

    private DoctorResponse validateAndGetDoctor(Long doctorId) {

        if (doctorId == null) {
            throw new IllegalArgumentException(
                    "Doctor ID is required"
            );
        }

        try {
            return doctorClient.getDoctorById(doctorId);

        } catch (FeignException.NotFound exception) {
            throw new RuntimeException(
                    "Doctor not found with ID: " + doctorId,
                    exception
            );

        } catch (FeignException exception) {
            throw new RuntimeException(
                    "Doctor Service returned HTTP "
                            + exception.status()
                            + ". Response: "
                            + exception.contentUTF8(),
                    exception
            );
        }
    }

    private AppointmentResponse mapToResponse(
            Appointment appointment
    ) {

        return AppointmentResponse.builder()
                .id(appointment.getId())
                .patientId(appointment.getPatientId())
                .doctorId(appointment.getDoctorId())
                .appointmentDate(appointment.getAppointmentDate())
                .appointmentTime(appointment.getAppointmentTime())
                .status(appointment.getStatus())
                .remarks(appointment.getRemarks())
                .build();
    }
}