CREATE TABLE holds
(
    id           UUID                        NOT NULL,
    operation_id UUID                        NOT NULL,
    account_id   UUID                        NOT NULL,
    amount       NUMERIC                     NOT NULL,
    hold_status  VARCHAR(255)                NOT NULL,
    expires_at   TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP + INTERVAL '1 day',
    created_at   TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at   TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    cancelled_at TIMESTAMP WITH TIME ZONE,
    completed_at TIMESTAMP WITH TIME ZONE,
    CONSTRAINT pk_holds PRIMARY KEY (id),
    CONSTRAINT FK_HOLDS_ON_ACCOUNT FOREIGN KEY (account_id) REFERENCES accounts (id),
    CONSTRAINT FK_HOLDS_ON_OPERATION FOREIGN KEY (operation_id) REFERENCES operations (id),
    CONSTRAINT chk_amount_scale CHECK (amount = ROUND(amount, 2)),
    CONSTRAINT chk_expires_after_all CHECK (
                         expires_at > created_at AND
                        (expires_at > completed_at OR completed_at IS NULL) AND
                        (expires_at > cancelled_at OR cancelled_at IS NULL) ),
    CONSTRAINT chk_hold_status_fill_dates CHECK ( (hold_status = 'EXPIRED' AND cancelled_at IS NULL AND completed_at IS NULL) OR
                        (hold_status = 'ACTIVE' AND cancelled_at IS NULL AND completed_at IS NULL) OR
                        (hold_status = 'CANCELLED' AND cancelled_at IS NOT NULL AND completed_at IS NULL) OR
                        (hold_status = 'COMPLETED' AND completed_at IS NOT NULL AND cancelled_at IS NULL) ),
    CONSTRAINT chk_hold_status_in_values CHECK ( hold_status IN ('ACTIVE', 'COMPLETED', 'CANCELLED', 'EXPIRED') ),
    CONSTRAINT chk_amount_positive CHECK ( amount > 0 )
);