package com.threetaps.api.dto;

import java.time.LocalDate;
import java.util.UUID;

import com.threetaps.api.entity.enums.Belt;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

public record UserRequest(
        @NotBlank
        String name,
        @Email
        @NotBlank
        String email,
        @NotNull
        Belt belt,
        @NotBlank
        @Size(min = 6)
        String password,
        @NotBlank
        String phone,
        @NotNull
        @Past
        LocalDate birthDate,
        @NotNull
        UUID academyId,
        @Min(0)@Max(4)
        int stripes
        ) {}
