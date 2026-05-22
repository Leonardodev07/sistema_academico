CREATE DATABASE IF NOT EXISTS sistema_cadastro
  DEFAULT CHARACTER SET utf8mb4
  DEFAULT COLLATE utf8mb4_unicode_ci;

USE sistema_cadastro;

CREATE TABLE IF NOT EXISTS dados_pessoais (
  rgm VARCHAR(12) NOT NULL,
  nome VARCHAR(120) NOT NULL,
  cpf VARCHAR(14) NOT NULL,
  data_nascimento DATE NOT NULL,
  email VARCHAR(150),
  endereco VARCHAR(180),
  municipio VARCHAR(100),
  uf CHAR(2),
  celular VARCHAR(15),
  PRIMARY KEY (rgm),
  UNIQUE KEY uk_dados_pessoais_cpf (cpf),
  CONSTRAINT ck_rgm_numerico CHECK (rgm REGEXP '^[0-9]+$'),
  CONSTRAINT ck_nome_letras CHECK (nome REGEXP '^[[:alpha:][:space:]]+$'),
  CONSTRAINT ck_municipio_letras CHECK (municipio IS NULL OR municipio REGEXP '^[[:alpha:][:space:]]+$')
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS cursos (
  rgm VARCHAR(12) NOT NULL,
  curso VARCHAR(120) NOT NULL,
  campus VARCHAR(80) NOT NULL,
  periodo ENUM('Matutino', 'Vespertino', 'Noturno') NOT NULL,
  PRIMARY KEY (rgm),
  CONSTRAINT fk_cursos_dados_pessoais
    FOREIGN KEY (rgm) REFERENCES dados_pessoais (rgm)
    ON DELETE CASCADE
    ON UPDATE CASCADE
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS notas_faltas (
  id INT NOT NULL AUTO_INCREMENT,
  rgm VARCHAR(12) NOT NULL,
  disciplina VARCHAR(120) NOT NULL,
  semestre VARCHAR(10) NOT NULL,
  nota DECIMAL(4,2) NOT NULL,
  faltas INT NOT NULL,
  PRIMARY KEY (id),
  UNIQUE KEY uk_notas_faltas (rgm, disciplina, semestre),
  CONSTRAINT fk_notas_faltas_dados_pessoais
    FOREIGN KEY (rgm) REFERENCES dados_pessoais (rgm)
    ON DELETE CASCADE
    ON UPDATE CASCADE,
  CONSTRAINT ck_nota CHECK (nota >= 0 AND nota <= 10),
  CONSTRAINT ck_faltas CHECK (faltas >= 0)
) ENGINE=InnoDB;

