# threetaps API

API de gestão para academias de jiu-jítsu, construída para o professor acompanhar alunos, presença, graduação e conteúdo da academia em um só lugar — sem planilha e sem depender de vários aplicativos.

> **Projeto em desenvolvimento ativo.** A primeira versão demonstrável está prevista para fevereiro de 2027 e será testada com academias reais, a partir das necessidades de professores que já demonstraram interesse no produto.

## O problema

Academias de jiu-jítsu ainda controlam presença, graus e comunicação com alunos de forma manual ou espalhada em vários aplicativos. O threetaps centraliza essa rotina: o aluno entra na academia por QR Code, o professor aprova o cadastro, registra a presença e acompanha a evolução de cada aluno até o próximo grau.

## Funcionalidades

### Primeira versão (demo — fevereiro de 2027)

- Login do professor
- Lista de alunos com faixa e graus
- Cadastro de alunos por QR Code da academia, com aprovação do professor
- Registro de presença
- Contagem de aulas até o próximo grau
- Configuração de aulas por grau por academia — cada professor define a própria tabela de graduação
- Aniversariantes do mês
- Período de teste gratuito de 14 dias para novas academias (status `TRIALING`)

### Evoluções planejadas

- Financeiro: mensalidade automática com cobrança via Pix, cartão e boleto por gateway de pagamento
- Alertas por WhatsApp (cobrança, aniversário e aluno ausente)
- Área do aluno, com faixa, graus e frequência
- Turmas e grade de horários, incluindo turmas infantis
- Histórico de graduações e lista de alunos aptos a graduar
- Vídeos semanais de técnica e conteúdos recomendados de estudo
- Loja e links úteis da academia
- Campeonatos internos, com montagem de chaves
- Importação de alunos por planilha
- Suporte a outras modalidades de luta no futuro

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
- JUnit 5 e Mockito (testes)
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
├── exceptions/   # exceções próprias e tratador global de erros
├── mapper/       # conversão DTO ↔ entidade (MapStruct)
├── repository/   # acesso a dados (Spring Data JPA)
└── service/      # regras de negócio
```

Decisões de projeto:

- **DTOs como records** com Bean Validation — a entidade nunca é exposta diretamente na API, e campos sensíveis (como o hash da senha) nunca saem nas respostas.
- **Campos controlados pelo servidor**: status de assinatura, papel e status de aprovação do aluno são definidos pela API, nunca pelo cliente. Uma academia nova nasce em período de teste (`TRIALING`); um aluno novo nasce `PENDING`, aguardando aprovação do professor.
- **Sistema multi-tenant**: cada academia enxerga apenas os próprios dados.
- **Schema versionado com Flyway**: o banco é criado e evoluído por migrations (`V1`, `V2`, ...), com `ddl-auto=validate` — o Hibernate apenas valida, quem manda no schema é a migration.
- **Credenciais fora do código**: conexão com o banco configurada por variáveis de ambiente, nunca versionadas.
- **Senhas com BCrypt**: a senha pura nunca é armazenada, apenas o hash.
- **Validação de entrada**: e-mail com formato válido, senha com tamanho mínimo, graus entre 0 e 4 e data de nascimento no passado são validados no DTO, antes de qualquer regra de negócio.
- **Exceções próprias de domínio**: regras de negócio lançam exceções nomeadas (`EmailAlreadyRegisteredException`, `ResourceNotFoundException`) em vez de `RuntimeException` genérica, traduzidas por um tratador global (`@RestControllerAdvice`) para respostas HTTP corretas — `409 Conflict` para e-mail já cadastrado e `404 Not Found` para recurso inexistente.

## Modelo de dados

Nove entidades modeladas e implementadas:

- `Academy` — a academia (tenant), com plano, status de assinatura e professor dono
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
| `POST` | `/academies` | Cria uma academia (nasce em período de teste de 14 dias) |
| `GET` | `/academies/{id}` | Busca uma academia pelo id |
| `POST` | `/users` | Cadastra um aluno em uma academia (nasce `PENDING`, aguardando aprovação do professor) |

O cadastro de aluno valida formato de e-mail, e-mail único no sistema, tamanho mínimo de senha, graus entre 0 e 4, data de nascimento no passado e a existência da academia informada; a senha é armazenada apenas como hash BCrypt e nunca aparece nas respostas. A criação de academia persiste o professor dono (`ownerId`) e o expõe na resposta. Erros de regra de negócio retornam status HTTP adequados: `400` para dados inválidos, `404` para recurso não encontrado e `409` para e-mail já cadastrado.

## Estado atual

- [x] Estrutura do projeto e pacotes
- [x] Modelo de dados completo: 9 entidades e 6 enums
- [x] Banco de dados: PostgreSQL via variáveis de ambiente + Flyway (migrations V1 e V2)
- [x] Repositories das 9 entidades
- [x] DTOs e mappers de Academy e User (MapStruct)
- [x] Endpoints de Academy funcionando (criação com trial + busca por id)
- [x] Bean de `PasswordEncoder` (BCrypt)
- [x] Cadastro de alunos funcionando de ponta a ponta (`POST /users` retornando 201)
- [x] Validações de entrada no cadastro (e-mail, senha, graus, data de nascimento)
- [x] Academia criada com professor dono persistido (`ownerId`)
- [x] Exceções próprias de domínio e tratador global de erros (respostas 409/404)
- [ ] Testes automatizados com JUnit e Mockito (em andamento)
- [ ] Autenticação e autorização (login)
- [ ] Presença, turmas e conteúdo da primeira versão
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

**Rafah de Paula Fernandes da Cruz** — desenvolvedor Java júnior

[GitHub](https://github.com/RafahDP) · [LinkedIn](https://www.linkedin.com/in/profissional-rafah-de-paula)

## Direitos autorais e licença

Copyright © 2026 Rafah de Paula Fernandes da Cruz. Todos os direitos reservados.

Este repositório é público apenas para visualização e avaliação profissional do trabalho do autor. Nenhuma licença de uso é concedida: é proibido copiar, reproduzir, modificar, distribuir, sublicenciar, vender ou utilizar este código-fonte, no todo ou em parte, para qualquer finalidade, sem autorização prévia e por escrito do autor.

O nome **threetaps**, a identidade visual e os demais elementos do produto também são de titularidade do autor. Veja o arquivo [LICENSE](LICENSE) para os termos completos.
