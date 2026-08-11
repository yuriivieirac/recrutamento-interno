# Recrutamento Interno - Pacto Soluções

Projeto desenvolvido para o desafio técnico de Desenvolvedor Java Pleno.

A aplicação é uma API para gerenciamento de vagas internas, permitindo cadastro de usuários, criação de vagas e candidaturas.

## Tecnologias
- Java 17
- Spring Boot
- Spring Data JPA
- Spring Security
- PostgreSQL
- Maven
- Lombok

## Funcionalidades
- Cadastro de usuários
- Login
- Senhas criptografadas com BCrypt
- Perfis de acesso USER e ADMIN
- CRUD de vagas
- Candidatura em vagas
- Validação de candidatura duplicada
- Consulta de candidaturas
- Tratamento de exceções

## Banco de dados
O projeto utiliza PostgreSQL.

Crie o banco:
```sql
CREATE DATABASE recrutamento_db;
```

Depois configure o arquivo `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/recrutamento_db
spring.datasource.username=postgres
spring.datasource.password=SUA_SENHA

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

## Como executar
Pré-requisitos:
- Java 17+
- PostgreSQL

O projeto possui Maven Wrapper, então não é necessário instalar o Maven.

No Windows:
```bash
mvnw.cmd spring-boot:run
```

No Linux:
```bash
./mvnw spring-boot:run
```

Também é possível executar a classe `RecrutamentoApplication.java` pela IDE.

A aplicação será iniciada em:
```text
http://localhost:8080
```

## Autenticação
Foi utilizado Spring Security com HTTP Basic.

As senhas são armazenadas utilizando BCrypt.

Existem dois perfis:

**USER**
- Consultar vagas
- Realizar candidaturas
- Consultar candidaturas

**ADMIN**
- Consultar vagas
- Cadastrar vagas
- Alterar vagas
- Excluir vagas
- Consultar candidaturas

## Principais endpoints

### Usuários

```text
POST /api/usuarios
```

### Login

```text
POST /api/auth/login
```

### Vagas

```text
GET    /api/vagas
GET    /api/vagas/{id}
POST   /api/vagas
PUT    /api/vagas/{id}
DELETE /api/vagas/{id}
```

POST, PUT e DELETE de vagas são permitidos apenas para o usuário ADMIN.

### Candidaturas

```text
POST /api/candidaturas
GET  /api/candidaturas/usuario/{usuarioId}
GET  /api/candidaturas/vaga/{vagaId}
```

## Organização

O backend foi separado em:

```text
Controller
DTO
Entity
Repository
Service
Exception
Config
Enums
```

Foi utilizada uma estrutura em camadas para separar os endpoints, regras de negócio e acesso ao banco de dados.