package ru.klimov.highloadfinaltask.dto;

import lombok.Data;

@Data
public class MetricPayload {

    private long timestamp;
    private double cpu;
    private double rps;
}
