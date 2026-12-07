## Usuários

### Listar todos

`GET /usuarios`

**Resposta** `200 OK`
```json
[
  { "id": 1, "nome": "José" },
  { "id": 2, "nome": "Maria" },
  { "id": 3, "nome": "Carlos" }
]
```

### Buscar por id

`GET /usuarios/1`

**Resposta** `200 OK`
```json
{ "id": 1, "nome": "José" }
```

### Criar

`POST /usuarios`

**Requisição**
```json
{ "nome": "Ana" }
```

**Resposta** `201 Created`

Header: `Location: http://localhost:8080/usuarios/4`
```json
{ "id": 4, "nome": "Ana" }
```

### Atualizar

`PUT /usuarios/1`

**Requisição**
```json
{ "nome": "José Silva" }
```

**Resposta** `204 No Content` (sem corpo)

### Excluir

`DELETE /usuarios/3`

**Resposta** `204 No Content` (sem corpo)

> Exclui também os padrões, textos e cálculos do usuário (cascade).

### Listar padrões do usuário

`GET /usuarios/1/padroes`

**Resposta** `200 OK`
```json
[
  { "id": 1, "nome": "Padrão ABNT", "papel": "A4", "contracao": 1, "margem": 3, "usuarioId": 1 }
]
```

### Listar textos do usuário

`GET /usuarios/1/textos`

**Resposta** `200 OK`
```json
[
  { "id": 1, "nome": "Apostila", "linhas": 40, "colunas": 80, "usuarioId": 1 }
]
```

### Listar cálculos do usuário

`GET /usuarios/1/calculos`

**Resposta** `200 OK`
```json
[
  { "id": 1, "quantidadePags": 12, "usuarioId": 1, "textoId": 1, "padraoId": 1 }
]
```

---

## Padrões

Campo `contracao`: aceita apenas **1** (NORMAL) ou **2** (CONDENSADA).

### Listar todos

`GET /padroes`

**Resposta** `200 OK`
```json
[
  { "id": 1, "nome": "Padrão ABNT", "papel": "A4", "contracao": 1, "margem": 3, "usuarioId": 1 },
  { "id": 2, "nome": "Padrão Impressora X", "papel": "A5", "contracao": 2, "margem": 2, "usuarioId": 2 },
  { "id": 3, "nome": "Padrão Ofício", "papel": "Ofício", "contracao": 1, "margem": 4, "usuarioId": 3 }
]
```

### Buscar por id

`GET /padroes/1`

**Resposta** `200 OK`
```json
{ "id": 1, "nome": "Padrão ABNT", "papel": "A4", "contracao": 1, "margem": 3, "usuarioId": 1 }
```

### Criar

`POST /padroes`

**Requisição**
```json
{
  "nome": "Padrão Novo",
  "papel": "A4",
  "contracao": 2,
  "margem": 5,
  "usuarioId": 1
}
```

**Resposta** `201 Created`

Header: `Location: http://localhost:8080/padroes/4`
```json
{ "id": 4, "nome": "Padrão Novo", "papel": "A4", "contracao": 2, "margem": 5, "usuarioId": 1 }
```

### Atualizar

`PUT /padroes/1`

**Requisição**
```json
{
  "nome": "Padrão ABNT Revisado",
  "papel": "A4",
  "contracao": 1,
  "margem": 3,
  "usuarioId": 1
}
```

**Resposta** `204 No Content` (sem corpo)

### Excluir

`DELETE /padroes/3`

**Resposta** `204 No Content` (sem corpo)

> Exclui também os cálculos que usam o padrão (cascade).

### Listar cálculos do padrão

`GET /padroes/1/calculos`

**Resposta** `200 OK`
```json
[
  { "id": 1, "quantidadePags": 12, "usuarioId": 1, "textoId": 1, "padraoId": 1 }
]
```

---

## Textos

### Listar todos

`GET /textos`

**Resposta** `200 OK`
```json
[
  { "id": 1, "nome": "Apostila", "linhas": 40, "colunas": 80, "usuarioId": 1 },
  { "id": 2, "nome": "Artigo Científico", "linhas": 60, "colunas": 100, "usuarioId": 2 },
  { "id": 3, "nome": "Manual do Usuário", "linhas": 50, "colunas": 90, "usuarioId": 3 }
]
```

### Buscar por id

`GET /textos/1`

**Resposta** `200 OK`
```json
{ "id": 1, "nome": "Apostila", "linhas": 40, "colunas": 80, "usuarioId": 1 }
```

### Criar

`POST /textos`

**Requisição**
```json
{
  "nome": "Texto Novo",
  "linhas": 30,
  "colunas": 70,
  "usuarioId": 1
}
```

**Resposta** `201 Created`

Header: `Location: http://localhost:8080/textos/4`
```json
{ "id": 4, "nome": "Texto Novo", "linhas": 30, "colunas": 70, "usuarioId": 1 }
```

### Atualizar

`PUT /textos/1`

**Requisição**
```json
{
  "nome": "Apostila v2",
  "linhas": 45,
  "colunas": 80,
  "usuarioId": 1
}
```

**Resposta** `204 No Content` (sem corpo)

### Excluir

`DELETE /textos/3`

**Resposta** `204 No Content` (sem corpo)

> Exclui também os cálculos que usam o texto (cascade).

### Listar cálculos do texto

`GET /textos/1/calculos`

**Resposta** `200 OK`
```json
[
  { "id": 1, "quantidadePags": 12, "usuarioId": 1, "textoId": 1, "padraoId": 1 }
]
```

---

## Cálculos

### Listar todos

`GET /calculos`

**Resposta** `200 OK`
```json
[
  { "id": 1, "quantidadePags": 12, "usuarioId": 1, "textoId": 1, "padraoId": 1 },
  { "id": 2, "quantidadePags": 25, "usuarioId": 2, "textoId": 2, "padraoId": 2 },
  { "id": 3, "quantidadePags": 8, "usuarioId": 3, "textoId": 3, "padraoId": 3 }
]
```

### Buscar por id

`GET /calculos/1`

**Resposta** `200 OK`
```json
{ "id": 1, "quantidadePags": 12, "usuarioId": 1, "textoId": 1, "padraoId": 1 }
```

### Criar

`POST /calculos`

**Requisição**
```json
{
  "quantidadePags": 15,
  "usuarioId": 1,
  "textoId": 1,
  "padraoId": 1
}
```

**Resposta** `201 Created`

Header: `Location: http://localhost:8080/calculos/4`
```json
{ "id": 4, "quantidadePags": 15, "usuarioId": 1, "textoId": 1, "padraoId": 1 }
```

### Atualizar

`PUT /calculos/1`

**Requisição**
```json
{
  "quantidadePags": 20,
  "usuarioId": 1,
  "textoId": 1,
  "padraoId": 1
}
```

**Resposta** `204 No Content` (sem corpo)

### Excluir

`DELETE /calculos/3`

**Resposta** `204 No Content` (sem corpo)

---

## Erros

### Validação (400 Bad Request)

`POST /padroes` com `contracao` inválida:
```json
{
  "nome": "Padrão Inválido",
  "papel": "A4",
  "contracao": 5,
  "margem": 3,
  "usuarioId": 1
}
```

Resposta `400 Bad Request`. Campos obrigatórios ausentes ou `contracao` diferente de 1 ou 2 são rejeitados.

### Recurso não encontrado

`GET /usuarios/99`

Resposta `404 Not Found` (requer um `@ControllerAdvice` que trate `EntityNotFoundException`):
```json
{ "mensagem": "Usuario não cadastrado" }
```
