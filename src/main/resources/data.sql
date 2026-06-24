create table produto (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(120) NOT NULL,
    descricao VARCHAR(300) NOT NULL,
    preco DECIMAL(18, 2) NOT NULL
);