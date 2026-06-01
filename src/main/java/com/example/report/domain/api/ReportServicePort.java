package com.example.report.domain.api;

import com.example.report.domain.model.BootcampReport;
import com.example.report.domain.model.Person;
import java.util.List;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ReportServicePort {
    Mono<BootcampReport> registerBootcampReport(BootcampReport bootcampReport);
    Mono<Void> enrollPersonInBootcamps(Person person, List<Long> bootcampIds);
    Flux<BootcampReport> getMostPopularBootcamps();
}