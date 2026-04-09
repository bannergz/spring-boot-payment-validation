package com.payments.modules.fraud.external.kafka;

import com.payments.modules.fraud.domain.model.Transaction;
import com.payments.modules.fraud.domain.port.FraudValidator;
import com.payments.modules.fraud.external.dto.TransactionValidationEvent;
import com.payments.modules.fraud.external.mapper.TransactionEventMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;

@Slf4j
@RequiredArgsConstructor
public class TransactionRequestConsumer {

    private final FraudValidator fraudValidator;
    private final TransactionEventMapper mapper;

    @KafkaListener(
            topics = "${app.kafka.topics.transaction-validation-request}",
            groupId = "frauds-service-group"
    )
    public void consume(TransactionValidationEvent event) {
        log.info("Received validation request: eventId={}, transactionId={}",
                event.getEventId(), event.getTransaction().getTransactionExternalId());

        Transaction transaction = mapper.toDomain(event.getTransaction());
        fraudValidator.validate(transaction);
    }
}
