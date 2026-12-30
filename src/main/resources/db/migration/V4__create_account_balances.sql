create table account_balances (
    id UUID primary key,
    account_id UUID not null,
    fact_balance NUMERIC not null,
    available_balance NUMERIC not null,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    version BIGINT NOT NULL,
    CONSTRAINT fk_balances_accounts FOREIGN KEY (account_id) REFERENCES public.accounts(id),
    CONSTRAINT unq_account_id UNIQUE (account_id),
    CONSTRAINT chk_balance_not_negative CHECK ( fact_balance >= 0 AND available_balance >= 0 ),
    CONSTRAINT chk_available_less_fact CHECK ( available_balance <= fact_balance ),
    CONSTRAINT chk_fact_balance_scale CHECK (fact_balance = ROUND(fact_balance, 2)),
    CONSTRAINT chk_available_balance_scale CHECK (available_balance = ROUND(available_balance, 2))
);
