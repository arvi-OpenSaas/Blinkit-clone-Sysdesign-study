CREATE TABLE products(
    product_id BIGINT NOT NULL ,
    product_name varchar(255) NOT NULL ,
    description TEXT,
    category VARCHAR(100),
    price NUMERIC NOT NULL CHECK(price > 0),
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT current_timestamp,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT current_timestamp
)