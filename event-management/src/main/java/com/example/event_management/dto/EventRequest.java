package com.example.event_management.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
public class EventRequest {

    @NotBlank(message = "Title is required")
    @Pattern(
            regexp = "^[A-Za-z0-9 ,.\\-]{5,100}$",
            message = "Invalid title format"
    )
    private String title;

    @NotBlank(message = "Description required")
    @Size(min = 10, max = 500,
            message = "Description must be 10-500 characters")
    private String description;

    @NotNull(message = "Event date required")
    private LocalDateTime eventDate;

    @NotBlank(message = "Location required")
    @Pattern(
            regexp = "^[A-Za-z ]{3,100}$",
            message = "Invalid location format"
    )
    private String location;

    @Min(value = 1, message = "Minimum 1 seat required")
    @Max(value = 10000, message = "Too many seats")
    private int totalSeats;
}