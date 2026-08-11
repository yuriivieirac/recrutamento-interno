# Recrutamento Interno - Pacto Soluções

Projeto desenvolvido para o desafio técnico de Desenvolvedor Java Pleno.

A aplicação permite o gerenciamento de vagas internas, cadastro de usuários
e candidaturas, utilizando Spring Boot no backend e Angular no frontend.

## Tecnologias

### Backend

- Java 17
- Spring Boot
- Spring Data JPA
- Spring Security
- PostgreSQL
- Maven
- Lombok

### Frontend

- Angular
- TypeScript
- HTML
- CSS
- Angular HttpClient

## Funcionalidades

- Cadastro de usuários
- Login
- Senhas criptografadas com BCrypt
- Perfis de acesso USER e ADMIN
- CRUD de vagas
- Candidatura em vagas
- Validação de candidatura duplicada
- Consulta de candidaturas
- Tratamento global de exceções
- Listagem de vagas no frontend
- Integração entre Angular e API REST Spring Boot

## Estrutura do projeto

```text
teste-pacto/
├── backend/
│   ├── src/
│   ├── pom.xml
│   └── mvnw
│
├── frontend/
│   └── recrutamento-frontend/
│       ├── src/
│       ├── package.json
│       └── angular.json
│
└── README.md

## Banco de dados

O projeto utiliza PostgreSQL.

Crie o banco:

```sql
CREATE DATABASE recrutamento_db;
```

Depois configure o arquivo:

```text
backend/src/main/resources/application.properties
```

Com as seguintes propriedades:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/recrutamento_db
spring.datasource.username=postgres
spring.datasource.password=SUA_SENHA

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

## Como executar

### Pré-requisitos

- Java 17+
- PostgreSQL
- Node.js
- npm
- Angular CLI

### Executando o backend

Acesse a pasta do backend:

```bash
cd backend
```

No Windows:

```bash
mvnw.cmd spring-boot:run
```

No Linux:

```bash
./mvnw spring-boot:run
```

Também é possível executar a classe `RecrutamentoApplication.java` diretamente pela IDE.

O backend será iniciado em:

```text
http://localhost:8080
```

### Executando o frontend

Acesse a pasta do frontend:

```bash
cd frontend/recrutamento-frontend
```

Instale as dependências:

```bash
npm install
```

Execute a aplicação:

```bash
ng serve
```

O frontend estará disponível em:

```text
http://localhost:4200
```

O frontend consome a API REST disponibilizada pelo backend.

## Autenticação e autorização

Foi utilizado Spring Security com HTTP Basic.

As senhas são armazenadas utilizando BCrypt.

Existem dois perfis de acesso:

### USER

- Consultar vagas
- Realizar candidaturas
- Consultar candidaturas

### ADMIN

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

POST, PUT e DELETE de vagas são permitidos apenas para usuários ADMIN.

### Candidaturas

```text
POST /api/candidaturas
GET  /api/candidaturas/usuario/{usuarioId}
GET  /api/candidaturas/vaga/{vagaId}
PUT  /api/candidaturas/{id}/status
```

## Arquitetura

O backend foi organizado em camadas:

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

Essa separação mantém as responsabilidades de endpoints, regras de negócio e acesso aos dados isoladas, facilitando a manutenção e evolução da aplicação.

No frontend, foi utilizado um service Angular para comunicação com a API REST através do `HttpClient`.

