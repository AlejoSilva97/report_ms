package com.example.report.infrastructure.adapters.persistenceadapter.entity;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PersonEntity {
    private Long id;
    private String name;
    private String identification;
    private String email;
}