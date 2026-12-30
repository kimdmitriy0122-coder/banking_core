CREATE TABLE public.accounts
(
    id UUID PRIMARY KEY,
    account_number VARCHAR(20) NOT NULL,
    client_id UUID NOT NULL,
    account_type VARCHAR(15) NOT NULL,
    currency VARCHAR(3) NOT NULL,
    account_status VARCHAR(100) NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    version BIGINT NOT NULL DEFAULT 0,
    CONSTRAINT unq_account_number UNIQUE (account_number),
    CONSTRAINT fk_accounts_client FOREIGN KEY (client_id) REFERENCES public.clients (id),
    CONSTRAINT chk_currency CHECK (currency ~ '^[A-Z]{3}$'),
    CONSTRAINT chk_account_number_length CHECK (LENGTH(account_number) = 20),
    CONSTRAINT chk_account_type_in_values CHECK ( account_type in ('CURRENT','SAVINGS','DEPOSIT') ),
    CONSTRAINT chk_account_status_in_values CHECK ( account_status in ('OPEN', 'CLOSED', 'DEBIT_BLOCKED', 'CREDIT_BLOCKED', 'WAITING_FOR_CONFIRMATION') )
);
