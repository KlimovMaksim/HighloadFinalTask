package ru.klimov.highloadfinaltask.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ZSetOperations;
import org.springframework.stereotype.Repository;
import ru.klimov.highloadfinaltask.model.Metric;

import java.util.Set;

@Repository
public class MetricRedisRepositoryImpl implements MetricRepository {

    private final ZSetOperations<String, Metric> zSetOperations;
    private final String METRICS_KEY = "metrics";
    private static final long WINDOW_SIZE = 50;

    @Autowired
    public MetricRedisRepositoryImpl(RedisTemplate<String, Metric> redisTemplate) {
        this.zSetOperations = redisTemplate.opsForZSet();
    }

    @Override
    public void addMetric(Metric metric) {
        zSetOperations.add(METRICS_KEY, metric, metric.getTimestamp());
    }

    @Override
    public Set<Metric> findLastMetrics() {
        return zSetOperations.reverseRange(METRICS_KEY, 0, WINDOW_SIZE - 1);
    }
}