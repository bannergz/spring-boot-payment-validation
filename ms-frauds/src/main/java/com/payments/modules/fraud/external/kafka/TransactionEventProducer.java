package com.payments.modules.fraud.external.kafka;

import com.payments.modules.fraud.domain.model.Transaction;
import com.payments.modules.fraud.domain.port.FraudEventPublisher;
import com.payments.modules.fraud.external.dto.TransactionValidationEvent;
import com.payments.modules.fraud.external.mapper.TransactionEventMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;

import java.time.LocalDateTime;
import java.util.UUID;

@Slf4j
@RequiredArgsConstructor
public class TransactionEventProducer implements FraudEventPublisher {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final String topic;
    private final TransactionEventMapper mapper;

    @Override
    public void publishValidationResponse(Transaction transaction) {
        var event = TransactionValidationEvent.builder()
                .eventId(UUID.randomUUID().toString())
                .eventTimestamp(LocalDateTime.now().toString())
                .eventType("TRANSACTION_UPDATED")
                .transaction(mapper.toPayload(transaction))
                .build();

        String key = transaction.getTransactionExternalId();
        kafkaTemplate.send(topic, key, event);
        log.info("Published validation response for transaction: {} → {}",
                key, transaction.getTransactionStatus().getDisplayName());
    }
}
