package com.payments.modules.health.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class Health {
    private final String status;
    private final String message;
}
