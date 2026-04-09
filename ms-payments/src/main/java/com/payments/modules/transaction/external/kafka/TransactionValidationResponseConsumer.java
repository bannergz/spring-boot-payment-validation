package com.payments.modules.transaction.external.kafka;

import com.payments.modules.transaction.domain.model.TransactionStatus;
import com.payments.modules.transaction.external.dto.TransactionValidationEvent;
import com.payments.modules.transaction.service.TransactionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;

import java.util.UUID;

@Slf4j
@RequiredArgsConstructor
public class TransactionValidationResponseConsumer {

    private final TransactionService transactionService;

    @KafkaListener(
            topics = "${app.kafka.topics.transaction-validation-response}",
            groupId = "payments-service-group"
    )
    public void consume(TransactionValidationEvent event) {
        var payload = event.getTransaction();
        log.info("Received validation response for transaction: {}", payload.getTransactionExternalId());

        UUID externalId = UUID.fromString(payload.getTransactionExternalId());
        TransactionStatus status = TransactionStatus.fromId(payload.getTransactionStatus().getId());

        transactionService.updateTransactionStatus(externalId, status);
    }
}
