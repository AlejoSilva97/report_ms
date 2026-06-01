package com.example.report.domain.spi;

import com.example.report.domain.model.BootcampReport;
import java.util.List;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ReportPersistencePort {
    Mono<BootcampReport> save(BootcampReport bootcampReport);
    Flux<BootcampReport> findAllByIds(List<Long> bootcampIds);
    Mono<Integer> findMaxPersonsCounter();
    Flux<BootcampReport> findAllByPersonsCounter(Integer personsCounter);
}