package com.example.report.infrastructure.adapters.persistenceadapter.mapper;

import com.example.report.domain.model.BootcampReport;
import com.example.report.infrastructure.adapters.persistenceadapter.entity.ReportEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ReportEntityMapper {

    BootcampReport toModel(ReportEntity entity);

    ReportEntity toEntity(BootcampReport bootcampReport);
}