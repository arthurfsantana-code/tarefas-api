# API de Tarefas

API REST para gerenciamento de tarefas desenvolvida com Spring Boot 3.

## Tecnologias

- Java 17
- Spring Boot 3.2
- Spring Data JPA
- H2 Database (in-memory)
- Bean Validation
- Lombok

## Como rodar

```bash
./mvnw spring-boot:run
```

A API estará disponível em: `http://localhost:8080`

Console H2 (banco de dados): `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:tarefasdb`
- User: `sa`
- Password: *(vazio)*

## Endpoints

### Criar Tarefa
```http
POST /api/tarefas
Content-Type: application/json

{
  "titulo": "Implementar login",
  "descricao": "Adicionar autenticação",
  "dataVencimento": "2024-12-31T18:00:00"
}
```

### Listar Todas
```http
GET /api/tarefas
```

### Buscar por ID
```http
GET /api/tarefas/{id}
```

### Atualizar
```http
PUT /api/tarefas/{id}
Content-Type: application/json

{
  "titulo": "Estudar Spring Security",
  "descricao": "Estudar Spring Security com oauth",
  "dataVencimento": "2024-12-25T18:00:00"
}
```

### Deletar
```http
DELETE /api/tarefas/{id}
```

### Concluir Tarefa
```http
PATCH /api/tarefas/{id}/concluir
```

### Reabrir Tarefa
```http
PATCH /api/tarefas/{id}/reabrir
```
> ⚠️ Tarefa com status `PENDENTE` **não pode** ser reaberta.

## Status da Tarefa

| Status    | Descrição                          |
|-----------|------------------------------------|
| PENDENTE  | Estado inicial ao criar a tarefa   |
| CONCLUIDA | Tarefa finalizada (preenche dataConclusao) |
| REABERTA  | Tarefa reativada após conclusão    |

## Regras de Negócio

- `titulo` é obrigatório
- `dataConclusao` é preenchida automaticamente ao concluir
- Tarefa com status `PENDENTE` não pode ser reaberta

## Rodar Testes

```bash
./mvnw test
```
