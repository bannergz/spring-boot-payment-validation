package com.payments.modules.transaction.infrastructure.repository;

import com.payments.modules.transaction.infrastructure.entity.TransactionStatusEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaTransactionStatusRepository extends JpaRepository<TransactionStatusEntity, Integer> {
}
