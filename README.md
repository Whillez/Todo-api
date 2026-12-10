# To-Do API — Java + Spring Boot

API REST de tarefas, meu primeiro projeto de portfólio na trilha Java/Spring.
Feita com Java 17, Spring Boot 3, Spring Data JPA e banco H2 em memória.

## O que ela faz

- `GET /tasks` — lista todas as tarefas
- `GET /tasks/{id}` — busca uma tarefa
- `POST /tasks` — cria uma tarefa
- `PUT /tasks/{id}` — atualiza uma tarefa
- `DELETE /tasks/{id}` — remove uma tarefa

Exemplo de criação:

```json
POST /tasks
{
  "title": "Estudar Spring Boot",
  "description": "Fazer o curso da Rocketseat",
  "completed": false
}
```

## Como rodar

Pré-requisitos: JDK 17 e Maven.

```bash
mvn spring-boot:run
```

A API sobe em `http://localhost:8080`. O console do banco H2 fica em
`http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:tododb`, usuário `sa`, sem senha).

## Próximos passos

- [ ] Trocar o H2 por MySQL
- [ ] Adicionar autenticação com JWT (Spring Security)
- [ ] Fazer o deploy (Render)
- [ ] Escrever testes unitários

## Sobre mim

Lucas Abade Araújo de Carvalho — Tecnólogo em Análise e Desenvolvimento de
Sistemas, em transição para desenvolvimento back-end Java.
