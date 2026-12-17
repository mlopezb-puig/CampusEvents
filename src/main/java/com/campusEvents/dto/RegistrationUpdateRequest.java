package com.campusEvents.dto;

import com.campusEvents.model.Registration;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record RegistrationUpdateRequest(
        @NotNull(message = "El estado es obligatorio")
        Registration.Status status,

        LocalDate registrationDate
) {}