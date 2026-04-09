CREATE TABLE transaction_type (
    id   SERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE transaction_status (
    id   SERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE transaction (
    id                    SERIAL PRIMARY KEY,
    external_id           UUID         NOT NULL UNIQUE DEFAULT gen_random_uuid(),
    transaction_type_id   INT          NOT NULL REFERENCES transaction_type(id),
    transaction_status_id INT          NOT NULL REFERENCES transaction_status(id),
    account_debit_id      UUID         NOT NULL,
    account_credit_id     UUID         NOT NULL,
    value                 DOUBLE PRECISION NOT NULL,
    created_at            TIMESTAMP    NOT NULL DEFAULT now(),
    updated_at            TIMESTAMP    NOT NULL DEFAULT now()
);

CREATE INDEX idx_transaction_external_id ON transaction(external_id);
CREATE INDEX idx_transaction_type_name   ON transaction_type(name);
CREATE INDEX idx_transaction_status_name ON transaction_status(name);
