CREATE TABLE invoices (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    business_name VARCHAR(100) NOT NULL,
    address TEXT NOT NULL,
    cif VARCHAR(20) NOT NULL,
    cp VARCHAR(10) NOT NULL,
    order_id INTEGER NOT NULL,
    invoice_number VARCHAR(50) NOT NULL,
    total_amount NUMERIC(6, 2) NOT NULL,
    issued_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_invoices_order
        FOREIGN KEY (order_id) REFERENCES orders(id),
    CONSTRAINT uq_invoices_order_id
        UNIQUE (order_id),
    CONSTRAINT uq_invoices_invoice_number
        UNIQUE (invoice_number),
    CONSTRAINT chk_invoices_total_amount
        CHECK (total_amount >= 0)
);