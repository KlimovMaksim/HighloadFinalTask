package ru.klimov.highloadfinaltask.service;

import io.micrometer.core.instrument.Gauge;
import io.micrometer.core.instrument.MeterRegistry;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.math3.stat.descriptive.DescriptiveStatistics;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import ru.klimov.highloadfinaltask.model.Metric;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.ToDoubleFunction;

@Slf4j
@Service
public class AnalyticsService {

    private static final int WINDOW_SIZE = 50;
    private static final double Z_THRESHOLD = 2.0;

    private final MetricService metricService;
    private final List<MetricAnalyzer> analyzers;

    public AnalyticsService(MeterRegistry registry, MetricService metricService) {
        this.metricService = metricService;
        this.analyzers = List.of(
                new MetricAnalyzer("CPU", "cpu_anomaly_status", Metric::getCpu, registry),
                new MetricAnalyzer("RPS", "rps_anomaly_status", Metric::getRps, registry)
        );
    }

    @Scheduled(fixedRate = 5000)
    public void performAnalysis() {
        Collection<Metric> metrics = metricService.findLastMetricsEntities();

        if (metrics.size() < WINDOW_SIZE) {
            log.info("Not enough data for analysis yet.");
            return;
        }

        List<Metric> sortedMetrics = metrics.stream()
                .sorted((m1, m2) -> Long.compare(m2.getTimestamp(), m1.getTimestamp()))
                .toList();
        Metric latest = sortedMetrics.get(0);

        System.out.println();
        analyzers.forEach(analyzer -> analyzer.analyze(sortedMetrics, latest));
        System.out.println();
    }

    private record MetricAnalyzer(
            String label,
            String gaugeName,
            ToDoubleFunction<Metric> extractor,
            AtomicInteger state
    ) {
        MetricAnalyzer(String label, String gaugeName, ToDoubleFunction<Metric> extractor, MeterRegistry registry) {
            this(label, gaugeName, extractor, new AtomicInteger(0));
            Gauge.builder(gaugeName, state, AtomicInteger::get).register(registry);
        }

        void analyze(List<Metric> metrics, Metric latest) {
            DescriptiveStatistics stats = new DescriptiveStatistics(WINDOW_SIZE);
            metrics.forEach(m -> stats.addValue(extractor.applyAsDouble(m)));

            double mean = stats.getMean();
            double stdDev = stats.getStandardDeviation();
            double latestValue = extractor.applyAsDouble(latest);

            System.out.printf("--------------------- %s start ----------------------\n", label);
            System.out.printf("Rolling Average %s (Prediction): %.2f\n", label, mean);

            if (stdDev > 0) {
                double zScore = (latestValue - mean) / stdDev;
                System.out.printf("Latest %s: %.2f, Z-Score: %.2f\n", label, latestValue, zScore);

                if (Math.abs(zScore) > Z_THRESHOLD) {
                    System.out.printf("!!! Anomaly %s detected !!!\n", label);
                    state.set(1);
                } else {
                    state.set(0);
                }
            }
            System.out.printf("--------------------- %s end ----------------------\n", label);
        }
    }
}
