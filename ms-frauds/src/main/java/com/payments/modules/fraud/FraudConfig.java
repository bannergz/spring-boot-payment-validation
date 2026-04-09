package com.payments.modules.fraud;

import com.payments.modules.fraud.domain.port.FraudEventPublisher;
import com.payments.modules.fraud.domain.port.FraudValidator;
import com.payments.modules.fraud.external.kafka.TransactionEventProducer;
import com.payments.modules.fraud.external.kafka.TransactionRequestConsumer;
import com.payments.modules.fraud.external.mapper.TransactionEventMapper;
import com.payments.modules.fraud.service.FraudValidationService;
import org.mapstruct.factory.Mappers;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.KafkaTemplate;

@Configuration
public class FraudConfig {

    // ── Mappers ─────────────────────────────────────────────────────
    @Bean
    public TransactionEventMapper transactionEventMapper() {
        return Mappers.getMapper(TransactionEventMapper.class);
    }

    // ── External (Kafka) ────────────────────────────────────────────
    @Bean
    public FraudEventPublisher fraudEventPublisher(
            KafkaTemplate<String, Object> kafkaTemplate,
            @Value("${app.kafka.topics.transaction-validation-response}") String topic,
            TransactionEventMapper mapper) {
        return new TransactionEventProducer(kafkaTemplate, topic, mapper);
    }

    // ── Service (Use Case) ──────────────────────────────────────────
    @Bean
    public FraudValidator fraudValidator(
            FraudEventPublisher eventPublisher,
            @Value("${app.fraud.max-value-threshold}") double maxValueThreshold) {
        return new FraudValidationService(eventPublisher, maxValueThreshold);
    }

    // ── Consumer ────────────────────────────────────────────────────
    @Bean
    public TransactionRequestConsumer transactionRequestConsumer(
            FraudValidator fraudValidator,
            TransactionEventMapper mapper) {
        return new TransactionRequestConsumer(fraudValidator, mapper);
    }
}
