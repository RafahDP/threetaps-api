package com.threetaps.api.entity;
import java.time.LocalDate;
import java.util.UUID;

import com.threetaps.api.entity.enums.Plan;
import com.threetaps.api.entity.enums.SubscriptionStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;



@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

@Table(name = "academies")

public class Academy {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID academyId;
    @NotBlank(message="Nome da equipe deve ser preenchido!")
    private String teamName;
    private UUID ownerId;
    private String teamLogoUrl;
    private String shopUrl;
    private Boolean tournamentEnabled;
    @Enumerated(EnumType.STRING)
    private SubscriptionStatus subscriptionStatus;
    private LocalDate paidUntil;
    @Enumerated(EnumType.STRING)
    private Plan plan;
    

}
