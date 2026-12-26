package com.threetaps.api.dto;

import com.threetaps.api.entity.enums.Plan;
import com.threetaps.api.entity.enums.SubscriptionStatus;

import java.time.LocalDate;
import java.util.UUID;

public record AcademyResponse(
    UUID academyId,
    String teamName,
    String teamLogoUrl,
    Plan plan,
    SubscriptionStatus subscriptionStatus,
    LocalDate paidUntil
) {}