package com.example.report.domain.model;

import java.time.LocalDateTime;
import java.util.List;

public record BootcampReport(
        String id,
        Long idBootcamp,
        String name,
        String description,
        LocalDateTime launchDate,
        Integer duration,
        Integer capacitiesCounter,
        Integer techsCounter,
        Integer personsCounter,
        List<Capacity> capacities,
        List<Person> persons
) {}