package com.threetaps.api.service;

import java.time.LocalDate;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.threetaps.api.dto.AcademyRequest;
import com.threetaps.api.dto.AcademyResponse;
import com.threetaps.api.entity.Academy;
import com.threetaps.api.entity.enums.SubscriptionStatus;
import com.threetaps.api.mapper.AcademyMapper;
import com.threetaps.api.repository.AcademyRepository;
import com.threetaps.api.exceptions.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AcademyService {

    private final AcademyRepository academyRepository;
    private final AcademyMapper academyMapper;

    public AcademyResponse create(AcademyRequest request, UUID ownerId) {
        Academy academy = academyMapper.toEntity(request);
        academy.setSubscriptionStatus(SubscriptionStatus.TRIALING);
        academy.setPaidUntil(LocalDate.now().plusDays(14));
        academy.setOwnerId(ownerId);
        Academy saved = academyRepository.save(academy);
        return academyMapper.toResponse(saved);
    }

    public AcademyResponse readById(UUID academyId) {
        Academy academy = academyRepository.findById(academyId)
                .orElseThrow(() -> new ResourceNotFoundException("Academia Não Encontrada") );
        return academyMapper.toResponse(academy);
    }
}
