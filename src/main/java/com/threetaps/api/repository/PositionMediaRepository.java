package com.threetaps.api.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.threetaps.api.entity.PositionMedia;


@Repository

public interface PositionMediaRepository extends JpaRepository<PositionMedia, UUID> {
    
}
