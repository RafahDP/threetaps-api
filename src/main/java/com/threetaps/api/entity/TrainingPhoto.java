package com.threetaps.api.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.ManyToOne;
import java.util.UUID;
import jakarta.persistence.JoinColumn;

import java.time.LocalDate;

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
@Table(name = "training_photos")
public class TrainingPhoto {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID trainingPhotoId;
    @ManyToOne
    @JoinColumn(name = "training_class_id")
    private TrainingClass trainingClass;
    private LocalDate trainingDay;
    private String photoUrl;
}