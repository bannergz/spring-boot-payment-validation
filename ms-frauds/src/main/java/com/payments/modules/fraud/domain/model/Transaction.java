package com.payments.modules.fraud.domain.model;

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
public class Transaction {
    private String transactionExternalId;
    private TransactionType transactionType;
    private TransactionStatus transactionStatus;
    private double value;
    private String createdAt;
}
