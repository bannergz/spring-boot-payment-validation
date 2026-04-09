package com.payments.modules.transaction.infrastructure.repository;

import com.payments.modules.transaction.infrastructure.entity.TransactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface JpaTransactionRepository extends JpaRepository<TransactionEntity, Long> {
    Optional<TransactionEntity> findByExternalId(UUID externalId);
}
