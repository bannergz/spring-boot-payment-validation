package com.payments.modules.transaction;

import com.payments.modules.transaction.domain.port.TransactionEventPublisher;
import com.payments.modules.transaction.domain.port.TransactionRepository;
import com.payments.modules.transaction.external.kafka.TransactionEventProducer;
import com.payments.modules.transaction.external.kafka.TransactionValidationResponseConsumer;
import com.payments.modules.transaction.infrastructure.adapter.TransactionRepositoryAdapter;
import com.payments.modules.transaction.infrastructure.mapper.TransactionPersistenceMapper;
import com.payments.modules.transaction.infrastructure.repository.JpaTransactionRepository;
import com.payments.modules.transaction.infrastructure.repository.JpaTransactionStatusRepository;
import com.payments.modules.transaction.infrastructure.repository.JpaTransactionTypeRepository;
import com.payments.modules.transaction.service.TransactionService;
import com.payments.modules.transaction.web.mapper.TransactionWebMapper;
import org.mapstruct.factory.Mappers;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.KafkaTemplate;

@Configuration
public class TransactionConfig {

    // ── Mappers ─────────────────────────────────────────────────────
    @Bean
    public TransactionWebMapper transactionWebMapper() {
        return Mappers.getMapper(TransactionWebMapper.class);
    }

    @Bean
    public TransactionPersistenceMapper transactionPersistenceMapper() {
        return Mappers.getMapper(TransactionPersistenceMapper.class);
    }

    // ── Infrastructure ──────────────────────────────────────────────
    @Bean
    public TransactionRepository transactionRepository(
            JpaTransactionRepository jpaRepository,
            JpaTransactionTypeRepository typeRepository,
            JpaTransactionStatusRepository statusRepository,
            TransactionPersistenceMapper persistenceMapper) {
        return new TransactionRepositoryAdapter(jpaRepository, typeRepository, statusRepository, persistenceMapper);
    }

    // ── External (Kafka) ────────────────────────────────────────────
    @Bean
    public TransactionEventPublisher transactionEventPublisher(
            KafkaTemplate<String, Object> kafkaTemplate,
            @Value("${app.kafka.topics.transaction-validation-request}") String topic) {
        return new TransactionEventProducer(kafkaTemplate, topic);
    }

    @Bean
    public TransactionValidationResponseConsumer transactionValidationResponseConsumer(
            TransactionService transactionService) {
        return new TransactionValidationResponseConsumer(transactionService);
    }

    // ── Service (Use Case) ──────────────────────────────────────────
    @Bean
    public TransactionService transactionService(
            TransactionRepository transactionRepository,
            TransactionEventPublisher eventPublisher) {
        return new TransactionService(transactionRepository, eventPublisher);
    }
}
