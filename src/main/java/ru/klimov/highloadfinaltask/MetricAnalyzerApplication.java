package ru.klimov.highloadfinaltask;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling

public class MetricAnalyzerApplication {

    public static void main(String[] args) {
        SpringApplication.run(MetricAnalyzerApplication.class, args);
    }

}
