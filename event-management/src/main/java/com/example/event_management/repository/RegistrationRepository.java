package com.example.event_management.repository;

import com.example.event_management.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RegistrationRepository
        extends JpaRepository<Registration, Long> {

    Optional<Registration> findByUserAndEvent(User user, Event event);
    List<Registration> findByUser(User user);
}