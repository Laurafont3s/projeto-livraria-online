CREATE DATABASE livraria;
USE livraria;
CREATE TABLE livros (
    id INT PRIMARY KEY AUTO_INCREMENT,
    titulo VARCHAR(100),
    autor VARCHAR(100),
    preco DECIMAL(10,2)
);
