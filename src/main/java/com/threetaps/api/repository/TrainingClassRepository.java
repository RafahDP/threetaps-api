package com.threetaps.api.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.threetaps.api.entity.TrainingClass;


@Repository

public interface TrainingClassRepository extends JpaRepository<TrainingClass, UUID> {
    
}
