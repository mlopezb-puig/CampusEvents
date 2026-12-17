package com.campusEvents.dto;

import com.campusEvents.model.Registration;

import java.time.LocalDate;

public record RegistrationResponse(
        Long id,
        LocalDate registrationDate,
        Registration.Status status,
        Long eventId,
        Long participantId
) {}