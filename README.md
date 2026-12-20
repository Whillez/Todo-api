# To-Do API — Java + Spring Boot

API REST de tarefas (to-do list), meu primeiro projeto de portfólio na trilha
de back-end Java. O objetivo é praticar, com um CRUD completo e organizado,
os fundamentos que uma vaga júnior pede: camadas separadas, validação,
tratamento de erro padronizado e testes automatizados.

## Tecnologias

- **Java 17**
- **Spring Boot 3** (Web, Data JPA, Validation)
- **H2** — banco em memória, para rodar sem instalar nada
- **Maven** — build e dependências
- **JUnit 5 + Mockito + MockMvc** — testes unitários e de integração

## Funcionalidades

CRUD completo de tarefas, com título obrigatório, descrição opcional,
status de conclusão e data de criação registrada automaticamente.

| Método | Rota          | Descrição                    | Resposta de sucesso |
|--------|---------------|------------------------------|---------------------|
| GET    | `/tasks`      | Lista todas as tarefas       | `200 OK`            |
| GET    | `/tasks/{id}` | Busca uma tarefa pelo id     | `200 OK`            |
| POST   | `/tasks`      | Cria uma tarefa              | `201 Created`       |
| PUT    | `/tasks/{id}` | Atualiza uma tarefa          | `200 OK`            |
| DELETE | `/tasks/{id}` | Remove uma tarefa            | `204 No Content`    |

### Criar uma tarefa

Requisição:

```http
POST /tasks
Content-Type: application/json

{
  "title": "Estudar Spring Boot",
  "description": "Fazer o curso da Rocketseat",
  "completed": false
}
```

Resposta (`201 Created`, com header `Location: /tasks/1`):

```json
{
  "id": 1,
  "title": "Estudar Spring Boot",
  "description": "Fazer o curso da Rocketseat",
  "completed": false,
  "createdAt": "2026-12-19T22:30:00"
}
```

### Erros padronizados

Tarefa inexistente retorna `404` sempre no mesmo formato:

```json
{
  "status": 404,
  "error": "Not Found",
  "message": "Tarefa não encontrada: id 9999",
  "path": "/tasks/9999",
  "timestamp": "2026-12-19T22:31:00",
  "details": []
}
```

Dados inválidos (por exemplo, título vazio) retornam `400` com os detalhes
de cada campo em `details`.

## Como rodar

Pré-requisitos: **JDK 17** e **Maven**.

```bash
git clone https://github.com/Whillez/todo-api.git
cd todo-api
mvn spring-boot:run
```

A API sobe em `http://localhost:8080`. O console do banco H2 fica em
`http://localhost:8080/h2-console`
(JDBC URL: `jdbc:h2:mem:tododb`, usuário `sa`, sem senha).

Testando com curl:

```bash
curl -X POST http://localhost:8080/tasks \
  -H "Content-Type: application/json" \
  -d '{"title": "Estudar Spring Boot", "description": "Curso da Rocketseat", "completed": false}'

curl http://localhost:8080/tasks
```

### Testes

```bash
mvn test
```

A suíte cobre a camada de serviço (Mockito) e os endpoints de ponta a
ponta (MockMvc com H2 em memória): criação, validação, listagem, busca,
atualização, exclusão e os erros 400/404.

## Estrutura do projeto

```
src/
├── main/
│   ├── java/com/lucasabade/todoapi/
│   │   ├── TodoApiApplication.java
│   │   ├── common/
│   │   │   ├── ApiError.java               # formato único de erro
│   │   │   └── GlobalExceptionHandler.java # 400/404 padronizados
│   │   └── task/
│   │       ├── Task.java                   # entidade JPA
│   │       ├── TaskController.java         # endpoints REST
│   │       ├── TaskService.java            # regras de negócio
│   │       ├── TaskRepository.java         # Spring Data JPA
│   │       ├── TaskNotFoundException.java
│   │       └── dto/
│   │           ├── TaskRequest.java        # entrada + validação
│   │           └── TaskResponse.java       # saída da API
│   └── resources/
│       └── application.properties
└── test/
    ├── java/com/lucasabade/todoapi/task/
    │   ├── TaskServiceTest.java
    │   └── TaskControllerIntegrationTest.java
    └── resources/
        └── application.properties
```

## Próximos passos

- [ ] Trocar o H2 por MySQL ou PostgreSQL
- [ ] Adicionar autenticação com JWT (Spring Security)
- [ ] Paginação e filtro por status na listagem
- [ ] Documentar a API com Swagger/OpenAPI
- [ ] Fazer o deploy (Render ou Railway)

## Sobre mim

Sou o **Lucas Abade Araújo de Carvalho**, tecnólogo em Análise e
Desenvolvimento de Sistemas (Gran Faculdade, 2025), de Brasília/DF.
Trabalho como Operador de Centro de Controle e estou em transição para a
área de tecnologia, estudando back-end com Java e Spring Boot.

- LinkedIn: https://www.linkedin.com/in/lucas-abade-8746173a9
- GitHub: https://github.com/Whillez
