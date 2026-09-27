# SongFlow

Aplicacao para organizar bandas, integrantes, musicas e repertorios. O projeto combina uma API REST em Spring Boot com um cliente Flutter.

## Tecnologias

- Java 17 e Spring Boot 3
- Spring Data JPA, Validation e Security
- PostgreSQL em producao e SQLite no desenvolvimento local
- Flyway para versionamento do banco
- OpenAPI/Swagger para documentacao interativa
- Flutter no frontend
- Docker Compose e GitHub Actions

## Funcionalidades

- cadastro e autenticacao de usuarios com senha BCrypt
- gerenciamento de bandas e participantes
- upload e organizacao de musicas em PDF
- criacao e ordenacao de repertorios
- comunicacao em tempo real por WebSocket

## Executar com Docker

Na raiz do projeto:

```bash
docker compose up --build
```

A API fica em `http://localhost:8080`. A documentacao fica em `http://localhost:8080/swagger-ui.html` e o health check em `http://localhost:8080/actuator/health`.

Se a porta 8080 estiver ocupada, use outra porta com `API_PORT=18080 docker compose up --build`.

## Executar o backend localmente

O perfil padrao usa SQLite e nao exige banco externo:

```bash
cd back
mvn spring-boot:run
```

Para usar PostgreSQL, defina `SPRING_PROFILES_ACTIVE=postgres` e as variaveis `DB_URL`, `DB_USER` e `DB_PASSWORD`.

## Testes

```bash
cd back
mvn verify
```

O pipeline executa os testes e valida a construcao da imagem Docker em cada push e pull request.

## Estrutura

```text
back/   API Spring Boot
front/  aplicativo Flutter
```
