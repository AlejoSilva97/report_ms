package com.example.report.infrastructure.adapters.persistenceadapter.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "bootcamp_reports")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReportEntity {
    @Id
    private String id;
    private Long idBootcamp;
    private String name;
    private String description;
    private LocalDateTime launchDate;
    private Integer duration;
    private Integer capacitiesCounter;
    private Integer techsCounter;
    private Integer personsCounter;
    private List<CapacityEntity> capacities;
    private List<PersonEntity> persons;
}