CREATE INDEX idx_active_products_id
ON products(product_id)
WHERE is_active = TRUE;