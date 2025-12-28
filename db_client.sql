CREATE DATABASE bank_db;
USE bank_db;

CREATE TABLE accounts (
    id INT PRIMARY KEY,
    owner_name VARCHAR(50),
    balance FLOAT
);

-- Masukkan data awal (Dummy Data)
INSERT INTO accounts (id, owner_name,   balance) VALUES (1, 'Nasabah Test', 0);