package com.example.report.infrastructure.entrypoints.dto;

import java.time.LocalDateTime;
import java.util.List;

public record BootcampReportResponseDTO(
        String id,
        Long idBootcamp,
        String name,
        String description,
        LocalDateTime launchDate,
        Integer duration,
        Integer capacitiesCounter,
        Integer techsCounter,
        Integer personsCounter,
        List<CapacityDTO> capacities,
        List<PersonDTO> persons
) {}