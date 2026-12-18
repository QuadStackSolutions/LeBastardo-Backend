CREATE TABLE product_sizes (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    product_id INTEGER NOT NULL,
    size VARCHAR(20) NOT NULL,
    price NUMERIC(5, 2) NOT NULL,

    CONSTRAINT fk_product_sizes_product
        FOREIGN KEY (product_id) REFERENCES products(id),
    CONSTRAINT uq_product_sizes_product_size
        UNIQUE (product_id, size),
    CONSTRAINT chk_product_sizes_size
        CHECK (size IN ('NORMAL', 'XL')),
    CONSTRAINT chk_product_sizes_price
        CHECK (price >= 0)
);

CREATE INDEX idx_product_sizes_product_id ON product_sizes(product_id);