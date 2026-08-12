# API de Gerenciamento de Atividades e Inscrições

## 1. Visão geral

API REST desenvolvida em **Java + Spring Boot + PostgreSQL**, responsável pelo gerenciamento de:

- Participantes
- Atividades
- Inscrições de participantes em atividades

A API utiliza o padrão REST e as operações são realizadas através dos métodos HTTP `GET`, `POST`, `PUT` e `PATCH`.

### Tecnologias

- Java
- Spring Boot
- Spring Data JPA / Hibernate
- PostgreSQL
- Maven
- Git
- Docker — previsto para a próxima etapa

### URL base

```text
http://localhost:8080
```

---

# 2. Participantes

Endpoint base:

```text
/participantes
```

Um participante representa uma pessoa que pode se inscrever nas atividades disponíveis.

## 2.1 Criar participante

**POST**

```text
/participantes
```

### Exemplo de requisição

```json
{
    "nome": "João da Silva",
    "cpf": "12345678900",
    "email": "joao.silva@email.com",
    "dataNascimento": "1995-05-20",
    "telefone": "(48) 99999-9999"
}
```

A situação do participante é definida automaticamente como `ATIVA` pela aplicação.

### Exemplo de resposta

**HTTP 200**

```json
{
    "idParticipante": 1,
    "nome": "João da Silva",
    "cpf": "12345678900",
    "email": "joao.silva@email.com",
    "dataNascimento": "1995-05-20",
    "telefone": "(48) 99999-9999",
    "situacao": "ATIVA"
}
```

---

## 2.2 Listar participantes

**GET**

```text
/participantes
```

### Exemplo de resposta

```json
[
    {
        "idParticipante": 1,
        "nome": "João da Silva",
        "cpf": "12345678900",
        "email": "joao.silva@email.com",
        "dataNascimento": "1995-05-20",
        "telefone": "(48) 99999-9999",
        "situacao": "ATIVA"
    },
    {
        "idParticipante": 2,
        "nome": "Maria Souza",
        "cpf": "98765432100",
        "email": "maria.souza@email.com",
        "dataNascimento": "1998-10-15",
        "telefone": "(48) 98888-8888",
        "situacao": "ATIVA"
    }
]
```

---

## 2.3 Buscar participante por ID

**GET**

```text
/participantes/{id}
```

### Exemplo

```text
GET /participantes/1
```

### Resposta

```json
{
    "idParticipante": 1,
    "nome": "João da Silva",
    "cpf": "12345678900",
    "email": "joao.silva@email.com",
    "dataNascimento": "1995-05-20",
    "telefone": "(48) 99999-9999",
    "situacao": "ATIVA"
}
```

---

## 2.4 Atualizar participante

**PUT**

```text
/participantes/{id}
```

### Exemplo

```text
PUT /participantes/1
```

### Body

```json
{
    "nome": "João da Silva Santos",
    "cpf": "12345678900",
    "email": "joao.santos@email.com",
    "dataNascimento": "1995-05-20",
    "telefone": "(48) 97777-7777"
}
```

---

## 2.5 Inativar participante

**PATCH**

```text
/participantes/{id}/inativar
```

### Exemplo

```text
PATCH /participantes/1/inativar
```

A operação realiza uma **inativação lógica**, alterando a situação do participante para `INATIVA`.

Um participante que possua inscrições ativas não pode ser inativado.

### Resposta

**HTTP 204 No Content**

---

# 3. Atividades

Endpoint base:

```text
/atividades
```

Uma atividade representa um evento ou atividade disponibilizada para inscrição.

## 3.1 Criar atividade

**POST**

```text
/atividades
```

### Exemplo de requisição

```json
{
    "nome": "Curso de Java",
    "descricao": "Introdução ao desenvolvimento de aplicações utilizando Java",
    "dataHoraInicio": "2026-09-01T19:00:00",
    "dataHoraFinal": "2026-09-01T22:00:00",
    "quantidadeVagas": 30
}
```

A situação da atividade é definida automaticamente como `ATIVA`.

### Exemplo de resposta

```json
{
    "idAtividade": 1,
    "nome": "Curso de Java",
    "descricao": "Introdução ao desenvolvimento de aplicações utilizando Java",
    "dataHoraInicio": "2026-09-01T19:00:00",
    "dataHoraFinal": "2026-09-01T22:00:00",
    "quantidadeVagas": 30,
    "situacao": "ATIVA"
}
```

---

## 3.2 Listar atividades

**GET**

```text
/atividades
```

### Exemplo de resposta

```json
[
    {
        "idAtividade": 1,
        "nome": "Curso de Java",
        "descricao": "Introdução ao desenvolvimento de aplicações utilizando Java",
        "dataHoraInicio": "2026-09-01T19:00:00",
        "dataHoraFinal": "2026-09-01T22:00:00",
        "quantidadeVagas": 30,
        "situacao": "ATIVA"
    },
    {
        "idAtividade": 2,
        "nome": "Workshop de React",
        "descricao": "Desenvolvimento de interfaces utilizando React",
        "dataHoraInicio": "2026-09-05T14:00:00",
        "dataHoraFinal": "2026-09-05T18:00:00",
        "quantidadeVagas": 20,
        "situacao": "ATIVA"
    }
]
```

---

## 3.3 Buscar atividade por ID

**GET**

```text
/atividades/{id}
```

### Exemplo

```text
GET /atividades/1
```

---

## 3.4 Atualizar atividade

**PUT**

```text
/atividades/{id}
```

### Exemplo

```text
PUT /atividades/1
```

### Body

```json
{
    "nome": "Curso de Java Spring Boot",
    "descricao": "Desenvolvimento de APIs REST utilizando Spring Boot",
    "dataHoraInicio": "2026-09-01T19:00:00",
    "dataHoraFinal": "2026-09-01T22:00:00",
    "quantidadeVagas": 35
}
```

A API valida:

- Quantidade de vagas maior que zero;
- Data de início informada;
- Data de término informada;
- Data de término posterior à data de início.

---

## 3.5 Inativar atividade

**PATCH**

```text
/atividades/{id}/inativar
```

### Exemplo

```text
PATCH /atividades/1/inativar
```

A atividade é inativada logicamente.

Uma atividade que possui inscrições ativas não pode ser inativada.

### Resposta

**HTTP 204 No Content**

---

# 4. Inscrições

Endpoint base:

```text
/inscricoes
```

Uma inscrição representa o relacionamento entre um participante e uma atividade.

### Relacionamento

```text
Participante 1 ---- N Inscrições N ---- 1 Atividade
```

Uma inscrição possui:

- Participante;
- Atividade;
- Data e hora da inscrição;
- Situação.

---

## 4.1 Criar inscrição

**POST**

```text
/inscricoes/participante/{idParticipante}/atividade/{idAtividade}
```

### Exemplo

```text
POST /inscricoes/participante/1/atividade/1
```

Não é necessário enviar JSON no body.

A aplicação utiliza os IDs informados na URL.

### Exemplo de resposta

```json
{
    "idInscricao": 1,
    "dataHoraInscricao": "2026-08-11T21:30:00",
    "situacao": "ATIVA",
    "participante": {
        "idParticipante": 1,
        "nome": "João da Silva"
    },
    "atividade": {
        "idAtividade": 1,
        "nome": "Curso de Java"
    }
}
```

> A estrutura exata da resposta pode variar conforme a serialização das entidades e os relacionamentos configurados.

### Validações realizadas

Para criar uma inscrição:

1. O participante deve existir;
2. A atividade deve existir;
3. O participante deve estar `ATIVO`;
4. A atividade deve estar `ATIVA`;
5. O participante não pode possuir outra inscrição ativa na mesma atividade;
6. A atividade deve possuir vagas disponíveis.

---

## 4.2 Listar inscrições

**GET**

```text
/inscricoes
```

### Exemplo de resposta

```json
[
    {
        "idInscricao": 1,
        "dataHoraInscricao": "2026-08-11T21:30:00",
        "situacao": "ATIVA"
    },
    {
        "idInscricao": 2,
        "dataHoraInscricao": "2026-08-11T21:35:00",
        "situacao": "ATIVA"
    }
]
```

---

## 4.3 Buscar inscrição

**GET**

```text
/inscricoes/{idParticipante}/{idAtividade}
```

### Exemplo

```text
GET /inscricoes/participante/1/atividade/1
```

A aplicação busca uma inscrição ativa entre o participante e a atividade informados.

---

## 4.4 Cancelar inscrição

**PUT**

```text
/inscricoes/participante/{idParticipante}/atividade/{idAtividade}/cancelar
```

### Exemplo

```text
PUT /inscricoes/participante/1/atividade/1/cancelar
```

A inscrição não é removida do banco. Sua situação é alterada de:

```text
ATIVA
```

para:

```text
CANCELADA
```

### Resposta

**HTTP 204 No Content**

---

# 5. Regras de negócio

## Participantes

| Regra | Comportamento |
|---|---|
| CPF duplicado | Não permite cadastro |
| E-mail duplicado | Não permite cadastro |
| Cadastro | Situação definida como `ATIVA` |
| Inativação | Alteração lógica para `INATIVA` |
| Participante com inscrição ativa | Não pode ser inativado |

## Atividades

| Regra | Comportamento |
|---|---|
| Vagas <= 0 | Não permite cadastro |
| Data final <= data inicial | Não permite cadastro |
| Cadastro | Situação definida como `ATIVA` |
| Inativação | Alteração lógica para `INATIVA` |
| Atividade com inscrições ativas | Não pode ser inativada |

## Inscrições

| Regra | Comportamento |
|---|---|
| Participante inexistente | Não permite inscrição |
| Atividade inexistente | Não permite inscrição |
| Participante inativo | Não permite inscrição |
| Atividade inativa | Não permite inscrição |
| Inscrição duplicada ativa | Não permite inscrição |
| Sem vagas | Não permite inscrição |
| Cancelamento | Altera situação para `CANCELADA` |

---

# 6. Situações

### Participante

```text
ATIVA
INATIVA
```

### Atividade

```text
ATIVA
INATIVA
```

### Inscrição

```text
ATIVA
CANCELADA
```

---

# 7. Exemplos de fluxo completo

Um fluxo típico da aplicação seria:

### 1. Criar participante

```text
POST /participantes
```

```json
{
    "nome": "João da Silva",
    "cpf": "12345678900",
    "email": "joao@email.com",
    "dataNascimento": "1995-05-20",
    "telefone": "(48) 99999-9999"
}
```

### 2. Criar atividade

```text
POST /atividades
```

```json
{
    "nome": "Curso de Java",
    "descricao": "Curso de desenvolvimento Java",
    "dataHoraInicio": "2026-09-01T19:00:00",
    "dataHoraFinal": "2026-09-01T22:00:00",
    "quantidadeVagas": 30
}
```

### 3. Realizar inscrição

```text
POST /inscricoes/participante/1/atividade/1
```

### 4. Consultar inscrições

```text
GET /inscricoes
```

### 5. Cancelar inscrição

```text
PUT /inscricoes/participante/1/atividade/1/cancelar
```

### 6. Inativar participante

```text
PATCH /participantes/1/inativar
```

---

# 8. Arquitetura

A aplicação está organizada seguindo uma separação básica de responsabilidades:

```text
Controller
    ↓
Service
    ↓
Repository
    ↓
Entity
    ↓
PostgreSQL
```

### Controller

Responsável pelos endpoints HTTP e comunicação com o cliente.

### Service

Responsável pelas regras de negócio e validações.

### Repository

Responsável pelo acesso aos dados utilizando Spring Data JPA.

### Entity

Representa as entidades persistidas no banco de dados.

---

# 9. Próximas melhorias

Como evolução da aplicação, estão previstas:

- Criação de DTOs;
- Validação utilizando Bean Validation (`@Valid`, `@NotNull`, `@Email`, etc.);
- Tratamento global de exceções com `@ControllerAdvice`;
- Padronização das respostas de erro;
- Documentação com Swagger/OpenAPI;
- Testes unitários;
- Testes de integração;
- Dockerização da aplicação;
- Melhorias de segurança e autenticação;
- Separação entre entidades JPA e objetos expostos pela API.