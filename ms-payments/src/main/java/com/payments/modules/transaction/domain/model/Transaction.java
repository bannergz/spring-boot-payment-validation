package com.payments.modules.transaction.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {
    private Long id;
    private UUID externalId;
    private TransactionType transactionType;
    private TransactionStatus transactionStatus;
    private UUID accountDebitId;
    private UUID accountCreditId;
    private double value;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
