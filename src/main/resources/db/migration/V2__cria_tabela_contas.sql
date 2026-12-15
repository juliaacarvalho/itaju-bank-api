CREATE TABLE contas (
                        id         BIGSERIAL     PRIMARY KEY,
                        agencia    VARCHAR(4)    NOT NULL,
                        numero     VARCHAR(10)   NOT NULL,
                        saldo      NUMERIC(19,2) NOT NULL DEFAULT 0,
                        cliente_id BIGINT        NOT NULL REFERENCES clientes (id),
                        criada_em  TIMESTAMP     NOT NULL,
                        CONSTRAINT uk_contas_agencia_numero UNIQUE (agencia, numero),
                        CONSTRAINT ck_contas_saldo_nao_negativo CHECK (saldo >= 0)
);

CREATE INDEX idx_contas_cliente_id ON contas (cliente_id);
