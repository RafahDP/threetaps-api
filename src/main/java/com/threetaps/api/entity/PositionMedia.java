package com.threetaps.api.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
@Table(name = "position_media")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PositionMedia {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID positionMediaId;
    private String positionName;
    private String mediaUrl;
    private LocalDate dayOfPositionPost;
    @ManyToOne
    @JoinColumn(name = "teacher_id")
    private User teacher;
    @ManyToOne
    @JoinColumn(name ="academy_id")
    private Academy academy;
}
