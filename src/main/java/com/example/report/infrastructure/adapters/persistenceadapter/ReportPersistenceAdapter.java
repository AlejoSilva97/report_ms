package com.example.report.infrastructure.adapters.persistenceadapter;

import com.example.report.domain.model.BootcampReport;
import com.example.report.domain.spi.ReportPersistencePort;
import com.example.report.infrastructure.adapters.persistenceadapter.entity.ReportEntity;
import com.example.report.infrastructure.adapters.persistenceadapter.mapper.ReportEntityMapper;
import com.example.report.infrastructure.adapters.persistenceadapter.repository.ReportRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@Component
@AllArgsConstructor
public class ReportPersistenceAdapter implements ReportPersistencePort {

    private final ReportRepository reportRepository;
    private final ReportEntityMapper reportEntityMapper;

    @Override
    public Mono<BootcampReport> save(BootcampReport bootcampReport) {
        return reportRepository.save(reportEntityMapper.toEntity(bootcampReport))
                .map(reportEntityMapper::toModel);
    }

    @Override
    public Flux<BootcampReport> findAllByIds(List<Long> bootcampIds) {
        return reportRepository.findByIdBootcampIn(bootcampIds)
                .map(reportEntityMapper::toModel);
    }

    @Override
    public Mono<Integer> findMaxPersonsCounter() {
        return reportRepository.findFirstByOrderByPersonsCounterDesc()
                .map(ReportEntity::getPersonsCounter);
    }

    @Override
    public Flux<BootcampReport> findAllByPersonsCounter(Integer personsCounter) {
        return reportRepository.findByPersonsCounter(personsCounter)
                .map(reportEntityMapper::toModel);
    }
}