-- Script de base de datos para el módulo Proveedor
-- MySQL - Base de datos: redsocial

-- Tabla data_catalogo (catálogo de tipos de proveedor)
CREATE TABLE IF NOT EXISTS data_catalogo (
    id_data_catalogo INT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    descripcion VARCHAR(255),
    estado INT DEFAULT 1
);

-- Insertar tipos de proveedor de ejemplo
INSERT INTO data_catalogo (id_data_catalogo, nombre, descripcion, estado) VALUES
(1, 'Laboratorio', 'Proveedor de medicamentos laboratorio', 1),
(2, 'Distribuidor', 'Distribuidor de productos farmacéuticos', 1),
(3, 'Mayorista', 'Venta al por mayor', 1);

-- Modificar tabla proveedor para usar idTipoProveedor
-- (Si la tabla ya existe, ejecutar ALTER)
-- ALTER TABLE proveedor DROP FOREIGN KEY IF EXISTS fk_proveedor_tipo;
-- ALTER TABLE proveedor MODIFY COLUMN idTipo INT NULL;
-- ALTER TABLE proveedor ADD COLUMN idTipoProveedor INT NULL;
-- ALTER TABLE proveedor ADD CONSTRAINT fk_proveedor_datacatalogo FOREIGN KEY (idTipoProveedor) REFERENCES data_catalogo(id_data_catalogo);

-- Tabla proveedor modificada (estructura esperada)
CREATE TABLE IF NOT EXISTS proveedor (
    id_proveedor INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    dni VARCHAR(20) NOT NULL,
    fecha_registro DATETIME,
    fecha_actualizacion DATETIME,
    estado INT DEFAULT 1,
    id_pais INT,
    id_tipo_proveedor INT,
    CONSTRAINT fk_proveedor_pais FOREIGN KEY (id_pais) REFERENCES pais(id_pais),
    CONSTRAINT fk_proveedor_datacatalogo FOREIGN KEY (id_tipo_proveedor) REFERENCES data_catalogo(id_data_catalogo)
);

-- Tabla pais (debe existir previamente)
CREATE TABLE IF NOT EXISTS pais (
    id_pais INT AUTO_INCREMENT PRIMARY KEY,
    iso VARCHAR(2),
    nombre VARCHAR(100)
);

-- Insertar países de ejemplo
INSERT INTO pais (id_pais, iso, nombre) VALUES
(1, 'PE', 'Perú'),
(2, 'US', 'Estados Unidos'),
(3, 'ES', 'España');