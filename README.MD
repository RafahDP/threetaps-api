# threetaps API

API de gestão para academias de jiu-jítsu, construída para o professor acompanhar alunos, presença, graduação e conteúdo da academia em um só lugar.

> Projeto em desenvolvimento ativo. O primeiro cliente fundador já está definido e o MVP está sendo construído a partir das necessidades reais da academia, com teste previsto para fevereiro de 2027.

## O problema

Academias de jiu-jítsu ainda controlam presença, graus e comunicação com alunos de forma manual ou espalhada em vários aplicativos. O threetaps centraliza essa rotina: o aluno entra na academia por QR Code, o professor aprova o cadastro, marca presença a partir da foto do treino e acompanha a evolução de cada aluno até o próximo grau.

## Funcionalidades do MVP

- Cadastro de alunos por QR Code da academia, com aprovação do professor
- Marcação de presença a partir da foto do treino
- Contagem de presenças para graus, com confirmação do professor
- Vídeos semanais de técnica e conteúdos recomendados de estudo
- Loja e links úteis da academia
- Sistema multi-tenant: cada academia enxerga apenas os próprios dados
- Período de teste gratuito para novas academias (status `TRIALING`)

## Stack

- Java 21
- Spring Boot 4.2.1
- Spring Data JPA / Hibernate
- Spring Security (BCrypt para senhas)
- Bean Validation
- PostgreSQL 18
- Flyway (migrations versionadas)
- MapStruct 1.6.3 (DTOs)
- Lombok
- Maven

O front-end será um PWA em Angular, consumindo esta API.

## Arquitetura

O projeto segue arquitetura em camadas, com pacotes separados por responsabilidade:

```
src/main/java/com/threetaps/api/
├── config/       # configurações (segurança)
├── controller/   # endpoints REST
├── dto/          # objetos de entrada e saída (records com validação)
├── entity/       # entidades JPA e enums
├── exceptions/   # exceções próprias de regra de negócio
├── mapper/       # conversão DTO ↔ entidade (MapStruct)
├── repository/   # acesso a dados (Spring Data JPA)
└── service/      # regras de negócio
```

Decisões de projeto:

- **DTOs como records** com Bean Validation — a entidade nunca é exposta diretamente na API, e campos sensíveis (como o hash da senha) nunca saem nas respostas.
- **Campos controlados pelo servidor**: status de assinatura, papel e status de aprovação do aluno são definidos pela API, nunca pelo cliente. Uma academia nova nasce em período de teste (`TRIALING`); um aluno novo nasce `PENDING`, aguardando aprovação do professor.
- **Schema versionado com Flyway**: o banco é criado e evoluído por migrations (`V1`, `V2`, ...), com `ddl-auto=validate` — o Hibernate apenas valida, quem manda no schema é a migration.
- **Credenciais fora do código**: conexão com o banco configurada por variáveis de ambiente, nunca versionadas.
- **Senhas com BCrypt**: a senha pura nunca é armazenada, apenas o hash.
- **Validação de entrada**: e-mail com formato válido, senha com tamanho mínimo, graus entre 0 e 4 e data de nascimento no passado são validados no DTO, antes de qualquer regra de negócio.
- **Exceções próprias de domínio**: regras de negócio lançam exceções nomeadas (`EmailAlreadyRegisteredException`, `ResourceNotFoundException`) em vez de `RuntimeException` genérica.

## Modelo de dados

Nove entidades modeladas e implementadas:

- `Academy` — a academia (tenant), com plano e status de assinatura
- `User` — professor ou aluno, com faixa (incluindo faixas infantis), graus e status de aprovação
- `TrainingClass` — turma, com professor, dias da semana e horários
- `Registration` — matrícula do aluno na turma
- `TrainingPhoto` — foto do treino
- `Attendance` — presença do aluno, única por aluno, turma e dia
- `PositionMedia` — vídeo da técnica da semana
- `RecommendedContent` — conteúdo externo de estudo recomendado pelo professor
- `UsefulLink` — links da academia (loja, pagamento, redes sociais)

Enums: `Role`, `UserStatus`, `Belt`, `Plan`, `SubscriptionStatus`, `IconType`.

## Endpoints

| Método | Rota | Descrição |
|--------|------|-----------|
| `POST` | `/academies` | Cria uma academia (nasce em período de teste) |
| `GET` | `/academies/{id}` | Busca uma academia pelo id |
| `POST` | `/users` | Cadastra um aluno em uma academia (nasce `PENDING`, aguardando aprovação do professor) |

O cadastro de aluno valida formato de e-mail, e-mail único no sistema, tamanho mínimo de senha, graus entre 0 e 4, data de nascimento no passado e a existência da academia informada; a senha é armazenada apenas como hash BCrypt e nunca aparece nas respostas. A criação de academia persiste o professor dono (`ownerId`) e o expõe na resposta.

## Estado atual

- [x] Estrutura do projeto e pacotes
- [x] Modelo de dados completo: 9 entidades e 6 enums
- [x] Banco de dados: PostgreSQL via variáveis de ambiente + Flyway (migrations V1 e V2)
- [x] Repositories das 9 entidades
- [x] DTOs e mappers de Academy e User (MapStruct)
- [x] Endpoints de Academy funcionando (criação com trial + busca por id)
- [x] Bean de `PasswordEncoder` (BCrypt)
- [x] Cadastro de alunos funcionando de ponta a ponta (`POST /users` retornando 201, com e-mail duplicado e academia inexistente barrados pelas regras de negócio)
- [x] Validações de entrada no cadastro (e-mail, senha, graus, data de nascimento)
- [x] Academia criada com professor dono persistido (`ownerId`)
- [x] Exceções próprias de domínio para regras de negócio
- [ ] Tratador global de exceções (respostas 409/404)
- [ ] Autenticação e autorização (login)
- [ ] Presença, turmas e conteúdo do MVP
- [ ] Front-end Angular (PWA)

## Como rodar

Pré-requisitos: Java 21 e PostgreSQL.

1. Crie um banco e um usuário para a aplicação no PostgreSQL.
2. Configure as variáveis de ambiente com as credenciais do banco (veja `src/main/resources/application.properties` para os nomes esperados).
3. Rode a aplicação — as migrations do Flyway criam as tabelas automaticamente:

```bash
./mvnw spring-boot:run
```

A API sobe em `http://localhost:8080`.

## Autor

**Rafah de Paula** — desenvolvedor Java júnior
[GitHub](https://github.com/RafahDP) · [LinkedIn](https://www.linkedin.com/in/profissional-rafah-de-paula)
