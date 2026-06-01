package com.example.report.domain.model;

public record Person(
        Long id,
        String name,
        String identification,
        String email
) {}
