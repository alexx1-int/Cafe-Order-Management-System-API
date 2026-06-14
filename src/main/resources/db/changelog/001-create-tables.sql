--liquibase formatted sql

--changeset cafesystem:1
CREATE TABLE users
(
    id         BIGSERIAL PRIMARY KEY,
    email      VARCHAR(255) NOT NULL UNIQUE,
    password   VARCHAR(255) NOT NULL,
    name       VARCHAR(255) NOT NULL,
    role       VARCHAR(50)  NOT NULL,
    created_at TIMESTAMP    NOT NULL DEFAULT NOW()
);

--changeset cafesystem:2
CREATE TABLE categories
(
    id          BIGSERIAL PRIMARY KEY,
    name        VARCHAR(255) NOT NULL,
    description TEXT
);

--changeset cafesystem:3
CREATE TABLE menu_items
(
    id          BIGSERIAL PRIMARY KEY,
    name        VARCHAR(255)   NOT NULL,
    description TEXT,
    price       NUMERIC(10, 2) NOT NULL,
    available   BOOLEAN        NOT NULL DEFAULT TRUE,
    category_id BIGINT REFERENCES categories (id)
);

--changeset cafesystem:4
CREATE TABLE orders
(
    id            BIGSERIAL PRIMARY KEY,
    table_number  INTEGER     NOT NULL,
    status        VARCHAR(50) NOT NULL DEFAULT 'PENDING',
    created_at    TIMESTAMP   NOT NULL DEFAULT NOW(),
    updated_at    TIMESTAMP   NOT NULL DEFAULT NOW(),
    created_by_id BIGINT      NOT NULL REFERENCES users (id)
);

--changeset cafesystem:5
CREATE TABLE order_items
(
    id           BIGSERIAL PRIMARY KEY,
    order_id     BIGINT         NOT NULL REFERENCES orders (id) ON DELETE CASCADE,
    menu_item_id BIGINT         NOT NULL REFERENCES menu_items (id),
    quantity     INTEGER        NOT NULL,
    price        NUMERIC(10, 2) NOT NULL
);
