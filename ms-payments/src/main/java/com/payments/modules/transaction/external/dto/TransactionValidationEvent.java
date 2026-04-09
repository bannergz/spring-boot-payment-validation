package com.payments.modules.transaction.external.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransactionValidationEvent {

    private String eventId;
    private String eventTimestamp;
    private String eventType;
    private TransactionPayload transaction;

    @Getter
    @Setter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class TransactionPayload {
        private String transactionExternalId;
        private TypePayload transactionType;
        private StatusPayload transactionStatus;
        private double value;
        private String createdAt;
    }

    @Getter
    @Setter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class TypePayload {
        private int id;
        private String name;
    }

    @Getter
    @Setter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class StatusPayload {
        private int id;
        private String name;
    }
}
