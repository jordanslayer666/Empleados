-- Script SQL para importar en phpMyAdmin (http://localhost/phpmyadmin)
CREATE DATABASE IF NOT EXISTS `empleados_db`
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE `empleados_db`;

CREATE TABLE IF NOT EXISTS `empleados` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `nombre` VARCHAR(120) NOT NULL,
  `documento` VARCHAR(40) NOT NULL,
  `cargo` VARCHAR(80) NOT NULL,
  `area` VARCHAR(80) NOT NULL,
  `salario` DECIMAL(12, 2) NOT NULL,
  `fecha_ingreso` VARCHAR(20) NOT NULL,
  `fecha_registro` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_empleados_documento` (`documento`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
