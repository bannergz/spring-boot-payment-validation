package com.payments.modules.transaction.domain.port;

import com.payments.modules.transaction.domain.model.Transaction;

public interface TransactionEventPublisher {
    void publishValidationRequest(Transaction transaction);
}
