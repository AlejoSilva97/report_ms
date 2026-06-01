package com.example.report.infrastructure.entrypoints.handler;

import com.example.report.domain.api.ReportServicePort;
import com.example.report.infrastructure.entrypoints.dto.BootcampReportRequestDTO;
import com.example.report.infrastructure.entrypoints.dto.BootcampReportResponseDTO;
import com.example.report.infrastructure.entrypoints.dto.EnrollmentRequestDTO;
import com.example.report.infrastructure.entrypoints.dto.MessageResponseDTO;
import com.example.report.infrastructure.entrypoints.mapper.ReportDtoMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
@Slf4j
public class ReportHandler {

    private final ReportServicePort reportServicePort;
    private final ReportDtoMapper reportDtoMapper;

    public Mono<ServerResponse> createBootcampReport(ServerRequest request) {
        return request.bodyToMono(BootcampReportRequestDTO.class)
                .map(reportDtoMapper::toModel)
                .flatMap(reportServicePort::registerBootcampReport)
                .map(reportDtoMapper::toResponse)
                .flatMap(responseBody -> ServerResponse
                        .status(HttpStatus.CREATED)
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(responseBody))
                .doOnSuccess(response -> log.info("Bootcamp report successfully created and processed"));
    }

    public Mono<ServerResponse> enrollPerson(ServerRequest request) {
        return request.bodyToMono(EnrollmentRequestDTO.class)
                .flatMap(dto -> {
                    var person = reportDtoMapper.toPersonDomain(dto);
                    return reportServicePort.enrollPersonInBootcamps(person, dto.bootcampIds());
                })
                .then(ServerResponse
                        .status(HttpStatus.CREATED)
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(new MessageResponseDTO("Enrollment processed successfully")))
                .doOnSuccess(response -> log.info("Massive enrollment process completed successfully"));
    }

    public Mono<ServerResponse> getMostPopularBootcamps(ServerRequest request) {
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(reportServicePort.getMostPopularBootcamps()
                        .map(reportDtoMapper::toResponse), BootcampReportResponseDTO.class);
    }
}