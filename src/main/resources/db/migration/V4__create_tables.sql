CREATE TABLE tables_status (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE tables (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(40) NOT NULL UNIQUE,
    diners INTEGER NOT NULL,
    table_status_id INTEGER NOT NULL,

    CONSTRAINT fk_tables_status
        FOREIGN KEY (table_status_id) REFERENCES tables_status(id),
    CONSTRAINT chk_tables_diners
        CHECK (diners > 0)
);

CREATE INDEX idx_tables_status_id ON tables(table_status_id);

INSERT INTO tables_status (name) VALUES
    ('AVAILABLE'),
    ('OCCUPIED'),
    ('RESERVED');

INSERT INTO tables (name, diners, table_status_id) VALUES
    ('TABLE_1', 2, (SELECT id FROM tables_status WHERE name = 'AVAILABLE')),
    ('TABLE_2', 2, (SELECT id FROM tables_status WHERE name = 'AVAILABLE')),
    ('TABLE_3', 4, (SELECT id FROM tables_status WHERE name = 'AVAILABLE')),
    ('TABLE_4', 4, (SELECT id FROM tables_status WHERE name = 'AVAILABLE')),
    ('TABLE_5', 4, (SELECT id FROM tables_status WHERE name = 'AVAILABLE')),
    ('TABLE_6', 2, (SELECT id FROM tables_status WHERE name = 'AVAILABLE')),
    ('TABLE_7', 2, (SELECT id FROM tables_status WHERE name = 'AVAILABLE'));