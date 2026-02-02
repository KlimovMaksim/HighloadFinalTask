package ru.klimov.highloadfinaltask.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.klimov.highloadfinaltask.dto.MetricPayload;
import ru.klimov.highloadfinaltask.service.MetricService;

@RestController
@RequestMapping("/metrics")
@RequiredArgsConstructor
public class MetricController {

    private final MetricService metricService;

    @PostMapping
    public ResponseEntity<Void> addMetrics(@RequestBody MetricPayload metricPayload) {
        metricService.addMetrics(metricPayload);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}