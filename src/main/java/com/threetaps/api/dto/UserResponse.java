package com.threetaps.api.dto;
import java.time.LocalDate;
import java.util.UUID;

import com.threetaps.api.entity.enums.Belt;
import com.threetaps.api.entity.enums.Role;
import com.threetaps.api.entity.enums.UserStatus;

public record UserResponse ( 
    UUID userId,
    String email,
    String phone,
    String photoUrl,
    Belt belt,
    String name,
    int stripes,
    Role role,
    UUID academyId,
    LocalDate birthDate,
    UserStatus status  
){}
