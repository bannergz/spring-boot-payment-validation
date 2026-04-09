package com.payments.modules.transaction.infrastructure.mapper;

import com.payments.modules.transaction.domain.model.Transaction;
import com.payments.modules.transaction.domain.model.TransactionStatus;
import com.payments.modules.transaction.domain.model.TransactionType;
import com.payments.modules.transaction.infrastructure.entity.TransactionEntity;
import com.payments.modules.transaction.infrastructure.entity.TransactionStatusEntity;
import com.payments.modules.transaction.infrastructure.entity.TransactionTypeEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper
public interface TransactionPersistenceMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "externalId", ignore = true)
    @Mapping(target = "transactionType", ignore = true)
    @Mapping(target = "transactionStatus", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    TransactionEntity toEntity(Transaction domain);

    Transaction toDomain(TransactionEntity entity);

    default TransactionType mapType(TransactionTypeEntity entity) {
        if (entity == null) return null;
        return TransactionType.fromId(entity.getId());
    }

    default TransactionStatus mapStatus(TransactionStatusEntity entity) {
        if (entity == null) return null;
        return TransactionStatus.fromId(entity.getId());
    }
}
