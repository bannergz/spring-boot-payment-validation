package com.payments.modules.transaction.external.kafka;

import com.payments.modules.transaction.domain.model.Transaction;
import com.payments.modules.transaction.domain.port.TransactionEventPublisher;
import com.payments.modules.transaction.external.dto.TransactionValidationEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;

import java.time.LocalDateTime;
import java.util.UUID;

@Slf4j
@RequiredArgsConstructor
public class TransactionEventProducer implements TransactionEventPublisher {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final String topic;

    @Override
    public void publishValidationRequest(Transaction transaction) {
        var event = TransactionValidationEvent.builder()
                .eventId(UUID.randomUUID().toString())
                .eventTimestamp(LocalDateTime.now().toString())
                .eventType("TRANSACTION_CREATED")
                .transaction(TransactionValidationEvent.TransactionPayload.builder()
                        .transactionExternalId(transaction.getExternalId().toString())
                        .transactionType(new TransactionValidationEvent.TypePayload(
                                transaction.getTransactionType().getId(),
                                transaction.getTransactionType().getDisplayName()))
                        .transactionStatus(new TransactionValidationEvent.StatusPayload(
                                transaction.getTransactionStatus().getId(),
                                transaction.getTransactionStatus().getDisplayName()))
                        .value(transaction.getValue())
                        .createdAt(transaction.getCreatedAt().toString())
                        .build())
                .build();

        String key = transaction.getExternalId().toString();
        kafkaTemplate.send(topic, key, event);
        log.info("Published validation request for transaction: {}", key);
    }
}
