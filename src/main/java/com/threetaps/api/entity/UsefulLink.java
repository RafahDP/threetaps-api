package com.threetaps.api.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.UUID;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import com.threetaps.api.entity.enums.IconType;

@Entity
@Table(name = "useful_links")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsefulLink {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID usefulLinkId;
    private String title;
    private String url;
    @ManyToOne
    @JoinColumn(name = "academy_id")
    private Academy academy;
    private int displayOrder;
    private Boolean active;
    @Enumerated(EnumType.STRING)
    private IconType iconType;
}