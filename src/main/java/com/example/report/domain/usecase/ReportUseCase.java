package com.example.report.domain.usecase;

import com.example.report.domain.api.ReportServicePort;
import com.example.report.domain.model.BootcampReport;
import com.example.report.domain.model.Person;
import com.example.report.domain.spi.ReportPersistencePort;
import java.util.ArrayList;
import java.util.List;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class ReportUseCase implements ReportServicePort {

    private final ReportPersistencePort reportPersistencePort;

    public ReportUseCase(ReportPersistencePort reportPersistencePort) {
        this.reportPersistencePort = reportPersistencePort;
    }

    @Override
    public Mono<BootcampReport> registerBootcampReport(BootcampReport bootcampReport) {
        return reportPersistencePort.save(bootcampReport);
    }

    @Override
    public Mono<Void> enrollPersonInBootcamps(Person person, List<Long> bootcampIds) {
        return reportPersistencePort.findAllByIds(bootcampIds)
                .filter(report -> {
                    List<Person> currentPersons = report.persons() != null ? report.persons() : List.of();
                    return currentPersons.stream()
                            .noneMatch(p -> p.identification().equals(person.identification()));
                })
                .map(report -> {
                    List<Person> currentPersons = report.persons() != null ? report.persons() : List.of();
                    List<Person> updatedPersons = new ArrayList<>(currentPersons);
                    updatedPersons.add(person);

                    return new BootcampReport(
                            report.id(),
                            report.idBootcamp(),
                            report.name(),
                            report.description(),
                            report.launchDate(),
                            report.duration(),
                            report.capacitiesCounter(),
                            report.techsCounter(),
                            updatedPersons.size(),
                            report.capacities(),
                            updatedPersons
                    );
                })
                .flatMap(reportPersistencePort::save)
                .then();
    }

    @Override
    public Flux<BootcampReport> getMostPopularBootcamps() {
        return reportPersistencePort.findMaxPersonsCounter()
                .flatMapMany(reportPersistencePort::findAllByPersonsCounter);
    }
}