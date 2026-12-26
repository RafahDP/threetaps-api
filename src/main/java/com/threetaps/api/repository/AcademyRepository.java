package com.threetaps.api.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.threetaps.api.entity.Academy;


@Repository

public interface AcademyRepository extends JpaRepository<Academy, UUID> {
    
}
