package com.threetaps.api.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.UUID;
import jakarta.persistence.Column;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import java.time.LocalTime;
import java.time.DayOfWeek;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn; 
import java.util.List;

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
@Table(name = "classes")
public class TrainingClass {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID classId;
    private String className;
    @ManyToOne
    @JoinColumn(name = "teacher_id")
    private User teacher;

    @ManyToOne
    @JoinColumn(name = "academy_id")
    private Academy academy;
    @ElementCollection
    @Enumerated(EnumType.STRING)
    private List<DayOfWeek> weekDays;
    private LocalTime startTime;
    private LocalTime endTime;

}