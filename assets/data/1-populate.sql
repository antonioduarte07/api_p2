USE application;

-- Usuário padrão: admin / senha123
INSERT INTO usuarios(nome_de_usuario, senha) VALUES
    ('admin', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy');

-- Cursos de exemplo
INSERT INTO cursos(nome, descricao, carga_horaria, status, data_criacao) VALUES
    ('Java Básico', 'Curso introdutório de programação Java', 40, 'ATIVO', NOW()),
    ('Spring Boot', 'Desenvolvimento de APIs REST com Spring Boot', 60, 'ATIVO', NOW()),
    ('Banco de Dados', 'Fundamentos de SQL e modelagem de dados', 50, 'ATIVO', NOW());

-- Alunos de exemplo
INSERT INTO alunos(nome, email, telefone, data_matricula) VALUES
    ('João Silva', 'joao.silva@email.com', '(11) 99999-9999', '2025-01-15'),
    ('Maria Santos', 'maria.santos@email.com', '(11) 88888-8888', '2025-01-16'),
    ('Pedro Oliveira', 'pedro.oliveira@email.com', '(11) 77777-7777', '2025-01-17');

-- Matrículas de exemplo
INSERT INTO matriculas(data_matricula, status, aluno_id, curso_id) VALUES
    ('2025-01-20', 'ATIVA', 1, 1),
    ('2025-01-21', 'ATIVA', 1, 2),
    ('2025-01-22', 'ATIVA', 2, 1),
    ('2025-01-23', 'ATIVA', 3, 3);

