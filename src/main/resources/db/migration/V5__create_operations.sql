CREATE TABLE operations
(
    id               UUID                        NOT NULL,
    operation_type   VARCHAR(255)                NOT NULL,
    operation_status VARCHAR(255)                NOT NULL,
    initializer_id   UUID                        NOT NULL,
    description      VARCHAR(255),
    idempotency_key  VARCHAR(20)                 NOT NULL,
    created_at       TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at       TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT pk_operations PRIMARY KEY (id),
    CONSTRAINT unq_initializer_id_idempotency_key UNIQUE (initializer_id, idempotency_key),
    CONSTRAINT FK_OPERATIONS_ON_INITIALIZER FOREIGN KEY (initializer_id) REFERENCES users (id),
    CONSTRAINT chk_idempotency_key_spaces CHECK ( idempotency_key !~ '[[:space:]]' ),
    CONSTRAINT chk_idempotency_key_length CHECK(LENGTH(idempotency_key) = 20),
    CONSTRAINT chk_operation_type_in_values CHECK ( operation_type IN(
        'CARD_TOP_UP',
    'CARD_WITHDRAWAL',
    'P2P_TRANSFER',
    'CREDIT_REPAYMENT',
    'CASH_DEPOSIT',
    'CASH_WITHDRAWAL',
    'FEE_CHARGE',
    'REFUND',
    'CORRECTION')),
    CONSTRAINT chk_operation_status_in_values CHECK ( operation_status IN
        ('CREATED',
    'PROCESSING',
    'COMPLETED',
    'FAILED',
    'CANCELLED',
    'REVERSED' ))
);
