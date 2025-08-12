--liquibase formatted sql

--changeset Vladyslav Poltavets:currency_rate_table_creation
CREATE TABLE IF NOT EXISTS currency_rate
(
    symbol VARCHAR,
    platform VARCHAR,
    timestamp TIMESTAMP,
    price FLOAT,
    CONSTRAINT currency_rate_pk PRIMARY KEY(symbol, platform, timestamp)
);

--changeset Vladyslav Poltavets:user_table_creation
CREATE TABLE IF NOT EXISTS users
(
    id BIGINT,
    tokens TEXT[],
    CONSTRAINT users_pk PRIMARY KEY(id)
);
