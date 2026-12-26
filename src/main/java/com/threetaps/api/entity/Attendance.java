package com.threetaps.api.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import java.time.LocalDate;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.persistence.UniqueConstraint;
import jakarta.persistence.Column;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "attendances", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"student_id", "training_class_id", "attendance_day"})
})
public class Attendance{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID attendanceId;
    @ManyToOne
    @JoinColumn(name = "student_id")
    private User student;
    @ManyToOne
    @JoinColumn(name = "training_class_id")
    private TrainingClass trainingClass;
    @ManyToOne
    @JoinColumn(name = "training_photo_id")
    private TrainingPhoto trainingPhoto;
    @Column(name = "attendance_day")
    private LocalDate attendanceDay;
}