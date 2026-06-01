package com.example.report.application.config;

import com.example.report.domain.spi.ReportPersistencePort;
import com.example.report.domain.usecase.ReportUseCase;
import com.example.report.domain.api.ReportServicePort;
import com.example.report.infrastructure.adapters.persistenceadapter.ReportPersistenceAdapter;
import com.example.report.infrastructure.adapters.persistenceadapter.mapper.ReportEntityMapper;
import com.example.report.infrastructure.adapters.persistenceadapter.repository.ReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class UseCasesConfig {
        private final ReportRepository reportRepository;
        private final ReportEntityMapper reportEntityMapper;

        @Bean
        public ReportPersistencePort reportPersistencePort() {
                return new ReportPersistenceAdapter(reportRepository, reportEntityMapper);
        }

        @Bean
        public ReportServicePort reportServicePort(ReportPersistencePort reportPersistencePort){
                return new ReportUseCase(reportPersistencePort);
        }
}
