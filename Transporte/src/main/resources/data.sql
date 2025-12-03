-- =======================
-- VEÍCULOS (independentes)
-- =======================
INSERT INTO veiculo (id, placa, modelo, capacidade)
SELECT 1, 'ABC-1234', 'Fiat Cronos', 4
WHERE NOT EXISTS (SELECT 1 FROM veiculo WHERE id = 1);

INSERT INTO veiculo (id, placa, modelo, capacidade)
SELECT 2, 'DEF-5678', 'Toyota Corolla', 4
WHERE NOT EXISTS (SELECT 1 FROM veiculo WHERE id = 2);

INSERT INTO veiculo (id, placa, modelo, capacidade)
SELECT 3, 'GHI-9012', 'Renault Kwid', 4
WHERE NOT EXISTS (SELECT 1 FROM veiculo WHERE id = 3);

-- =======================
-- PESSOAS BASE
-- =======================
INSERT INTO pessoa (id, nome, cpf, telefone)
SELECT 1, 'Carlos Silva', '11111111111', '81988887777'
WHERE NOT EXISTS (SELECT 1 FROM pessoa WHERE id = 1);

INSERT INTO pessoa (id, nome, cpf, telefone)
SELECT 2, 'Mariana Costa', '22222222222', '81977776666'
WHERE NOT EXISTS (SELECT 1 FROM pessoa WHERE id = 2);

INSERT INTO pessoa (id, nome, cpf, telefone)
SELECT 3, 'Rafael Santos', '33333333333', '81999998888'
WHERE NOT EXISTS (SELECT 1 FROM pessoa WHERE id = 3);

INSERT INTO pessoa (id, nome, cpf, telefone)
SELECT 4, 'Igor Medeiros', '44444444444', '81966665555'
WHERE NOT EXISTS (SELECT 1 FROM pessoa WHERE id = 4);

INSERT INTO pessoa (id, nome, cpf, telefone)
SELECT 5, 'Maria Joaquina', '55555555555', '81955554444'
WHERE NOT EXISTS (SELECT 1 FROM pessoa WHERE id = 5);

INSERT INTO pessoa (id, nome, cpf, telefone)
SELECT 6, 'Luís Fernando', '66666666666', '81944443333'
WHERE NOT EXISTS (SELECT 1 FROM pessoa WHERE id = 6);

-- =======================
-- MOTORISTAS (subclasse de PESSOA)
-- =======================
INSERT INTO motorista (id, cnh, avaliacao_media, disponivel)
SELECT 1, 'CNH12345', 4.8, TRUE
WHERE NOT EXISTS (SELECT 1 FROM motorista WHERE id = 1);

INSERT INTO motorista (id, cnh, avaliacao_media, disponivel)
SELECT 2, 'CNH67890', 4.5, TRUE
WHERE NOT EXISTS (SELECT 1 FROM motorista WHERE id = 2);

INSERT INTO motorista (id, cnh, avaliacao_media, disponivel)
SELECT 3, 'CNH11122', 4.1, FALSE
WHERE NOT EXISTS (SELECT 1 FROM motorista WHERE id = 3);

-- =======================
-- PASSAGEIROS (subclasse de PESSOA)
-- =======================
INSERT INTO passageiro (id, saldo)
SELECT 4, 150.00
WHERE NOT EXISTS (SELECT 1 FROM passageiro WHERE id = 4);

INSERT INTO passageiro (id, saldo)
SELECT 5, 75.50
WHERE NOT EXISTS (SELECT 1 FROM passageiro WHERE id = 5);

INSERT INTO passageiro (id, saldo)
SELECT 6, 200.00
WHERE NOT EXISTS (SELECT 1 FROM passageiro WHERE id = 6);

