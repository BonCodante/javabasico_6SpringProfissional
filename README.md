# 🚀 Exercícios Spring Boot: Segurança, OpenAPI, Cache, Docker e CI

Repositório com 10 exercícios práticos cobrindo os fundamentos de Spring Security, JWT, documentação OpenAPI, Cache, Docker e GitHub Actions.

## 🧠 Conteúdos Praticados

- **Segurança & JWT:** Autenticação vs. Autorização, `SecurityFilterChain`, `BCryptPasswordEncoder`, `@PreAuthorize` e estrutura do JWT.
- **Documentação:** Anotações `@Operation` e `@ApiResponses` (200/404).
- **Performance:** Cache em memória com `@Cacheable`.
- **Containers & CI:** `Dockerfile`, `docker-compose.yml` com MySQL e workflow no GitHub Actions (`./mvnw verify`).

---

## 📂 Lista de Exercícios (01 a 10)

1. **EX01:** Conceitos e exemplos práticos de Autenticação e Autorização.
2. **EX02:** Configuração de `SecurityFilterChain` liberando `/public/**` e protegendo demais rotas.
3. **EX03:** Criptografia e validação de senhas com `BCryptPasswordEncoder` (`encode` e `matches`).
4. **EX04:** Controle de acesso em nível de método com `@PreAuthorize("hasRole('ADMIN')")`.
5. **EX05:** Anatomia do JWT (`Header`, `Payload`, `Signature`) e segurança do payload.
6. **EX06:** Documentação de endpoint `GET` com `@Operation` e respostas `200`/`404`.
7. **EX07:** `Dockerfile` mínimo para executar o JAR da aplicação Spring Boot.
8. **EX08:** `docker-compose.yml` isolado com MySQL e base `escola`.
9. **EX09:** Cacheamento de consulta por ID utilizando `@Cacheable`.
10. **EX10:** Pipeline CI no GitHub Actions executando `./mvnw verify`.

---

## 🚀 Como Executar

1. Certifique-se de ter **Java 17+**, **Maven** e **Docker** instalados.
2. Para rodar os testes e verificações do projeto:
   ```bash
   ./mvnw verify
