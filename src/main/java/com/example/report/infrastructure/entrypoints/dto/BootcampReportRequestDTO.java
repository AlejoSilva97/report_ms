package com.example.report.infrastructure.entrypoints.dto;

import java.time.LocalDateTime;
import java.util.List;

public record BootcampReportRequestDTO(
        Long idBootcamp,
        String name,
        String description,
        LocalDateTime launchDate,
        Integer duration,
        Integer capacitiesCounter,
        Integer techsCounter,
        List<CapacityDTO> capacities
) {}