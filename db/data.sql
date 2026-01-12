-- Insert cliente
INSERT INTO CLIENTE (CPF, NOME, IDADE, SEXO) VALUES
('12345678900', 'Rodrigo Francischi', 23, 'Masculino');

-- Insert beneficios for the cliente
INSERT INTO BENEFICIO (CLIENTE_ID, NOME, DESCRICAO, VALOR, ATIVO) VALUES
(1, 'Beneficio A', 'Descrição A', 1000.00, TRUE),
(1, 'Beneficio B', 'Descrição B', 500.00, TRUE);