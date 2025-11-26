# API de Gerenciamento de Cursos

Sistema de gerenciamento de cursos desenvolvido com Spring Boot, incluindo autenticação JWT e documentação Swagger.

## Descrição

Esta aplicação permite o gerenciamento completo de cursos, alunos e matrículas, com sistema de autenticação para proteger os endpoints da API.

## Tecnologias Utilizadas

- **Spring Boot 3.3.3**
- **Spring Security** - Autenticação e autorização
- **Spring Data JPA** - Persistência de dados
- **MySQL** - Banco de dados
- **Swagger/OpenAPI** - Documentação da API
- **JWT (Java JWT)** - Tokens de autenticação
- **Lombok** - Redução de boilerplate

## Estrutura do Projeto

```
src/main/java/application/
├── auth/              # Módulo de autenticação
│   ├── AuthController.java
│   ├── SecurityConfig.java
│   ├── SecurityFilter.java
│   ├── TokenService.java
│   ├── AppUserDataService.java
│   ├── Usuario.java
│   └── UsuarioRepository.java
├── curso/             # Módulo de cursos
│   ├── Curso.java
│   ├── CursoDTO.java
│   ├── CursoInsertDTO.java
│   ├── CursoController.java
│   ├── CursoService.java
│   └── CursoRepository.java
├── aluno/             # Módulo de alunos
│   ├── Aluno.java
│   ├── AlunoDTO.java
│   ├── AlunoInsertDTO.java
│   ├── AlunoController.java
│   ├── AlunoService.java
│   └── AlunoRepository.java
├── matricula/         # Módulo de matrículas
│   ├── Matricula.java
│   ├── MatriculaDTO.java
│   ├── MatriculaInsertDTO.java
│   ├── MatriculaController.java
│   ├── MatriculaService.java
│   └── MatriculaRepository.java
└── WebApplication.java
```

## Modelo de Dados

### Entidades

- **Curso**: id, nome, descrição, carga horária, status, data de criação
- **Aluno**: id, nome, email, telefone, data de matrícula
- **Matrícula**: id, data da matrícula, status, aluno (FK), curso (FK)
- **Usuário**: id, nome de usuário, senha

## Configuração

### Banco de Dados

Configure o banco de dados MySQL no arquivo `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/application
spring.datasource.username=root
spring.datasource.password=rootpass
spring.jpa.hibernate.ddl-auto=update
```

### Criar Usuário Inicial

Para criar um usuário inicial, você pode usar um script SQL ou criar manualmente no banco de dados. A senha deve ser criptografada com BCrypt.

Exemplo de senha "senha123" criptografada:
```
$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy
```

## Endpoints da API

### Autenticação

- `POST /auth` - Autentica um usuário e retorna um token JWT

### Cursos

- `GET /cursos` - Lista todos os cursos
- `GET /cursos/{id}` - Busca um curso por ID
- `POST /cursos` - Cadastra um novo curso
- `PUT /cursos/{id}` - Atualiza um curso
- `DELETE /cursos/{id}` - Remove um curso

### Alunos

- `GET /alunos` - Lista todos os alunos
- `GET /alunos/{id}` - Busca um aluno por ID
- `POST /alunos` - Cadastra um novo aluno
- `PUT /alunos/{id}` - Atualiza um aluno
- `DELETE /alunos/{id}` - Remove um aluno

### Matrículas

- `GET /matriculas` - Lista todas as matrículas
- `GET /matriculas/{id}` - Busca uma matrícula por ID
- `POST /matriculas` - Registra uma nova matrícula
- `PUT /matriculas/{id}` - Atualiza uma matrícula
- `DELETE /matriculas/{id}` - Remove uma matrícula

## Documentação Swagger

Após iniciar a aplicação, acesse a documentação interativa do Swagger em:

- **Swagger UI**: http://localhost:8080/swagger-ui/index.html
- **OpenAPI JSON**: http://localhost:8080/docs

## Autenticação

Todos os endpoints (exceto `/auth` e `/swagger-ui/**`) requerem autenticação via token JWT.

Para autenticar, faça uma requisição POST para `/auth` com:

```json
{
  "nomeDeUsuario": "admin",
  "senha": "senha123"
}
```

O token retornado deve ser incluído no header `Authorization`:

```
Authorization: Bearer <token>
```

## Executando a Aplicação

1. Certifique-se de que o MySQL está rodando
2. Configure o banco de dados no `application.properties`
3. Execute o projeto:

```bash
./gradlew bootRun
```

Ou usando o Gradle wrapper:

```bash
gradlew.bat bootRun  # Windows
./gradlew bootRun    # Linux/Mac
```

## Testes

Arquivos de teste HTTP estão disponíveis na pasta `tests/` para facilitar os testes da API usando ferramentas como REST Client do VS Code ou IntelliJ HTTP Client.

## Requisitos Funcionais Implementados

✅ Cadastro, listagem, atualização e exclusão de cursos  
✅ Cadastro, listagem, atualização e exclusão de alunos  
✅ Cadastro, listagem, atualização e exclusão de matrículas  
✅ Registro de matrículas de alunos em cursos  
✅ Autenticação via Spring Security com JWT  
✅ Documentação automática com Swagger UI  

