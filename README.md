# Chamados API

API REST para gerenciamento de chamados (tickets) de suporte, com autenticação JWT e controle de acesso por papel (ADMIN / CLIENTE).

## Tecnologias

- Java 25
- Spring Boot 4.1 (Web, Data JPA, Security, Validation)
- PostgreSQL 16
- Flyway (migrations)
- JWT (`java-jwt`)
- Maven

## Como rodar

### Pré-requisitos

- JDK 25
- Docker e Docker Compose

### 1. Configurar variáveis de ambiente

Crie um arquivo `.env` na raiz do projeto (não é versionado):

```env
DB_USERNAME="chamados_user"
DB_PASSWORD="chamados_password"
DB_DATABASE="chamados_db"
JWT_SECRET="uma-chave-secreta-qualquer"
```

### 2. Subir o banco de dados

```bash
docker compose up -d
```

Sobe um Postgres 16 na porta `5456`.

### 3. Rodar a aplicação

```bash
set -a; source .env; set +a
./mvnw spring-boot:run
```

As migrations do Flyway são aplicadas automaticamente na inicialização. A API fica disponível em `http://localhost:8080`.

## Autenticação

A API usa JWT stateless. Após o login, envie o token em todas as requisições autenticadas:

```
Authorization: Bearer <token>
```

## Papéis

- **CLIENTE**: papel padrão de quem se registra. Só vê e interage com os próprios chamados.
- **ADMIN**: vê todos os chamados, altera status e atribui responsáveis. Não há endpoint para promover um usuário a ADMIN — precisa ser feito diretamente no banco.

## Endpoints

### Autenticação (`/auth`) — públicos

| Método | Rota | Body | Descrição |
|---|---|---|---|
| POST | `/auth/registrar` | `{ "nome", "email", "senha" }` | Cria um usuário com papel CLIENTE |
| POST | `/auth/login` | `{ "email", "senha" }` | Retorna `{ "token" }` |

### Chamados (`/chamados`) — autenticados

| Método | Rota | Quem pode | Body | Descrição |
|---|---|---|---|---|
| POST | `/chamados` | qualquer autenticado | `{ "titulo", "descricao", "prioridade" }` | Abre um chamado (dono = quem está logado) |
| GET | `/chamados` | qualquer autenticado | — | CLIENTE vê só os seus; ADMIN vê todos |
| GET | `/chamados/{id}` | dono ou ADMIN | — | Detalhe do chamado |
| PATCH | `/chamados/{id}/status` | ADMIN | `{ "status" }` | Altera o status (`ABERTO`, `EM_ANDAMENTO`, `RESOLVIDO`, `FECHADO`). Não é possível alterar um chamado já `FECHADO` |
| PATCH | `/chamados/{id}/responsavel` | ADMIN | `{ "responsavelId" }` | Define o responsável (precisa ser um usuário ADMIN) |

`prioridade`: `BAIXA`, `MEDIA`, `ALTA`.

### Comentários (`/chamados/{chamadoId}/comentarios`) — autenticados

| Método | Rota | Quem pode | Body | Descrição |
|---|---|---|---|---|
| POST | `/chamados/{chamadoId}/comentarios` | dono ou ADMIN | `{ "texto" }` | Adiciona um comentário |
| GET | `/chamados/{chamadoId}/comentarios` | dono ou ADMIN | — | Lista os comentários em ordem cronológica |

## Erros

Erros de negócio seguem o formato `application/problem+json` (RFC 7807):

```json
{
  "detail": "Chamado não encontrado",
  "status": 404,
  "title": "Not Found",
  "instance": "/chamados/999"
}
```

| Status | Quando acontece |
|---|---|
| 400 | Corpo da requisição inválido (campos obrigatórios, enum inválido, JSON malformado) |
| 401 | Login com credenciais inválidas / token ausente ou inválido |
| 403 | Usuário autenticado tentando acessar recurso de outro usuário, ou sem o papel exigido |
| 404 | Chamado ou usuário responsável não encontrado |
| 409 | Regra de negócio violada (email já cadastrado, chamado fechado, responsável não-ADMIN) |

## Exemplo de fluxo (curl)

```bash
# Registrar
curl -X POST localhost:8080/auth/registrar \
  -H "Content-Type: application/json" \
  -d '{"nome":"Ana","email":"ana@teste.com","senha":"senha123"}'

# Login
TOKEN=$(curl -s -X POST localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"ana@teste.com","senha":"senha123"}' | python3 -c "import sys,json;print(json.load(sys.stdin)['token'])")

# Abrir chamado
curl -X POST localhost:8080/chamados \
  -H "Authorization: Bearer $TOKEN" -H "Content-Type: application/json" \
  -d '{"titulo":"Impressora não funciona","descricao":"Não liga","prioridade":"ALTA"}'

# Listar meus chamados
curl localhost:8080/chamados -H "Authorization: Bearer $TOKEN"
```
