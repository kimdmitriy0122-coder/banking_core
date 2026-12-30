create table public.clients(
    id UUID primary key,
    client_type varchar(30) not null,
    client_status varchar(30) not null,
    created_at timestamp with time zone not null default current_timestamp,
    updated_at timestamp with time zone not null,
    version BIGINT not null,
    constraint chk_client_status_in_values
       check (client_status in ('ACTIVE', 'BLOCKED', 'CLOSED') ),
    constraint chk_client_type_in_values
       check (client_type in ('INDIVIDUAL', 'JURIDICAL') )
)
