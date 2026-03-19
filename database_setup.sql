-- Create database
CREATE DATABASE cadveiculos;

-- Use the database
\c cadveiculos;

-- Create users table
CREATE TABLE users (
    id SERIAL PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(50) NOT NULL,
    role VARCHAR(10) NOT NULL CHECK (role IN ('admin', 'user'))
);

-- Create vehicles table
CREATE TABLE vehicles (
    id SERIAL PRIMARY KEY,
    model VARCHAR(100) NOT NULL,
    brand VARCHAR(100) NOT NULL,
    year INTEGER NOT NULL,
    color VARCHAR(50),
    price DECIMAL(10,2),
    mileage INTEGER,
    status VARCHAR(20) NOT NULL CHECK (status IN ('disponível', 'indisponível'))
);

-- Insert sample data
INSERT INTO users (username, password, role) VALUES ('admin', 'admin', 'admin');
INSERT INTO users (username, password, role) VALUES ('user', 'user', 'user');

INSERT INTO vehicles (model, brand, year, color, price, mileage, status) VALUES
('Civic', 'Honda', 2020, 'Preto', 80000.00, 15000, 'disponível'),
('Corolla', 'Toyota', 2019, 'Branco', 75000.00, 20000, 'disponível'),
('Focus', 'Ford', 2018, 'Azul', 60000.00, 30000, 'indisponível');
