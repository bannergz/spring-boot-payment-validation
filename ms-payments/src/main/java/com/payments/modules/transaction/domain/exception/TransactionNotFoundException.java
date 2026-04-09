package com.payments.modules.transaction.domain.exception;

import java.util.UUID;

public class TransactionNotFoundException extends RuntimeException {

    public TransactionNotFoundException(UUID externalId) {
        super("Transaction not found: " + externalId);
    }
}
