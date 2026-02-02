package ru.klimov.highloadfinaltask.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;
import ru.klimov.highloadfinaltask.dto.MetricPayload;
import ru.klimov.highloadfinaltask.dto.MetricDto;
import ru.klimov.highloadfinaltask.model.Metric;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface MetricMapper {

    Metric toEntity(MetricPayload metricPayload);

    MetricDto toMetricResponseDto(Metric metric);
}
