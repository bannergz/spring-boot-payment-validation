package com.payments.modules.transaction.service;

import com.payments.modules.transaction.domain.exception.TransactionNotFoundException;
import com.payments.modules.transaction.domain.model.Transaction;
import com.payments.modules.transaction.domain.model.TransactionStatus;
import com.payments.modules.transaction.domain.port.TransactionEventPublisher;
import com.payments.modules.transaction.domain.port.TransactionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.UUID;

@Slf4j
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final TransactionEventPublisher eventPublisher;

    public Transaction createTransaction(Transaction transaction) {
        transaction.setTransactionStatus(TransactionStatus.PENDING);
        Transaction saved = transactionRepository.save(transaction);
        log.info("Transaction created: {}", saved.getExternalId());

        eventPublisher.publishValidationRequest(saved);
        return saved;
    }

    public Transaction retrieveTransaction(UUID externalId) {
        return transactionRepository.findByExternalId(externalId)
                .orElseThrow(() -> new TransactionNotFoundException(externalId));
    }

    public Transaction updateTransactionStatus(UUID externalId, TransactionStatus status) {
        log.info("Updating transaction {} to status {}", externalId, status.getDisplayName());
        return transactionRepository.updateStatus(externalId, status);
    }
}
