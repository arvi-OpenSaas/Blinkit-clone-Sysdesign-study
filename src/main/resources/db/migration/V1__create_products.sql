CREATE TABLE products (
                          product_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                          product_name VARCHAR(255) NOT NULL,
                          description TEXT,
                          category VARCHAR(100) NOT NULL,
                          price NUMERIC(10,2) NOT NULL CHECK (price >= 0),
                          is_active BOOLEAN NOT NULL DEFAULT TRUE,
                          created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
                          updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);