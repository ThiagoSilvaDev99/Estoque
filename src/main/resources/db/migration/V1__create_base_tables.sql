CREATE TABLE setor (
    id UUID PRIMARY KEY,
    nome VARCHAR(100) UNIQUE NOT NULL
);

CREATE TABLE posto_trabalho (
    id UUID PRIMARY KEY,
    codigo VARCHAR(30) NOT NULL,
    setor_id UUID NOT NULL REFERENCES setor (id),
    ativo BOOLEAN NOT NULL DEFAULT TRUE,
    CONSTRAINT uq_posto_setor_codigo UNIQUE (setor_id, codigo)
);

CREATE TABLE modelo_maquina (
     id UUID PRIMARY KEY,
     nome_modelo VARCHAR(100) NOT NULL,
     marca VARCHAR(100) NOT NULL,
     CONSTRAINT uq_modelo_marca_nome UNIQUE (marca, nome_modelo)
);