# ☕ Trilha de Formação: Java 25 (LTS) & Spring Boot 4.2.0 Sênior + Engenharia de Software

> **Guia do Mentor:**  
> Migrar de uma linguagem interpretada/dinâmica (como o PHP) para **Java 25 LTS** e **Spring Boot 4.2.0** (baseado no Spring Framework 7.1 e Jakarta EE 11) exige uma mudança de mentalidade arquitetural: saímos do modelo *Share-Nothing* para processos contínuos na **JVM**, com *Compact Object Headers*, *Generational Shenandoah/ZGC*, *Virtual Threads*, *Scoped Values*, *Ahead-of-Time (AOT) Cache* e tipagem estática nominal forte.
>
> **O que define um sênior em 2026:** não é decorar APIs novas — é **projetar, decidir, testar, operar e explicar trade-offs**. Por isso esta trilha vai além da linguagem e do framework: fronteiras e DTOs, padrões e DDD, *System Design*, entrega/operação, segurança aplicada e IA no backend.
>
> **Como a trilha está organizada (linguagem × ecossistema):** a **Fase 0** ensina a *linguagem e a lógica de programação* (sintaxe, tipos, variáveis, operadores, condicionais, laços, métodos, estruturas de dados e orientação a objetos) e parte do zero absoluto. A partir da **Fase 1** começa o *ecossistema* (JVM, compilação, memória, Java 25, Spring). Se você já programa (ex.: PHP), faça o **Teste de Nivelamento** no fim da Fase 0 e, passando, vá direto para a Fase 1.
>
> **Fluxo de Trabalho Local (Modelos Locais / Agentes de IA):**
> 1. Leia atentamente a explicação conceitual do módulo (escrita para partir do zero absoluto até os detalhes internos da JVM 25 e do Spring Framework 7.1).
> 2. Implemente os 3 exercícios propostos (Fácil, Intermediário, Difícil) utilizando **JDK 25** e **Spring Boot 4.2.0**.
> 3. Submeta seu código para revisão local com o prompt:  
>    `"Atue como meu mentor sênior Java 25 / Spring Boot 4.2.0. Avalie minha implementação do Exercício [X] do Módulo [Y]. Analise alocação de memória na JVM, uso de Virtual Threads/Scoped Values, princípios SOLID, imutabilidade, Null-Safety e boas práticas do Spring Framework 7.1. Avalie também: separação entre DTOs/domínio/persistência, uso (ou abuso) de design patterns, fronteiras DDD, trade-offs arquiteturais (o que você registraria em um ADR), estratégia de testes, segurança (OWASP) e operabilidade (logs, métricas, SLOs). Aponte o que um sênior questionaria em code review."`
> 4. Corrija os apontamentos antes de avançar para o próximo módulo.
>
> **Definition of Done Sênior (vale para todo exercício "Difícil"):** (a) testes automatizados; (b) um mini-**ADR** com a decisão e a alternativa descartada; (c) números *antes/depois* quando houver performance; (d) nenhum segredo/PII em código ou logs.

---

## 📝 Registro de Ajustes desta Revisão (nov/2026)

**Veredito da auditoria:** a versão anterior era forte em *JVM/Java 25* e em *recursos do Spring 7*, mas **cobria pouco do que separa um sênior de um pleno no mercado de 2026**: fronteiras e DTOs, padrões e DDD, *System Design*, entrega/operação, segurança aplicada e IA. Também havia imprecisões técnicas (corrigidas abaixo). Vagas sênior de Java no Brasil em 2026 pedem de forma recorrente: Spring Boot + JPA, Clean Code/SOLID, **padrões GoF, Clean/Hexagonal e DDD**, microsserviços, Kafka/filas, **Docker/Kubernetes**, nuvem, **pirâmide de testes**, observabilidade, **design de APIs** e **system design**.

### 1. Perguntas respondidas

| Tema | Antes | Agora |
| :--- | :--- | :--- |
| **DTO** | Só menções soltas (projeções `record` na 6.1; validação de `records` na 7.1). Nenhum módulo ensinava o conceito. | **4.5** (conceito, `@Entity` vs DTO, mapeamento manual × MapStruct, Jackson 3, evolução de contrato) + aplicação em **6.1, 7.1, 9.1** e no Capstone. |
| **Engenharia de software** | Um único módulo curto (o 4.2 original), 3 exercícios; sem Clean Code/refatoração; DDD só citado. | **4.2** SOLID/Clean Code/Refatoração · **4.3** GoF · **4.4** DDD + Hexagonal · **8.3** estratégia de testes · **12.4** prática de sênior. |
| **Design Patterns** | Apenas Strategy e Chain of Responsibility (+ Outbox e Resilience4j em outras fases). | **4.3** (criacionais, estruturais, comportamentais, padrões do próprio Spring, anti-patterns) + **9.3** Saga/CQRS. |
| **"Design systems"** | Inexistente. *(Interpretado como **System Design**; "Design Systems" é um conceito de UI/front-end.)* | **Fase 12** (requisitos, capacidade, CAP/PACELC, cache, ADR, C4, estudos de caso financeiros). |

### 2. Correções de precisão (verificadas em fontes oficiais/atuais)
1. **Structured Concurrency é *preview*** (JEP 505 no Java 25; segue em preview no JDK 27, JEP 533) e exige `--enable-preview`. Estava apresentada como recurso estável. → 3.2, Capstone.
2. **Scoped Values** só são herdados por subtarefas de `StructuredTaskScope`, não por "Virtual Threads filhas" genéricas; o ecossistema Spring (`SecurityContextHolder`, MDC) ainda usa `ThreadLocal`. → 3.2
3. **JEP 510 (KDF):** o JDK 25 traz implementação de **HKDF**; Argon2 depende de *provider*. → 1.3
4. **Stream Gatherers** foram finalizados no Java **24** (JEP 485). → 2.3
5. **Compact Object Headers** são *opt-in* no Java 25 (padrão só no JDK 27, JEP 534); **Shenandoah** depende da distribuição do JDK; **JEP 509** é experimental e só Linux. → 1.1, 10.1
6. **`RestTemplate`:** depreciação na documentação desde o 7.0, `@Deprecated` formal no **7.1** e remoção no 8.0. → 7.2
7. **`@RedisListener`** pertence ao *Spring Data Redis*; o Boot 4.1 adicionou a auto-configuração. → 9.2
8. **`InetAddressMatcher`**: a versão 7.1.0 do Spring Security teve a **CVE-2026-59277**, corrigida em 7.1.1; a baseline desta trilha usa Spring Security 7.2.x. Restrição por IP não é controle único. → 7.3
9. **Kafka Share Consumers:** produção no Spring Kafka 4.2 / Kafka 4.2, mas sem ordem garantida e fora do modelo `@RetryableTopic`/DLT. → 9.1
10. **Null-safety (JSpecify)** só *declara* contratos: verificar em compilação exige NullAway/Error Prone. → 5.1
11. **Ciclo de vida do bean** reordenado (os proxies AOP nascem no `postProcessAfterInitialization`). → 5.1
12. **`@Retryable`** agora é nativo do Spring Framework 7.1 (`@EnableResilientMethods`); o retry envolve a transação (nova transação por tentativa). → 6.2, 9.2
13. **OpenTelemetry (10.1):** esclarecido o que o Boot exporta sozinho (traces com Micrometer Tracing; métricas via Micrometer/OTLP; logs sem *bridge* embutido) e que a propagação de contexto fora da requisição é *opt-in* (`@Async`) ou manual. *(A alegação "SSL Bundles para OTLP" que eu havia removido na 1ª revisão estava **correta** e foi restaurada — ver seção 4.)* → 10.1
14. **A Fase 6 prometia JDBC e otimização SQL** no título, mas não entregava → novo **6.3**.
15. Detalhes: `HashMap` só vira árvore com tabela ≥ 64; benchmarks devem usar **JMH**; `/actuator` por IP → preferir porta de gerenciamento separada; exercício de JWT marcado como didático (em produção a emissão é do IdP).
16. **Estrutura do arquivo:** havia um bloco de código quebrado e uma segunda trilha (COBOL) colada no final; a trilha COBOL foi **movida para um arquivo próprio e auditada** (`Trilha_COBOL_Mainframe_Modernizacao_Java_25_REVISADA.md`).

### 3. Módulos novos
**Fase 0** (0.1–0.7 + Projeto 0 + Teste de Nivelamento: lógica, sintaxe, estruturas de dados e POO básica) · **1.4** Performance & diagnóstico da JVM · **2.4** Exceções, `java.time` e I/O · **4.2–4.5** Engenharia de software (SOLID/Clean Code, GoF, DDD, DTOs) · **5.3** Migração Boot 3.5 → 4.1.3 → 4.2.0 · **6.3** SQL, JDBC, isolamento e NoSQL · **7.1** Design de APIs · **8.3** Estratégia de testes · **9.3** Sagas/CQRS · **10.2** SLOs e operação · **Fase 11** Docker/Kubernetes/CI-CD/Cloud · **Fase 12** System Design e prática de sênior · **Fase 13** IA no backend.

### 4. Pendências da 1ª revisão — resolvidas na Revisão 2
- **Resilience4j + Spring Boot 4:** confirmado. O artefato `io.github.resilience4j:resilience4j-spring-boot4` existe desde o Resilience4j 2.4.0 (mar/2026). Pegadinhas: no 2.4.0 ficou fora do `resilience4j-bom` (segundo issues do projeto) e exige `spring-boot-starter-aspectj`. → 9.2
- **SSL Bundles no OTLP:** a alegação original estava **correta** (suporte a SSL Bundle nos exportadores OTLP de traces, métricas e logs desde o Boot 4.1). Eu a havia removido por não ter confirmado; foi **restaurada**. → 10.1
- **Trilha COBOL/Mainframe:** auditada (ver o arquivo próprio e o registro de ajustes dele).

### 5. Revisão 3 — ponto de partida (linguagem × ecossistema)
Recomendação aceita: havia diferença entre *começar do zero na linguagem* e *começar do zero no ecossistema*. A trilha original cobria bem a JVM e os recursos modernos, mas não ensinava a lógica de programação nem a sintaxe básica. Foi criada a **Fase 0**: método de resolução de problemas (pseudocódigo, teste de mesa), tipos/variáveis/operadores, condicionais e laços, métodos e lambdas (introdução), arrays e coleções básicas, POO básica, exceções e depuração, mais um **Projeto 0 (ATM de console)** e um **Teste de Nivelamento** que permite a quem já programa pular direto para a Fase 1. Os exemplos de sintaxe citados foram executados em um JDK; o `IO.println`/compact source files seguem o JEP 512 (final no Java 25). O heading e a nota da Fase 2 foram ajustados para indicar que ela *aprofunda* a Fase 0.

---

## 📝 Registro de Ajustes — Revisão 4 (20/nov/2026)

1. **Fase 0 reavaliada:** está completa para entrada na linguagem Java. Cobre raciocínio algorítmico, sintaxe, tipos, controle de fluxo, métodos/recursão, arrays/coleções, POO, exceções, depuração, Git e um projeto de console com nivelamento. Não acrescentei Spring, banco de dados ou testes de framework à Fase 0: esses assuntos pertencem às fases seguintes.
2. **Baseline atualizado:** Spring Boot 4.2.0 foi lançado como GA em **19/nov/2026**, com Spring Framework 7.1; Spring Boot 4.1.3 foi publicado em **20/nov/2026**. A trilha usa Boot 4.2.0 nos exercícios novos e 4.1.3 como etapa de comparação/migração. O JDK 25.0.5.1 foi publicado em 17/nov/2026.
3. **Alinhamento de dependências:** o Boot 4.2.x alinha-se com Spring Security 7.2.x, Spring Kafka 4.2.x, Spring Batch 6.1.x, Spring AI 2.1.x e Spring Modulith 2.2.x. Use o BOM do Boot em vez de escolher versões independentes para cada projeto Spring.
4. **Correção de modelo de memória Java:** removida a simplificação de que todos os primitivos ficam na Stack e todos os wrappers/objetos necessariamente na Heap; a localização depende do contexto e das otimizações da JVM. `BigDecimal` também foi separado corretamente das classes *wrapper*.
5. **Imutabilidade:** esclarecido que `record` oferece imutabilidade superficial, não profunda; arrays, listas e objetos mutáveis referenciados exigem cópia defensiva.
6. **Exercício ATM:** o PIN é explicitamente fictício e didático; não ensina autenticação real. Também foi observado que `assert` exige `-ea`.
7. **Migração Boot 4.2:** adicionadas as alterações relevantes da release (remoção de APIs já depreciadas no Boot 4.0, depreciação do suporte a `RestTemplate`/`TestRestTemplate`, propriedades Tomcat, limites multipart no WebFlux e mudança do builder padrão Buildpacks). O roteiro pede consultar release notes e fixar builder/run image para builds reprodutíveis.

## 🧭 Radar de Versões (verificado em 20/nov/2026)

| Componente | Situação em 20/nov/2026 | Impacto na trilha |
| :--- | :--- | :--- |
| **JDK 25.0.5.1 (LTS)** | Atualização de manutenção publicada em **17/nov/2026**; Java 25 continua sendo a base LTS. | Use o último patch 25.x disponível da distribuição escolhida; mantenha Java 25 como `release` do projeto. |
| **JDK 27** (set/2026, não-LTS) | Linha de laboratório; não substitui a base LTS Java 25. Structured Concurrency segue *preview*. | Conheça mudanças, mas não mude o baseline dos exercícios para 27. |
| **Spring Boot 4.2.0** | **GA em 19/nov/2026**, baseado em Spring Framework 7.1. Java 25 está dentro da faixa suportada pela linha 4.2. | É a versão principal desta trilha. |
| **Spring Boot 4.1.3** | Patch disponibilizado em **20/nov/2026** (112 correções, melhorias de documentação e upgrades de dependências). | Use como etapa de comparação/migração; não é a versão principal do curso. |
| **Spring Security 7.2.x** | Linha alinhada ao Boot 4.2.x. | Use a versão gerenciada pelo BOM do Spring Boot; evite fixar versões manualmente. |
| **Spring Kafka 4.2.x / Apache Kafka 4.2** | Linha compatível com Boot 4.2.x; inclui a evolução dos Share Consumers. | Módulo 9.1; valide ordenação, retry e DLQ no cenário escolhido. |
| **Spring Batch 6.1.x** | GA em 19/nov/2026 e alinhado ao Boot 4.2.x. | Use no projeto de reconciliação e no Capstone. |
| **Spring AI 2.1.x** | Linha alinhada ao Boot 4.2.x e Spring Framework 7.1; 2.1.0 GA em 19/nov/2026. | Fase 13; use GA estável, não milestones/RCs. |
| **Spring Modulith 2.2.x** | Linha alinhada ao Boot 4.2.x. | Fases 8 e Capstone; confira o BOM antes de sobrescrever dependências. |

**Política desta trilha:** o baseline didático passa a ser **Java 25 + Spring Boot 4.2.0**. Como o 4.2.0 acabou de sair, fixe as versões pelo `spring-boot-starter-parent`/BOM, rode a suíte completa e acompanhe os patches 4.2.x antes de qualquer produção. O módulo 5.3 mantém uma migração prática a partir de 4.1.3, versão de manutenção publicada hoje.
---

## 📌 Visão Geral dos Módulos

- [ ] **Fase 0:** Lógica de Programação e Sintaxe Básica de Java (variáveis, operadores, condicionais, laços, métodos, estruturas de dados e POO básica)
- [ ] **Fase 1:** Fundamentos da JVM 25, Memória, Recursos do Java 25 LTS e Diagnóstico/Performance
- [ ] **Fase 2:** POO Profunda, Generics, Collections, Programação Funcional, Exceções e `java.time`
- [ ] **Fase 3:** Concorrência Moderna: Virtual Threads, Scoped Values e Structured Concurrency (preview)
- [ ] **Fase 4:** Build Tools, Modularidade e **Engenharia de Software** (SOLID/Clean Code, Design Patterns, DDD/Hexagonal, DTOs)
- [ ] **Fase 5:** Spring Framework 7.1 & Spring Boot 4.2.0 sob o Capô (IoC, AOT, Null-Safety) e Migração 3.5 → 4.x
- [ ] **Fase 6:** Persistência Corporativa: JDBC, JPA/Hibernate 7, Spring Data, SQL, Transações e Isolamento
- [ ] **Fase 7:** Design de APIs REST (DTOs, Versionamento), Clientes Resilientes (RFC 9457) e Spring Security 7.2
- [ ] **Fase 8:** Testes (JUnit 6, Mockito, Testcontainers, Spring Modulith, ArchUnit) e Estratégia de Testes de Sênior
- [ ] **Fase 9:** Mensageria (Kafka, Outbox), Sagas/CQRS, Cache e Resiliência
- [ ] **Fase 10:** Observabilidade (OpenTelemetry), SLOs/Operação e Alta Performance na JVM 25
- [ ] **Fase 11:** Entrega e Plataforma: Docker, Kubernetes, CI/CD e Cloud
- [ ] **Fase 12:** System Design, Arquitetura de Soluções e Prática de Sênior
- [ ] **Fase 13:** IA no Backend (Spring AI 2.1, RAG, MCP) e Engenharia Assistida por IA

---

# Fase 0: Lógica de Programação e Sintaxe Básica de Java (do zero absoluto)

> **Esta fase ensina a *linguagem e a lógica*, não o ecossistema.** Aqui você aprende a pensar como programador e a escrever Java básico: sintaxe, tipos, variáveis, operadores, condicionais, laços, métodos, estruturas de dados e orientação a objetos. JVM, memória, JEPs do Java 25 e Spring só começam na **Fase 1**.
>
> **Ambiente mínimo:** JDK 25, um terminal, o `jshell` (já vem com o JDK) e uma IDE (VS Code, IntelliJ IDEA ou Eclipse, com o JDK 25 configurado). Versione seus exercícios com **Git** desde o primeiro dia (commits pequenos, mensagens claras).
>
> **Já programa em outra linguagem (ex.: PHP)?** Faça o **Teste de Nivelamento** no fim da fase: se passar em todos os itens, vá direto para a Fase 1 (e faça o Projeto 0 como aquecimento de uma tarde). Se travar em algum item, volte ao módulo indicado.
>
> **Método para cada exercício:** (1) escreva o problema com suas palavras; (2) liste entradas, saídas e 3 exemplos (incluindo bordas); (3) rascunhe o algoritmo em pseudocódigo; (4) faça o **teste de mesa** à mão; (5) só então codifique; (6) teste os exemplos; (7) refatore.

### 0.1 Lógica de Programação, Algoritmos e o Primeiro Programa Java
- **Explicação Detalhada:**  
  - **O que é programar:** transformar um problema em **passos exatos** que o computador executa. Todo programa tem **entrada → processamento → saída**. *Algoritmo* é essa sequência de passos; *pseudocódigo* e *fluxogramas* (o Mermaid serve) a descrevem sem prender-se à linguagem; o **teste de mesa** simula o algoritmo à mão numa tabela (uma coluna por variável, uma linha por passo) e é a melhor ferramenta para achar erros de lógica **antes** de rodar.
  - **Três formas de executar Java (todas no JDK 25):**
    1. **`jshell`:** console interativo para experimentar expressões e comandos, sem arquivo.
    2. **Arquivo único:** `java Ola.java` compila e executa em um só passo (modo *source launcher*).
    3. **Ciclo clássico:** `javac Ola.java` gera `Ola.class` (bytecode) e `java Ola` o executa — é o que acontece "por baixo" e será aprofundado na Fase 1.
  - **Java 25 simplificado (JEP 512):** num arquivo-fonte *compacto* você escreve só `void main() { IO.println("Olá, mundo!"); }` — sem `class`, sem `public static`, sem `String[] args`, e as classes básicas de `java.base` (como `List`) já vêm importadas. A classe `java.lang.IO` oferece `print`, `println` e `readln`, **sempre com o prefixo `IO.`** (os métodos estáticos não são importados implicitamente).
  - **A forma clássica (a que você verá em todo projeto real):** `public class Ola { public static void main(String[] args) { ... } }`. Entenda cada palavra: `public` (visível a todos), `class` (molde de objetos), `static` (pertence à classe, não a um objeto), `void` (não retorna valor), `main` (ponto de entrada) e `String[] args` (argumentos da linha de comando).
  - **Entrada e saída:** `IO.println(...)` e `IO.readln("Nome: ")` (Java 25) ou `System.out.println(...)` e `Scanner(System.in)` (clássico); `System.out.printf`/`String.format` para formatar (use `Locale.of("pt", "BR")` para a vírgula decimal).
  - **Três tipos de erro:** de **compilação** (o código não compila: leia a mensagem e a linha), de **execução** (exceção — ex.: dividir por zero) e de **lógica** (roda, mas faz a coisa errada — o mais traiçoeiro).
- **Exercícios:**
  - **Fácil:** Faça o "Olá, mundo" das três formas (`jshell`, `java Ola.java` e `javac` + `java`) e, depois, nas duas sintaxes (compacta com `IO.println` e clássica com `main`); anote o que muda.
  - **Intermediário:** Escreva um programa que leia nome e ano de nascimento e imprima uma frase formatada com a idade aproximada; depois provoque de propósito um erro de compilação, um de execução e um de lógica, e classifique cada um.
  - **Difícil:** Para o problema "calcular a média de 3 notas e dizer se o aluno foi aprovado (≥ 7), está em recuperação (≥ 5) ou foi reprovado", escreva primeiro o **pseudocódigo**, um **fluxograma** em Mermaid e o **teste de mesa** com 4 casos (incluindo as fronteiras 5 e 7); só então codifique e compare o resultado com o teste de mesa.

### 0.2 Tipos, Variáveis, Operadores e Expressões
- **Explicação Detalhada:**  
  - **Variável:** nome que guarda um valor de um **tipo**. Java é *estaticamente tipado*: o tipo é fixo e checado na compilação. Declaração e atribuição: `int idade = 30;`; `var cidade = "Recife";` (inferência local — o tipo continua fixo); `final double PI = 3.14159;` (não pode ser reatribuída). Convenções: `camelCase` para variáveis e métodos, `PascalCase` para classes e `MAIUSCULAS_COM_UNDERSCORE` para constantes.
  - **Tipos primitivos:** inteiros (`byte`, `short`, `int`, `long`), decimais (`float`, `double`), `char` e `boolean`. `String` **não** é primitivo (é uma classe, por isso começa com maiúscula). Detalhes de memória e *wrappers* ficam para o módulo 1.2.
  - **Armadilhas que todo iniciante encontra:** **divisão inteira** (`7 / 2` dá `3`, não `3.5`); **estouro silencioso** de inteiros (`Integer.MAX_VALUE + 1` vira um número negativo); **conversão de tipos** (*widening* automático `int → double`; *narrowing* exige *cast* explícito, como `(int) 3.9`, e perde a parte decimal); `double` é impreciso para dinheiro (`0.1 + 0.2`) — por ora use **centavos em `int`/`long`**, e `BigDecimal` a partir da Fase 1.
  - **Operadores:** aritméticos (`+ - * / %`), de atribuição (`=`, `+=`, `++`), relacionais (`== != < > <= >=`), lógicos (`&& || !`, com **curto-circuito**) e ternário (`cond ? a : b`); precedência e uso de parênteses.
  - **Strings no básico:** concatenação, `length()`, `charAt()`, `substring()`, `toUpperCase()`, `contains()`, `split()`, `strip()`, `equals()` (**compare com `equals`, nunca com `==`**), *text blocks* (`"""`) e `String.format`. Strings são **imutáveis**: cada "alteração" cria uma nova.
  - **Matemática:** `Math.abs`, `pow`, `sqrt`, `max`, `min`, `round`, `floorMod`.
- **Exercícios:**
  - **Fácil:** Converta temperaturas entre °C e °F e calcule o IMC a partir de peso e altura lidos do teclado, imprimindo o resultado com duas casas decimais.
  - **Intermediário:** Faça uma calculadora de duas operações que leia dois números e o operador, tratando a divisão por zero com uma mensagem amigável. Em outro arquivo, **demonstre** a divisão inteira, o estouro de `int` e a perda de dados num *cast*, explicando cada resultado.
  - **Difícil:** Construa um **caixa de troco**: dado um valor em centavos (`int`), calcule o menor número de notas/moedas (R$ 100, 50, 20, 10, 5, 2, 1 e 50, 25, 10, 5, 1 centavos) usando apenas `/` e `%`. Prove, com 5 casos de teste (incluindo 0 e 99999), que nunca usou `double`.

### 0.3 Controle de Fluxo: Condicionais e Laços
- **Explicação Detalhada:**  
  - **Condicionais:** `if / else if / else`; `switch` clássico (com `break` — esquecê-lo causa *fall-through*) e a **`switch` expression** moderna (`case 1, 7 -> "fim de semana";`), que devolve valor e não tem *fall-through*. Combine condições com `&&`, `||` e `!`.
  - **Laços:** `while` (testa antes), `do-while` (executa ao menos uma vez), `for` (contador explícito) e `for-each` (percorre coleções; módulo 0.5); `break` (sai do laço) e `continue` (pula para a próxima volta). Todo laço precisa de uma **condição de parada** que de fato se torne falsa.
  - **Padrões de lógica que se repetem:** **contador** (quantos?), **acumulador** (soma), **flag** (booleano que "lembra" algo), **sentinela** (valor que encerra a leitura), **maior/menor**, **busca linear** e **laços aninhados**.
  - **Erros clássicos:** *off-by-one* (`<` vs `<=`), `=` no lugar de `==`, ponto e vírgula logo após o `if`/`for`, laço infinito e alterar sem querer a variável de controle no corpo do laço.
  - **Algoritmos para treinar o raciocínio:** soma e média, maior/menor, FizzBuzz, fatorial, Fibonacci, números primos e MDC (algoritmo de Euclides).
- **Exercícios:**
  - **Fácil:** FizzBuzz de 1 a 100 e uma tabuada completa (1 a 10) com laços aninhados e saída alinhada.
  - **Intermediário:** Liste os primos até N e calcule o MDC de dois números com Euclides; para um dos dois, faça o **teste de mesa** completo e compare com a execução.
  - **Difícil:** Implemente um validador de CPF (somente os dígitos verificadores, com laços e `%`, sem regex) e o jogo "Adivinhe o número" (número sorteado, dicas "maior/menor", limite de tentativas e opção de jogar de novo).

### 0.4 Métodos (Funções), Escopo, Recursão e Introdução a Lambdas
- **Explicação Detalhada:**  
  - **Método** é um bloco de código com nome, **parâmetros** e **retorno**: `static int somar(int a, int b) { return a + b; }`. `void` significa que não devolve nada. Dividir um problema em métodos pequenos, com nomes que dizem o que fazem, é a primeira técnica de código limpo (cada método, uma responsabilidade).
  - **Sobrecarga (*overloading*):** vários métodos com o mesmo nome e **parâmetros diferentes** (`area(double raio)`, `area(double base, double altura)`). **Varargs:** `int soma(int... valores)`.
  - **Escopo:** uma variável só existe no bloco `{ }` em que foi declarada; variáveis locais não "vazam" para outros métodos.
  - **Passagem de argumentos:** Java passa **sempre por valor**. Para objetos, o que se copia é o valor da *referência* — por isso um método pode alterar o conteúdo de um array recebido, mas não trocar a variável do chamador.
  - **Recursão:** um método que chama a si mesmo, com **caso base** e **passo recursivo** (fatorial, Fibonacci, busca binária). Cada chamada ocupa a pilha: recursão sem caso base, ou muito profunda, gera `StackOverflowError`.
  - **Funções como valores (introdução):** *lambdas* (`x -> x * 2`), **interfaces funcionais** (`Function`, `Predicate`, `Consumer`, `Supplier`) e **referências a métodos** (`String::length`) — o suficiente para ler código moderno; o aprofundamento (Streams) está no módulo 2.3.
  - **Primeiros testes sem framework:** funções pequenas de verificação (`verificar(esperado, obtido)`) e `assert` (execute com `java -ea`); o JUnit entra na Fase 8.
- **Exercícios:**
  - **Fácil:** Escreva os métodos `ehPar`, `maiorDeTres` e `celsiusParaFahrenheit`, cada um chamado em `main` com 3 casos de verificação.
  - **Intermediário:** Pegue um programa monolítico (um `main` de ~80 linhas escrito por você) e refatore-o em métodos coesos; adicione sobrecarga em `area(...)` para círculo, retângulo e triângulo. Em seguida, use `Predicate<Integer>` e `Function<Integer, Integer>` (com lambdas e com referência a método) para filtrar os pares de uma lista e dobrar seus valores.
  - **Difícil:** Implemente Torres de Hanói e a busca binária de forma **recursiva** e **iterativa**; provoque um `StackOverflowError` de propósito, meça (aproximadamente) a profundidade máxima e explique por que a versão iterativa não sofre disso.

### 0.5 Arrays, Strings e Coleções Básicas (`List`, `Set`, `Map`)
- **Explicação Detalhada:**  
  - **Array:** sequência de tamanho **fixo** de elementos do mesmo tipo (`int[] notas = new int[5];` ou `{7, 8, 9}`). O índice começa em **0**; ir além gera `ArrayIndexOutOfBoundsException`; `length` (sem parênteses) dá o tamanho. Utilitários: `Arrays.toString`, `sort`, `fill`, `copyOf`, `equals`. **Matriz** = array de arrays (`int[][]`).
  - **`String` × `StringBuilder`:** use `StringBuilder` para montar texto em laços (evita criar milhares de strings).
  - **Coleções (tamanho dinâmico):** `List<E>`/`ArrayList` (ordem de inserção, acesso por índice, aceita repetidos), `Set<E>`/`HashSet` (**sem duplicados**; sem ordem garantida) e `Map<K, V>`/`HashMap` (associa **chave → valor**: `put`, `get`, `containsKey`, `getOrDefault`, `merge`). Para manter ordem: `LinkedHashMap` (inserção) e `TreeMap` (ordenada). Coleções imutáveis: `List.of(...)`, `Map.of(...)`.
  - **Generics em uso:** `List<String>` impede inserir um `int` por engano; tipos primitivos viram *wrappers* (`List<Integer>`) por *autoboxing* (módulo 1.2).
  - **Percorrer e ordenar:** `for-each`; `list.sort(...)`/`Collections.sort`. Como escolher: acesso por posição → `List`; unicidade → `Set`; busca por chave → `Map`. Os bastidores (complexidade, *buckets* do `HashMap`) estão no módulo 2.3.
- **Exercícios:**
  - **Fácil:** Leia 10 inteiros em um array e mostre soma, média, maior, menor e o array ordenado.
  - **Intermediário:** Conte a frequência das palavras de um texto com `HashMap` (`merge`) e imprima as 5 mais frequentes em ordem decrescente.
  - **Difícil:** Implemente o **Jogo da Velha** com matriz 3×3 para dois jogadores no console: validação de jogada, detecção de vencedor/empate e opção de nova partida.

### 0.6 Orientação a Objetos Básica: Classes, Encapsulamento, Herança e Interfaces
- **Explicação Detalhada:**  
  - **Classe e objeto:** a **classe** é o molde (atributos + métodos); o **objeto** é uma instância criada com `new`. Os atributos guardam o **estado**; os métodos definem o **comportamento**. **Construtores** inicializam o objeto; `this` refere-se ao objeto atual.
  - **Encapsulamento:** atributos `private`, acessados por métodos que **protegem as regras** (um `sacar` que valida o saldo é melhor que um `setSaldo` livre). Modificadores: `public`, `private`, `protected` e *package-private*. `static` pertence à classe; sem `static`, o membro pertence a cada objeto.
  - **Herança e polimorfismo:** `extends` reutiliza e especializa; `@Override` redefine o comportamento; **polimorfismo** = o método executado depende do **tipo real** do objeto, não do tipo da variável (`Funcionario f = new Gerente();`). Prefira **composição** à herança quando a relação não for "é um".
  - **Abstração:** **classe abstrata** (modelo parcial, não instanciável) e **interface** (contrato de tipo/comportamento; pode declarar métodos abstratos, `default`, `static` e `private`; uma classe pode implementar várias).
  - **Peças do dia a dia:** `toString()`, **`enum`** (conjunto fixo de valores, como um status), `record` (classe de dados concisa — aprofundado no módulo 1.3) e `null`, com o temido `NullPointerException`.
  - **Pacotes e organização:** `package`/`import`; uma classe pública por arquivo; nomes de pacote em minúsculas. O contrato `equals`/`hashCode` é aprofundado no módulo 2.1.
- **Exercícios:**
  - **Fácil:** Modele `ContaBancaria` (titular, saldo em centavos) com construtor, `depositar`, `sacar` (rejeitando valor inválido ou saldo insuficiente) e `toString`, sem expor o saldo para alteração direta.
  - **Intermediário:** Crie a hierarquia `Funcionario` (abstrata) → `Gerente` e `Desenvolvedor`, com `calcularSalario()` polimórfico, e uma `interface Bonificavel` implementada só por quem tem bônus; percorra uma lista de `Funcionario` e imprima os salários.
  - **Difícil:** Construa o mini-sistema **Biblioteca** (livros, usuários, empréstimos) no console: classes com encapsulamento, `enum StatusEmprestimo`, regras de negócio (limite de 3 empréstimos, bloqueio por atraso) e um diagrama de classes em Mermaid; sem frameworks e sem banco de dados.

### 0.7 Exceções, Depuração e Hábitos de Engenharia Desde o Início
- **Explicação Detalhada:**  
  - **Exceções no básico:** `try / catch / finally`, `throw` e `throws`; exceções *checked* (o compilador obriga a tratar, ex.: `IOException`) vs *unchecked* (`RuntimeException`, ex.: `NullPointerException`); **nunca** deixe um `catch` vazio; `try-with-resources` para fechar arquivos. O desenho de exceções de domínio é aprofundado no módulo 2.4.
  - **Ler um *stack trace*:** a primeira linha traz o **tipo e a mensagem**; as seguintes mostram a **pilha de chamadas** (a primeira linha do *seu* código é o melhor ponto de partida); `Caused by:` revela a causa original.
  - **Depuração:** `println` é um começo, mas o **debugger da IDE** (breakpoints, *step over/into*, *watch*) mostra o estado real; combine com o teste de mesa.
  - **Validar entradas:** nunca confie no usuário (tipo errado, vazio, negativo); falhe cedo e com mensagem clara.
  - **Hábitos de engenharia desde o dia 1:** **Git** (commits pequenos), nomes que revelam intenção, formatação consistente, comentários que explicam o *porquê* e um **README** curto em cada projeto.
- **Exercícios:**
  - **Fácil:** Transforme a calculadora do módulo 0.2 em uma versão **robusta**, que trata `InputMismatchException`/`NumberFormatException` e `ArithmeticException` sem encerrar o programa.
  - **Intermediário:** Receba um programa com **5 bugs plantados** (*off-by-one*, `==` em strings, divisão inteira, laço infinito e `NullPointerException`); encontre cada um com o debugger, corrija e documente causa, sintoma e correção.
  - **Difícil:** Leia um CSV simples de transações (`Files.readAllLines`), valide cada linha (campos faltando, valor inválido, data inexistente), conte válidas/inválidas e gere um relatório de rejeições com número da linha e motivo — sem interromper o processamento por causa de uma linha ruim.

---

# 🚀 Projeto Prático 0 — Caixa Eletrônico (ATM) de Console
> **Desafio:** um programa de console que simule um caixa eletrônico.
> - Menu (saldo, depósito, saque, extrato, sair) e **PIN fictício em memória** com 3 tentativas. É exercício de fluxo/estado, não autenticação segura: não use PIN hardcoded ou armazenado em texto puro em aplicações reais.
> - Classes `Conta`, `Cliente` e `Transacao` (POO básica), com `List<Transacao>` para o extrato e `Map<String, Conta>` para localizar contas.
> - Saque entregue em **notas** (algoritmo do módulo 0.2); valores sempre em **centavos (`long`)**.
> - Validação de todas as entradas, exceções tratadas e mensagens claras; nenhum `double` para dinheiro.
> - Versionado no Git (≥ 10 commits significativos), com README e verificações simples (`assert` ou métodos de checagem; lembre que `assert` Java precisa de `-ea` para ser habilitado).

## ✅ Teste de Nivelamento / Critérios de Saída da Fase 0
Você pode seguir para a Fase 1 quando, **sem consultar**, conseguir:
1. Explicar `int` vs `double`, a divisão inteira e o estouro de `int`, com exemplos.
2. Escrever FizzBuzz e um laço com acumulador e contador.
3. Escrever um método com sobrecarga e um método recursivo com caso base.
4. Usar `ArrayList` e `HashMap` para contar frequências.
5. Modelar uma classe com encapsulamento e explicar polimorfismo com um exemplo de herança e outro de interface.
6. Ler um *stack trace* e achar a linha do seu código.
7. Usar o debugger (breakpoint + *step over*) para inspecionar uma variável.
8. Rodar um programa das três formas (`jshell`, `java Arquivo.java`, `javac` + `java`).

---

# Fase 1: Fundamentos da JVM 25, Gerenciamento de Memória, Java 25 LTS e Diagnóstico

### 1.1 Arquitetura da JVM 25, Compact Object Headers, AOT Cache e Garbage Collection
- **Explicação Detalhada:**  
  Diferente do PHP que reinicia o estado a cada requisição HTTP, uma aplicação Java roda continuamente dentro da **JVM (Java Virtual Machine)**.
  - **Compilação em Duas Etapas e AOT Cache (JEPs 514 & 515):** O compilador (`javac`) transforma arquivos `.java` em `.class` (**Bytecode**, versão major 69 no Java 25). Em tempo de execução, o *ClassLoader* carrega esses bytecodes, o interpretador os executa e o **JIT (Just-In-Time Compiler - C1/C2)** compila trechos quentes (*hotspots*) diretamente em código de máquina nativo. No Java 25, o **Ahead-of-Time (AOT) Cache** permite gravar em um único comando o estado de classes carregadas e vinculadas durante um treino, reduzindo drasticamente o tempo de startup e o aquecimento (warmup) da aplicação. *Regra de ouro:* o cache só vale para o **mesmo JDK e o mesmo classpath** do treino — gere-o no *build* da imagem, não em runtime.
  - **Áreas de Memória e Compact Object Headers (JEP 519):**
    - **Stack (Pilha):** Exclusiva por *thread*. Armazena chamadas de métodos (*stack frames*), variáveis locais primitivas e referências para objetos.
    - **Heap e Compact Object Headers:** Área compartilhada entre todas as *threads* onde os objetos reais são alocados. No Java 25, a ativação de `-XX:+UseCompactObjectHeaders` (JEP 519) reduz o cabeçalho de metadados de cada objeto Java de 12–16 bytes para **8 bytes** (64 bits), tipicamente economizando de 10% a 20% (ou mais, conforme o perfil de alocação) de memória Heap e aumentando a densidade no cache da CPU. *No Java 25 é opt-in;* a partir do JDK 27 (JEP 534) passa a ser o padrão — **meça com o seu workload**.
    - **Metaspace:** Memória nativa fora da Heap que armazena metadados das classes.
  - **Garbage Collectors (GC) Modernos:** **G1GC** (padrão equilibrado; no JDK 27 passa a ser o padrão em todos os ambientes — JEP 523), **ZGC** (somente geracional desde o JDK 24) e **Generational Shenandoah (JEP 521 — finalizado no Java 25; a disponibilidade depende da distribuição do JDK)**, projetados para realizar coleta concorrente com pausas *Stop-The-World* sub-milissegundo.
- **Exercícios:**
  - **Fácil:** Crie um programa Java 25 via terminal utilizando **Compact Source Files e Instance Main Methods (JEP 512)** — sem declaração explícita de `public class` ou `static void main(String[] args)`, usando a nova classe `java.lang.IO` (`IO.println()`) — que inspecione as propriedades de memória da JVM (`Runtime.getRuntime()`) e processadores disponíveis.
  - **Intermediário:** Escreva um programa que aloque $10.000.000$ de pequenos objetos em uma estrutura na Heap e compare o consumo real de memória e tempo de execução rodando com as flags padrão versus `-XX:+UseCompactObjectHeaders` (JEP 519) e `-XX:+UseShenandoahGC -XX:ShenandoahGCMode=generational` (JEP 521). Comprove com **JOL (Java Object Layout)**, `-Xlog:gc*` e JFR — não com "achismo".
  - **Difícil:** Utilize o novo comando ergonômico de **AOT Cache do Java 25 (JEP 514)** (`java -XX:AOTCacheOutput=app.aot ...`) para treinar e empacotar o cache AOT de uma aplicação de inicialização pesada, medindo o *cold-start* **em várias execuções (mediana e desvio)** e inspecionando eventos de execução com o **JDK Flight Recorder Method Timing & Tracing (JEP 520)**.

### 1.2 Tipos Primitivos vs Wrappers, String Pool e Imutabilidade
- **Explicação Detalhada:**  
  Java possui 8 tipos primitivos (`byte`, `short`, `int`, `long`, `float`, `double`, `boolean`, `char`): eles representam valores e não aceitam `null`. **Não assuma que todo primitivo fica fisicamente na Stack**: uma variável local é tratada no frame do método pela semântica da JVM, campos de instância ficam associados ao objeto, campos `static` à classe e elementos primitivos de arrays ao próprio array; o JIT ainda pode otimizar armazenamento. As classes *wrapper* (`Integer`, `Long`, `Double` etc.) são objetos de referência — não confunda `BigDecimal` com wrapper: ele é uma classe numérica de precisão arbitrária.
  - **Atenção Financeira:** Nunca utilize `float` ou `double` para valores monetários devido à imprecisão de ponto flutuante binário (IEEE 754). Utilize sempre `java.math.BigDecimal` com escala e `RoundingMode` explícitos. Construa-o a partir de `String` (nunca de `double`) e compare com `compareTo` — `equals` considera a escala (`2.0` ≠ `2.00`).
  - **String Pool & StringBuilder:** `String` é imutável em Java; literais residem no *String Constant Pool*. Para concatenações dinâmicas em loops, utilize `StringBuilder`.
- **Exercícios:**
  - **Fácil:** Escreva uma classe que demonstre a diferença prática entre comparação de referência de memória (`==`) e comparação de igualdade lógica (`.equals()`) usando `Integer` (dentro e fora do cache `-128` a `127`) e `String` (literal vs `new String()`).
  - **Intermediário:** Implemente um benchmark **com JMH** (e não com `System.nanoTime()` manual, que o JIT distorce — veja o módulo 1.4) comparando o tempo e a alocação de Heap ao concatenar $100.000$ strings usando operador `+`, `StringBuffer` e `StringBuilder`.
  - **Difícil:** Crie uma classe de domínio financeiro estritamente imutável utilizando **Flexible Constructor Bodies (JEP 513 — finalizado no Java 25)**, realizando validações de regras de negócio e normalização de campos *antes* da chamada explícita a `super()` ou `this()`, além de cópia defensiva (`List.copyOf()`) para coleções internas.

### 1.3 Recursos Expressivos do Java 25 LTS
- **Explicação Detalhada:**  
  O Java 25 consolida recursos modernos que tornam o código conciso, seguro e expressivo:
  - **Records (`record`):** Portadores de dados com componentes finais e métodos gerados (`equals()`, `hashCode()`, `toString()` e acessores). A imutabilidade é **superficial**: se um componente referencia uma lista ou objeto mutável, esse conteúdo ainda pode mudar; use cópias defensivas e componentes imutáveis quando precisar de imutabilidade profunda. Ideais como *Value Objects* e *DTOs* (veja o módulo 4.5).
  - **Sealed Classes (`sealed` / `permits`):** Hierarquias fechadas de domínio verificadas exaustivamente pelo compilador.
  - **Module Import Declarations (JEP 511 — finalizado no Java 25):** Permite importar todos os pacotes exportados por um módulo inteiro com `import module java.base;` ou `import module java.sql;`, reduzindo dezenas de linhas de imports repetitivos.
  - **Pattern Matching & Record Patterns:** Desconstrução aninhada de `Records` dentro de expressões `switch` sem necessidade de casts manuais.
  - **Finalizados em versões anteriores (domine também):** *Sequenced Collections* (Java 21: `getFirst()`, `getLast()`, `reversed()`), *pattern matching para `switch`* (21), *Virtual Threads* (21), **variáveis e padrões sem nome `_`** (Java 22) e *Stream Gatherers* (24).
  - **Key Derivation Function API (JEP 510 — finalizado no Java 25):** API padrão `javax.crypto.KDF` para derivação de chaves sem bibliotecas externas. O JDK 25 já traz implementação de **HKDF** (`HKDF-SHA256/384/512`); outros algoritmos (ex.: **Argon2**) dependem de *providers* que implementem a API.
- **Exercícios:**
  - **Fácil:** Crie um `record` chamado `TransacaoPix` com validação no construtor compacto (*compact constructor*) e utilize `import module java.base;` (JEP 511) para simplificar o arquivo.
  - **Intermediário:** Modele uma hierarquia fechada usando `sealed interface EventoFinanceiro permits PixEnviado, TedAgendada, BoletoLiquidado` (com implementações em `record`) e processe-a usando `switch` expression exaustivo com **Record Patterns** aninhados.
  - **Difícil:** Implemente um serviço criptográfico utilizando a nova **Key Derivation Function API (`KDF.getInstance("HKDF-SHA256")` — JEP 510)** do Java 25 para derivar chaves de sessão distintas a partir de uma chave mestra e um salt único por transação (HKDF é o algoritmo embutido no JDK 25).

### 1.4 Performance Engineering e Diagnóstico em Produção (JMH, JFR, Dumps)
- **Explicação Detalhada:**  
  Um sênior não "acha" que algo está lento: **mede, isola e prova**.
  - **Microbenchmarks com JMH:** o JIT elimina código morto, faz *constant folding* e *inlining*; benchmarks escritos com `System.nanoTime()` quase sempre mentem. Use JMH (`@Benchmark`, `@Warmup`, `@Fork`, `Blackhole`) e interprete média, erro e percentis.
  - **Kit de diagnóstico:** `jcmd` (`Thread.print`; `Thread.dump_to_file -format=json`, que inclui Virtual Threads; `GC.heap_dump`; `JFR.start`), logs de GC unificados (`-Xlog:gc*`), **JFR** (GC, alocação, locks, I/O) e análise de *heap dumps* com Eclipse MAT (*dominator tree*, *leak suspects*).
  - **JVM em container:** a JVM respeita limites de cgroup; prefira `-XX:MaxRAMPercentage` a um `-Xmx` fixo e lembre que *Metaspace*, *thread stacks* e *direct buffers* ficam **fora** do Heap.
  - **Metodologia:** hipótese → medição → **uma** mudança → nova medição. Registre antes/depois.
- **Exercícios:**
  - **Fácil:** Escreva um benchmark JMH comparando duas implementações de um mesmo cálculo (ex.: `for` clássico vs Stream vs `Gatherers`) e explique por que o resultado muda com e sem *warmup*.
  - **Intermediário:** Provoque um **vazamento de memória** (ex.: `static Map` crescendo, listener não removido), capture um *heap dump* e use o Eclipse MAT para apontar a raiz do vazamento; corrija e comprove com `-Xlog:gc*`.
  - **Difícil:** Simule uma regressão de latência sob carga (ex.: contenção de lock + pausas de GC), identifique a causa com **JFR (JEP 520 Method Timing)** e logs de GC, corrija e documente a investigação como um mini-*postmortem* (sintoma, hipótese, evidência, correção, prevenção).

---

# Fase 2: POO Profunda, Generics, Collections, Programação Funcional, Exceções e `java.time`

> **Nota:** a POO básica (classes, herança, polimorfismo, interfaces), as coleções básicas, as lambdas e o tratamento básico de exceções estão na **Fase 0**; aqui você aprofunda contratos de objetos, *generics*, os bastidores das coleções, programação funcional e o design de exceções e de tempo.

### 2.1 Contrato `equals()` e `hashCode()`, `Comparable` e `Comparator`
- **Explicação Detalhada:**  
  Estruturas como `HashMap`, `HashSet` e `ConcurrentHashMap` dependem do contrato matemático: se `a.equals(b)` é `true`, então `a.hashCode() == b.hashCode()` **deve** ser `true`. Quebrar esse contrato usando atributos mutáveis no cálculo de hash faz com que objetos se tornem ilocalizáveis em coleções hash.
- **Exercícios:**
  - **Fácil:** Crie uma classe `ContaBancaria` implementando `Objects.equals()`, `Objects.hash()` e `Comparable<ContaBancaria>`.
  - **Intermediário:** Provoque a perda de um objeto dentro de um `HashSet` alterando um campo mutável usado no `hashCode()` e depois corrija o design tornando a identidade imutável.
  - **Difícil:** Construa uma cadeia complexa de ordenação com `Comparator.comparing(...).thenComparing(...)` e `Comparator.nullsLast(...)` para priorizar lotes de liquidação financeira por criticidade, valor decrescente e data de vencimento.

### 2.2 Generics Avançados e Wildcards (Regra PECS)
- **Explicação Detalhada:**  
  Generics garantem segurança de tipos em compilação (*Type Erasure* em runtime). Como coleções genéricas são invariantes, aplicamos **PECS (Producer Extends, Consumer Super)**:
  - `? extends T`: Covariância para leitura (Produtor).
  - `? super T`: Contravariância para escrita (Consumidor).
- **Exercícios:**
  - **Fácil:** Crie uma estrutura funcional `Result<T, E>` (Sealed Interface com `record Ok<T, E>(T value)` e `record Err<T, E>(E error)`) para modelar falhas de negócio sem exceções de controle de fluxo.
  - **Intermediário:** Escreva um copiador genérico de lotes seguindo rigorosamente `Collection<? extends T> origem, Collection<? super T> destino`.
  - **Difícil:** Implemente um barramento de eventos em memória (*Typed Event Bus*) usando `Class<T>` como chave e listas de handlers genéricos (`Consumer<T>`), sem nenhum warning de *unchecked cast*.

### 2.3 Collections Framework Internals, Streams API e Gatherers
- **Explicação Detalhada:**  
  - Conhecimento de complexidade: `ArrayList` ($O(1)$ acesso por índice), `HashMap` (buckets que evoluem de lista ligada para Árvore Rubro-Negra ao atingir 8 colisões **e** tabela com ao menos 64 posições — antes disso a tabela apenas é redimensionada), `ConcurrentHashMap` (lock granular por bucket + CAS).
  - **Streams API & Stream Gatherers (JEP 485 — finalizado no Java 24):** Além das operações intermediárias clássicas (`filter`, `map`, `flatMap`), o Java moderno inclui **Stream Gatherers** (`stream.gather(Gatherers.windowFixed(3))`, `Gatherers.fold(...)`, `Gatherers.scan(...)`), permitindo operações intermediárias customizadas e com estado (como janelas deslizantes e médias móveis) dentro de pipelines Stream. `Gatherers.mapConcurrent(...)` executa o mapeamento de forma concorrente, com limite, sobre Virtual Threads.
  - **Boas práticas:** Streams não são sempre mais rápidos nem mais legíveis que um `for`; evite efeitos colaterais dentro de pipelines e não use `parallelStream()` sem medir.
- **Exercícios:**
  - **Fácil:** Processe uma lista de pedidos utilizando Streams (`filter`, `flatMap`, `groupingBy` e `Collectors.reducing` com `BigDecimal`).
  - **Intermediário:** Utilize **Stream Gatherers** (`Gatherers.windowSliding()` e `Gatherers.windowFixed()`) para detectar anomalias em uma sequência contínua de transações (ex: 3 transações seguidas acima de R$ 5.000,00 em uma janela deslizante).
  - **Difícil:** Implemente do zero um cache **LRU (Least Recently Used)** com complexidade $O(1)$ para `get` e `put`, thread-safe e com suporte a expiração por tempo (TTL).

### 2.4 Design de Exceções, `java.time` e I/O Moderno (NIO.2)
- **Explicação Detalhada:**  
  Os erros mais caros em produção costumam vir de **tempo**, **erro mal tratado** e **I/O** — não de algoritmos.
  - **Exceções:** *checked* vs *unchecked*; traduza exceções de infraestrutura em exceções de domínio **nas fronteiras**; nunca engula exceção (`catch` vazio); preserve a *cause*; não use exceção para fluxo normal (veja `Result<T, E>` em 2.2); mensagens sem dados sensíveis (LGPD); `try-with-resources` para tudo que fecha.
  - **`java.time`:** `Instant` (ponto na linha do tempo — use para persistir e auditar), `LocalDate` (data civil, ex.: vencimento de boleto), `ZonedDateTime`/`OffsetDateTime` (quando o fuso importa), `Duration` vs `Period`. **Injete `java.time.Clock`** para tornar o código testável (nada de `LocalDate.now()` espalhado). Cuidado com fuso (`America/Sao_Paulo`) e com virada de dia/mês em cálculos de prazo e juros.
  - **`Optional`:** apenas como tipo de **retorno**; nunca em campos, parâmetros ou DTOs.
  - **I/O:** `Files`/`Path` (NIO.2), `Files.lines()` dentro de `try-with-resources`, charset explícito (`StandardCharsets.UTF_8`).
- **Exercícios:**
  - **Fácil:** Crie uma hierarquia de exceções de domínio (`SaldoInsuficienteException`, `ContaBloqueadaException`) com código de erro estável e traduza uma exceção de infraestrutura na fronteira, preservando a *cause*.
  - **Intermediário:** Implemente uma `CalculadoraDeVencimento` (dias úteis + feriados) que receba um `Clock` injetado; teste viradas de mês/ano e fusos diferentes usando `Clock.fixed`.
  - **Difícil:** Construa um *parser* resiliente de arquivo de remessa: linhas inválidas vão para um arquivo de rejeições com o motivo, sem abortar o lote, usando `Result<T, E>`, `Files.lines()` e `Clock` injetado para validar datas.

---

# Fase 3: Concorrência Moderna: Virtual Threads, Scoped Values e Structured Concurrency

### 3.1 Java Memory Model (JMM), Locks e Instruções CAS
- **Explicação Detalhada:**  
  - `volatile`: Garante visibilidade entre threads na memória principal, mas não atomicidade.
  - `ReentrantLock`: Exclusão mútua com suporte a `tryLock(timeout)` e múltiplas `Condition`.
  - `AtomicInteger` / `AtomicReference`: Operações *lock-free* via instruções de hardware **CAS (Compare-And-Swap)**.
- **Exercícios:**
  - **Fácil:** Demonstre uma *race condition* com incremento concorrente em `int` comum e corrija utilizando `AtomicLong` / `LongAdder`.
  - **Intermediário:** Provoque um **Deadlock** clássico entre duas threads disputando locks de duas contas bancárias e resolva aplicando ordenação determinística de IDs de lock.
  - **Difícil:** Implemente um *Bounded Blocking Buffer* (Produtor-Consumidor) do zero usando `ReentrantLock` e variáveis `Condition` (`notFull`, `notEmpty`).

### 3.2 Virtual Threads, Scoped Values (JEP 506) e Structured Concurrency (preview)
- **Explicação Detalhada:**  
  - **Virtual Threads:** Threads leves gerenciadas pela JVM montadas sobre *Carrier Threads* do SO. Quando bloqueiam em I/O (rede, JDBC, HTTP), são desmontadas instantaneamente sem bloquear a thread do sistema operacional.
    - **Boas práticas e armadilhas:** **não** faça pool de Virtual Threads (crie uma por tarefa); limite a concorrência com `Semaphore` (o gargalo passa a ser o recurso externo: pool JDBC, API de terceiros); desde o JDK 24 (JEP 491) `synchronized` não "pina" mais a *carrier thread*, mas o *pinning* ainda ocorre em chamadas nativas/FFM — investigue com JFR (`jdk.VirtualThreadPinned`). No Spring Boot: `spring.threads.virtual.enabled=true`.
    - **Virtual Threads vs Reactive:** com MVC + Virtual Threads o código bloqueante escala bem; WebFlux/Reactor continua indicado para *streaming*, *backpressure* e pipelines assíncronos de ponta a ponta.
  - **Scoped Values (JEP 506 — finalizado no Java 25):** Substituto moderno, imutável e de altíssima performance para boa parte dos usos do antigo `ThreadLocal`. Permite compartilhar dados imutáveis (como `CorrelationId`, `TenantId` ou usuário autenticado) com os métodos chamados dentro de um escopo lexical delimitado (`ScopedValue.where(TENANT, "banco-a").run(...)`) e com as subtarefas criadas por `StructuredTaskScope` (herança automática), sendo limpo ao sair do escopo e evitando vazamentos de memória em pools de threads. **Atenção:** threads de `ExecutorService` comuns **não** herdam o valor, e o ecossistema Spring (`SecurityContextHolder`, MDC, `Observation`) ainda se apoia em `ThreadLocal` — ao atravessar executores, propague o contexto explicitamente (Micrometer Context Propagation).
  - **Structured Concurrency (JEP 505 — *preview* no Java 25; segue em preview no JDK 27, JEP 533):** (`StructuredTaskScope.open()`) trata múltiplas subtarefas concorrentes como uma única unidade de trabalho atômica; se uma falhar, as demais são canceladas automaticamente. A API **ainda muda entre versões** e exige `--enable-preview`: use em experimentos e serviços internos, isole atrás de uma interface própria e não a trate como pré-requisito de produção.
- **Exercícios:**
  - **Fácil:** Execute $50.000$ tarefas simulando chamadas de rede bloqueantes utilizando `Executors.newVirtualThreadPerTaskExecutor()` e limite o acesso simultâneo a um recurso externo usando `Semaphore`.
  - **Intermediário:** Substitua o uso legado de `ThreadLocal` por **Scoped Values (`ScopedValue<ContextoRequisicao>` — JEP 506)** propagando `traceId` e `tenantId` através de múltiplas camadas de serviço e **subtarefas de `StructuredTaskScope`**. Demonstre que uma tarefa de um `ExecutorService` comum **não** enxerga o valor e implemente a propagação explícita.
  - **Difícil:** Implemente um agregador de consulta de crédito paralelo utilizando **Structured Concurrency** (`StructuredTaskScope.open()` com políticas de `Joiner`; compile e execute com `--enable-preview`) que consulte simultaneamente três birôs externos, cancelando imediatamente as chamadas pendentes assim que a política de sucesso ou falha crítica for atingida.

---

# Fase 4: Build Tools, Modularidade e Engenharia de Software em Java

### 4.1 Maven / Gradle Multi-Módulo, Qualidade de Build, Supply Chain e JPMS
- **Explicação Detalhada:**  
  - Gestão de dependências transitivas, BOM (*Bill of Materials*), `<dependencyManagement>` e isolamento físico entre módulos (`domain`, `application`, `infrastructure`).
  - **Encapsulamento forte via `module-info.java`** (`exports`, `requires`, `opens`). *Realidade de mercado:* aplicações Spring Boot rodam em *classpath mode* e o JPMS é raro em serviços corporativos. Entenda o modelo (e use-o em bibliotecas ou num `domain` puro, se fizer sentido), mas imponha fronteiras no dia a dia com **módulos Maven/Gradle + ArchUnit (módulo 8.2) + Spring Modulith (módulo 8.1)**.
  - **Qualidade como código:** Spotless (formatação), Checkstyle, SpotBugs, **Error Prone + NullAway** (null-safety em compilação), JaCoCo (cobertura como *gate*, não como meta) e Maven Enforcer (convergência de dependências).
  - **Cadeia de suprimentos (*supply chain*):** SBOM (CycloneDX), varredura de vulnerabilidades (OWASP Dependency-Check/Trivy) e atualização automática (Dependabot/Renovate). Use o BOM do Spring Boot para versões e acompanhe CVEs — foi assim que a falha do `InetAddressMatcher` na 7.1.0 (módulo 7.3) chegou aos times.
- **Exercícios:**
  - **Fácil:** Crie um projeto Maven multi-módulo onde o módulo `domain` não possui nenhuma dependência externa e exporta apenas seus pacotes públicos via `module-info.java`.
  - **Intermediário:** Resolva um conflito real de dependências transitivas inspecionando `mvn dependency:tree -Dverbose` e padronize versões via `<dependencyManagement>`.
  - **Difícil:** Configure um pipeline de build estrito no Maven com **Spotless** (formatação), **Checkstyle**, **SpotBugs**, **Error Prone + NullAway** e **JaCoCo com limite mínimo**, bloqueando o build (`mvn verify`) diante de qualquer violação ou bug estático. Gere o **SBOM CycloneDX** e falhe o build diante de uma CVE crítica.

### 4.2 SOLID, Clean Code e Refatoração Segura
- **Explicação Detalhada:**  
  Senioridade começa em código que outras pessoas conseguem **ler, mudar e testar sem medo**.
  - **SOLID aplicado (não decorado):** **SRP** (um motivo para mudar — cuidado com o "God Service"), **OCP** (extensão por polimorfismo/`sealed`, não por `if/else` infinito), **LSP** (subtipos que não quebram o contrato), **ISP** (interfaces pequenas por cliente — *ports* enxutos) e **DIP** (o domínio depende de abstrações; o Spring injeta as implementações).
  - **Clean Code:** nomes que revelam intenção; funções pequenas e coesas; *Tell, Don't Ask* e Lei de Demeter; composição sobre herança; imutabilidade; **evitar *Primitive Obsession*** (`Money`, `Cpf`, `NumeroConta` como *Value Objects* em vez de `BigDecimal`/`String` soltos); nunca retornar `null` no lugar de coleção vazia.
  - **Code smells e refatoração:** *Long Method*, *Large Class*, *Feature Envy*, *Shotgun Surgery*, *Divergent Change*, *Data Clumps*, *Primitive Obsession*. Refatore sempre **sob rede de segurança**: testes de caracterização (*characterization tests*) antes de mexer em código legado, passos pequenos (extrair método/classe, mover, introduzir parâmetro-objeto) e *Parallel Change* (expand → migrate → contract).
  - **Dívida técnica:** nomeie, meça, registre e negocie — não existe "refatorar tudo depois".
- **Exercícios:**
  - **Fácil:** Receba um `PagamentoService` de ~300 linhas (*God Service*) e escreva testes de caracterização que congelem o comportamento atual **antes** de qualquer mudança.
  - **Intermediário:** Elimine a *Primitive Obsession* extraindo `Money`, `Cpf` e `NumeroConta` como `record`s com validação no construtor compacto e operações de domínio (`Money.somar`, `Money.alocar` sem perder centavos); os testes de caracterização devem continuar verdes.
  - **Difícil:** Refatore o *God Service* em casos de uso coesos (SRP/DIP) aplicando *Parallel Change* em commits pequenos e revisáveis; entregue um relatório antes/depois (complexidade ciclomática, acoplamento, *smells* removidos).

### 4.3 Design Patterns (GoF) com Java Moderno — e quando *não* usá-los
- **Explicação Detalhada:**  
  Padrões são **vocabulário compartilhado** para problemas recorrentes, não metas. Dói duas ou três vezes → considere o padrão (*rule of three*); antes disso, YAGNI.
  - **Criacionais:** *Factory Method / Abstract Factory* (criação desacoplada do uso), *Builder* (muitos parâmetros opcionais; com `record`s prefira construtor compacto + *static factories*), *Singleton* (no Spring é o **escopo** do bean; Singleton manual com estado global é *anti-pattern*).
  - **Estruturais:** *Adapter* (base de Portas e Adaptadores), *Decorator* (acrescenta auditoria/cache/métricas sem alterar a classe), *Facade*, *Composite* e *Proxy* (base do AOP do Spring: `@Transactional`, `@Cacheable`).
  - **Comportamentais:** *Strategy* (+ injeção de `Map<Chave, Strategy>`), *Chain of Responsibility*, *Observer* (eventos de aplicação), *Template Method* (`JdbcTemplate`, `RetryTemplate`), *State* (com `sealed interface` + `switch` exaustivo), *Command* e *Specification* (regras compostas com AND/OR/NOT). O *Visitor* clássico foi, em boa parte, substituído por `sealed` + *pattern matching*.
  - **Padrões dentro do próprio Spring:** IoC/DI, Proxy (AOP), Template Method, Factory (`BeanFactory`), Observer (`ApplicationEvent`), Strategy (`PlatformTransactionManager`, `HandlerMethodArgumentResolver`). Reconhecê-los acelera a leitura do código do framework.
  - **Anti-patterns:** *God Object*, *Anemic Domain Model*, *Service Locator*, Singleton global, herança profunda e *over-engineering* (fábrica de fábrica).
- **Exercícios:**
  - **Fácil:** Refatore um serviço cheio de `if/else` de regras de tarifação aplicando o padrão **Strategy** com injeção de `Map<TipoConta, TarifaStrategy>`; depois acrescente um **Decorator** que mede/registra a execução sem alterar as estratégias.
  - **Intermediário:** Implemente uma esteira de análise antifraude usando **Chain of Responsibility** e modele o ciclo de vida do pagamento (`CRIADO → AUTORIZADO → LIQUIDADO/ESTORNADO`) com **State** via `sealed interface` e `switch` exaustivo, tornando transições inválidas difíceis ou impossíveis de expressar.
  - **Difícil:** Construa um motor de regras de elegibilidade/precificação combinando **Specification** (AND/OR/NOT), **Strategy** e **Decorator**, com testes parametrizados e um teste ArchUnit proibindo ciclos entre os pacotes de regras. Documente em um parágrafo *por que cada padrão se justifica* — e quais você decidiu **não** usar.

### 4.4 DDD (Estratégico e Tático) e Arquitetura Hexagonal / Clean Architecture
- **Explicação Detalhada:**  
  Isolamento rigoroso do domínio de negócio (entidades ricas, Value Objects, Domain Events, Portas) em relação aos detalhes de infraestrutura (Spring, Hibernate, Kafka, HTTP).
  - **DDD Estratégico:** *Linguagem Ubíqua*; ***Bounded Contexts*** (um modelo coerente por contexto); *Subdomínios* (core, suporte, genérico — o melhor time vai para o *core*); **Context Map** (*Customer/Supplier*, *Conformist*, *Shared Kernel*, *Anti-Corruption Layer*, *Open Host Service*); *Event Storming* para descobrir eventos, comandos e fronteiras.
  - **DDD Tático:** *Entities* (identidade), *Value Objects* (imutáveis, igualdade por valor — `record`), **Aggregates** (fronteira de consistência: invariantes protegidas pela raiz; referência a outros agregados **por ID**; **uma transação = um agregado**), *Domain Events*, *Domain Services*, *Repositories* (orientados ao domínio, não ao banco) e *Factories*. Evite o **modelo anêmico** (entidades só com getters/setters e toda a lógica no `Service`).
  - **Quando NÃO usar DDD tático:** CRUD sem regras relevantes. DDD custa caro — aplique-o no *core domain*.
  - **Arquiteturas:** Hexagonal (Portas e Adaptadores), Onion e Clean compartilham a mesma regra de dependência: **tudo aponta para o domínio**. Organize por *feature* (capacidade de negócio), não só por camada técnica. O **monolito modular** (Spring Modulith, módulo 8.1) é o ponto de partida recomendado antes de microsserviços (módulo 12.2).
- **Exercícios:**
  - **Fácil:** Modele o *Aggregate* `Conta` (raiz) com *Value Objects* (`Money`, `NumeroConta`), invariantes (saldo não negativo; conta encerrada não movimenta) e *Domain Events* (`ContaDebitada`), **sem nenhuma anotação de framework**.
  - **Intermediário:** Faça um *Event Storming* textual do fluxo de **liquidação de Pix** e documente os *Bounded Contexts* e o *Context Map* (em Mermaid), indicando onde entra uma ACL.
  - **Difícil:** Estruture um domínio bancário completo seguindo **Arquitetura Hexagonal** (casos de uso na camada `application`, Portas de Entrada/Saída no `domain`/`application` e Adaptadores — REST, JPA, Kafka — isolados na `infrastructure`), com adaptadores *in-memory* para testes e validação por ArchUnit (módulo 8.2).

### 4.5 DTOs, Modelos por Camada e Mapeamento
- **Explicação Detalhada:**  
  **DTO (*Data Transfer Object*)** é um objeto *sem comportamento de negócio*, criado para **transportar dados através de uma fronteira** (HTTP, fila, processo, módulo). Seu valor é **desacoplar o contrato externo do modelo interno**.
  - **Por que não expor a `@Entity` na API:** (1) vazamento de campos internos/sensíveis; (2) ***mass assignment / over-posting*** (o cliente envia `"admin": true` e o *binder* preenche); (3) `LazyInitializationException`, N+1 e recursão infinita na serialização; (4) acoplamento — renomear uma coluna quebra clientes; (5) impossibilidade de versionar o contrato independentemente do banco.
  - **Modelos por camada (use só os que se pagam):** *Request/Response DTO* (API) · *Command/Query* (entrada do caso de uso) · *Modelo de Domínio* (regras) · *Modelo de Persistência* (`@Entity`) · *Integration Event DTO* (contrato assíncrono, com schema versionado) · *Projeção/Read Model* (consultas). Em CRUD simples é aceitável reduzir camadas; o erro oposto é o "**DTO hell**" (cópias idênticas sem ganho).
  - **`record` como DTO:** imutável, conciso e compatível com Jackson e Bean Validation. **Validação de borda (`@Valid`, `@NotBlank`, `@Positive`) ≠ invariante de domínio** (que vive no construtor/agregado): valide formato na borda e regra de negócio no domínio.
  - **Mapeamento:** manual (*static factory* `from(...)` / `toCommand()`: explícito e testável), **MapStruct** (gerado em compilação, sem reflection; configure `unmappedTargetPolicy = ERROR` para o compilador acusar campo esquecido) e evite mappers por reflection (ModelMapper). Mapeie na **borda** (adaptador), nunca dentro do domínio. Para leituras, prefira **projeções** direto no repositório (`SELECT new ...` / projeção por interface) em vez de carregar a entidade inteira.
  - **Serialização (Jackson 3 no Spring Boot 4):** o `databind` passou para os pacotes `tools.jackson.*` e a configuração é feita via *builder* do `JsonMapper` (as anotações do módulo `jackson-annotations`, como `@JsonProperty` e `@JsonTypeInfo`, continuam em `com.fasterxml.jackson.annotation`; já as que vivem no *databind*, como `@JsonSerialize`, mudaram de pacote). Dinheiro como `BigDecimal` (nunca `double`) ou string; datas em ISO-8601 (`Instant`/`LocalDate`); enums e campos novos devem ser **aditivos** (leitor tolerante).
  - **Paginação:** não serialize `Page`/`PageImpl` diretamente; use `PagedModel` (ou o modo de serialização via DTO do Spring Data).
  - **Evolução de contrato:** só mudanças **aditivas** são retrocompatíveis; remover/renomear campo é *breaking change* → nova versão (módulo 7.1).
- **Exercícios:**
  - **Fácil:** Dada uma `@Entity Conta` com relacionamento `LAZY`, campo sensível (`limiteInterno`) e flag `admin`, exponha-a diretamente em um controller e **demonstre com testes** o vazamento, o *over-posting* e o `LazyInitializationException`; depois corrija com `CriarContaRequest`, `ContaResponse` e `ContaResumo` (`record`s) + Bean Validation.
  - **Intermediário:** Implemente o mapeamento Entidade ⇄ Domínio ⇄ DTO de duas formas — manual e com **MapStruct** (`unmappedTargetPolicy = ERROR`) — e escreva testes que quebrem quando um campo novo é adicionado e não mapeado. Compare legibilidade, segurança de compilação e custo de manutenção em um mini-ADR.
  - **Difícil:** Projete um contrato de eventos financeiros (`PixEnviado`, `PixLiquidado`...) como DTOs polimórficos (`sealed interface` + `@JsonTypeInfo`/`@JsonSubTypes`), com campo `schemaVersion`, e prove a **compatibilidade retroativa/prospectiva** com testes de contrato (consumidor antigo lendo evento novo e vice-versa).

---

# 🚀 Projeto Prático Sugerido 1 (Opcional)
> **Desafio:** Crie um **Motor de Processamento de Remessas Bancárias (CNAB)** em Java 25 puro.
> - Leitura preguiçosa via `Files.lines()` para processar milhões de linhas com baixo consumo de Heap.
> - Processamento concorrente com **Virtual Threads**, `Semaphore` e **Scoped Values** para rastreamento de lote.
> - Uso de **Stream Gatherers** para agrupar registros em lotes transacionais de 500 linhas e gerar o consolidado final.
> - Modele registros e lotes com **Value Objects/`record`s** (módulos 4.2 e 4.5) e isole o *parsing* do layout posicional em uma **ACL** (módulo 4.4); registre em ADR as decisões de tratamento de linha inválida.
> - Prove o ganho de desempenho com **JMH/JFR** (módulo 1.4), não com intuição.

---

# Fase 5: Spring Framework 7.1 & Spring Boot 4.2.0 sob o Capô e Migração

### 5.1 Container IoC, Beans, Escopos e Null-Safety Padronizada (JSpecify)
- **Explicação Detalhada:**  
  O **Spring Boot 4.2.0** (assentado sobre o **Spring Framework 7.1**) adota mudanças estruturais importantes:
  - **Null-Safety com JSpecify:** O Spring Framework 7 migrou suas anotações de nulidade para o padrão da indústria **JSpecify** (`@NullMarked`, `@Nullable`). *Atenção:* as anotações apenas **declaram** o contrato; a verificação estática em tempo de compilação exige uma ferramenta (**NullAway** sobre **Error Prone**, ou as inspeções da IDE). Sem isso, o `NullPointerException` continua possível.
  - **Injeção de Dependência:** Injeção obrigatória via construtor com campos `private final`. Para registro programático e compatível com AOT, o Spring 7 oferece o contrato **`BeanRegistrar`**.
  - **Ciclo de Vida e Proxies:** Instanciação → injeção de dependências → callbacks `*Aware` → `BeanPostProcessor.postProcessBeforeInitialization` → `@PostConstruct` / `afterPropertiesSet` / *init-method* → `BeanPostProcessor.postProcessAfterInitialization` (é aqui que nascem os **proxies AOP/CGLIB**) → bean pronto → `@PreDestroy` no *shutdown*.
- **Exercícios:**
  - **Fácil:** Crie uma configuração modular em Spring Boot 4.2.0 anotando o pacote com `@NullMarked` (JSpecify), **habilitando NullAway para falhar o build em violações**, utilizando injeção por construtor, `@Primary` e `@Qualifier`.
  - **Intermediário:** Demonstre o problema de injeção de um bean `prototype` dentro de um bean `singleton` e resolva utilizando `ObjectProvider<T>`.
  - **Difícil:** Crie um `BeanPostProcessor` customizado que intercepte beans anotados com uma anotação própria `@AuditarExecucao`, envolvendo-os dinamicamente com um proxy que registra argumentos, retorno e latência de execução.

### 5.2 Spring Boot 4.2.0 Internals: Auto-Configuration, Properties e AOT
- **Explicação Detalhada:**  
  - Autoconfiguração condicional via `META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports` e anotações `@ConditionalOnClass`, `@ConditionalOnProperty`, `@ConditionalOnMissingBean`.
  - Validação fail-fast de configurações externas usando `@ConfigurationProperties` vinculado a `records` Java e Jakarta Validation.
  - Suporte ao **Spring AOT**, a imagens nativas GraalVM e ao **AOT Cache da JVM 25** (o treino pode encerrar a aplicação logo após o *refresh* com `-Dspring.context.exit=onRefresh`; o Spring Boot documenta o AOT Cache a partir do Java 25).
- **Exercícios:**
  - **Fácil:** Crie um `record` imutável anotado com `@ConfigurationProperties(prefix = "core.integracao")` e `@Validated` com restrições `@NotBlank` e `@Positive`.
  - **Intermediário:** Configure beans condicionais por `@Profile` e `@ConditionalOnProperty` para alternar entre adaptadores reais e simulados.
  - **Difícil:** Desenvolva um **Spring Boot Starter customizado** (`auditoria-spring-boot-starter`) com autoconfiguração condicional (`@ConditionalOnClass` e `@ConditionalOnMissingBean`) e testes utilizando `ApplicationContextRunner`.

### 5.3 Novidades do Framework 7.1 / Boot 4 e Migração (3.5 → 4.1.3 → 4.2.0)
- **Explicação Detalhada:**  
  Muitas empresas mantêm serviços em Spring Boot 3.x e estão planejando a adoção da geração 4.x. Conduzir a migração entre gerações, respeitando o suporte efetivo da versão usada por cada empresa, é habilidade de sênior. Não trate toda a linha 3.x como uma única situação de suporte: confira a política da versão menor e o contrato de suporte da organização.
  - **Modularização:** *jars* menores e *starters* por tecnologia (`spring-boot-starter-webmvc`, `-restclient`, `-jackson`, `-aspectj`, `-opentelemetry`...), cada um com seu *test starter* (ex.: `spring-boot-starter-webmvc-test`). Existem starters "classic" para migração gradual.
  - **Jackson 3** como padrão (`tools.jackson.*`; o suporte a Jackson 2 permanece depreciado).
  - **Testes:** JUnit 6; `@MockBean`/`@SpyBean` → **`@MockitoBean`/`@MockitoSpyBean`**; **`RestTestClient`** (substitui o `TestRestTemplate`); Testcontainers 2.x (nomes de módulos/pacotes mudaram).
  - **Novidades do Framework 7:** *API versioning* nativo (módulo 7.1), `@ImportHttpServices` (módulo 7.2), `BeanRegistrar`, resiliência no *core* (`@Retryable`, `@ConcurrencyLimit`, `RetryTemplate`; módulo 6.2) e JSpecify em todo o portfólio.
  - **Ferramentas de migração:** guia oficial de migração, `spring-boot-properties-migrator` e receitas **OpenRewrite**.
  - **Boot 4.1:** trouxe, entre outras mudanças, auto-configuração de **gRPC**, mitigação de **SSRF** em clientes HTTP (`InetAddressFilter`) e auto-configuração do `@RedisListener`.
  - **Boot 4.2.0 (GA em 19/nov/2026) + Framework 7.1:** atualiza o conjunto gerenciado de projetos Spring (Security 7.2, Kafka 4.2, Batch 6.1, Data 2026.1 e Micrometer 1.18); deprecia o suporte de infraestrutura a `RestTemplate`/`TestRestTemplate` em favor de `RestClient`/`RestTestClient`; remove APIs depreciadas desde Boot 4.0; move propriedades específicas do Tomcat para `server.tomcat.servlet.*`; limita por padrão multipart no WebFlux; e muda o builder padrão do Buildpacks para Ubuntu 26.04. Leia a release note antes de migrar.
- **Exercícios:**
  - **Fácil:** Gere um projeto Boot 4.2.0 e mapeie quais *starters* modulares você precisa para API REST, JPA, Validation, Actuator, OAuth2 Resource Server e testes, justificando cada dependência; use o BOM para manter as versões alinhadas.
  - **Intermediário:** Migre um projeto Boot 3.5 de exemplo para Boot 4.1.3 e depois para 4.2.0 usando as receitas do OpenRewrite; liste o que foi automático e o que exigiu ajuste manual (Jackson 3, `@MockitoBean`, starters e propriedades de configuração).
  - **Difícil:** Prepare o *upgrade path* 4.1.3 → 4.2.0: leia release notes e depreciações, compile com avisos de depreciação como erro, troque `RestTemplate`/`TestRestTemplate` por `RestClient`/`RestTestClient`, revise propriedades Tomcat/WebFlux e o builder de imagens, e configure o CI para compilar e testar nas duas versões.

---

# Fase 6: Persistência Corporativa: JDBC, JPA/Hibernate 7, Spring Data, SQL e Transações

### 6.1 Entidades JPA (Jakarta Persistence 3.2), Persistence Context e N+1
- **Explicação Detalhada:**  
  O Spring Boot 4.2.0 utiliza **Jakarta EE 11 / Jakarta Persistence 3.2** e a linha **Hibernate ORM 7.x** gerenciada pelo BOM:
  - **Regra de Ouro:** Todos os relacionamentos (`@ManyToOne`, `@OneToOne`, `@OneToMany`) devem usar `FetchType.LAZY`. Carregue associações explicitamente via `JOIN FETCH`, `@EntityGraph` ou projeções DTO (`record`; veja o módulo 4.5).
  - **Dirty Checking:** Entidades no estado *Managed* têm suas alterações sincronizadas automaticamente com o banco no *flush* da transação.
  - **Entidade JPA ≠ DTO (≠ domínio rico):** a `@Entity` é um modelo de **persistência**. Em domínios ricos (módulo 4.4) mapeie-a para o domínio no adaptador; em CRUD simples ela pode ser o modelo — mas **nunca** o contrato da API (módulo 4.5).
- **Exercícios:**
  - **Fácil:** Mapeie entidades JPA com `FetchType.LAZY`, métodos auxiliares de sincronização bidirecional e `equals()`/`hashCode()` seguros baseados em chave de negócio/UUID.
  - **Intermediário:** Provoque o problema **N+1**, comprove-o via estatísticas do Hibernate e elimine-o utilizando `@EntityGraph` e projeções diretas para `record` Java.
  - **Difícil:** Implemente consultas dinâmicas multi-critério com **JPA Specifications** e paginação de alta performance sem paginação em memória (*HHH90003004*), comparando `Page<T>` vs `Slice<T>` vs *Keyset Pagination (Seek Method)* — inclusive a API de *scroll* do Spring Data (`Window<T>` / `ScrollPosition`).

### 6.2 Transações (`@Transactional`), Isolamento, Locks e Flyway
- **Explicação Detalhada:**  
  - **Armadilha de Proxy:** Chamadas internas (`this.metodoTransacional()`) ignoram o proxy AOP do Spring.
  - **Propagação:** `REQUIRED` vs `REQUIRES_NEW` (ideal para auditoria independente de rollback).
  - **Isolamento:** `READ COMMITTED` (padrão do PostgreSQL), `REPEATABLE READ` (*snapshot*) e `SERIALIZABLE`; anomalias (*dirty read*, *non-repeatable read*, *phantom*, *lost update*, *write skew*) — aprofundadas em 6.3.
  - **Locks:** `@Version` (*Optimistic Locking*) e `@Lock(LockModeType.PESSIMISTIC_WRITE)` (`SELECT ... FOR UPDATE`).
  - **Boas práticas:** transações **curtas**; **nunca** chame HTTP/mensageria síncrona dentro da transação (segura a conexão do pool e amplia a contenção); `readOnly = true` em consultas; efeitos externos **depois do commit** com `@TransactionalEventListener(phase = AFTER_COMMIT)` (ou Outbox, 9.1). O Boot 4.1 permite obter a conexão JDBC de forma *lazy* (`spring.datasource.connection-fetch=lazy`).
  - **Retentativa:** o Spring Framework 7 traz `@Retryable`/`@ConcurrencyLimit` no *core* (habilite com `@EnableResilientMethods`). O *advice* de retry envolve a transação, então **cada tentativa roda em uma transação nova**.
  - **Migrations:** Uso estrito de **Flyway** com `spring.jpa.hibernate.ddl-auto=validate`.
- **Exercícios:**
  - **Fácil:** Configure o **Flyway** com migrations versionadas (`V1__...`, `V2__...`) em PostgreSQL e `ddl-auto=validate`.
  - **Intermediário:** Implemente uma operação financeira onde uma falha dispara rollback na transação principal, mas um serviço de auditoria com `Propagation.REQUIRES_NEW` persiste o log de erro.
  - **Difícil:** Implemente transferência entre contas concorrentes utilizando **Optimistic Locking (`@Version`)** combinado com retentativa automática (`@Retryable` nativo do Spring 7) e compare o throughput sob contenção com **Pessimistic Locking (`FOR UPDATE`)**.

### 6.3 JDBC, SQL na Prática, Isolamento em Profundidade e NoSQL
- **Explicação Detalhada:**  
  Um sênior entende o que o ORM faz por baixo — e sabe quando **não** usá-lo.
  - **JDBC e alternativas ao JPA:** `PreparedStatement`, *batch*, `JdbcClient` (API fluente do Spring), Spring Data JDBC e **jOOQ** (SQL tipado; a 3.20 é suportada no Boot 4.1) para consultas complexas e relatórios. **HikariCP:** o *pool* é um recurso escasso — dimensione pelo banco, não pelo número de threads; com Virtual Threads, controle a concorrência com `Semaphore`/`@ConcurrencyLimit`.
  - **Índices e planos de execução:** B-tree, índices compostos (a **ordem das colunas importa**), parciais e *covering* (`INCLUDE`); `EXPLAIN (ANALYZE, BUFFERS)`; *seq scan* vs *index scan*; seletividade; custo do índice na escrita. Paginação por *offset* degrada em tabelas grandes → **keyset**.
  - **SQL moderno:** CTEs, *window functions*, `UPSERT` (`ON CONFLICT`), `FOR UPDATE SKIP LOCKED` e restrições (`UNIQUE`, `CHECK`, FKs) como **última linha de defesa** da integridade (idempotência por chave única!).
  - **Isolamento e MVCC (PostgreSQL):** `READ COMMITTED` x `REPEATABLE READ` (*snapshot isolation*) x `SERIALIZABLE` (SSI; pode abortar com `40001` → *retry*). Anomalias: *lost update* e **write skew**. *Advisory locks* e deadlocks (ordem consistente de aquisição de locks).
  - **Migrações seguras:** `CREATE INDEX CONCURRENTLY`; coluna anulável → *backfill* em lotes → `NOT NULL` (padrão *expand/contract*; veja o módulo 11.3).
  - **NoSQL (awareness):** **Redis** (estruturas de dados, TTL, locks distribuídos com ressalvas) e **MongoDB** (modelagem de documentos: *embed* vs *reference*; quando joins e consistência pesam contra). *Polyglot persistence* só com justificativa — cada banco é custo operacional.
- **Exercícios:**
  - **Fácil:** Implemente o CRUD de `Conta` com `JdbcClient` (sem JPA), incluindo inserção em *batch*; compare linhas de código, desempenho e riscos com a versão JPA e registre em um mini-ADR quando escolheria cada uma.
  - **Intermediário:** Dada uma consulta lenta sobre milhões de linhas (gere os dados com `generate_series`), leia o `EXPLAIN (ANALYZE, BUFFERS)`, crie o índice correto (ordem das colunas) e comprove o ganho; mostre um caso em que o índice **não** é usado e explique por quê.
  - **Difícil:** Reproduza em PostgreSQL (Testcontainers) *lost update* e **write skew** com duas transações concorrentes em `READ COMMITTED`/`REPEATABLE READ`; corrija por (a) `SERIALIZABLE` + retry, (b) lock explícito e (c) restrição/constraint, comparando custo e garantias.

---

# Fase 7: Design de APIs REST, Clientes Resilientes e Spring Security 7.2

### 7.1 Design de APIs REST: Contratos, DTOs, Versionamento e OpenAPI
- **Explicação Detalhada:**  
  - **Modelagem de recursos e semântica HTTP:** substantivos nos caminhos; status corretos (`201` + `Location`, `204`, `400`/`422`, `404`, `409`, `429`); métodos seguros/idempotentes (`GET`, `PUT` e `DELETE` são idempotentes; `POST` precisa de `Idempotency-Key` quando a repetição é perigosa).
  - **DTOs na prática:** um DTO por caso de uso (`CriarTransferenciaRequest`, `TransferenciaResponse`), **nunca** a entidade (módulo 4.5); validação de borda com Bean Validation e erros em RFC 9457 (módulo 7.2).
  - **Paginação e filtros:** *offset* simples vs **paginação por cursor/keyset** (estável e performática em tabelas grandes); ordenação e filtros por *whitelist* (jamais concatene nomes de campos vindos do cliente em consultas).
  - **Concorrência otimista via HTTP:** `ETag` + `If-Match` → `412 Precondition Failed` quando o recurso mudou.
  - **Versionamento:** o Spring Framework 7 tem **API versioning nativo** (atributo `version` nos mapeamentos e `ApiVersionStrategy` por cabeçalho, caminho ou parâmetro). Mudanças aditivas não exigem nova versão; *breaking changes* exigem nova versão + política de depreciação (cabeçalhos `Deprecation` e `Sunset`).
  - **Contrato e documentação:** OpenAPI (*code-first* com springdoc ou *contract-first*) e **validação de contrato no CI**.
  - **Outros estilos (awareness):** **gRPC** (o Spring Boot 4.1 traz auto-configuração de servidor/cliente) para chamadas internas de baixa latência e **GraphQL** (Spring for GraphQL) para agregação de dados para front-ends. Escolha por necessidade, não por moda.
- **Exercícios:**
  - **Fácil:** Construa o CRUD de `Transferencia` com DTOs `record`, Bean Validation e listagem paginada (serializando via `PagedModel`, não `PageImpl`).
  - **Intermediário:** Evolua a API de `v1` para `v2` (com uma *breaking change* controlada) usando o versionamento nativo do Spring 7; teste as duas versões e publique o OpenAPI.
  - **Difícil:** Implemente `ETag`/`If-Match` para atualização concorrente, paginação por cursor, *rate limiting* por cliente (ex.: Bucket4j + Redis, respondendo `429` com `Retry-After`) e **validação do contrato OpenAPI no CI**.

### 7.2 HTTP Interface Clients, RestClient e Tratamento de Erros (RFC 9457)
- **Explicação Detalhada:**  
  No Spring Framework 7.1 / Spring Boot 4.2.0, o legado `RestTemplate` está **depreciado na documentação desde o 7.0**, recebe `@Deprecated` formal no Spring Framework 7.1 e será removido no 8.0. Use o fluente **`RestClient`** (starter `spring-boot-starter-restclient`) e as interfaces declarativas **`@HttpExchange`**, registradas com **`@ImportHttpServices`**. Timeouts e *cookie handling* são configurados via `spring.http.clients.*`, e o Boot 4.1 adiciona mitigação de **SSRF** (`InetAddressFilter`) para clientes HTTP. Todas as respostas de erro devem seguir o padrão **RFC 9457 (`ProblemDetail`)** — as que você emite e as que você **traduz** ao consumir terceiros (ACL).
- **Exercícios:**
  - **Fácil:** Crie um `@RestControllerAdvice` que mapeie exceções de domínio e erros de validação (`MethodArgumentNotValidException`) para **RFC 9457 (`ProblemDetail`)**, com `type`, `title`, `status`, `detail`, `instance` e uma extensão `errorCode` estável.
  - **Intermediário:** Consuma uma API externa utilizando clientes HTTP declarativos (`@HttpExchange` + `RestClient`, registrados com `@ImportHttpServices`) com interceptores de log, propagação de headers e tratamento de status HTTP 4xx/5xx; configure os timeouts em `spring.http.clients.*` e ative a mitigação de SSRF do Boot 4.1 para bloquear destinos internos (consulte a documentação para a configuração do `InetAddressFilter`).
  - **Difícil:** Implemente um filtro/interceptor de **Idempotência** baseado no cabeçalho `Idempotency-Key` apoiado por Redis (com lock atômico para requisições simultâneas e cache da resposta HTTP original).

### 7.3 Spring Security 7.2, Filter Chain, JWT, OAuth2 Resource Server e Segurança Aplicada
- **Explicação Detalhada:**  
  - Configuração stateless via `SecurityFilterChain` com Lambda DSL.
  - Validação de tokens **JWT** assinados assimetricamente (RSA/ECDSA) como **OAuth2 Resource Server** e autorização granular com `@PreAuthorize`.
  - **Restrição por IP (`InetAddressMatcher`, linha 7.1 do Spring Security):** a 7.1.0 teve a **CVE-2026-59277** (os endereços `0.0.0.0` e `::` não eram tratados como internos) — use **≥ 7.1.1**. Restrição por IP é *defesa em profundidade*, não controle único: atrás de proxy/Ingress, o IP de origem depende de *forwarded headers* confiáveis. Prefira expor o Actuator em uma **porta de gerenciamento separada** (`management.server.port`) + `NetworkPolicy`.
  - **Segurança como engenharia:** **OWASP Top 10 / ASVS** (injeção, *broken access control* — sempre valide a **posse do recurso** (IDOR) —, exposição de dados sensíveis, SSRF); **CORS vs CSRF** (APIs stateless com token em cabeçalho dispensam CSRF, mas o CORS deve ser restritivo); **segredos** nunca no repositório (Vault/Secrets Manager/K8s Secrets); *rate limiting* e proteção contra *brute force*; **LGPD** (minimização, mascaramento de PII em logs, base legal) e, em meios de pagamento, noções de **PCI DSS**; **modelagem de ameaças (STRIDE)** para fluxos críticos.
- **Exercícios:**
  - **Fácil:** Configure uma `SecurityFilterChain` stateless no Spring Security 7.2 protegendo endpoints de API e mova o **Actuator para uma porta de gerenciamento separada**; como camada adicional, restrinja `/actuator/**` por faixa de IP interno com `InetAddressMatcher` (na baseline Spring Security 7.2.x gerenciada pelo Boot 4.2) e escreva testes que cubram `0.0.0.0` e `::`.
  - **Intermediário:** Implemente geração e verificação de tokens JWT assinados com chaves assimétricas (**apenas didático** — em produção, a emissão é responsabilidade de um IdP) e autorização granular por escopos e roles via `@PreAuthorize`; escreva testes de **IDOR**: o usuário A não pode ler nem alterar o recurso do usuário B.
  - **Difícil:** Integre o Spring Boot 4.2.0 como **OAuth2 Resource Server** a um **Keycloak** local (Docker), mapeando roles aninhadas do JWT e implementando autorização baseada em posse de domínio (`@PreAuthorize("@contaGuard.podeMovimentar(#contaId, authentication)")`); produza um **threat model (STRIDE)** da rota de transferência, mapeando cada ameaça para um controle implementado.

---

# Fase 8: Testes Automatizados, Spring Modulith, ArchUnit e Estratégia de Testes

### 8.1 JUnit 6, Mockito, Testcontainers e Spring Modulith
- **Explicação Detalhada:**  
  - **Stack de testes do Spring Boot 4:** **JUnit 6**, Mockito e AssertJ; `@MockBean`/`@SpyBean` foram substituídos por **`@MockitoBean`/`@MockitoSpyBean`**; o **`RestTestClient`** substitui o `TestRestTemplate`; os *test starters* são modulares (ex.: `spring-boot-starter-webmvc-test`).
  - **Testcontainers (`@ServiceConnection`):** Execução de testes de integração contra instâncias reais de PostgreSQL, Kafka e Redis em Docker. O Testcontainers 2.x mudou nomes de módulos e pacotes — consulte o guia de migração.
  - **Spring Modulith (2.1, alinhado ao Boot 4.1):** Permite estruturar monolitos modulares com fronteiras verificáveis, comunicação interna por **eventos transacionais** (`@ApplicationModuleListener`), *Event Publication Registry* (persiste os eventos e reprocessa os não concluídos — um *outbox* embutido) e testes de módulo isolados (`@ApplicationModuleTest`).
- **Exercícios:**
  - **Fácil:** Escreva testes unitários parametrizados (`@ParameterizedTest`, `@CsvSource`) com JUnit 6 e Mockito validando regras de domínio puras.
  - **Intermediário:** Crie um teste de integração `@SpringBootTest` utilizando **Testcontainers** (`PostgreSQLContainer` com `@ServiceConnection`) e o **`RestTestClient`**, validando toda a camada REST até o banco real.
  - **Difícil:** Estruture uma aplicação utilizando **Spring Modulith** com dois módulos desacoplados (`pagamentos` e `notificacoes`) comunicando-se via eventos de aplicação, e valide o isolamento e o fluxo assíncrono usando `@ApplicationModuleTest` e `Scenario`.

### 8.2 Testes de Arquitetura com ArchUnit (Fitness Functions)
- **Explicação Detalhada:**  
  Validação automatizada de regras arquiteturais diretamente sobre o bytecode Java 25 (use uma versão do ArchUnit com suporte ao *class file* major 69). Essas regras funcionam como **fitness functions**: executam no CI e impedem que a arquitetura se degrade silenciosamente.
- **Exercícios:**
  - **Fácil:** Garanta via ArchUnit que classes em `..domain..` não dependam de `org.springframework..` ou `jakarta.persistence..`.
  - **Intermediário:** Bloqueie via ArchUnit o uso de *Field Injection* (`@Autowired` em campos), garanta que Controllers não acessem Repositórios diretamente e que `@Entity` não apareça em assinaturas de Controllers (módulo 4.5).
  - **Difícil:** Valide formalmente a **Arquitetura Hexagonal / Onion** com `Architectures.onionArchitecture()` e garanta ausência total de ciclos entre pacotes (`beFreeOfCycles()`).

### 8.3 Estratégia de Testes de Sênior: Pirâmide, Contrato, Mutação e Performance
- **Explicação Detalhada:**  
  Testar muito não é testar bem. O sênior desenha uma **estratégia**: o que testar em cada nível, a que custo e que risco cada teste cobre.
  - **Pirâmide/Troféu:** muitos testes de unidade rápidos (domínio puro, sem Spring), uma camada robusta de integração (fatias `@WebMvcTest`, `@DataJpaTest` e Testcontainers) e poucos *end-to-end*. Teste **comportamento**, não implementação (cuidado com *mocks* em excesso — prefira *fakes* in-memory para as portas).
  - **TDD/BDD:** o ciclo vermelho-verde-refatora como ferramenta de design; *Test Data Builders*/*Object Mother* para dados legíveis.
  - **Testes de contrato:** *consumer-driven contracts* (Spring Cloud Contract ou Pact) evitam o "integrei e quebrou em produção" entre serviços e eventos.
  - **Testes de mutação (PIT):** medem se os testes **detectam** defeitos — a cobertura de linha não mede isso. Essenciais para validar código gerado por IA (módulo 13.2).
  - **Performance e resiliência:** carga com Gatling/k6 usando **SLOs** como critério de aprovação, microbenchmarks com JMH e falhas injetadas (Toxiproxy via Testcontainers).
  - **Testes instáveis (*flaky*):** causas comuns são tempo real (use `Clock`), ordem de execução, estado compartilhado e `Thread.sleep` (use Awaitility).
- **Exercícios:**
  - **Fácil:** Cubra uma regra de domínio com testes de unidade puros (sem Spring) via **TDD** — escreva o teste antes — usando *Test Data Builders*.
  - **Intermediário:** Adicione testes de contrato (*consumer-driven*) entre dois serviços/módulos e rode **PIT** no domínio, exigindo um *mutation score* mínimo no CI.
  - **Difícil:** Escreva um teste de carga (Gatling/k6) com critérios de SLO (ex.: p95 < X ms, erros < Y%) contra a aplicação subida via Testcontainers/Compose e injete latência/queda do banco com Toxiproxy, comprovando degradação controlada.

---

# Fase 9: Mensageria Assíncrona, Sagas/CQRS, Cache e Resiliência

### 9.1 Apache Kafka (Share Consumers, DLQ Nativa) e Transactional Outbox Pattern
- **Explicação Detalhada:**  
  O **Spring Kafka 4.2** (sobre o Apache Kafka 4.2) traz **Share Consumers** com suporte de produção (semântica de fila — *ack* por registro — sobre tópicos Kafka) e **DLQ nativa para Kafka Streams**.
  - **Cuidados com Share Groups:** não garantem ordem dentro da partição, não suportam atribuição manual de partições nem padrões de tópico e **não usam o modelo `@RetryableTopic`/DLT** dos consumer groups (o tratamento é por `reject()`, limite de tentativas de entrega e *recoverers*). Para ordenação por chave e `@RetryableTopic`, use consumer groups clássicos.
  - **Garantias de entrega:** a prática robusta é **at-least-once + consumidor idempotente** (chave de idempotência/`UNIQUE` no banco). A ordem só existe **por partição** → escolha a chave de particionamento (ex.: `contaId`).
  - **Contratos de evento:** o evento é um **DTO de integração** (módulo 4.5): versione, evolua de forma aditiva e use *schema registry* (Avro/Protobuf/JSON Schema) para validar compatibilidade.
  - **Transactional Outbox Pattern:** Resolve o problema de *Dual-Write* gravando a entidade e o evento na tabela `outbox` na mesma transação ACID do PostgreSQL. A publicação pode ser por **polling** (com `FOR UPDATE SKIP LOCKED` — simples, mas cuidado com a ordem por agregado), por **CDC** (Debezium *Outbox Event Router* — baixa latência e ordem do log, mais infraestrutura) ou pelo **Event Publication Registry do Spring Modulith** (com `@Externalized`).
- **Exercícios:**
  - **Fácil:** Configure produtores e consumidores Kafka tipados em Spring Boot 4.2.0 com tratamento de falhas de desserialização (`ErrorHandlingDeserializer`).
  - **Intermediário:** Implemente retentativas não bloqueantes com `@RetryableTopic` (consumer group clássico) e encaminhamento automático para **Dead Letter Topic (DLT)**.
  - **Difícil:** Implemente o **Transactional Outbox Pattern** completo usando lock otimizado do PostgreSQL (`FOR UPDATE SKIP LOCKED`) para publicação concorrente no Kafka e deduplicação idempotente no consumidor; registre em um ADR por que escolheu *polling* em vez de CDC (ou o contrário).

### 9.2 Redis (Pub/Sub, Streams e Cache) e Resiliência (Resilience4j e Spring 7)
- **Explicação Detalhada:**  
  - **`@RedisListener`:** anotação do **Spring Data Redis** para endpoints Pub/Sub declarativos (integrada ao Spring Messaging). O **Spring Boot 4.1** adicionou a auto-configuração: registra um `RedisMessageListenerContainer` padrão se você não definir um (propriedades `spring.data.redis.listener.*`).
  - **Pub/Sub não é fila:** é *fire-and-forget* — sem persistência nem *ack*; se o consumidor está fora do ar, a mensagem se perde. Para entrega durável use **Redis Streams** (consumer groups) ou Kafka.
  - **Cache:** *cache-aside*, TTL por cache, invalidação (a parte difícil), *cache stampede* (lock/*single-flight* e TTL com *jitter*), serialização JSON versionada e **nunca** cachear dado sensível sem necessidade.
  - **Resiliência:** `CircuitBreaker`, `Retry`, `Bulkhead` e `TimeLimiter` (**Resilience4j**) e, desde o Spring 7, `@Retryable`/`@ConcurrencyLimit` nativos (o Spring Framework 7 **não** traz *circuit breaker* nativo — para isso o Resilience4j segue válido). Para o Boot 4 use **`io.github.resilience4j:resilience4j-spring-boot4`** (existe desde o Resilience4j 2.4.0, mar/2026; o `resilience4j-spring-boot3` é para o Boot 3). *Pegadinhas:* no 2.4.0 o artefato ficou **fora do `resilience4j-bom`**, segundo issues do projeto (declare a versão explicitamente e confira se uma versão posterior já corrigiu) e as anotações exigem o `spring-boot-starter-aspectj` (o antigo `-aop`) mais o Actuator para métricas. Com Virtual Threads, prefira *bulkhead* por semáforo. Princípios: *timeouts* em tudo, *backoff* exponencial com *jitter* e retry **apenas** de operações idempotentes.
- **Exercícios:**
  - **Fácil:** Configure Spring Cache com Redis (serialização JSON e TTL por cache) e crie um listener Pub/Sub com a anotação **`@RedisListener`** (Boot 4.1); demonstre a perda de mensagens com o consumidor offline e explique a alternativa (Redis Streams).
  - **Intermediário:** Proteja um cliente HTTP `RestClient` contra instabilidades de terceiros usando **Circuit Breaker** e **Retry** (Resilience4j ou `@Retryable` nativo) com fallback determinístico.
  - **Difícil:** Combine **Bulkhead** (ou `@ConcurrencyLimit`), **TimeLimiter** e **Circuit Breaker** para blindar um endpoint crítico contra degradação de latência externa, comprovando as transições de estado (`CLOSED` -> `OPEN` -> `HALF_OPEN`) em testes automatizados.

### 9.3 Sagas, CQRS e Consistência Eventual
- **Explicação Detalhada:**  
  Em sistemas distribuídos não existe transação ACID global barata: aceitamos **consistência eventual** e projetamos **compensações**.
  - **Saga:** sequência de transações locais com **compensação** em caso de falha. *Orquestrada* (um coordenador/máquina de estados persistida — mais fácil de raciocinar e monitorar) vs *coreografada* (reação a eventos — menos acoplamento direto, mais difícil de enxergar o fluxo). Requisitos: **idempotência** em todo passo, *timeouts*, estado persistido e compensações que também podem falhar.
  - **2PC/XA vs Saga:** o 2PC dá consistência imediata ao custo de acoplamento e travas; a Saga troca isso por complexidade de compensação.
  - **CQRS:** separar o modelo de escrita (agregados) do de leitura (projeções otimizadas), sincronizados por eventos — ganha escala de leitura, paga com consistência eventual e mais peças móveis. *Event Sourcing* (estado como sequência de eventos) é um passo além: conheça os trade-offs (auditoria e *replay* vs complexidade e evolução de schema).
  - **Workflow engines (awareness):** Temporal/Camunda quando a orquestração fica complexa demais para código artesanal.
- **Exercícios:**
  - **Fácil:** Modele (em Mermaid) a máquina de estados de uma **Saga orquestrada** de *transferência entre contas* (débito → crédito → confirmação) com todas as compensações e *timeouts*.
  - **Intermediário:** Implemente a saga com **Outbox** + Kafka, passos idempotentes e compensação automática; teste a falha no meio do fluxo com Testcontainers.
  - **Difícil:** Construa uma **projeção CQRS** (*read model* de extrato) alimentada por eventos, com *replay* completo a partir do zero e uma métrica de *lag* da projeção.

---

# Fase 10: Observabilidade, Confiabilidade (SLOs) e Alta Performance na JVM 25

### 10.1 Actuator, Micrometer, OpenTelemetry (OTLP) e JFR Profiling
- **Explicação Detalhada:**  
  - **OpenTelemetry no Boot 4 (o que é automático e o que não é):** o *starter* `spring-boot-starter-opentelemetry` reúne as dependências de OpenTelemetry, mas o modelo oficial do Spring é **Micrometer + OTLP**. Os **traces** são exportados por OTLP quando há Micrometer Tracing (`management.opentelemetry.tracing.export.otlp.*`); as **métricas** continuam sendo do Micrometer e saem por OTLP via `OtlpMeterRegistry` (`management.otlp.metrics.export.*`) — **não** pelo `SdkMeterProvider` do OTel; para **logs**, o exportador OTLP é auto-configurado (`management.opentelemetry.logging.export.otlp.*`), mas o Boot **não faz a ponte** dos logs do Logback para o OTel: isso exige um *log bridge* de terceiros. O Boot 4.1 acrescentou `management.opentelemetry.enabled`, amostrador configurável (`...tracing.sampler`), limites de spans/logs, leitura de um subconjunto das variáveis de ambiente do OTel e **suporte a SSL Bundles (mTLS) nos exportadores OTLP de traces, métricas e logs** (propriedade `...ssl.bundle` de cada exportador); o 4.2.0 adiciona uma configuração OTLP comum aos três sinais (`management.opentelemetry.otlp.*`). Spans customizados: Observation API; as anotações (`@Observed`, `@Timed`...) exigem `management.observations.annotations.enabled=true` e o `spring-boot-starter-aspectj`.
  - **Propagação de contexto:** o contexto W3C (`traceparent`) é propagado por clientes/servidores HTTP e mensageria instrumentados. Em threads fora da requisição a propagação **não é automática**: no `@Async` ela é *opt-in* (`spring.task.execution.propagate-context`) e, se você configura o `AsyncTaskExecutor` manualmente, registre um `ContextPropagatingTaskDecorator`; em Virtual Threads/executores criados por você, use a biblioteca de *context propagation*.
  - **Logs estruturados:** `logging.structured.format.console` (ECS/Logstash/GELF) com `traceId`/`spanId` correlacionados; **sem PII**.
  - **JFR:** o *CPU-Time Profiling* (JEP 509) é **experimental e exclusivo de Linux**; o *Method Timing & Tracing* (JEP 520) mede métodos específicos.
- **Exercícios:**
  - **Fácil:** Configure o Spring Boot Actuator com probes de Liveness/Readiness, métricas Prometheus e um `HealthIndicator` customizado.
  - **Intermediário:** Configure logs estruturados em JSON (`logging.structured.format.console`) correlacionados automaticamente com `traceId` e `spanId` via OpenTelemetry e exporte traces para Jaeger ou Grafana Tempo via OTLP, protegendo o envio com **mTLS via SSL Bundle** (Boot 4.1).
  - **Difícil:** Instrumente métricas customizadas de negócio (`Timer`, `Counter`, `DistributionSummary`) com `MeterRegistry`, execute um teste de carga concorrente sob **Virtual Threads** e analise gargalos de CPU e alocação utilizando **JFR CPU-Time Profiling (JEP 509 — experimental, Linux)** e **Method Timing (JEP 520)** do Java 25.

### 10.2 Confiabilidade na Prática: SLIs/SLOs, Alertas, Runbooks e Postmortems
- **Explicação Detalhada:**  
  - **SLI/SLO/SLA e orçamento de erro:** defina *o que é "funcionar"* (ex.: 99,9% das transferências concluídas em < 500 ms) e use o **error budget** para decidir entre entregar funcionalidades e estabilizar.
  - **Métodos de análise:** **RED** (*Rate, Errors, Duration*) para serviços; **USE** (*Utilization, Saturation, Errors*) para recursos (CPU, pool de conexões, filas); *Golden Signals*.
  - **Alertas bons:** baseados em **sintomas percebidos pelo usuário** e em *burn rate* do SLO, não em causas (CPU 80%); todo alerta precisa ser acionável e ter um *runbook*.
  - **Logs responsáveis:** níveis consistentes, correlação por `traceId`, **sem PII/segredos** (LGPD) e amostragem de logs de alto volume.
  - **Incidentes:** resposta estruturada, comunicação clara e **postmortem sem culpa** com ações corretivas rastreáveis. *Game days*/chaos engineering para validar hipóteses antes que a produção o faça.
- **Exercícios:**
  - **Fácil:** Defina SLIs e SLOs para a API de transferências (disponibilidade e latência) e instrumente as métricas necessárias no Micrometer.
  - **Intermediário:** Crie regras de alerta no Prometheus baseadas em *burn rate* e um dashboard Grafana (RED + saturação do pool de conexões), tudo versionado como código em um Docker Compose.
  - **Difícil:** Faça um *game day*: injete falha (Toxiproxy/Testcontainers) em uma dependência, valide que os alertas disparam e que o *runbook* resolve, e escreva o **postmortem sem culpa** do incidente simulado.

---

# Fase 11: Entrega e Plataforma — Docker, Kubernetes, CI/CD e Cloud

### 11.1 Containers para Java: Imagens Enxutas, Seguras e Rápidas
- **Explicação Detalhada:**  
  - **Construção da imagem:** Cloud Native Buildpacks (`spring-boot:build-image` / `bootBuildImage`), **Jib** (sem Docker daemon) ou Dockerfile *multi-stage*; imagens base enxutas (JRE, *distroless*), **usuário não-root**, *tags* imutáveis (digest) e `.dockerignore`.
  - **JVM no container:** `-XX:MaxRAMPercentage`, número de CPUs visíveis, *Metaspace*/stacks fora do Heap; meça o *RSS* real. O **AOT Cache do Java 25** deve ser gerado no *build* da imagem (treino com `-Dspring.context.exit=onRefresh`) para reduzir o *startup*; **GraalVM native image** é uma opção com *trade-offs* (build lento, *hints* de reflexão/AOT, menor *peak throughput*).
  - **Desenvolvimento local:** Docker Compose com `spring-boot-docker-compose` e/ou Testcontainers (`@ServiceConnection`).
  - **Segurança da imagem:** varredura (Trivy/Grype), SBOM e **nenhum segredo** dentro da imagem.
- **Exercícios:**
  - **Fácil:** Gere a imagem com Buildpacks e com um Dockerfile *multi-stage*; compare tamanho, tempo de build e usuário de execução (não-root).
  - **Intermediário:** Gere o **AOT Cache** no build da imagem e meça *startup* e RSS com/sem cache e com `-XX:+UseCompactObjectHeaders`; registre os números.
  - **Difícil:** Compare **JVM (com AOT Cache) vs GraalVM native** em *startup*, memória, *throughput* sob carga e tempo de build; conclua com um ADR indicando qual usar em um serviço de pagamentos e por quê.

### 11.2 Kubernetes para Desenvolvedores Sênior
- **Explicação Detalhada:**  
  - **Objetos essenciais:** `Deployment`, `Service`, `Ingress`/Gateway, `ConfigMap`, `Secret`, `HPA`, `PodDisruptionBudget` e `NetworkPolicy`.
  - **Probes alinhadas ao Actuator:** *startup*, *liveness* e *readiness* (grupos de saúde do Actuator). O *readiness* **não** deve depender de dependências externas instáveis a ponto de derrubar o serviço inteiro em cascata.
  - **Recursos:** `requests`/`limits` coerentes com `MaxRAMPercentage`; entenda *CPU throttling* e `OOMKilled`.
  - **Ciclo de vida:** *graceful shutdown* (`server.shutdown=graceful`, `spring.lifecycle.timeout-per-shutdown-phase`), `preStop` e `terminationGracePeriodSeconds` → deploy sem erro para o usuário.
  - **Configuração e segredos:** externalizados (12-Factor), `spring.config.import` (ex.: `configtree:` para Secrets montados), jamais na imagem. **Spring Cloud** (Gateway/Config) vs recursos nativos do Kubernetes: escolha de forma consciente.
- **Exercícios:**
  - **Fácil:** Suba a aplicação em um cluster local (kind/minikube) com `Deployment`, `Service`, `ConfigMap`/`Secret` e probes; faça o pod falhar de propósito e observe o comportamento.
  - **Intermediário:** Configure `requests`/`limits`, HPA e *graceful shutdown*; execute um *rolling update* sob carga (k6/Gatling) e prove **zero erros** durante o deploy.
  - **Difícil:** Provoque `OOMKilled` e *CPU throttling* de propósito, diagnostique com métricas/JFR e ajuste a JVM e os limites; documente o resultado como *runbook*.

### 11.3 CI/CD, Estratégias de Release e Nuvem
- **Explicação Detalhada:**  
  - **Pipeline:** compilar → testes de unidade → integração (Testcontainers) → análise estática/qualidade → SCA/SBOM → imagem → *scan* → deploy automatizado → *smoke tests* → promoção. Pipeline como código (GitHub Actions/GitLab CI/Jenkins), cache de dependências e execução paralela.
  - **Entrega:** *trunk-based development*, ***feature flags*** (separam *deploy* de *release*), estratégias **rolling / blue-green / canary** e *rollback* rápido; **GitOps** (Argo CD/Flux) e IaC (Terraform) como *awareness*.
  - **Banco sem downtime:** migrações **expand → migrate → contract**, compatíveis com duas versões da aplicação rodando ao mesmo tempo (Flyway + `CREATE INDEX CONCURRENTLY`).
  - **Nuvem:** domine bem **um** provedor (a AWS aparece com frequência nas vagas: IAM, RDS/Aurora, S3, SQS/SNS, EKS, Secrets Manager; Azure e GCP têm equivalentes) e os conceitos transversais: regiões/AZs, custo (FinOps) e identidade com menor privilégio.
- **Exercícios:**
  - **Fácil:** Monte um pipeline de CI que compile, teste (incluindo Testcontainers), rode análise estática e publique relatórios de cobertura e SBOM.
  - **Intermediário:** Estenda o pipeline para construir/publicar a imagem e fazer deploy automático no cluster local, com *smoke test* e *rollback* automático em caso de falha.
  - **Difícil:** Implemente uma mudança de schema **sem downtime** (ex.: renomear uma coluna) em três *releases* (expand/migrate/contract) com *feature flag*, provando por teste que as versões N e N+1 convivem.

---

# Fase 12: System Design, Arquitetura de Soluções e Prática de Sênior

> **Nota:** esta fase é o que o mercado chama de **System Design** (design de sistemas). Não confundir com *Design Systems* (bibliotecas de componentes/tokens de UI), que é um tema de front-end e não faz parte desta trilha de backend.

### 12.1 Fundamentos de System Design: Requisitos, Escala, Consistência e Trade-offs
- **Explicação Detalhada:**  
  *System Design* é transformar requisitos vagos em uma arquitetura defensável, deixando os **trade-offs** explícitos.
  - **Método:** (1) requisitos funcionais e **não-funcionais** (latência, disponibilidade, consistência, durabilidade, custo, conformidade); (2) estimativas de capacidade (*back-of-the-envelope*: RPS, armazenamento, banda); (3) API e modelo de dados; (4) desenho em alto nível; (5) gargalos, falhas e evolução.
  - **Conceitos:** latência vs *throughput*; percentis (p95/p99); disponibilidade ("noves") e SLAs; **CAP** e **PACELC**; modelos de consistência (forte, eventual, *read-your-writes*); replicação (líder/seguidor); **particionamento/sharding** (por chave; *hot partitions*) e *consistent hashing*; *load balancing*; **cache** em camadas (cliente, CDN, aplicação, banco) com invalidação; **filas** e *backpressure*; *rate limiting*; **idempotência**; *multi-tenancy*.
  - **Falhas são a regra:** *timeouts* em tudo, *retries* com *backoff* + *jitter*, *circuit breaker*, *bulkheads*, degradação graciosa e *load shedding*.
- **Exercícios:**
  - **Fácil:** Faça a estimativa de capacidade de um sistema de **extrato bancário** (10 milhões de clientes; picos de 5 mil RPS): armazenamento, RPS por componente e tamanho de cache, justificando cada premissa.
  - **Intermediário:** Para o mesmo sistema, escolha a estratégia de **particionamento** e de **cache**, explicando como tratar *hot keys* e invalidação.
  - **Difícil:** Para um SLA de 99,95%, calcule o orçamento mensal de indisponibilidade e redesenhe a arquitetura (redundância, multi-AZ, *failover*) para cumpri-lo, listando custos e riscos de cada decisão.

### 12.2 Estilos Arquiteturais, Evolução e Decisões Registradas (ADR)
- **Explicação Detalhada:**  
  - **Monólito modular vs microsserviços vs orientado a eventos:** microsserviços resolvem problemas **organizacionais e de escala independente** — e custam em consistência, observabilidade, deploy e latência. Comece por um **monólito modular** (Spring Modulith) e extraia serviços quando houver razão mensurável (ciclo de deploy, escala ou equipe distintos). O *distributed monolith* é o pior dos mundos.
  - **Estratégias de evolução:** *Strangler Fig*, *Anti-Corruption Layer*, *branch by abstraction* e **migração incremental** (a trilha de COBOL, no final deste arquivo, aplica isso ao mainframe).
  - **Documentação de arquitetura:** **ADR** (*Architecture Decision Record*: contexto, decisão, alternativas, consequências), **modelo C4** (Contexto, Contêineres, Componentes), diagramas como código (Mermaid/PlantUML/Structurizr) e *design docs*/RFCs para mudanças grandes.
  - **Fitness functions:** regras arquiteturais executáveis (ArchUnit, testes de contrato, orçamento de latência) rodando no CI.
- **Exercícios:**
  - **Fácil:** Escreva 3 ADRs (ex.: monólito modular vs microsserviços; Kafka vs fila tradicional; JPA vs jOOQ) no formato contexto/decisão/alternativas/consequências.
  - **Intermediário:** Desenhe o **C4 (níveis 1–3)** do Capstone em Mermaid/Structurizr e mantenha-o versionado no repositório.
  - **Difícil:** Planeje a **extração de um módulo** do monólito modular para um serviço independente (dependências, contrato com DTOs/eventos, migração de dados, *strangler*, plano de rollback e riscos), apresentado como *design doc* (RFC).

### 12.3 Estudos de Caso de System Design (Domínio Financeiro)
- **Explicação Detalhada:**  
  Pratique o método do módulo 12.1 em problemas reais do domínio. Para cada caso, entregue: requisitos, estimativas, API, modelo de dados, diagrama C4, modos de falha e *trade-offs*.
  - **Casos:** **Notificações** (filas, prioridade, deduplicação), **Pix/transferências** (idempotência, ordenação, saldo consistente), **Autorizador de cartões** (latência p99 baixa e alta disponibilidade), **Extrato** (CQRS e cache), **Motor antifraude em tempo real** (streaming + regras) e **Rate limiter distribuído**.
- **Exercícios:**
  - **Fácil:** Projete um **serviço de notificações** (e-mail/SMS/push) com filas, retries com backoff, deduplicação e prioridade; descreva os modos de falha e as métricas.
  - **Intermediário:** Projete **Pix/transferências** de ponta a ponta (API → saga → Kafka → extrato), explicando o que precisa ser consistência forte e o que pode ser eventual.
  - **Difícil:** Projete um **autorizador de cartões** com p99 < 100 ms e 99,99% de disponibilidade: multi-AZ, particionamento por cartão, *fallback* quando o *core* está indisponível (*stand-in processing*) e plano de testes de carga e caos.

### 12.4 Prática de Sênior: Code Review, Mentoria, Comunicação e Ownership
- **Explicação Detalhada:**  
  Senioridade também é **multiplicar o time**.
  - **Code review que ensina:** foque em design, riscos (segurança, concorrência, falhas) e legibilidade; comente com o *porquê* e uma alternativa; automatize o que é estilo (Spotless/Checkstyle) para sobrar tempo ao que importa; prefira PRs pequenos.
  - **Comunicação de trade-offs:** explique decisões para públicos técnicos e não técnicos (custo, risco, prazo); escreva bem (ADR/RFC/postmortem).
  - **Ownership:** *you build it, you run it* — observabilidade, *on-call*, SLOs; gestão de dívida técnica; estimativa honesta e fatiamento incremental; mentoria de plenos e juniores.
- **Exercícios:**
  - **Fácil:** Faça o *code review* de um PR (ex.: o seu exercício do módulo 4.2), listando os riscos por severidade e sugerindo melhorias justificadas.
  - **Intermediário:** Escreva um RFC (*design doc*) com alternativas, riscos e plano de rollout para introduzir o Outbox no seu serviço.
  - **Difícil:** Prepare um **guia de onboarding técnico** (arquitetura, como rodar/testar, convenções, ADRs) para um novo membro do time e valide-o pedindo que alguém o siga do zero, corrigindo cada ponto de atrito.

---

# Fase 13: IA no Backend (Spring AI 2.1, RAG, MCP) e Engenharia Assistida por IA

### 13.1 Spring AI 2.1: LLMs, Saída Estruturada, Tool Calling e RAG
- **Explicação Detalhada:**  
  O **Spring AI 2.1.x** é a linha compatível com Spring Boot 4.2.x e Spring Framework 7.1, conforme a matriz oficial de gerações (a linha 2.1.0 foi publicada em novembro de 2026). Ela oferece APIs portáveis para modelos de chat, *embeddings*, *vector stores*, saída estruturada, *tool/function calling*, memória de conversa e RAG, com starters, auto-configuração e observabilidade via Micrometer. O **MCP (Model Context Protocol)** passou a fazer parte do núcleo, com anotações como `@McpTool`, `@McpResource` e `@McpPrompt`.
  - **`ChatClient` e *Advisors*:** a chamada ao modelo é uma dependência externa como qualquer outra — com *timeout*, *retry*, *circuit breaker* e *fallback* (módulo 9.2).
  - **Saída estruturada:** mapeie a resposta do modelo para `record`s (DTOs! módulo 4.5) **validados** — nunca confie em texto livre.
  - **RAG:** ingestão (*chunking* + *embeddings*) → *vector store* (ex.: PostgreSQL + pgvector) → recuperação → resposta com **fontes**; avalie a qualidade da recuperação, não só a da resposta.
  - **Produção:** custo e latência (limites de tokens, cache), **observabilidade** (traces e métricas por chamada) e **avaliação contínua (*evals*)**.
  - **Segurança:** *prompt injection*, vazamento de dados/PII para provedores, **autorização nas *tools*** (o modelo **não** é um principal confiável: aplique as mesmas regras de acesso do usuário) e validação de saída.
- **Exercícios:**
  - **Fácil:** Crie um endpoint que classifica transações (`LEGITIMA`/`SUSPEITA`) com saída estruturada em `record` validado, com *timeout* e *fallback* determinístico.
  - **Intermediário:** Implemente um RAG sobre a documentação interna (ADRs/runbooks) com pgvector, devolvendo respostas com **citação das fontes** e um conjunto de *evals* automatizados (perguntas e respostas esperadas).
  - **Difícil:** Exponha capacidades do domínio como um **servidor MCP** (`@McpTool`) com autenticação/autorização, limites e auditoria; teste cenários de *prompt injection* e abuso de ferramenta.

### 13.2 Engenharia Assistida por IA: Specs, Guardrails e Revisão Crítica
- **Explicação Detalhada:**  
  A IA acelera quem sabe avaliar o resultado — e amplifica o erro de quem não sabe. (Esta própria trilha usa IA como mentor de revisão.)
  - **Spec-driven development:** escreva a **especificação** (requisitos, contrato OpenAPI, casos de teste/aceite) *antes* de pedir código; ela é o seu *guardrail*.
  - **Guardrails automáticos:** ArchUnit, testes de contrato, **mutation testing** (módulo 8.3), análise estática (Error Prone/NullAway) e SAST/SCA no CI — código gerado passa pelo mesmo funil de qualidade que o código humano.
  - **Revisão crítica:** valide premissas, **versões e nomes de APIs** (modelos erram bibliotecas novas), segurança, concorrência e custo; peça ao modelo que **explique trade-offs**, não só que gere código.
  - **Responsabilidade:** não cole segredos/PII em ferramentas externas, respeite licenças e lembre-se de que *você* responde pelo commit.
- **Exercícios:**
  - **Fácil:** Peça a um assistente que implemente um caso de uso a partir de uma *spec* e de testes escritos por você; registre onde ele errou (API inexistente, versão errada, caso de borda).
  - **Intermediário:** Rode **mutation testing** e ArchUnit sobre código gerado por IA e corrija as lacunas que os *guardrails* revelarem.
  - **Difícil:** Conduza uma refatoração/migração (ex.: módulo 5.3) com um agente de IA sob *guardrails* e produza um relatório do que foi aceito, rejeitado e por quê, com métricas (testes, mutação, defeitos achados na revisão).

---

# 🏆 Desafio Final de Certificação Prática (Sênior Capstone Java 25 + Spring Boot 4.2.0)

> **Objetivo:** Construir um **Motor Corporativo de Liquidação Financeira Distribuída** utilizando **Java 25 LTS** e **Spring Boot 4.2.0**.
>
> **Requisitos Obrigatórios:**
> 1. **Arquitetura, Design & Qualidade:** Monólito modular (Spring Modulith) e/ou Arquitetura Hexagonal validada por testes **ArchUnit**; **DDD tático** no *core* (agregados, Value Objects, eventos de domínio); **DTOs separados por fronteira** (API ≠ domínio ≠ persistência ≠ eventos) com mapeamento explícito ou MapStruct; Null-Safety com **JSpecify** (`@NullMarked`) **verificada por NullAway**; ao menos 3 padrões GoF justificados (e 1 conscientemente rejeitado); zero acoplamento do domínio com frameworks; **ADRs** e **diagramas C4** versionados no repositório.
> 2. **Concorrência Java 25:** Execução habilitada para **Virtual Threads**, propagação de contexto via **Scoped Values (JEP 506)** (com a propagação explícita onde houver executores comuns), paralelismo coordenado via **Structured Concurrency** (*preview*: `--enable-preview`, isolada atrás de uma interface), e controle de concorrência em banco com Optimistic/Pessimistic Lock + Idempotência no Redis.
> 3. **Mensageria Confiável e Consistência:** **Transactional Outbox Pattern** publicando eventos no Apache Kafka com `@RetryableTopic`, Dead Letter Topic e consumidores idempotentes; **Saga orquestrada** com compensação; *read model* **CQRS** para o extrato.
> 4. **API, Resiliência & Segurança:** API REST **versionada** (versionamento nativo do Spring 7) com **OpenAPI** e erros em **RFC 9457 (`ProblemDetail`)**; OAuth2 Resource Server (JWT); `RestClient` protegido por resiliência (Resilience4j e/ou `@Retryable`/`@ConcurrencyLimit` nativos do Spring 7); **checklist OWASP + threat model (STRIDE)** e tratamento de **PII/LGPD** (mascaramento em logs).
> 5. **Testes:** pirâmide completa com **Testcontainers** reais (PostgreSQL, Redis, Kafka), migrations **Flyway**, testes de **contrato**, **PIT** com *mutation score* mínimo e teste de carga com critérios de **SLO**.
> 6. **Operação & Entrega:** Observabilidade com OpenTelemetry e logs JSON; **SLIs/SLOs, alertas e dashboard**; imagem otimizada (**Compact Object Headers** `-XX:+UseCompactObjectHeaders` + **AOT Cache** gerado no build); manifests Kubernetes (probes, limits, HPA, *graceful shutdown*); **pipeline CI/CD** com *quality gates* e SBOM; migrações de schema *expand/contract*.
> 7. **(Diferencial) IA:** um recurso com **Spring AI** (saída estruturada ou RAG sobre ADRs/runbooks) com *evals* e *guardrails*.

---

## 📈 Tabela de Progresso Pessoal — Java 25 & Spring Boot 4.2.0

| Módulo | Status | Revisão com IA Local | Data de Conclusão |
| :--- | :--- | :--- | :--- |
| **Fase 0: Lógica e Sintaxe Básica de Java (+ Projeto 0)** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase 1: JVM 25, Memória, JEPs 25 & Diagnóstico** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase 2: POO, Generics, Gatherers & Exceções/Tempo** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase 3: Virtual Threads & Scoped Values** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase 4: Build, SOLID, Patterns, DDD & DTOs** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase 5: Spring Framework 7.1, Boot 4.2.0, JSpecify & Migração** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase 6: JPA/Hibernate 7, SQL, Locks & Flyway** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase 7: APIs REST, RestClient, RFC 9457 & Security 7** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase 8: Testcontainers, Modulith, ArchUnit & Estratégia de Testes** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase 9: Kafka, Outbox, Sagas/CQRS & Redis** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase 10: OpenTelemetry, SLOs & JFR Java 25** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase 11: Docker, Kubernetes & CI/CD** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase 12: System Design & Prática de Sênior** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase 13: Spring AI, MCP & Engenharia Assistida por IA** | ⚪ Pendente | ⚪ Não iniciada | |
| **🏆 Capstone Final Java 25** | ⚪ Pendente | ⚪ Não iniciada | |

---

# 📎 Trilha Complementar (arquivo separado): COBOL, Mainframe & Modernização

A trilha de **COBOL/Mainframe** foi auditada e agora vive em um arquivo próprio: `Trilha_COBOL_Mainframe_Modernizacao_Java_25_REVISADA.md`.


---

## 🔎 Fontes oficiais para atualização de versões (consulta em 20/nov/2026)

- [Spring Boot 4.2.0 — anúncio GA (19/nov/2026)](https://spring.io/blog/2026/11/19/spring-boot-4-2-0-available-now/)
- [Spring Boot 4.2 — release notes e guia de migração](https://github.com/spring-projects/spring-boot/wiki/Spring-Boot-4.2-Release-Notes)
- [Spring Boot 4.1.3 — anúncio (20/nov/2026)](https://spring.io/blog/2026/11/20/spring-boot-4-1-3-available-now/)
- [Compatibilidade entre gerações dos projetos Spring](https://spring.io/projects/generations/)
- [JDK 25.0.5.1 — release notes (17/nov/2026)](https://www.oracle.com/java/technologies/javase/25-0-5-1-relnotes.html)
- [Spring Batch 6.1 — anúncio GA (19/nov/2026)](https://spring.io/blog/2026/11/19/spring-batch-6-1-0-available-now/)
