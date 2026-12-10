-- ============================================================================
-- Schema do Banco de Dados: Sistema de Cadastro de Adoção de Animais
-- SGBD: MySQL 8+
-- ============================================================================

CREATE DATABASE IF NOT EXISTS adocao
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE adocao;

CREATE TABLE IF NOT EXISTS adocao (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    nome        VARCHAR(100) NOT NULL,
    idade       INT NOT NULL CHECK (idade >= 0),
    tipo        ENUM('CACHORRO', 'GATO', 'PAPAGAIO', 'CHINCHILA') NOT NULL,
    raca        VARCHAR(50),
    endereco    VARCHAR(150) NOT NULL,
    telefone    VARCHAR(15) NOT NULL,
    criado_em   TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
