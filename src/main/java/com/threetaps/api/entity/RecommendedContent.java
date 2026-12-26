package com.threetaps.api.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import java.time.LocalDate;


@Entity
@Table(name = "recommended_contents")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RecommendedContent {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID recommendedContentId;
    @ManyToOne
    @JoinColumn(name = "academy_id")
    private Academy academy;
    @ManyToOne
    @JoinColumn(name = "teacher_id")
    private User teacher;
    private String title;
    private String contentUrl;
    private String thumbnailUrl;
    private String description;
    private LocalDate createdAt;
}
