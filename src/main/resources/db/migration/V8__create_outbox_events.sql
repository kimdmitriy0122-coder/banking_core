CREATE TABLE outbox_events
(
    id              UUID                        NOT NULL,
    aggregate_type  VARCHAR(100)                NOT NULL,
    aggregate_id    UUID                        NOT NULL,
    event_type      VARCHAR(100)                NOT NULL,
    payload         JSONB                       NOT NULL,
    event_status    VARCHAR(255)                NOT NULL,
    attempts        INTEGER                     NOT NULL DEFAULT 0,
    next_attempt_at TIMESTAMP WITH TIME ZONE,
    created_at      TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    published_at    TIMESTAMP WITH TIME ZONE,
    last_error      VARCHAR(255),
    CONSTRAINT pk_outbox_events PRIMARY KEY (id),
    CONSTRAINT chk_event_type CHECK ( event_type IN ('ACCOUNT_CREDITED', 'TRANSFER_COMPLETED', 'HOLD_CANCELLED') ),
    CONSTRAINT chk_event_status_in_values CHECK ( event_status IN ('PENDING', 'PROCESSING', 'PUBLISHED', 'FAILED') ),
    CONSTRAINT chk_attempts_equals_or_more_0 CHECK ( attempts >= 0 )
);