package com.threetaps.api.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.util.UUID;
import jakarta.persistence.Column;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import com.threetaps.api.entity.enums.Belt;
import com.threetaps.api.entity.enums.Role;
import com.threetaps.api.entity.enums.UserStatus;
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

@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID userId;
    private String name;
    @Column(unique = true)
    private String email;
    private String passwordHash;
    @Enumerated(EnumType.STRING)
    private Belt belt;
    private String photoUrl;
    private String phone;
    private Integer stripes;
    @Enumerated(EnumType.STRING)
    private Role role;
    private LocalDate birthDate;
    @ManyToOne
    @JoinColumn(name = "academy_id")
    private Academy academy;
    @Enumerated(EnumType.STRING)
    private UserStatus status;
}