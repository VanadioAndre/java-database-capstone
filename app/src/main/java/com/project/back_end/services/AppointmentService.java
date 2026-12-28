package com.project.back_end.services;

import com.project.back_end.DTO.AppointmentDTO;
import com.project.back_end.models.Appointment;
import com.project.back_end.models.Doctor;
import com.project.back_end.models.Patient;
import com.project.back_end.repo.AppointmentRepository;
import com.project.back_end.repo.DoctorRepository;
import com.project.back_end.repo.PatientRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@org.springframework.stereotype.Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final TokenService tokenService;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final Service service;

    public AppointmentService(AppointmentRepository appointmentRepository,
                              TokenService tokenService,
                              PatientRepository patientRepository,
                              DoctorRepository doctorRepository,
                              Service service) {
        this.appointmentRepository = appointmentRepository;
        this.tokenService = tokenService;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
        this.service = service;
    }

    @Transactional
    public int bookAppointment(Appointment appointment) {
        try {
            appointmentRepository.save(appointment);
            return 1;
        } catch (Exception e) {
            return 0;
        }
    }

    @Transactional
    public ResponseEntity<Map<String, String>> updateAppointment(Appointment appointment, String token) {
        Map<String, String> response = new HashMap<>();

        Appointment existing = appointment.getId() == null ? null
                : appointmentRepository.findById(appointment.getId()).orElse(null);
        if (existing == null) {
            response.put("message", "Appointment not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        Patient patient = patientFromToken(token);
        if (patient == null || !existing.getPatient().getId().equals(patient.getId())) {
            response.put("message", "You can only update your own appointments");
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(response);
        }

        if (existing.getStatus() != 0) {
            response.put("message", "Only scheduled appointments can be updated");
            return ResponseEntity.badRequest().body(response);
        }

        int availability = service.validateAppointment(appointment);
        if (availability == -1) {
            response.put("message", "Invalid doctor id");
            return ResponseEntity.badRequest().body(response);
        }
        if (availability == 0) {
            response.put("message", "Appointment time is not available");
            return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
        }

        Doctor doctor = doctorRepository.findById(appointment.getDoctor().getId()).orElseThrow();
        existing.setDoctor(doctor);
        existing.setAppointmentTime(appointment.getAppointmentTime());
        appointmentRepository.save(existing);

        response.put("message", "Appointment updated successfully");
        return ResponseEntity.ok(response);
    }

    @Transactional
    public ResponseEntity<Map<String, String>> cancelAppointment(long id, String token) {
        Map<String, String> response = new HashMap<>();
        try {
            Appointment appointment = appointmentRepository.findById(id).orElse(null);
            if (appointment == null) {
                response.put("message", "Appointment not found");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }

            Patient patient = patientFromToken(token);
            if (patient == null || !appointment.getPatient().getId().equals(patient.getId())) {
                response.put("message", "You can only cancel your own appointments");
                return ResponseEntity.status(HttpStatus.FORBIDDEN).body(response);
            }

            appointmentRepository.delete(appointment);
            response.put("message", "Appointment cancelled successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("message", "Error cancelling appointment");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getAppointment(String pname, LocalDate date, String token) {
        Map<String, Object> result = new HashMap<>();
        String email = tokenService.extractEmail(token);
        Doctor doctor = doctorRepository.findByEmail(email);
        if (doctor == null) {
            result.put("appointments", List.of());
            return result;
        }

        List<Appointment> appointments = (pname == null || pname.isBlank() || "null".equalsIgnoreCase(pname))
                ? appointmentRepository.findByDoctorIdAndAppointmentTimeBetween(
                        doctor.getId(), date.atStartOfDay(), date.atTime(LocalTime.MAX))
                : appointmentRepository.findByDoctorIdAndPatient_NameContainingIgnoreCaseAndAppointmentTimeBetween(
                        doctor.getId(), pname, date.atStartOfDay(), date.atTime(LocalTime.MAX));

        List<AppointmentDTO> dtos = appointments.stream()
                .sorted((a, b) -> a.getAppointmentTime().compareTo(b.getAppointmentTime()))
                .map(AppointmentDTO::from)
                .collect(Collectors.toList());
        result.put("appointments", dtos);
        return result;
    }

    @Transactional
    public void changeStatus(long appointmentId, int status) {
        appointmentRepository.updateStatus(status, appointmentId);
    }

    private Patient patientFromToken(String token) {
        try {
            return patientRepository.findByEmail(tokenService.extractEmail(token));
        } catch (Exception e) {
            return null;
        }
    }
}
