CREATE DATABASE IF NOT EXISTS vetcare_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE vetcare_db;

CREATE TABLE duenos (
    id_dueno INT AUTO_INCREMENT PRIMARY KEY,
    rut VARCHAR(12) NOT NULL UNIQUE,
    nombre VARCHAR(80) NOT NULL,
    telefono VARCHAR(20) NOT NULL
);

CREATE TABLE mascotas (
    id_mascota INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(60) NOT NULL,
    edad INT NOT NULL,
    peso DOUBLE NOT NULL,
    tipo_mascota ENUM('PERRO', 'GATO') NOT NULL,
    detalle_especifico VARCHAR(80) NOT NULL,
    id_dueno INT NOT NULL,
    CONSTRAINT fk_mascota_dueno FOREIGN KEY (id_dueno) REFERENCES duenos(id_dueno) ON DELETE CASCADE
);

INSERT INTO duenos (rut, nombre, telefono) VALUES 
('12.345.678-9', 'Carlos Muñoz', '+56911112222'),
('18.765.432-1', 'Ana Silva', '+56933334444');

INSERT INTO mascotas (nombre, edad, peso, tipo_mascota, detalle_especifico, id_dueno) VALUES
('Max', 4, 22.5, 'PERRO', 'Golden Retriever', 1),
('Luna', 2, 4.2, 'GATO', 'Indoor - Pelo Corto', 2);
