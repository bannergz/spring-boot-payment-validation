package com.payments.modules.fraud.domain.port;

import com.payments.modules.fraud.domain.model.Transaction;

public interface FraudValidator {
    void validate(Transaction transaction);
}
