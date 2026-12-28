package com.project.back_end.mvc;

import com.project.back_end.services.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Map;

@Controller
public class DashboardController {

    @Autowired
    private Service service;

    @GetMapping("/adminDashboard/{token}")
    public String adminDashboard(@PathVariable String token) {
        return isValid(token, "admin") ? "admin/adminDashboard" : "redirect:/";
    }

    @GetMapping("/doctorDashboard/{token}")
    public String doctorDashboard(@PathVariable String token) {
        return isValid(token, "doctor") ? "doctor/doctorDashboard" : "redirect:/";
    }

    private boolean isValid(String token, String user) {
        ResponseEntity<Map<String, String>> result = service.validateToken(token, user);
        Map<String, String> body = result.getBody();
        return result.getStatusCode().is2xxSuccessful() && (body == null || body.isEmpty());
    }
}
