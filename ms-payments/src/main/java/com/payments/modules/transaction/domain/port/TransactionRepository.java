package com.payments.modules.transaction.domain.port;

import com.payments.modules.transaction.domain.model.Transaction;
import com.payments.modules.transaction.domain.model.TransactionStatus;

import java.util.Optional;
import java.util.UUID;

public interface TransactionRepository {
    Transaction save(Transaction transaction);
    Optional<Transaction> findByExternalId(UUID externalId);
    Transaction updateStatus(UUID externalId, TransactionStatus status);
}
