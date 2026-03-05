--statements nesse arquivo são criados no banco automaticamente
CREATE TABLE tb_usuario_auto (
    id SERIAL PRIMARY KEY, -- O SERIAL gera números automáticos (1, 2, 3...)
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(255) UNIQUE
);
