create table public.users (
    id UUID primary key,
    username varchar(100) not null,
    password varchar(255) not null,
    first_name varchar(30),
    last_name varchar(30),
    email varchar(254),
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    user_type varchar(30) not null,
    user_status varchar(30) not null default 'ACTIVE',
    version BIGINT not null default 0,
    constraint unq_users_username
                   unique (username),
    constraint chk_user_type_username
                   check ((user_type = 'SERVICE' AND username LIKE 'SRV\_%' ESCAPE '\') OR (user_type = 'HUMAN' AND username NOT LIKE 'SRV\_%' ESCAPE '\')),
    constraint chk_human_first_name
                   check ( user_type = 'SERVICE' OR (first_name IS NOT NULL AND TRIM(first_name) != '') ),
    constraint chk_human_last_name
                   check (user_type = 'SERVICE' OR (last_name IS NOT NULL AND TRIM(last_name) != '')),
    constraint chk_user_type_in_values
                   check ( user_type in ('HUMAN', 'SERVICE') ),
    constraint chk_user_status_in_values
        check ( user_status in ('ACTIVE', 'BLOCKED', 'DISABLED') )
)