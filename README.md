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

## Arquitetura

O backend segue separacao em controllers, services, repositories e entidades JPA. No ambiente local, utiliza SQLite para reduzir a configuracao inicial; o perfil `postgres` usa PostgreSQL e Flyway. O aplicativo Flutter consome a API REST e recebe atualizacoes em tempo real por WebSocket.

## Principais recursos da API

| Rota | Funcao |
|---|---|
| `/login` | autenticacao de usuarios |
| `/usuarios` | cadastro e gerenciamento de usuarios |
| `/banda` | bandas e integrantes |
| `/musicas` | musicas e arquivos PDF |
| `/repertorios` | criacao e ordenacao de repertorios |
| `/arquivos` | upload e download de arquivos |

## Executar com Docker

Na raiz do projeto:

```bash
docker compose up --build
```

A API fica em `http://localhost:18080`. A documentacao fica em `http://localhost:18080/swagger-ui.html` e o health check em `http://localhost:18080/actuator/health`.

Para usar outra porta, execute `API_PORT=19000 docker compose up --build` e informe a mesma URL ao Flutter com `--dart-define`.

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

## Executar o frontend

Com os containers em execucao, abra outro terminal:

```bash
cd front
flutter pub get
flutter run -d chrome
```

Para apontar para outra URL da API:

```bash
flutter run -d chrome --dart-define=API_BASE_URL=http://localhost:19000
```

## Estrutura

```text
back/   API Spring Boot
front/  aplicativo Flutter
```
