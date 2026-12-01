CREATE TABLE clientes (
                          id        BIGSERIAL    PRIMARY KEY,
                          nome      VARCHAR(150) NOT NULL,
                          cpf       VARCHAR(11)  NOT NULL UNIQUE,
                          email     VARCHAR(150) NOT NULL UNIQUE,
                          criado_em TIMESTAMP    NOT NULL
);