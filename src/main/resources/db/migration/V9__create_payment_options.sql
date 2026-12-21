CREATE TABLE payment_methods (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE payment_statuses (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE
);

INSERT INTO payment_methods (name) VALUES
    ('CASH'),
    ('CARD');

INSERT INTO payment_statuses (name) VALUES
    ('PENDING'),
    ('PAID'),
    ('FAILED'),
    ('CANCELLED'),
    ('REFUNDED');