package com.payments.modules.health.web;

import com.payments.modules.health.domain.Health;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/health")
public class HealthController {

    @GetMapping
    public Health health() {
        return Health.builder()
                .status("ok")
                .message("Payments Service is healthy!")
                .build();
    }
}
