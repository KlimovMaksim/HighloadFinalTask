package ru.klimov.highloadfinaltask.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.klimov.highloadfinaltask.dto.MetricPayload;
import ru.klimov.highloadfinaltask.mapper.MetricMapper;
import ru.klimov.highloadfinaltask.model.Metric;
import ru.klimov.highloadfinaltask.repository.MetricRepository;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class MetricService {

    private final MetricRepository metricRepository;
    private final MetricMapper metricMapper;

    public void addMetrics(MetricPayload metricPayload) {
        Metric metric = metricMapper.toEntity(metricPayload);
        metricRepository.addMetric(metric);
    }

    public Set<Metric> findLastMetricsEntities() {
        return metricRepository.findLastMetrics();
    }
}
