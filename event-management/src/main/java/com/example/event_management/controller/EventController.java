package com.example.event_management.controller;

import com.example.event_management.dto.EventRequest;
import com.example.event_management.entity.Event;
import com.example.event_management.service.EventService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
@RequiredArgsConstructor
public class EventController {

    private final EventService eventService;

    // Only ORGANIZER can create event
    @PostMapping
    @PreAuthorize("hasRole('ORGANIZER')")
    public Event createEvent(
            @Valid @RequestBody EventRequest request) {

        return eventService.createEvent(request);
    }

    // Any authenticated user can view
    @GetMapping
    public List<Event> getAllEvents() {
        return eventService.getAllEvents();
    }

    // Only ADMIN can delete
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteEvent(@PathVariable Long id) {
        eventService.deleteEvent(id);
    }
}