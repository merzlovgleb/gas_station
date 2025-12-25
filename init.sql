create type status AS enum (
    'created',
    'in_work',
    'refilled',
    'cancelled_by_point',
    'cancelled_by_client'
    );
create table if not EXISTS users
(
    id                   bigserial primary key,
    full_name            varchar(400) not null,
    birth_date date not null,
    phone varchar(11) unique not null,
    social_network_links jsonb default '{}',
    password             varchar(128) not null ,
    email varchar(128) unique not null
);

create index if not exists idx_user_birth_date on users (birth_date);
create index if not exists idx_user_phone on users using hash (phone);

create table if not exists patrol
(
    id         bigserial primary key,
    owner_id int references users (id),
    status status default 'created',
    created_at timestamp DEFAULT NOW(),
    updated_at timestamp DEFAULT NOW(),
    cost numeric(10,2) not null
);

create table adresses
(
   id uuid primary key default gen_random_uuid(),
   value varchar(180) not null
);



create table gas_station
(
id bigserial primary key,
title varchar(100) not null ,
metadata jsonb not null ,
address_id uuid  references adresses (id)
);

create table points
(
    id uuid primary key default gen_random_uuid(),
    title varchar(100) not null,
    address_id uuid references adresses(id),
    is_available boolean
);

create table points_patrol
(
    id uuid primary key default gen_random_uuid()
    point_id uuid references points(id),
    patrol_id int references patrol not null ,
    patrol_price numeric(10,2) not null,
    available_on_point boolean default true
);





