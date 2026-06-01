package com.example.report.infrastructure.entrypoints.dto;

import java.util.List;

public record CapacityDTO(Long id, String name, List<TechnologyDTO> techs) {}