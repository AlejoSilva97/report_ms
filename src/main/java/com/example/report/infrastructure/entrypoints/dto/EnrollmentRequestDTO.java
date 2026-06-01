package com.example.report.infrastructure.entrypoints.dto;

import java.util.List;

public record EnrollmentRequestDTO(
        Long id,
        String name,
        String identification,
        String email,
        List<Long> bootcampIds
) {}