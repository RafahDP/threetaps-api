package com.threetaps.api.mapper;

import com.threetaps.api.dto.AcademyRequest;
import com.threetaps.api.dto.AcademyResponse;
import com.threetaps.api.entity.Academy;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AcademyMapper {

    Academy toEntity(AcademyRequest request);

    AcademyResponse toResponse(Academy academy);
}