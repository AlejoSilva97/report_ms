package com.example.report.infrastructure.adapters.persistenceadapter.entity;

import lombok.*;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CapacityEntity {
    private Long id;
    private String name;
    private List<TechnologyEntity> techs;
}