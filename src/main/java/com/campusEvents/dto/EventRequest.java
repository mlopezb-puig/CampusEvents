package com.campusEvents.dto;

import com.campusEvents.model.Event;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record EventRequest(
        @NotBlank(message = "El título es obligatorio")
        String title,

        String description,

        @NotBlank(message = "El lugar es obligatorio")
        String location,

        @NotNull(message = "La fecha de inicio es obligatoria")
        LocalDateTime startDateTime,

        @NotNull(message = "La fecha de fin es obligatoria")
        LocalDateTime endDateTime,

        @NotNull(message = "El estado es obligatorio")
        Event.Status status
) {
    @JsonIgnore
    @AssertTrue(message = "La fecha de fin debe ser posterior a la de inicio")
    public boolean isEndAfterStart() {
        if (startDateTime == null || endDateTime == null) {
            return true;
        }
        return endDateTime.isAfter(startDateTime);
    }
}