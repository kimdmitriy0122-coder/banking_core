
CREATE TABLE financial_accounts
(
    id UUID PRIMARY KEY,

    account_number VARCHAR(34) NOT NULL,

    owner_id UUID NOT NULL,

    account_type VARCHAR(30) NOT NULL,

    currency CHAR(3) NOT NULL,

    status VARCHAR(20) NOT NULL,

    version BIGINT NOT NULL DEFAULT 0,

    created_at TIMESTAMP WITH TIME ZONE NOT NULL
                            DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP WITH TIME ZONE NOT NULL
                            DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT uk_financial_accounts_account_number
        UNIQUE (account_number),

    CONSTRAINT chk_financial_accounts_currency
        CHECK (currency ~ '^[A-Z]{3}$'),

    CONSTRAINT chk_financial_accounts_status
        CHECK (status IN ('ACTIVE', 'BLOCKED', 'CLOSED'))
);

CREATE INDEX idx_financial_accounts_owner_id
    ON financial_accounts (owner_id);
