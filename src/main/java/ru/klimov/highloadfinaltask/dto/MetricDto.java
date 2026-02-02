package ru.klimov.highloadfinaltask.dto;

import lombok.Data;

@Data
public class MetricDto {

    private long timestamp;
    private double cpu;
    private double rps;
}
