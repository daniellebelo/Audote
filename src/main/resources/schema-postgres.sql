CREATE TABLE IF NOT EXISTS pet(
    id SERIAL PRIMARY KEY,
    nome VARCHAR(50) NOT NULL,
    especie VARCHAR(4) NOT NULL,
    descricao VARCHAR(100) NOT NULL,
    idade_numero INTEGER NOT NULL,
    idade_unidade VARCHAR(5) NOT NULL,
    porte VARCHAR(30) NOT NULL,
    castrado BOOLEAN NOT NULL DEFAULT FALSE,
    vacinado BOOLEAN NOT NULL DEFAULT FALSE,
    temperamento VARCHAR(30),
    estado CHAR(2) NOT NULL,
    cidade VARCHAR(60) NOT NULL,
    foto VARCHAR(255),
    selo VARCHAR(20),
    selo_cor VARCHAR(10),
    distancia VARCHAR(10),
    novo BOOLEAN NOT NULL DEFAULT FALSE,
    favorito BOOLEAN NOT NULL DEFAULT FALSE
);

