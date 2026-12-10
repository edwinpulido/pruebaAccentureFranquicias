CREATE TABLE IF NOT EXISTS franchises (
                                          id BIGSERIAL PRIMARY KEY,
                                          name VARCHAR(120) NOT NULL
    );

CREATE TABLE IF NOT EXISTS branches (
                                        id BIGSERIAL PRIMARY KEY,
                                        name VARCHAR(120) NOT NULL,
    franchise_id BIGINT NOT NULL REFERENCES franchises(id) ON DELETE CASCADE
    );

CREATE TABLE IF NOT EXISTS products (
                                        id BIGSERIAL PRIMARY KEY,
                                        name VARCHAR(120) NOT NULL,
    stock INTEGER NOT NULL DEFAULT 0 CHECK (stock >= 0),
    branch_id BIGINT NOT NULL REFERENCES branches(id) ON DELETE CASCADE
    );