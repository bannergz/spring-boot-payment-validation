package com.payments.modules.transaction.web.mapper;

import com.payments.modules.transaction.domain.model.Transaction;
import com.payments.modules.transaction.domain.model.TransactionStatus;
import com.payments.modules.transaction.domain.model.TransactionType;
import com.payments.modules.transaction.web.dto.CreateTransactionRequest;
import com.payments.modules.transaction.web.dto.TransactionResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper
public interface TransactionWebMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "externalId", ignore = true)
    @Mapping(target = "transactionStatus", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "accountDebitId", source = "accountExternalIdDebit")
    @Mapping(target = "accountCreditId", source = "accountExternalIdCredit")
    @Mapping(target = "transactionType", source = "transferTypeId")
    Transaction toDomain(CreateTransactionRequest request);

    @Mapping(target = "transactionExternalId", source = "externalId")
    @Mapping(target = "accountExternalIdDebit", source = "accountDebitId")
    @Mapping(target = "accountExternalIdCredit", source = "accountCreditId")
    TransactionResponse toResponse(Transaction domain);

    default TransactionType mapTransferType(Integer id) {
        return TransactionType.fromId(id);
    }

    default TransactionResponse.TypeDto mapType(TransactionType type) {
        if (type == null) return null;
        return TransactionResponse.TypeDto.builder()
                .id(type.getId())
                .name(type.getDisplayName())
                .build();
    }

    default TransactionResponse.StatusDto mapStatus(TransactionStatus status) {
        if (status == null) return null;
        return TransactionResponse.StatusDto.builder()
                .id(status.getId())
                .name(status.getDisplayName())
                .build();
    }
}
