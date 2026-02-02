package ru.klimov.highloadfinaltask.repository;

import ru.klimov.highloadfinaltask.model.Metric;

import java.util.Set;

public interface MetricRepository {

    void addMetric(Metric metric);

    Set<Metric> findLastMetrics();
}
