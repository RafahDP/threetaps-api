package com.threetaps.api.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.threetaps.api.entity.RecommendedContent;


@Repository

public interface RecommendedContentRepository extends JpaRepository<RecommendedContent, UUID> {
    
}
