package com.campusEvents.dto;

import jakarta.validation.constraints.NotNull;

public record RegistrationRequest(
        @NotNull(message = "El participante es obligatorio")
        Long participantId
) {}