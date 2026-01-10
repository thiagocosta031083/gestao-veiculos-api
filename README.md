# 🚗 Gestão de Veículos API

API REST desenvolvida em **Java 8 + Spring Boot** para gerenciamento de veículos, aplicando conceitos sólidos de **Programação Orientada a Objetos**, **arquitetura em camadas**, **boas práticas REST** e **documentação automática com Swagger (OpenAPI)**.

Este projeto foi construído com foco **educacional e profissional**, servindo como **portfólio técnico** para demonstrar domínio em **backend Java moderno** e preparo para **ambientes reais**, incluindo **Docker**, **PostgreSQL** e **integração com frontend futuro**.

---

## 🧠 Objetivos do Projeto

- Demonstrar domínio de **Programação Orientada a Objetos**
- Aplicar **arquitetura em camadas** (Controller, Service, Repository)
- Criar uma **API REST bem estruturada**
- Preparar o projeto para:
  - Persistência com **PostgreSQL**
  - Execução em **Docker**
  - Integração com **frontend**
  - Publicação em **homelab**

---

## 🛠️ Tecnologias Utilizadas

- **Java 8**
- **Spring Boot 2.7.x**
- **Spring Web**
- **Spring Data JPA**
- **Swagger / OpenAPI** (springdoc-openapi)
- **Maven**
- **Docker** (planejado)
- **PostgreSQL** (planejado)

---

## 🏗️ Arquitetura do Projeto

text
gestao-veiculos-api
└── src/main/java
    └── com.thiagodealmeidacosta.gestaoveiculos
        ├── controller        # Camada REST (HTTP)
        ├── service           # Regras de negócio
        ├── repository        # Persistência (JPA)
        ├── domain            # Modelo de domínio
        ├── dto               # Entrada e saída da API
        ├── exception         # Tratamento de exceções
        └── config            # Configurações (Swagger, etc)


## 📌 Principais Decisões Arquiteturais

- Uso de **DTOs** para não expor entidades diretamente
- **Service Layer** isolando regras de negócio
- **Exceções customizadas** com tratamento centralizado
- **Swagger** para documentação e testes dos endpoints
- **JPA configurado desde o início**, mesmo sem banco ativo

---

## 📦 Modelo de Domínio

- **Veículo** (classe abstrata)
- **Passeio**
- **Carga**
- **Motor**
  - Embutido no veículo (`@Embeddable`)

### Conceitos Aplicados

- Encapsulamento  
- Herança  
- Polimorfismo  
- Regras de negócio isoladas  

---

## 🔌 Endpoints Disponíveis

### 📍 Base URL

http://localhost:8080


### 📘 Documentação Swagger

http://localhost:8080/swagger-ui.html


---

### 🔹 Criar veículo
**POST** `/api/veiculos`

#### Exemplo de payload:

json
{
  "tipo": "PASSEIO",
  "placa": "ABC-1234",
  "marca": "Fiat",
  "modelo": "Uno",
  "velocMax": 180,
  "qtdPist": 4,
  "potencia": 90,
  "qtdPassageiros": 5
}

## 🔹 Listar veículos

**GET** `/api/veiculos`

---

## 🔹 Buscar veículo por ID

**GET** `/api/veiculos/{id}`

---

## ⚠️ Tratamento de Erros

A API utiliza exceções customizadas com tratamento centralizado por meio de:

- `@ControllerAdvice`
- `@ExceptionHandler`

### Exemplos de erros tratados

- Veículo não encontrado  
- Regras de negócio inválidas  
- Erros de domínio  

---

## 🧪 Status Atual do Projeto

- ✔ API REST funcional  
- ✔ Swagger configurado  
- ✔ DTO implementado  
- ✔ Camadas bem definidas  
- ✔ Pronto para banco de dados  

---

## ⏳ Próximos Passos

- Persistência real com PostgreSQL  
- Docker Compose  
- Deploy no homelab  
- Segurança com Spring Security + JWT  
- Frontend consumidor da API  

---

## 🧭 Roadmap

- PostgreSQL via Docker  
- Repository com persistência real  
- Profiles (`dev` / `prod`)  
- Dockerfile da API  
- Deploy no homelab  
- Integração com frontend  
- Autenticação e autorização  

---

## 🚀 Como Executar Localmente

### Pré-requisitos

- Java 8  
- Maven  

### Executar a aplicação

bash
mvn spring-boot:run


## ▶️ Acessar a Aplicação

Após iniciar a API, você poderá acessar:

- **API REST:**  
  http://localhost:8080

- **Swagger (Documentação Interativa):**  
  http://localhost:8080/swagger-ui.html

---

## 👨‍💻 Autor

**Thiago de Almeida Costa**  
Desenvolvedor Java  
Especialização em backend, arquitetura e sistemas corporativos

🔗 **GitHub:**  
https://github.com/thiagocosta031083

---

## ⭐ Considerações Finais

Este projeto foi construído com foco em **boas práticas**, **organização arquitetural** e **evolução contínua**, servindo como uma **base sólida para aplicações reais** e demonstrando **maturidade técnica para ambientes profissionais**.





