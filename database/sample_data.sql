USE sistema_cadastro;

INSERT INTO dados_pessoais
  (rgm, nome, cpf, data_nascimento, email, endereco, municipio, uf, celular)
VALUES
  ('01290202', 'João Luis', '099.393.939-39', '1997-02-09',
   'joao.luis@teste.com.br', 'Rua Melo Peixoto, 100 apto 13',
   'São Paulo', 'SP', '(11)98292-8383')
ON DUPLICATE KEY UPDATE
  nome = VALUES(nome),
  cpf = VALUES(cpf),
  data_nascimento = VALUES(data_nascimento),
  email = VALUES(email),
  endereco = VALUES(endereco),
  municipio = VALUES(municipio),
  uf = VALUES(uf),
  celular = VALUES(celular);

INSERT INTO cursos
  (rgm, curso, campus, periodo)
VALUES
  ('01290202', 'Analise e Desenvolvimento de Sistemas', 'Tatuapé', 'Noturno')
ON DUPLICATE KEY UPDATE
  curso = VALUES(curso),
  campus = VALUES(campus),
  periodo = VALUES(periodo);

INSERT INTO notas_faltas
  (rgm, disciplina, semestre, nota, faltas)
VALUES
  ('01290202', 'Programação Orientada a Objetos', '2020-1', 0.5, 2),
  ('01290202', 'Banco de Dados', '2020-1', 8.0, 4)
ON DUPLICATE KEY UPDATE
  nota = VALUES(nota),
  faltas = VALUES(faltas);

