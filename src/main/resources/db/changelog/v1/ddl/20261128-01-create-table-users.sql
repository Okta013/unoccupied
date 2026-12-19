--liquibase formatted sql
--changeset Anikeeva:2026-11-28-01-create-table-users

create table users(
    id uuid primary key,                                                -- значение берется из Keycloak
    nickname varchar(50),
    full_name varchar(255),
    email varchar(255) unique,                                          -- значение берется из keycloak
    role varchar(20) default 'USER',
    status varchar(20) default 'ACTIVE',                                --ACTIVE | BANNED
    created_at timestamp with time zone default current_timestamp,
    updated_at timestamp with time zone default current_timestamp,

    constraint uk_users_nickname unique(nickname)
);

comment on table users is 'Локальная проекция пользователей Keycloak';
comment on column users.id is 'Keycloak Subject (sub) UUID'