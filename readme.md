# Task Manager API 🚀

API RESTful de gerenciamento de tarefas desenvolvida durante a **Jornada Tech — Criando sua Primeira API REST com Spring Boot**, do bootcamp **DIO & Itaú**.

O projeto aplica conceitos de arquitetura em camadas, separação de responsabilidades entre domínio, aplicação e infraestrutura, DTOs com Java `record` e boas práticas REST para o gerenciamento de tarefas.

---

## 📋 Sobre o Projeto

A aplicação permite criar, listar, consultar, atualizar e excluir tarefas, que podem assumir os estados `PENDING`, `IN_PROGRESS` e `COMPLETED`. O projeto segue os módulos abordados na formação.

1. **Introdução à API REST** — Fundamentos do protocolo HTTP e design de endpoints.
2. **Gerenciamento de tarefas** — Requisitos funcionais e operações principais.
3. **Modelando o domínio de tarefas** — Entidades, identificadores (`TaskId`) e estados (`TaskStatus`).
4. **Orquestrando o domínio** — Casos de uso (como `CreateTaskUseCase`, `GetTaskByIdUseCase` e `UpdateTaskUseCase`) e contratos de entrada e saída.
5. **Listagem de tarefas** — Exposição dos recursos via `TaskController`.

As tarefas são armazenadas em memória pelo `InMemoryTaskRepository`. Os dados são perdidos ao reiniciar a aplicação.

---

## 🛠️ Tecnologias Utilizadas

- **Java 17**
- **Spring Boot 4.x** (Spring Web & Bean Validation)
- **Gradle** (`gradlew`)
- **Jakarta Validation** (`@Valid`, `@NotBlank`)
- **Lombok**
- **Springdoc OpenAPI / Swagger UI**
- **JUnit 5** (testes automatizados)

---

## 📁 Estrutura do Projeto

```text
src/main/java/dio/taskmanager/
├── TaskManagerApplication.java
├── GetTaskByIdUseCase.java
├── application/
│   ├── CreateTaskUseCase.java
│   ├── DeleteTaskUseCase.java
│   ├── GetTasksUseCase.java
│   ├── UpdateTaskUseCase.java
│   ├── input/
│   │   ├── CreateTaskInput.java
│   │   └── UpdateTaskInput.java
│   └── output/
│       └── TaskOutput.java
├── domain/
│   ├── Task.java
│   ├── TaskId.java
│   ├── TaskNotFoundException.java
│   ├── TaskRepository.java
│   └── TaskStatus.java
└── infrastructure/
    ├── http/
    │   ├── GlobalExceptionHandler.java
    │   ├── TaskController.java
    │   ├── request/
    │   │   ├── CreateTaskRequest.java
    │   │   └── UpdateTaskRequest.java
    │   └── response/
    │       └── TaskResponse.java
    └── repository/
        └── InMemoryTaskRepository.java
```

---

## ▶️ Como Executar

Com o JDK 17 instalado, execute o comando abaixo na raiz do projeto.

```bash
./gradlew bootRun
```

No Windows, utilize `gradlew.bat bootRun`.

A API estará disponível por padrão em `http://localhost:8080`.

### Documentação interativa (Swagger UI)

Com a aplicação em execução, acesse [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html) para consultar e testar os endpoints da API.

---

## 🔗 Endpoints da API

| Método | Endpoint | Descrição | Resposta de sucesso |
| --- | --- | --- | --- |
| `POST` | `/tasks` | Criar uma tarefa | `200 OK` |
| `GET` | `/tasks` | Listar todas as tarefas | `200 OK` |
| `GET` | `/tasks/{id}` | Consultar uma tarefa por UUID | `200 OK` |
| `PATCH` | `/tasks/{id}` | Atualizar parcialmente uma tarefa | `200 OK` |
| `DELETE` | `/tasks/{id}` | Excluir uma tarefa | `204 No Content` |

### Criar uma tarefa (`POST /tasks`)

```json
{
  "title": "Estudar Spring Boot",
  "description": "Revisar os conceitos de API REST"
}
```

O título é obrigatório e deve ter entre 3 e 100 caracteres. A descrição é opcional e, quando informada, deve ter entre 3 e 500 caracteres. A tarefa recebe um UUID e o estado inicial `PENDING`.

### Atualizar uma tarefa (`PATCH /tasks/{id}`)

```json
{
  "status": "IN_PROGRESS"
}
```

É possível enviar apenas os campos a serem alterados. Na atualização, o título aceita de 3 a 50 caracteres e a descrição, de 3 a 300 caracteres. O estado deve corresponder a um dos valores de `TaskStatus`.

As respostas com dados de tarefas incluem `id`, `title` e, quando presente, `description`. O estado é mantido no domínio, mas atualmente não é incluído no DTO `TaskResponse`.

Requisições com dados inválidos recebem `400 Bad Request`. A consulta, atualização ou exclusão de uma tarefa inexistente retorna `404 Not Found`.

---

## 🧪 Testes

Para executar os testes automatizados, utilize o Gradle Wrapper.

```bash
./gradlew test
```

No Windows, utilize `gradlew.bat test`.
