package com.payments.modules.transaction.domain.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum TransactionType {
    PAYMENT(1, "Payment"),
    REMITTANCE(2, "Remittance"),
    REFUND(3, "Refund");

    private final int id;
    private final String displayName;

    public static TransactionType fromId(int id) {
        for (TransactionType type : values()) {
            if (type.id == id) return type;
        }
        throw new IllegalArgumentException("Invalid TransactionType id: " + id);
    }
}
