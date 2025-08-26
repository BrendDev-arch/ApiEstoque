CREATE DATABASE estoque_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;

-- Usa o banco criado
USE estoque_db;

-- Cria a tabela de usuários
CREATE TABLE usuario (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    login VARCHAR(50) NOT NULL UNIQUE,
    senha VARCHAR(255) NOT NULL,
    data_criacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);