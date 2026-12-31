CREATE TABLE stores
(
    store_id           BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    store_name         VARCHAR(255)  NOT NULL,
    latitude           NUMERIC(9, 6) NOT NULL CHECK (latitude >= -90 AND latitude <= 90),
    longitude          NUMERIC(9, 6) NOT NULL CHECK (longitude >= -180 AND longitude <= 180),
    address            TEXT          NOT NULL,
    delivery_radius_km NUMERIC(5, 2) NOT NULL CHECK (delivery_radius_km > 0),
    is_active          BOOLEAN       NOT NULL DEFAULT TRUE,
    created_at         TIMESTAMPTZ   NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at         TIMESTAMPTZ   NOT NULL DEFAULT CURRENT_TIMESTAMP
);