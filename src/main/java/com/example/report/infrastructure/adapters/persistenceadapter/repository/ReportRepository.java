package com.example.report.infrastructure.adapters.persistenceadapter.repository;

import com.example.report.infrastructure.adapters.persistenceadapter.entity.ReportEntity;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@Repository
public interface ReportRepository extends ReactiveMongoRepository<ReportEntity, String> {
    Flux<ReportEntity> findByIdBootcampIn(List<Long> idBootcamps);
    Mono<ReportEntity> findFirstByOrderByPersonsCounterDesc();
    Flux<ReportEntity> findByPersonsCounter(Integer personsCounter);
}