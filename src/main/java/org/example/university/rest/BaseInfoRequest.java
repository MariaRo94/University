package org.example.university.rest;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record BaseInfoRequest(
        @NotNull Long id,
        @NotBlank String name
) {
}
