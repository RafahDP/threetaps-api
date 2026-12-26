package com.threetaps.api.dto;

import com.threetaps.api.entity.enums.Plan;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AcademyRequest(
    @NotBlank String teamName,
    @NotNull Plan plan
) {}