package com.example.event_management.service;

import com.example.event_management.entity.*;
import com.example.event_management.repository.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RegistrationService {

    private final RegistrationRepository registrationRepository;
    private final EventRepository eventRepository;
    private final UserRepository userRepository;

    @Transactional
    public String registerForEvent(Long eventId) {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        Event event = eventRepository
                .findById(eventId)
                .orElseThrow(() ->
                        new RuntimeException("Event not found"));

        // Prevent duplicate registration
        if (registrationRepository
                .findByUserAndEvent(user, event)
                .isPresent()) {

            throw new RuntimeException("Already registered");
        }

        // Check seat availability
        if (event.getAvailableSeats() <= 0) {
            throw new RuntimeException("No seats available");
        }

        Registration registration = new Registration();
        registration.setUser(user);
        registration.setEvent(event);
        registration.setSeatNumber(
                "S-" + event.getAvailableSeats());
        registration.setAttended(false);

        event.setAvailableSeats(
                event.getAvailableSeats() - 1);

        registrationRepository.save(registration);
        eventRepository.save(event);

        return "Registration successful";
    }
    public List<Registration> getMyRegistrations() {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        return registrationRepository.findByUser(user);
    }
}