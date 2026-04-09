package com.payments.modules.transaction.domain.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum TransactionStatus {
    PENDING(1, "Pending"),
    APPROVED(2, "Approved"),
    REJECTED(3, "Rejected");

    private final int id;
    private final String displayName;

    public static TransactionStatus fromId(int id) {
        for (TransactionStatus status : values()) {
            if (status.id == id) return status;
        }
        throw new IllegalArgumentException("Invalid TransactionStatus id: " + id);
    }
}
