package com.threetaps.api.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.threetaps.api.entity.Attendance;


@Repository

public interface AttendanceRepository extends JpaRepository<Attendance, UUID> {

}
