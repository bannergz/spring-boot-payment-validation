package com.payments.modules.transaction.infrastructure.adapter;

import com.payments.modules.transaction.domain.exception.TransactionNotFoundException;
import com.payments.modules.transaction.domain.model.Transaction;
import com.payments.modules.transaction.domain.model.TransactionStatus;
import com.payments.modules.transaction.domain.port.TransactionRepository;
import com.payments.modules.transaction.infrastructure.entity.TransactionEntity;
import com.payments.modules.transaction.infrastructure.mapper.TransactionPersistenceMapper;
import com.payments.modules.transaction.infrastructure.repository.JpaTransactionRepository;
import com.payments.modules.transaction.infrastructure.repository.JpaTransactionStatusRepository;
import com.payments.modules.transaction.infrastructure.repository.JpaTransactionTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
public class TransactionRepositoryAdapter implements TransactionRepository {

    private final JpaTransactionRepository jpaRepository;
    private final JpaTransactionTypeRepository typeRepository;
    private final JpaTransactionStatusRepository statusRepository;
    private final TransactionPersistenceMapper mapper;

    @Override
    @Transactional
    public Transaction save(Transaction transaction) {
        TransactionEntity entity = mapper.toEntity(transaction);
        entity.setTransactionType(typeRepository.getReferenceById(transaction.getTransactionType().getId()));
        entity.setTransactionStatus(statusRepository.getReferenceById(transaction.getTransactionStatus().getId()));
        return mapper.toDomain(jpaRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Transaction> findByExternalId(UUID externalId) {
        return jpaRepository.findByExternalId(externalId).map(mapper::toDomain);
    }

    @Override
    @Transactional
    public Transaction updateStatus(UUID externalId, TransactionStatus status) {
        TransactionEntity entity = jpaRepository.findByExternalId(externalId)
                .orElseThrow(() -> new TransactionNotFoundException(externalId));
        entity.setTransactionStatus(statusRepository.getReferenceById(status.getId()));
        return mapper.toDomain(jpaRepository.save(entity));
    }
}
