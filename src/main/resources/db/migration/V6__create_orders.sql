CREATE TABLE orders (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    table_id INTEGER NULL,
    customer_name VARCHAR(155) NULL,
    customer_phone VARCHAR(20) NULL,
    address TEXT NULL,
    note TEXT NULL,
    status_id INTEGER NOT NULL,
    order_type_id INTEGER NOT NULL,
    payment_method_id INTEGER NULL,
    total_amount NUMERIC(6, 2) NOT NULL DEFAULT 0.00,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_orders_table
        FOREIGN KEY (table_id) REFERENCES tables(id),
    CONSTRAINT fk_orders_status
        FOREIGN KEY (status_id) REFERENCES order_statuses(id),
    CONSTRAINT fk_orders_type
        FOREIGN KEY (order_type_id) REFERENCES order_types(id),
    CONSTRAINT fk_orders_payment_method
        FOREIGN KEY (payment_method_id) REFERENCES payment_methods(id),
    CONSTRAINT chk_orders_total_amount
        CHECK (total_amount >= 0)
);

CREATE INDEX idx_orders_table_id ON orders(table_id);
CREATE INDEX idx_orders_status_created_at ON orders(status_id, created_at);
CREATE INDEX idx_orders_created_at ON orders(created_at);
CREATE INDEX idx_orders_order_type_id ON orders(order_type_id);
CREATE INDEX idx_orders_payment_method_id ON orders(payment_method_id);