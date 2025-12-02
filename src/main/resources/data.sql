-- Dados de exemplo para testes
-- Este arquivo será executado automaticamente pelo Spring Boot ao iniciar a aplicação

INSERT INTO clientes (nome, cpf, email, telefone, endereco, cidade, estado, cep, ativo, data_cadastro, data_atualizacao) 
VALUES ('João Silva', '12345678901', 'joao.silva@email.com', '11987654321', 'Rua das Flores, 123', 'São Paulo', 'SP', '01234567', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO clientes (nome, cpf, email, telefone, endereco, cidade, estado, cep, ativo, data_cadastro, data_atualizacao) 
VALUES ('Maria Santos', '98765432109', 'maria.santos@email.com', '21987654321', 'Av. Principal, 456', 'Rio de Janeiro', 'RJ', '20123456', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO clientes (nome, cpf, email, telefone, endereco, cidade, estado, cep, ativo, data_cadastro, data_atualizacao) 
VALUES ('Pedro Costa', '11122233344', 'pedro.costa@email.com', '31987654321', 'Rua Central, 789', 'Belo Horizonte', 'MG', '30123456', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO clientes (nome, cpf, email, telefone, endereco, cidade, estado, cep, ativo, data_cadastro, data_atualizacao) 
VALUES ('Ana Oliveira', '55566677788', 'ana.oliveira@email.com', '41987654321', 'Av. Brasil, 321', 'Curitiba', 'PR', '80123456', false, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO clientes (nome, cpf, email, telefone, endereco, cidade, estado, cep, ativo, data_cadastro, data_atualizacao) 
VALUES ('Carlos Ferreira', '99988877766', 'carlos.ferreira@email.com', '51987654321', 'Rua Gaúcha, 654', 'Porto Alegre', 'RS', '90123456', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
