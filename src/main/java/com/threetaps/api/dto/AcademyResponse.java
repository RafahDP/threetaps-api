package com.threetaps.api.dto;

import java.time.LocalDate;
import java.util.UUID;

import com.threetaps.api.entity.enums.Plan;
import com.threetaps.api.entity.enums.SubscriptionStatus;

public record AcademyResponse(
    UUID academyId,
    String teamName,
    String teamLogoUrl,
    Plan plan,
    SubscriptionStatus subscriptionStatus,
    LocalDate paidUntil,
    UUID ownerId
) {}