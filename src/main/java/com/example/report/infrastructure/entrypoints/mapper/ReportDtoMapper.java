package com.example.report.infrastructure.entrypoints.mapper;

import com.example.report.domain.model.BootcampReport;
import com.example.report.domain.model.Person;
import com.example.report.infrastructure.entrypoints.dto.BootcampReportRequestDTO;
import com.example.report.infrastructure.entrypoints.dto.BootcampReportResponseDTO;
import com.example.report.infrastructure.entrypoints.dto.EnrollmentRequestDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.Collections;

@Mapper(componentModel = "spring", imports = {Collections.class})
public interface ReportDtoMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "personsCounter", constant = "0")
    @Mapping(target = "persons", expression = "java(Collections.emptyList())")
    BootcampReport toModel(BootcampReportRequestDTO requestDTO);

    BootcampReportResponseDTO toResponse(BootcampReport bootcampReport);

    Person toPersonDomain(EnrollmentRequestDTO dto);
}