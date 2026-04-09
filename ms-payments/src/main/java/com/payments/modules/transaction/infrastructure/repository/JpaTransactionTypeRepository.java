package com.payments.modules.transaction.infrastructure.repository;

import com.payments.modules.transaction.infrastructure.entity.TransactionTypeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaTransactionTypeRepository extends JpaRepository<TransactionTypeEntity, Integer> {
}
