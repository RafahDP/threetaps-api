# threetaps API

API de gestão para academias de jiu-jítsu, construída para o professor acompanhar alunos, presença, graduação e conteúdo da academia em um só lugar.

> Projeto em desenvolvimento ativo. O primeiro cliente fundador já está definido e o MVP está sendo construído a partir das necessidades reais da academia.

## O problema

Academias de jiu-jítsu ainda controlam presença, graus e comunicação com alunos de forma manual ou espalhada em vários aplicativos. O threetaps centraliza essa rotina: o aluno entra na academia por QR Code, o professor aprova o cadastro, marca presença a partir da foto do treino e acompanha a evolução de cada aluno até o próximo grau.

## Funcionalidades planejadas para o MVP

- Cadastro de alunos por QR Code da academia, com aprovação do professor
- Marcação de presença a partir da foto do treino
- Contagem de presenças para graus, com confirmação do professor
- Vídeos semanais de técnica e conteúdos recomendados de estudo
- Loja e links úteis da academia
- Sistema multi-tenant: cada academia enxerga apenas os próprios dados

## Stack

- Java 21
- Spring Boot
- Spring Data JPA / Hibernate
- PostgreSQL
- Flyway (migrations)
- MapStruct (DTOs)
- Lombok
- Maven

O front-end será um PWA em Angular, consumindo esta API.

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

## Estado atual

- [x] Estrutura do projeto e pacotes (`config`, `controller`, `dto`, `entity`, `mapper`, `repository`, `service`)
- [x] Modelo de dados completo: 9 entidades e enums (`Role`, `UserStatus`, `Belt`, `Plan`, `SubscriptionStatus`, `IconType`)
- [ ] Configuração do banco de dados (PostgreSQL + Flyway)
- [ ] Repositories e services
- [ ] Autenticação e autorização
- [ ] Endpoints do MVP

## Como rodar (em breve)

Pré-requisitos: Java 21 e PostgreSQL.

```bash
./mvnw spring-boot:run
```

As credenciais do banco são configuradas por variáveis de ambiente e nunca são versionadas neste repositório.

## Autor

**Rafah de Paula** — desenvolvedor Java júnior
[GitHub](https://github.com/RafahDP) · [LinkedIn](https://www.linkedin.com/in/profissional-rafah-de-paula)
