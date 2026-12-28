package com.project.back_end.services;

import com.project.back_end.DTO.AppointmentDTO;
import com.project.back_end.models.Appointment;
import com.project.back_end.models.Patient;
import com.project.back_end.repo.AppointmentRepository;
import com.project.back_end.repo.PatientRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class PatientService {

    private static final Logger log = LoggerFactory.getLogger(PatientService.class);

    private final PatientRepository patientRepository;
    private final AppointmentRepository appointmentRepository;
    private final TokenService tokenService;

    public PatientService(PatientRepository patientRepository,
                          AppointmentRepository appointmentRepository,
                          TokenService tokenService) {
        this.patientRepository = patientRepository;
        this.appointmentRepository = appointmentRepository;
        this.tokenService = tokenService;
    }

    @Transactional
    public int createPatient(Patient patient) {
        try {
            patientRepository.save(patient);
            return 1;
        } catch (Exception e) {
            log.error("Error creating patient", e);
            return 0;
        }
    }

    @Transactional(readOnly = true)
    public ResponseEntity<Map<String, Object>> getPatientAppointment(Long id, String token) {
        Map<String, Object> response = new HashMap<>();
        try {
            Patient patient = patientFromToken(token);
            if (patient == null || !patient.getId().equals(id)) {
                response.put("message", "Unauthorized access to patient appointments");
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
            }
            response.put("appointments", toDtos(appointmentRepository.findByPatientId(id)));
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error fetching patient appointments", e);
            response.put("message", "Internal server error");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @Transactional(readOnly = true)
    public ResponseEntity<Map<String, Object>> getAppointmentsForPatient(Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            response.put("appointments", toDtos(appointmentRepository.findByPatientId(id)));
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error fetching patient appointments", e);
            response.put("message", "Internal server error");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @Transactional(readOnly = true)
    public ResponseEntity<Map<String, Object>> filterByCondition(String condition, Long id) {
        Map<String, Object> response = new HashMap<>();
        Integer status = statusFor(condition);
        if (status == null) {
            response.put("message", "Invalid condition. Use 'past' or 'future'");
            return ResponseEntity.badRequest().body(response);
        }
        try {
            response.put("appointments",
                    toDtos(appointmentRepository.findByPatient_IdAndStatusOrderByAppointmentTimeAsc(id, status)));
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error filtering appointments by condition", e);
            response.put("message", "Internal server error");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @Transactional(readOnly = true)
    public ResponseEntity<Map<String, Object>> filterByDoctor(String name, Long patientId) {
        Map<String, Object> response = new HashMap<>();
        try {
            response.put("appointments", toDtos(appointmentRepository.filterByDoctorNameAndPatientId(name, patientId)));
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error filtering appointments by doctor", e);
            response.put("message", "Internal server error");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @Transactional(readOnly = true)
    public ResponseEntity<Map<String, Object>> filterByDoctorAndCondition(String condition, String name, long patientId) {
        Map<String, Object> response = new HashMap<>();
        Integer status = statusFor(condition);
        if (status == null) {
            response.put("message", "Invalid condition. Use 'past' or 'future'");
            return ResponseEntity.badRequest().body(response);
        }
        try {
            response.put("appointments",
                    toDtos(appointmentRepository.filterByDoctorNameAndPatientIdAndStatus(name, patientId, status)));
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error filtering appointments by doctor and condition", e);
            response.put("message", "Internal server error");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @Transactional(readOnly = true)
    public ResponseEntity<Map<String, Object>> getPatientDetails(String token) {
        Map<String, Object> response = new HashMap<>();
        try {
            Patient patient = patientFromToken(token);
            if (patient == null) {
                response.put("message", "Patient not found");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }
            response.put("patient", patient);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error fetching patient details", e);
            response.put("message", "Internal server error");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    public Patient patientFromToken(String token) {
        return patientRepository.findByEmail(tokenService.extractEmail(token));
    }

    private static Integer statusFor(String condition) {
        if ("past".equalsIgnoreCase(condition)) {
            return 1;
        }
        if ("future".equalsIgnoreCase(condition)) {
            return 0;
        }
        return null;
    }

    private static List<AppointmentDTO> toDtos(List<Appointment> appointments) {
        return appointments.stream()
                .sorted(Comparator.comparing(Appointment::getAppointmentTime))
                .map(AppointmentDTO::from)
                .collect(Collectors.toList());
    }
}
