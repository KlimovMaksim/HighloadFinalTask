package ru.klimov.highloadfinaltask.model;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Metric {

    private long timestamp;
    private double cpu;
    private double rps;
}
