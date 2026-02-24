package com.example.event_management.controller;

import com.example.event_management.entity.Registration;
import com.example.event_management.service.RegistrationService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/registration")
@RequiredArgsConstructor
public class RegistrationController {

    private final RegistrationService registrationService;

    // 🔹 Register for event
    @PostMapping("/{eventId}")
    @PreAuthorize("hasRole('ATTENDEE')")
    public String register(@PathVariable Long eventId) {
        return registrationService.registerForEvent(eventId);
    }

    // 🔹 View my registrations
    @GetMapping("/my")
    @PreAuthorize("hasRole('ATTENDEE')")
    public List<Registration> getMyRegistrations() {
        return registrationService.getMyRegistrations();
    }
}