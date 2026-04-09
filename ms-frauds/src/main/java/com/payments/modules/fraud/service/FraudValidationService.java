package com.payments.modules.fraud.service;

import com.payments.modules.fraud.domain.model.Transaction;
import com.payments.modules.fraud.domain.model.TransactionStatus;
import com.payments.modules.fraud.domain.port.FraudEventPublisher;
import com.payments.modules.fraud.domain.port.FraudValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
public class FraudValidationService implements FraudValidator {

    private final FraudEventPublisher eventPublisher;
    private final double maxValueThreshold;

    @Override
    public void validate(Transaction transaction) {
        if (transaction.getValue() > maxValueThreshold) {
            transaction.setTransactionStatus(TransactionStatus.REJECTED);
            log.info("Transaction {} REJECTED (value {} > {})",
                    transaction.getTransactionExternalId(), transaction.getValue(), maxValueThreshold);
        } else {
            transaction.setTransactionStatus(TransactionStatus.APPROVED);
            log.info("Transaction {} APPROVED (value {} <= {})",
                    transaction.getTransactionExternalId(), transaction.getValue(), maxValueThreshold);
        }
        eventPublisher.publishValidationResponse(transaction);
    }
}
