# 💼 API de Vagas de Emprego

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![JPA](https://img.shields.io/badge/JPA%2FHibernate-59666C?style=for-the-badge&logo=hibernate&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white)
![Lombok](https://img.shields.io/badge/Lombok-BC4521?style=for-the-badge&logo=lombok&logoColor=white)
![Status](https://img.shields.io/badge/Status-Em%20Desenvolvimento-yellow?style=for-the-badge)

> REST API desenvolvida com Java e Spring Boot para gerenciamento de vagas de emprego, conectando candidatos e recrutadores.

---

## 📋 Sobre o Projeto

A aplicação permite o cadastro e gerenciamento de candidatos, recrutadores e vagas de emprego, com fluxo de aprovação de vagas e sistema de notificações. Os dados são persistidos em banco de dados MySQL com JPA/Hibernate.

Desenvolvido com foco em **arquitetura em camadas (MVC)**, **POO**, **JPA** e boas práticas de desenvolvimento com Spring Boot.

---

## ✅ Funcionalidades

- Cadastro, busca, atualização e remoção de candidatos
- Cadastro, busca, atualização e remoção de recrutadores
- Cadastro, busca, atualização e remoção de vagas
- Fluxo de aprovação de vagas (vagas nascem como não aprovadas)
- Busca de vagas por área e tecnologia
- Sistema de notificações
- Persistência real de dados com MySQL

---

## 🏗️ Arquitetura

```
src/
├── Controller/   → Endpoints da API
├── Service/      → Regras de negócio e validações
├── Repository/   → Interfaces JPA (Spring Data)
├── Model/        → Entidades do sistema (@Entity)
└── Request/      → Objetos de requisição
```

---

## 🛠️ Tecnologias Utilizadas

- **Java 24** — Linguagem principal
- **Spring Boot 3** — Framework web
- **Spring Data JPA** — Persistência de dados
- **Hibernate** — ORM (mapeamento objeto-relacional)
- **MySQL** — Banco de dados relacional
- **Lombok** — Redução de código boilerplate
- **Maven** — Gerenciamento de dependências

---

## ⚙️ Pré-requisitos

- Java 17+
- MySQL instalado e rodando
- Maven

---

## 🚀 Como Rodar

```bash
# Clone o repositório
git clone https://github.com/EdsonEmanuelReis/api-vagas.git
```

Configure o banco de dados em `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/api_vagas?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=SUA_SENHA
```

```bash
# Abra no IntelliJ IDEA e rode a classe TiApplication

# A API estará disponível em:
http://localhost:8080
```

> O banco de dados e as tabelas são criados automaticamente pelo JPA na primeira execução.

---

## 📡 Principais Rotas

### Candidato
| Método | Rota | Descrição |
|--------|------|-----------|
| POST | `/candidato/cadastrarCandidato` | Cadastra um candidato |
| GET | `/candidato/buscarCandidato?id=1` | Busca candidato por id |
| GET | `/candidato/listarCandidatos` | Lista todos os candidatos |
| PUT | `/candidato/atualizarCandidato` | Atualiza um candidato |
| DELETE | `/candidato/deletarCandidato?id=1` | Remove um candidato |

### Recrutador
| Método | Rota | Descrição |
|--------|------|-----------|
| POST | `/recrutador/cadastrarRecrutador` | Cadastra um recrutador |
| GET | `/recrutador/buscarRecrutador?id=1` | Busca recrutador por id |
| GET | `/recrutador/listarRecrutadores` | Lista todos os recrutadores |
| PUT | `/recrutador/atualizarRecrutador` | Atualiza um recrutador |
| DELETE | `/recrutador/deletarRecrutador?id=1` | Remove um recrutador |

### Vaga
| Método | Rota | Descrição |
|--------|------|-----------|
| POST | `/vaga/salvarVaga` | Cadastra uma vaga |
| GET | `/vaga/buscarVaga?id=1` | Busca vaga por id |
| GET | `/vaga/buscarPorArea?area=backend` | Busca vagas por área |
| GET | `/vaga/buscarPorTecnologia?tecnologia=Java` | Busca vagas por tecnologia |
| GET | `/vaga/listarVagas` | Lista todas as vagas |
| PUT | `/vaga/atualizarVaga` | Atualiza uma vaga |
| PATCH | `/vaga/aprovarVaga?id=1` | Aprova uma vaga |
| DELETE | `/vaga/deletarVaga?id=1` | Remove uma vaga |

### Notificação
| Método | Rota | Descrição |
|--------|------|-----------|
| POST | `/notificacao/salvarNotificacao` | Salva uma notificação |
| GET | `/notificacao/buscarNotificacao?id=1` | Busca notificação por id |
| GET | `/notificacao/listarNotificacoes` | Lista todas as notificações |
| DELETE | `/notificacao/deletarNotificacao?id=1` | Remove uma notificação |

---

## 📦 Exemplos de Requisição

### Cadastrar Candidato
```json
POST /candidato/cadastrarCandidato
{
  "id": 1,
  "nome": "Edson Emanuel",
  "idade": 20,
  "email": "edson@email.com",
  "cpf": "123.456.789-00",
  "telefone": "31999999999",
  "cep": "30000-000"
}
```

### Atualizar Candidato
```json
PUT /candidato/atualizarCandidato
{
  "id": 1,
  "candidato": {
    "nome": "Edson Emanuel Reis",
    "idade": 21,
    "email": "edson@email.com",
    "cpf": "123.456.789-00",
    "telefone": "31999999999",
    "cep": "30000-000"
  }
}
```

### Cadastrar Vaga
```json
POST /vaga/salvarVaga
{
  "id": 1,
  "area": "Backend",
  "tecnologia": "Java",
  "descricao": "Vaga para desenvolvedor Java",
  "cnpj": "12.345.678/0001-00",
  "cepVaga": "30000-000",
  "quantVagas": 3,
  "idRecrutador": 1
}
```

---

## 🔮 Planejamento Futuro

| Área | Funcionalidades |
|------|----------------|
| 🔐 Segurança | Autenticação JWT, controle de acesso por perfil (candidato/recrutador) |
| 📡 API | Validações com Bean Validation, exceções globais, Swagger/OpenAPI |
| 🧪 Testes | Testes unitários com JUnit e Mockito |
| 📄 Candidatura | Endpoint para candidato se inscrever em uma vaga |

---

## 👨‍💻 Autor

Feito por **Edson Emanuel Reis** • [GitHub](https://github.com/EdsonEmanuelReis)

---

> ⚠️ Projeto em fase de aprendizado e desenvolvimento contínuo. Novas funcionalidades e melhorias serão adicionadas ao longo do tempo.
