package com.payments.modules.fraud.external.mapper;

import com.payments.modules.fraud.domain.model.Transaction;
import com.payments.modules.fraud.domain.model.TransactionStatus;
import com.payments.modules.fraud.domain.model.TransactionType;
import com.payments.modules.fraud.external.dto.TransactionValidationEvent;
import org.mapstruct.Mapper;

@Mapper
public interface TransactionEventMapper {

    Transaction toDomain(TransactionValidationEvent.TransactionPayload payload);

    TransactionValidationEvent.TransactionPayload toPayload(Transaction domain);

    default TransactionType mapType(TransactionValidationEvent.TypePayload type) {
        if (type == null) return null;
        return TransactionType.fromId(type.getId());
    }

    default TransactionStatus mapStatus(TransactionValidationEvent.StatusPayload status) {
        if (status == null) return null;
        return TransactionStatus.fromId(status.getId());
    }

    default TransactionValidationEvent.TypePayload mapTypeToPayload(TransactionType type) {
        if (type == null) return null;
        return new TransactionValidationEvent.TypePayload(type.getId(), type.getDisplayName());
    }

    default TransactionValidationEvent.StatusPayload mapStatusToPayload(TransactionStatus status) {
        if (status == null) return null;
        return new TransactionValidationEvent.StatusPayload(status.getId(), status.getDisplayName());
    }
}
