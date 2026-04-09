package com.payments.modules.transaction.web;

import com.payments.modules.transaction.domain.exception.TransactionNotFoundException;
import com.payments.modules.transaction.domain.model.Transaction;
import com.payments.modules.transaction.service.TransactionService;
import com.payments.modules.transaction.web.dto.CreateTransactionRequest;
import com.payments.modules.transaction.web.dto.TransactionResponse;
import com.payments.modules.transaction.web.mapper.TransactionWebMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
@Tag(name = "Transactions", description = "Transaction management endpoints")
public class TransactionController {

    private final TransactionService transactionService;
    private final TransactionWebMapper mapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a new transaction")
    public TransactionResponse create(@Valid @RequestBody CreateTransactionRequest request) {
        Transaction domain = mapper.toDomain(request);
        Transaction created = transactionService.createTransaction(domain);
        return mapper.toResponse(created);
    }

    @GetMapping("/{externalId}")
    @Operation(summary = "Retrieve a transaction by external ID")
    public TransactionResponse retrieve(@PathVariable UUID externalId) {
        try {
            Transaction domain = transactionService.retrieveTransaction(externalId);
            return mapper.toResponse(domain);
        } catch (TransactionNotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }
}
