# Encurtador de URL

API REST que recebe uma URL longa, gera um código curto de 7 caracteres e permite recuperar a URL original a partir dele.

Projeto de estudo feito para praticar a construção de uma API com Spring Boot do zero.

## Tecnologias

- Java e Spring Boot (Web, Data JPA, Validation)
- H2 (banco em memória)
- Lombok
- Maven

## Como executar

```bash
./mvnw spring-boot:run
```

A aplicação sobe em `http://localhost:8080`. O banco fica em memória, então os dados são perdidos quando ela é encerrada.

Para consultar o banco, acesse `http://localhost:8080/h2-console`:

| Campo | Valor |
|---|---|
| JDBC URL | `jdbc:h2:mem:encurtador` |
| User Name | `sa` |
| Password | (vazio) |

## Endpoints

| Método | Caminho | Descrição | Respostas |
|---|---|---|---|
| `POST` | `/urls` | Gera um código para a URL | `201`, `400` |
| `GET` | `/urls/{code}` | Busca a URL original pelo código | `200`, `404` |

### Criar um código

```bash
curl -i -X POST http://localhost:8080/urls \
  -H "Content-Type: application/json" \
  -d '{"url": "https://loja.com/produtos/tenis?cor=preto&tamanho=42"}'
```

```json
{
  "originalUrl": "https://loja.com/produtos/tenis?cor=preto&tamanho=42",
  "code": "aB3x9Kq"
}
```

A URL é obrigatória e precisa começar com `http://` ou `https://`. Caso contrário, a API responde `400`.

### Buscar a URL original

```bash
curl -i http://localhost:8080/urls/aB3x9Kq
```

```json
{
  "originalUrl": "https://loja.com/produtos/tenis?cor=preto&tamanho=42"
}
```

Se o código não existir, a API responde `404`.

## Decisões técnicas

**Código aleatório em vez do `id`.** Um código baseado no `id` seria sequencial: qualquer pessoa poderia percorrer os links e estimar quantos existem. Com 7 caracteres e um alfabeto de 62, há cerca de 3,5 trilhões de combinações.

**`SecureRandom` em vez de `Random`.** A sequência gerada por `Random` pode ser prevista a partir de resultados anteriores.

**Colisões tratadas em dois níveis.** O service verifica se o código já existe e, se existir, gera outro. A restrição `unique` no banco cobre o caso de duas requisições simultâneas gerarem o mesmo código, em que ambas passariam pela verificação.

## Próximos passos

- [ ] Redirecionar com `302` e o header `Location`, em vez de devolver a URL em JSON
- [ ] Devolver o link curto completo no `POST`, e não apenas o código
- [ ] Adicionar testes de integração