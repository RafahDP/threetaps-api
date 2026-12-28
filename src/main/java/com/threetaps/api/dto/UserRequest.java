package com.threetaps.api.dto;

import java.time.LocalDate;
import java.util.UUID;

import com.threetaps.api.entity.enums.Belt;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UserRequest(
    @NotBlank String name,
    @NotBlank String email,
    @NotNull Belt belt,
    @NotBlank String password,
    @NotBlank String phone,
    @NotNull LocalDate birthDate,
    @NotNull UUID academyId,
    int stripes
){} 
