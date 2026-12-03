-- Se ejecuta automáticamente la primera vez que se crea el volumen de PostgreSQL.

CREATE TABLE IF NOT EXISTS medicamento (
    id               SERIAL PRIMARY KEY,
    nombre           VARCHAR(100) NOT NULL,
    principio_activo VARCHAR(100) NOT NULL,
    uso              VARCHAR(255) NOT NULL,
    forma            VARCHAR(20)  NOT NULL
        CHECK (forma IN ('Tableta', 'Cápsula', 'Jarabe', 'Crema', 'Gotas', 'Inyectable')),
    vencimiento      DATE         NOT NULL
);

INSERT INTO medicamento (nombre, principio_activo, uso, forma, vencimiento) VALUES
    ('Paracetamol 500 mg', 'Paracetamol', 'Dolor y fiebre',            'Tableta', '2027-06-30'),
    ('Ibuprofeno 400 mg',  'Ibuprofeno',  'Dolor e inflamación',       'Cápsula', '2027-01-15'),
    ('Loratadina jarabe',  'Loratadina',  'Alergias (antihistamínico)', 'Jarabe',  '2026-12-31');
