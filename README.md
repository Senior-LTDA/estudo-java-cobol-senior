# Formação Java Backend Sênior + COBOL/Mainframe

> Um ambiente de estudos progressivo para aprender Java, construir sistemas backend financeiros e, quando chegar a hora, entender a integração com COBOL e Mainframe.

Este repositório reúne as trilhas oficiais, os exercícios, o registro de aprendizagem e as instruções para estudar com o Codex. A formação principal agora é **Java 25**. A especialização em **COBOL/Mainframe** é complementar e começa quando o estudante decidir iniciá-la.

## Objetivo

Desenvolver autonomia para projetar, implementar, testar, diagnosticar e evoluir sistemas backend usados em contextos corporativos e financeiros. Ao final da trilha Java, o estudante enfrenta um capstone de liquidação financeira distribuída com Java 25 e Spring Boot. A trilha complementar termina com um desafio de modernização que integra um núcleo COBOL a serviços Java.

O objetivo não é apenas concluir exercícios ou produzir código com ajuda de IA. É compreender decisões, explicar trade-offs, encontrar falhas e justificar uma solução com evidências.

## O que será estudado

### Java — Fases 0 a 13

- **Fase 0 — Fundamentos de Java:** lógica, sintaxe, estruturas de dados, POO básica e hábitos de engenharia.
- **Fase 1 — JVM e Java 25:** memória, garbage collection, diagnóstico e performance.
- **Fase 2 — Java em profundidade:** POO avançada, generics, collections, programação funcional, exceções e `java.time`.
- **Fase 3 — Concorrência:** Java Memory Model, Virtual Threads, Scoped Values e Structured Concurrency.
- **Fase 4 — Engenharia de software:** Maven, Gradle, modularidade, SOLID, padrões de projeto, DDD, arquitetura e DTOs.
- **Fase 5 — Spring:** Spring Framework 7.1, Spring Boot 4.2.0 e migração.
- **Fase 6 — Persistência:** JDBC, JPA/Hibernate, SQL, transações e isolamento.
- **Fase 7 — APIs e segurança:** REST, clientes resilientes e Spring Security.
- **Fase 8 — Testes:** testes automatizados, integração, arquitetura e estratégia de testes.
- **Fase 9 — Sistemas distribuídos:** Kafka, Outbox, Sagas, CQRS, Redis e resiliência.
- **Fase 10 — Operação:** observabilidade, OpenTelemetry, SLOs e performance da JVM.
- **Fase 11 — Plataforma:** Docker, Kubernetes, CI/CD e cloud.
- **Fase 12 — Arquitetura:** System Design, arquitetura de soluções e prática de sênior.
- **Fase 13 — IA no backend:** Spring AI, RAG, MCP e engenharia assistida por IA.

O capstone Java projeta um motor corporativo de liquidação financeira distribuída. Veja os requisitos completos no documento oficial da trilha.

### COBOL/Mainframe — Fases 0 a 11

- **Fase 0 — Fundamentos de COBOL:** lógica, sintaxe, variáveis, operações, condições, repetições e tabelas.
- **Fase 1 — Ambiente Mainframe:** arquitetura z/OS, TSO/ISPF, ferramentas e COBOL no ambiente real.
- **Fase 2 — Dados e memória:** `PIC`, `COMP`, `COMP-3`, copybooks e tabelas.
- **Fase 3 — Arquivos e batch:** processamento sequencial, VSAM e lógica batch.
- **Fase 4 — JCL:** utilitários DFSORT/IDCAMS e batch corporativo reiniciável.
- **Fase 5 — Db2:** banco de dados para z/OS e SQL embutido.
- **Fase 6 — CICS:** processamento transacional online.
- **Fase 7 — Mensageria:** IBM MQ no Mainframe e no Java.
- **Fase 8 — Modernização:** Strangler Fig, ACL, CDC e prova de equivalência.
- **Fase 9 — Integração:** COBOL/Java, z/OS Connect, parsers, observabilidade e segurança.
- **Fase 10 — Arquitetura híbrida:** transações distribuídas e governança.
- **Fase 11 — Produção Mainframe:** ABENDs, depuração, DevOps e ecossistema adjacente.

O capstone híbrido combina um núcleo COBOL com uma camada Java para liquidação e modernização. A trilha distingue o que pode ser praticado localmente do que exige acesso a z/OS.

## Como funciona o estudo

1. O Codex consulta `AGENTS.md`, o progresso atual e a seção correspondente da trilha oficial.
2. Cada aula aborda um conceito por vez: problema, fundamentos, exemplos, funcionamento interno quando pertinente e exercício.
3. Você cria e tenta resolver o exercício no caminho indicado. O Codex orienta e revisa sem substituir sua tentativa por uma solução pronta.
4. O progresso só é atualizado quando há evidência do que você demonstrou. Explicação ou código que apenas compilou não bastam para aprovar um assunto.
5. Ao concluir uma fase inteira pelos critérios oficiais, o Codex registra a conclusão e abre um novo chat no projeto **Estudos Java + Cobol** para a fase seguinte. A transição acontece entre fases, não depois de cada subfase.

Para iniciar uma aula ou revisão, você pode escrever:

```text
Aula: Fase 0.1 — lógica de programação e primeiro programa Java
```

Para verificar um conteúdo já estudado:

```text
Quiz: divisão inteira, tipos e operadores do módulo 0.2
```

O protocolo detalhado está em [`progresso/PROTOCOLO_AULA_E_QUIZ.md`](progresso/PROTOCOLO_AULA_E_QUIZ.md). O Codex deve fazer uma pergunta de quiz por vez e não cobrar conteúdo que ainda não foi ensinado.

## Clonar e abrir o projeto

```bash
git clone https://github.com/Senior-LTDA/estudo-java-cobol-senior.git
cd estudo-java-cobol-senior
```

Abra essa pasta no VS Code, IntelliJ IDEA ou Eclipse. Para estudar com o Codex, abra a própria pasta clonada como workspace/projeto, para que ele leia `AGENTS.md` e os materiais locais.

## Preparar o ambiente

O guia completo foi escrito para **Linux Mint 22.x**, baseado no Ubuntu 24.04, em arquitetura x86-64. Ele inclui os passos detalhados para JDK, Maven, IDEs, Docker, GnuCOBOL e IBM Z Xplore:

[`materiais/Setup_Ambiente_Estudos_Java25_SpringBoot42_COBOL_LinuxMint_2026.md`](materiais/Setup_Ambiente_Estudos_Java25_SpringBoot42_COBOL_LinuxMint_2026.md)

### Para começar pela Fase 0 de Java

Você precisa inicialmente de Git, terminal e **JDK 25**. Maven, Spring, bancos de dados, Docker e ferramentas de Mainframe entram quando a fase pedir.

No Linux Mint, o guia recomenda SDKMAN! para instalar o JDK:

```bash
sudo apt update
sudo apt install -y curl wget unzip zip git build-essential ca-certificates
curl -s "https://get.sdkman.io" | bash
source "$HOME/.sdkman/bin/sdkman-init.sh"
sdk list java
```

Na lista, escolha uma distribuição estável da linha 25 e use o identificador exato exibido:

```bash
sdk install java IDENTIFICADOR_EXATO_DA_LISTA
sdk default java IDENTIFICADOR_EXATO_DA_LISTA
```

Substitua `IDENTIFICADOR_EXATO_DA_LISTA` pelo identificador real mostrado por `sdk list java`. Confira o ambiente:

```bash
java -version
javac -version
git --version
```

`java` e `javac` devem indicar a linha 25. O restante do setup, incluindo configuração das IDEs, está no guia completo. Não é necessário instalar todas as ferramentas antes de começar.

## Começar a estudar

Depois de clonar o repositório, instalar o JDK 25 e reiniciar o progresso pelo modelo, abra a pasta clonada no Codex. Na primeira conversa, peça:

```text
Estou começando do zero. Leia AGENTS.md, a trilha oficial Java e progresso/PROGRESSO.md.
Quero iniciar a Fase 0 pela subfase 0.1. Monte a checklist completa da subfase e
ensine somente o primeiro conceito, seguindo as regras do projeto.
```

O Codex deve confirmar os caminhos dos exercícios antes de você criar arquivos. Comece tentando por conta própria; peça uma dica ou revisão quando precisar.

### Quando começar COBOL/Mainframe

Para os fundamentos COBOL locais, a trilha usa **GnuCOBOL 3.2**. No Linux Mint 22, o pacote do sistema pode ser de uma versão anterior; o guia explica a instalação alinhada à trilha. Confira com:

```bash
cobc --version
```

JCL, DFSORT, CICS e Db2 para z/OS exigem ambiente Mainframe. GnuCOBOL, Docker ou Db2 LUW não substituem z/OS. A trilha indica o uso do IBM Z Xplore nos exercícios correspondentes.

## Recomeçar o progresso após clonar

`progresso/PROGRESSO.md` é o registro de um estudante e pode conter histórico de estudos anterior ao seu clone. Para começar na Fase 0 sem apagar esse registro do repositório original, substitua o arquivo local pelo modelo inicial:

```bash
cp progresso/PROGRESSO_MODELO.md progresso/PROGRESSO.md
```

No PowerShell:

```powershell
Copy-Item .\progresso\PROGRESSO_MODELO.md .\progresso\PROGRESSO.md -Force
```

Esse reset posiciona o registro em Java, Fase 0, subfase 0.1, sem conteúdos demonstrados ou fases aprovadas. Se a sua cópia já tiver anotações pessoais que queira guardar, salve-as antes de substituir o arquivo.

O reset altera apenas o registro de progresso local. Ele não apaga os materiais, os arquivos de exercícios, o histórico do Git nem configurações do computador. Os arquivos de código existentes no clone permanecem disponíveis; use os caminhos indicados nas aulas e tente os exercícios antes de consultar outros exemplos.

## Organização do repositório

| Caminho | O que contém |
| --- | --- |
| `AGENTS.md` | Regras de ensino e de uso do Codex neste projeto |
| `materiais/` | Trilhas oficiais Java, COBOL e guia de setup |
| `java/` | Exercícios e projetos práticos Java |
| `cobol/` | Exercícios e projetos práticos COBOL |
| `laboratorios/` | Espaço para serviços e laboratórios complementares |
| `progresso/PROGRESSO.md` | Registro atual do estudante |
| `progresso/PROGRESSO_MODELO.md` | Estado inicial para quem clona e quer começar do zero |
| `progresso/PROTOCOLO_AULA_E_QUIZ.md` | Formato das aulas, quizzes e transições entre fases |

## Materiais oficiais

- [Trilha Java 25 e Spring Boot 4.2.0](materiais/Trilha_Java_25_Spring_Boot_4_2_0_Final_2026.md)
- [Trilha COBOL, Mainframe e integração com Java](materiais/Trilha_COBOL_Mainframe_Java_25_Spring_Boot_4_2_0_Final_2026.md)
- [Setup do ambiente de estudos](materiais/Setup_Ambiente_Estudos_Java25_SpringBoot42_COBOL_LinuxMint_2026.md)

## Segurança e uso responsável

Use apenas dados fictícios nos exercícios. Não inclua senhas, tokens, chaves, informações pessoais ou dados financeiros reais em código, logs, commits ou conversas com IA. Os exemplos são didáticos e não devem ser tratados automaticamente como sistemas prontos para produção financeira.
