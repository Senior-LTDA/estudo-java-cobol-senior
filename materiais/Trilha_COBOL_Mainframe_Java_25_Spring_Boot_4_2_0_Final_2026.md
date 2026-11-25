# 🖥️ Trilha de Formação: COBOL, Mainframe (z/OS), DB2 e Modernização com Java 25 & Spring Boot 4.2.0

> **Guia do Mentor:**  
> O ambiente Mainframe (IBM Z / z/OS) sustenta o núcleo transacional de bancos, seguradoras e governos devido à sua altíssima disponibilidade, capacidade massiva de I/O e precisão aritmética decimal nativa.  
> Como seu objetivo estratégico é **atuar com Java 25 / Spring Boot 4.2.0 e modernização/integração de sistemas COBOL**, você precisa dominar tanto os fundamentos profundos do Mainframe (*EBCDIC, COMP-3, Copybooks, VSAM, JCL, DB2, CICS, IBM MQ*) quanto as arquiteturas modernas que conectam esses dois mundos sem derrubar a operação crítica.
>
> **Atenção ao ambiente (correção desta revisão):** a versão anterior dava a entender que GnuCOBOL + containers bastavam para tudo. **Não bastam:** JCL, DFSORT, CICS e Db2 *for z/OS* só existem de verdade em z/OS. O **Mapa de Ambientes** abaixo diz onde praticar cada fase.
>
> **Como a trilha está organizada (linguagem × ecossistema):** a **Fase 0** ensina a *linguagem e a lógica de programação em COBOL* (sintaxe, variáveis, operações, condições, repetições, parágrafos e tabelas), de forma gradual e no GnuCOBOL. A partir da **Fase 1** começa o *ecossistema* (arquitetura do Mainframe, z/OS, EBCDIC, ferramentas e infraestrutura). Se você já programa, faça o **Teste de Nivelamento** no fim da Fase 0 e, passando, vá direto para a Fase 1.
>
> **Fluxo de Trabalho Local (Modelos Locais / Agentes de IA):**
> 1. Estude a explicação detalhada do módulo (estruturada desde o zero absoluto até o nível de arquitetura).
> 2. Escreva os programas COBOL, scripts JCL, queries DB2 e código de integração Java 25 / Spring Boot 4.2.0 propostos nos exercícios.
> 3. Submeta para revisão local com o prompt:  
>    `"Atue como um Arquiteto Mainframe & Java 25 Sênior. Avalie minha solução do Exercício [X] do Módulo [Y]. Verifique alinhamento de colunas (Área A/B), precisão numérica (COMP/COMP-3, TRUNC, ROUNDED, SIZE ERROR), tratamento de FILE STATUS / SQLCODE, conversão EBCDIC/ASCII, reiniciabilidade e idempotência do batch, riscos de ABEND (S0C7/S0C4) e padrões de integração (ACL, idempotência, timeouts, observabilidade). Aponte o que quebraria em produção."`
> 4. **Definition of Done (exercícios "Difícil"):** testes (ou arquivos *golden*), tratamento explícito de erro/ABEND, um mini-**ADR** com a decisão e a alternativa descartada e nenhum dado sensível em código, JCL ou logs.

### 🗺️ Mapa de Ambientes: o que dá para praticar onde

| Fases | Onde praticar | Cuidados |
| :--- | :--- | :--- |
| **0–3** (sintaxe básica, PIC/COMP-3, Copybooks, arquivos) | **GnuCOBOL 3.2** local (`cobc`) | Use o formato fixo (padrão) para treinar Área A/B. Arquivos `INDEXED` do GnuCOBOL **não são VSAM** (usam um motor ISAM próprio); `LINE SEQUENTIAL` é extensão; o `DISPLAY` sai em ASCII (não EBCDIC) e, por padrão, o `COMP` é gravado em *big-endian* (confirme no seu build). |
| **4** (JCL, IDCAMS, DFSORT) e **11** (ABEND, debug, DevOps) | **IBM Z Xplore** (z/OS real, gratuito) | Não existe equivalente local para JCL/DFSORT/SDSF. |
| **5** (Db2 embutido) | Lógica de SQL embutido: GnuCOBOL + **GixSQL** + PostgreSQL. Particularidades do *Db2 for z/OS* (DCLGEN, BIND/DBRM, DSNTIAR, SQLCA): **Z Xplore** | O container "Db2 Community Edition" é **Db2 LUW** (Linux/Unix/Windows), não z/OS: serve para treinar SQL, **não** para BIND/DBRM. |
| **6** (CICS) | **Z Xplore** (z/OS 3.1 com módulo de CICS) | O GnuCOBOL não executa `EXEC CICS`. |
| **7** (MQ) | Container do **IBM MQ (Developer)** + MQ JMS no Java | A API (MQI/JMS) é a mesma, mas a administração do MQ *for z/OS* é diferente. |
| **8–10** (arquitetura híbrida) | Local: Spring Boot + GnuCOBOL + container MQ + PostgreSQL | Não presuma que seu Spring Boot consiga acessar o Z Xplore: é uma sandbox didática e relatos da IBM indicam que a plataforma não oferece acesso à internet — **simule o legado localmente**. |

---

## 📝 Registro de Ajustes desta Revisão (nov/2026) — Auditoria da Trilha COBOL

**Veredito:** a estrutura e o foco estavam certos (EBCDIC, COMP-3, copybooks, VSAM, JCL, Db2, CICS, MQ, modernização), mas havia três tipos de problema: **(a) ambiente mal descrito** (o que dá para praticar onde), **(b) imprecisões técnicas** e **(c) lacunas frente ao mercado**. Vagas de COBOL/mainframe no Brasil em 2026 pedem de forma recorrente COBOL batch/online (CICS), JCL, VSAM, Db2/SQL e TSO/ISPF; com frequência também MQ, IMS, Easytrieve, Assembler, Natural, ChangeMan/Endevor e ferramentas de debug; e, cada vez mais, **Git/DevOps, Zowe/VS Code, integração REST (z/OS Connect) e automação de testes**.

### 1. Ambiente (o maior risco da versão anterior)
1. O container **"Db2 Community Edition" é Db2 LUW**, não Db2 for z/OS: não treina BIND/DBRM/DCLGEN/DSNTIAR.
2. O **GnuCOBOL não cobre** JCL, DFSORT, CICS nem Db2 z/OS; SQL embutido só via projetos de terceiros (GixSQL → PostgreSQL/ODBC/MySQL/Oracle/SQLite).
3. O **IBM Z Xplore** foi confirmado (gratuito; z/OS 3.1; COBOL, JCL, VSAM, Db2, CICS, RACF, IMS), mas é uma sandbox: relatos da IBM indicam que não há acesso externo, então a integração híbrida deve ser **simulada localmente**.
→ novo **Mapa de Ambientes** e avisos por fase.

### 2. Correções de precisão (verificadas em fontes oficiais/atuais)
1. **Precompiler → coprocessor:** o modo recomendado é a opção `SQL`/`CICS` do compilador; o precompiler separado é legado, e recompilar gera novo DBRM (refazer o BIND). → 5.1, 6.1
2. **JCL:** o `DISP` tem três partes (status, fim normal, fim anormal); `COND` é lógica de *bypass* (preferir `IF/THEN/ELSE`). → 4.1
3. **`FILE STATUS`** não é exigido pela linguagem (é obrigatório por padrão de qualidade); VSAM tem segundo item de status. → 3.1
4. **`COMP` e `TRUNC`**, *overpunch* do zonado e `COMP-1/2` em hexadecimal floating point. → 2.1
5. **`REDEFINES`** é proibido no nível `01` da `FILE SECTION`; `SYNC` cria *slack bytes*. → 2.2
6. **EBCDIC:** minúsculas antes das maiúsculas, letras não contíguas e armadilha do FTP em modo texto; `IBM500` não é "brasileiro" (Brasil = CCSID 037; 1140 com euro); `jdk.charsets` em imagens `jlink`. → 1.1, 9.1
7. **MQ:** *exactly-once* ponta a ponta não existe de graça; o `MsgId` é gerado pelo queue manager; conversão só para formatos conhecidos; poison messages via `BOTHRESH`/`JMSXDeliveryCount`. → 7.1
8. **Starter JMS do MQ:** a linha **4.x** acompanha o Spring Boot 4. → 7.1
9. **JZOS** não "passa parâmetros para COBOL via JNI": suas capacidades reais são `ZFile`, conversão de campos COBOL, condition codes e chamadas a DFSORT/IDCAMS. → 9.1
10. **"Record-Parser"** (não encontrei essa biblioteca): substituído por JRecord/cb2xml, legstar-v3 e Cobrix. → 9.1
11. **Nome do produto:** "IBM z/OS Connect" (V3.0.x), não mais "Enterprise Edition". → 9.1
12. **CICS Liberty + Java 25 + Spring Boot 4:** só com APARs (PH70466: Semeru ≥ 25.0.1.0, Liberty 26.0.0.3, não para SAML JVM servers; PH73084: Jakarta EE 11/Spring Boot 4); o CICS TS 6.3 base cobre Java 17/21 e Spring Boot 3. → 9.1
13. **Debezium com Db2 z/OS:** possível (`db2.platform=ZOS` desde a 2.7), mas exige ASN/licença IIDR e tem arestas. → 8.1
14. **XA/Saga:** *in-doubt*, *unknown outcome* e compensação como estorno. → 10.1
15. **Divisões COBOL:** na prática todo programa usa as quatro, mas a `ENVIRONMENT DIVISION` pode ser omitida. → 1.1
16. **Capstone:** "programa online" em GnuCOBOL não roda CICS → ajustado (processo/socket/MQ).
17. **Fase 1 prometia TSO/ISPF** e não entregava → novo **1.2**.

### 3. Módulos novos
**Fase 0** (0.1–0.7 + Projeto 0 + Teste de Nivelamento: sintaxe, variáveis, operações, condições, repetições, parágrafos e tabelas) · **1.2** z/OS na prática (TSO/ISPF, JES/SDSF, Zowe) · **1.3** STRING/INSPECT/EVALUATE e JSON/XML · **4.2** Batch corporativo (RC, restart, GDG, schedulers) · **5.2** Db2 (estático vs dinâmico, EXPLAIN/RUNSTATS) · **6.2** CICS no dia a dia (CEDF/CEMT, BMS, EIB) · **8.2** Migração e prova de equivalência · **9.2** Observabilidade e segurança híbridas · **Fase 11** ABENDs/debug, DevOps para mainframe (Git, Zowe, DBB, COBOL Check/zUnit) e ecossistema adjacente (Easytrieve, IMS, Natural, Assembler, REXX).

### 4. O que continua dependendo do seu ambiente (não dá para confirmar de fora)
- O **nível de manutenção do CICS** (APARs de Java 25/Spring Boot 4), a versão do **Enterprise COBOL** (6.x vs 4.x) e a do **Db2** na sua empresa.
- Comportamentos do **GnuCOBOL** dependem do build (motor ISAM; byte order padrão do `COMP`).
- O **acesso externo ao Z Xplore** (relato de 2023) pode ter mudado.
- Licenciamento e maturidade do **CDC** (IIDR/Debezium em z/OS): validar em POC.

### 5. Revisão 3 — ponto de partida (linguagem × ecossistema)
Recomendação aceita: a trilha misturava *aprender a linguagem* com *aprender o ambiente*. Foi criada a **Fase 0**, gradual, só de linguagem e lógica: primeiro programa e método de resolução de problemas (pseudocódigo, teste de mesa), variáveis/`PIC`/`MOVE`, operações aritméticas (`ROUNDED`, `SIZE ERROR`), condições (`IF`, `EVALUATE`, nível `88`), repetições e parágrafos (`PERFORM`), tabelas (`OCCURS`, `SEARCH`), depuração e algoritmos clássicos, com um **Projeto 0 (mini-banco em console)** e um **Teste de Nivelamento**. Os sete exemplos de código da Fase 0 foram **compilados e executados** no GnuCOBOL (um deles quebrou na primeira tentativa por passar da coluna 72 — exatamente o erro que a fase ensina a evitar). O módulo 1.1 foi enxugado para o ambiente real (os exercícios básicos migraram para a Fase 0) e o 9.1 passou a evoluir o experimento de EBCDIC do 1.1.

---

### 6. Revisão 4 — alinhamento com Java 25 / Spring Boot 4.2.0 (20/nov/2026)
1. **Fase 0 reavaliada:** está completa para entrada na linguagem COBOL: lógica, primeiro programa, `PIC`/`MOVE`, operações, condições, `PERFORM`, parágrafos, `OCCURS`, `SEARCH`, depuração e algoritmos. Não acrescentei JCL, arquivos, DB2 ou CICS à Fase 0, pois esses tópicos pertencem ao ambiente/ecossistema das fases seguintes.
2. **Java integrado atualizado:** todas as referências de integração que eram baseline `Spring Boot 4.1.2` agora apontam para **Spring Boot 4.2.0**, alinhando este documento ao arquivo Java companheiro. Boot 4.2.0 tornou-se GA em 19/nov/2026; Boot 4.1.3 foi publicado em 20/nov/2026.
3. **`SEARCH ALL`:** o exercício agora ensina que uma tabela não ordenada viola uma pré-condição e pode gerar resultado errado/não encontrar o item; não há garantia de que o runtime apresente um erro explícito.
4. **Precisão numérica:** a explicação da Fase 0 agora deixa claro que COBOL usa aritmética decimal de ponto fixo conforme o `PIC`, mas não tem precisão ilimitada. Escala, precisão intermediária, `ROUNDED`, `TRUNC`, `ARITH` e `ON SIZE ERROR` afetam o resultado.
5. **EBCDIC × endianness:** explicitado que EBCDIC é codificação de caracteres e Big-Endian é ordem de bytes; são dimensões independentes.
6. **IBM MQ:** removida qualquer leitura de garantia exactly-once universal. Syncpoint/transações dão garantias dentro dos limites participantes; a aplicação continua precisando de idempotência, deduplicação, tratamento de resultado desconhecido e reconciliação.
7. **CICS e Java 25:** reforçada a necessidade de validar a combinação exata de CICS TS, Liberty, Semeru, APARs e Spring Boot. Não inferir certificação do Boot 4.2.0 apenas porque há APARs para Java 25/Jakarta EE 11.

## 🧭 Radar do Ecossistema IBM Z (verificado em 20/nov/2026)

| Componente | Situação | Impacto na trilha |
| :--- | :--- | :--- |
| **z/OS 3.2** | GA em 30/set/2025 (suporte ao z17); o Z Xplore roda z/OS 3.1 | Fases 4–6 e 11 |
| **Enterprise COBOL 6.x** | 6.5 (2025) com suporte ao z17; a linha 6.x tem JSON/XML nativos | 1.3, 9.1 |
| **CICS TS 6.3** | Java 17/21 e Spring Boot 3; Java 25 via PH70466; Jakarta EE 11/Spring Boot 4 via PH73084 | 9.1 |
| **Db2 13 for z/OS** | Telemetria OpenTelemetry via APARs | 9.2 |
| **IBM MQ 9.4.x** | Tracing OTel (9.4.3); starter JMS 4.x para Spring Boot 4 | 7.1, 9.2 |
| **z/OS Connect 3.0.x** | Telemetria OTel (3.0.96) | 9.1, 9.2 |
| **GnuCOBOL 3.2** | Release estável vigente (jul/2023) | Fases 1–3 |
| **IBM Z Xplore** | Gratuito, baseado em desafios (COBOL, JCL, VSAM, Db2, CICS, RACF, IMS) | Fases 4–6 e 11 |
| **Spring Boot 4.2.0 / Framework 7.1** | GA em 19/nov/2026; a trilha Java companheira usa esta baseline. | Integração Java/COBOL; validar compatibilidade IBM específica antes de executar dentro do CICS. |
| **Spring Boot 4.1.3** | Patch publicado em 20/nov/2026. | Versão de comparação/migração, não a baseline principal. |

---

## 📌 Visão Geral dos Módulos

- [ ] **Fase 0:** Lógica de Programação e Sintaxe Básica de COBOL (variáveis, operações, condições, repetições, parágrafos e tabelas)
- [ ] **Fase 1:** Arquitetura Mainframe (IBM z/OS), TSO/ISPF, Ferramentas Modernas e o COBOL no Ambiente Real
- [ ] **Fase 2:** Representação de Dados em Memória (PIC, COMP, COMP-3), Copybooks e Tabelas
- [ ] **Fase 3:** Processamento Sequencial, Indexado (VSAM) e Lógica Batch Corporativa
- [ ] **Fase 4:** JCL (Job Control Language), Utilitários (DFSORT, IDCAMS) e Batch Reiniciável
- [ ] **Fase 5:** Banco de Dados Relacional DB2 para z/OS, COBOL Embebido (Embedded SQL) e Performance
- [ ] **Fase 6:** Processamento Transacional Online: CICS (Customer Information Control System)
- [ ] **Fase 7:** Mensageria Corporativa: IBM MQ (WebSphere MQ) no Mainframe e no Java 25
- [ ] **Fase 8:** Engenharia de Modernização: Strangler Fig, Anti-Corruption Layer, CDC e Prova de Equivalência
- [ ] **Fase 9:** Integração Direta COBOL <-> Java 25: z/OS Connect, CICS Liberty, Parsers Binários, Observabilidade e Segurança
- [ ] **Fase 10:** Arquitetura Híbrida de Alta Escala, Transações Distribuídas e Governança
- [ ] **Fase 11:** Produção no Mainframe: ABENDs, Depuração, DevOps e Ecossistema Adjacente

---

# Fase 0: Lógica de Programação e Sintaxe Básica de COBOL (do zero, passo a passo)

> **Esta fase ensina a *linguagem e a lógica*, não o ambiente Mainframe.** Aqui você aprende a escrever COBOL do zero — sintaxe, variáveis, operações, condições, repetições, parágrafos e tabelas — em ritmo gradual e no seu computador, com o **GnuCOBOL**. z/OS, EBCDIC, JCL, VSAM e Db2 só entram a partir da **Fase 1**.
>
> **Como compilar:** `cobc -x -fixed programa.cob -o programa` e depois `./programa`. Os exemplos usam o **formato fixo** (o que você encontrará nas empresas); as regras de coluna são detalhadas no módulo 1.1 — por ora, copie os exemplos mantendo os recuos. Se as colunas atrapalharem nas primeiras horas, `cobc -x -free` compila em formato livre, mas **converta para o formato fixo** ao chegar na Fase 1. Enquanto estuda, compile também com `-debug`: ele acusa subscript fora do limite e outros erros que, no mainframe, virariam ABEND.
>
> **Já programa em outra linguagem (ex.: Java)?** Faça o **Teste de Nivelamento** no fim da fase; se passar em todos os itens, vá direto para a Fase 1.
>
> **Método para cada exercício:** problema com suas palavras → entradas/saídas/3 exemplos (com bordas) → pseudocódigo → **teste de mesa** → código → teste → refatoração.

### 0.1 Lógica de Programação e o Primeiro Programa COBOL
- **Explicação Detalhada:**  
  - **O que é programar:** transformar um problema em **passos exatos**. Todo programa tem **entrada → processamento → saída**. *Algoritmo* é essa sequência de passos; *pseudocódigo* e *fluxograma* a descrevem sem prender-se à linguagem; o **teste de mesa** simula o algoritmo à mão (uma coluna por variável, uma linha por passo) e acha erros de lógica antes de rodar.
  - **COBOL "lê como inglês":** o código é feito de **sentenças** terminadas por **ponto** e de **verbos** (`DISPLAY`, `MOVE`, `ADD`, `IF`, `PERFORM`...). Os blocos têm terminadores explícitos (`END-IF`, `END-PERFORM`, `END-EVALUATE`).
  - **Esqueleto mínimo:** a `IDENTIFICATION DIVISION` (com `PROGRAM-ID`) e a `PROCEDURE DIVISION`, onde ficam os comandos; a `DATA DIVISION` entra quando há variáveis. As quatro divisões são vistas em detalhe no módulo 1.1.
  - **Regras de coluna, só o essencial:** coluna 7 com `*` = comentário; **Área A** (colunas 8–11): divisões, seções, parágrafos e níveis `01`; **Área B** (colunas 12–72): comandos e níveis subordinados. Nada passa da coluna 72.
  - **Entrada e saída no console:** `DISPLAY` mostra valores; `ACCEPT` lê do teclado.
  - **Três tipos de erro:** de **compilação** (leia a mensagem e a linha), de **execução** (o programa para ou aborta) e de **lógica** (roda, mas faz a coisa errada).

**Exemplo (compila no GnuCOBOL):**
```cobol
       IDENTIFICATION DIVISION.
       PROGRAM-ID. OLA.
       DATA DIVISION.
       WORKING-STORAGE SECTION.
       01 WS-NOME PIC X(20).
       PROCEDURE DIVISION.
       0000-PRINCIPAL.
           DISPLAY "QUAL E O SEU NOME?"
           ACCEPT WS-NOME
           DISPLAY "OLA, " WS-NOME
           STOP RUN.
```

- **Exercícios:**
  - **Fácil:** Compile e rode o exemplo; depois altere-o para mostrar três linhas de saída e provoque, de propósito, um erro de coluna (um `DISPLAY` na Área A) para ver a mensagem do compilador.
  - **Intermediário:** Escreva um programa que leia o nome e o ano de nascimento e exiba uma frase com a idade aproximada; classifique, com exemplos seus, um erro de compilação, um de execução e um de lógica.
  - **Difícil:** Para o problema "calcular a média de 3 notas e dizer se o aluno foi aprovado (≥ 7), está em recuperação (≥ 5) ou foi reprovado", escreva primeiro o **pseudocódigo**, um **fluxograma** (Mermaid) e o **teste de mesa** com 4 casos (incluindo as fronteiras 5 e 7); só depois codifique (módulos 0.3 e 0.4) e compare com o teste de mesa.

### 0.2 Variáveis, Tipos (`PIC`), Grupos e `MOVE`
- **Explicação Detalhada:**  
  - **Tudo tem tamanho fixo:** em COBOL você declara cada variável com seu **formato** (`PICTURE`/`PIC`) e tamanho **exato** na `WORKING-STORAGE SECTION` — não existem tipos dinâmicos.
  - **Os formatos básicos:** `PIC X(n)` (texto de `n` caracteres), `PIC 9(n)` (número inteiro positivo de `n` dígitos), `PIC S9(n)` (com sinal), `PIC 9(n)V99` (o `V` marca a vírgula decimal **implícita** — ela não ocupa espaço) e `VALUE` (valor inicial). Os formatos de armazenamento (`COMP`, `COMP-3`) ficam para a Fase 2.
  - **Níveis e grupos:** `01` é o item de topo; números maiores (`05`, `10`) são **subitens**. Um **item de grupo** (sem `PIC`) agrupa subitens e é tratado como **texto** (equivale a um `struct`/registro). *Constantes figurativas:* `SPACES`, `ZEROS`, `HIGH-VALUES`, `LOW-VALUES`.
  - **`MOVE` e as regras de preenchimento:** texto é alinhado à **esquerda**, completado com espaços e **truncado à direita**; número é alinhado pela **vírgula decimal**, completado com zeros e **truncado à esquerda** (perde o dígito mais significativo!). `INITIALIZE` zera os números e limpa os textos de um grupo.
  - **Formatar para exibir:** use um campo **editado** (`PIC ZZ,ZZ9.99`: supressão de zeros à esquerda e separadores); ele serve para exibir, não para calcular. O comportamento do `DISPLAY` de campos com `V` varia entre compiladores — por isso formate explicitamente.

**Exemplo (compila no GnuCOBOL):**
```cobol
       IDENTIFICATION DIVISION.
       PROGRAM-ID. VARIAVEIS.
       DATA DIVISION.
       WORKING-STORAGE SECTION.
       01 WS-CLIENTE.
          05 WS-NOME      PIC X(10)    VALUE "ANA".
          05 WS-IDADE     PIC 9(3)     VALUE 30.
          05 WS-SALARIO   PIC 9(5)V99  VALUE 1234.56.
       01 WS-CURTO        PIC X(5).
       01 WS-NUM3         PIC 9(3).
       01 WS-EDITADO      PIC ZZ,ZZ9.99.
       PROCEDURE DIVISION.
       0000-PRINCIPAL.
           MOVE "ABCDEFGHIJ" TO WS-CURTO
           DISPLAY "TEXTO TRUNCA A DIREITA : " WS-CURTO
           MOVE 12345 TO WS-NUM3
           DISPLAY "NUMERO TRUNCA A ESQUERDA: " WS-NUM3
           MOVE WS-SALARIO TO WS-EDITADO
           DISPLAY "SALARIO EDITADO: " WS-EDITADO
           STOP RUN.
```
Resultado esperado: `ABCDE`, `345` e `1,234.56` (o texto perdeu o final; o número perdeu o dígito mais significativo).

- **Exercícios:**
  - **Fácil:** Declare um grupo `WS-CLIENTE` com nome, idade e salário e exiba cada campo com rótulo; use `INITIALIZE` e mostre o efeito.
  - **Intermediário:** Demonstre com `MOVE` o truncamento de texto e de número, e o que acontece ao mover um texto com letras para um campo numérico (explique por que isso é perigoso e por que o módulo 0.4 ensina `IS NUMERIC`).
  - **Difícil:** Modele um registro de 80 posições (código, nome, endereço, saldo e um `FILLER` de preenchimento) e **prove** o tamanho total com `FUNCTION LENGTH`; ajuste o `FILLER` para fechar exatamente em 80.

### 0.3 Operações Aritméticas e Expressões (`ADD`, `COMPUTE`, `ROUNDED`, `SIZE ERROR`)
- **Explicação Detalhada:**  
  - **Verbos aritméticos:** `ADD`, `SUBTRACT`, `MULTIPLY` e `DIVIDE` (com `GIVING` para guardar em outro campo; `DIVIDE ... GIVING q REMAINDER r` devolve quociente e resto) e `COMPUTE` para expressões com `+ - * / **` e parênteses. `FUNCTION MOD(a, b)` calcula o resto.
  - **Aritmética decimal de ponto fixo:** campos `PIC` com escala decimal representam dígitos decimais, evitando a aproximação binária de `float`/`double`. Em um cálculo simples com escala suficiente, `0.1 + 0.2` pode resultar em `0.3` exato; isso **não significa precisão ilimitada**: o tamanho/escala dos campos, a precisão intermediária, `ROUNDED`, `TRUNC`, `ARITH` e `ON SIZE ERROR` continuam determinando o resultado.
  - **`ROUNDED`** arredonda ao valor mais próximo (sem ele, o resultado é **truncado**); **`ON SIZE ERROR`** é acionado quando o resultado **não cabe** no campo (sem ele, o resultado fica *errado em silêncio*: dígitos são perdidos). Use ambos em cálculos financeiros.
  - **O tamanho do campo importa:** o campo receptor precisa de dígitos suficientes; `PIC 9(2)V99` guarda no máximo `99.99`.

**Exemplo (compila no GnuCOBOL):**
```cobol
       IDENTIFICATION DIVISION.
       PROGRAM-ID. ARITMETICA.
       DATA DIVISION.
       WORKING-STORAGE SECTION.
       01 WS-A     PIC 9(3) VALUE 7.
       01 WS-B     PIC 9(3) VALUE 2.
       01 WS-Q     PIC 9(3).
       01 WS-R     PIC 9(3).
       01 WS-MEDIA PIC 9(2)V99.
       01 WS-PEQ   PIC 9(2).
       PROCEDURE DIVISION.
       0000-PRINCIPAL.
           DIVIDE WS-A BY WS-B GIVING WS-Q REMAINDER WS-R
           DISPLAY "QUOCIENTE " WS-Q " RESTO " WS-R
           COMPUTE WS-MEDIA ROUNDED = 10 / 3
              ON SIZE ERROR DISPLAY "NAO CABE NO CAMPO"
           END-COMPUTE
           DISPLAY "MEDIA ARREDONDADA: " WS-MEDIA
           COMPUTE WS-PEQ = 500 * 3
              ON SIZE ERROR DISPLAY "1500 NAO CABE EM PIC 99"
           END-COMPUTE
           STOP RUN.
```

- **Exercícios:**
  - **Fácil:** Calcule a média de 3 notas com uma casa decimal, comparando o resultado com e sem `ROUNDED`.
  - **Intermediário:** Faça uma folha de pagamento simples (salário bruto, adicional, desconto percentual por faixas **fictícias** e líquido) usando `COMPUTE ROUNDED ... ON SIZE ERROR`; teste as bordas das faixas.
  - **Difícil:** Implemente o **caixa de troco** (valor em centavos → menor número de notas/moedas) usando `DIVIDE ... REMAINDER`; depois reescreva a mesma lógica em Java (exercício 0.2 da trilha Java) e compare os resultados em 10 casos.

### 0.4 Condições: `IF`, `EVALUATE`, Níveis `88` e Testes de Classe
- **Explicação Detalhada:**  
  - **`IF / ELSE / END-IF`** com os operadores `=`, `NOT =`, `>`, `<`, `>=`, `<=` e `AND`/`OR`/`NOT` (use parênteses e evite as condições abreviadas, como `IF X = 1 OR 2`).
  - **Armadilha nº 1 do iniciante:** o **ponto final encerra TODOS os `IF` abertos** — por isso use `END-IF` e deixe o ponto só no fim do parágrafo.
  - **`EVALUATE`** é o `switch` do COBOL: `EVALUATE TRUE WHEN condição ... WHEN OTHER ... END-EVALUATE`.
  - **Nível `88` (nome de condição):** `01 WS-STATUS PIC X.` com `88 ATIVO VALUE "A".` permite escrever `IF ATIVO` — mais legível (aprofundado no módulo 2.2).
  - **Testes de classe:** `IS NUMERIC`, `IS ALPHABETIC` — valide a entrada **antes** de calcular.
  - **Comparações:** texto compara da esquerda para a direita, completando com espaços; número compara valor.

**Exemplo (compila no GnuCOBOL):**
```cobol
       IDENTIFICATION DIVISION.
       PROGRAM-ID. CONDICOES.
       DATA DIVISION.
       WORKING-STORAGE SECTION.
       01 WS-NOTA   PIC 99V9 VALUE 6.5.
       01 WS-DIA    PIC 9    VALUE 3.
       01 WS-STATUS PIC X    VALUE "A".
          88 ATIVO           VALUE "A".
          88 BLOQUEADO       VALUE "B".
       PROCEDURE DIVISION.
       0000-PRINCIPAL.
           IF WS-NOTA >= 7
              DISPLAY "APROVADO"
           ELSE
              IF WS-NOTA >= 5
                 DISPLAY "RECUPERACAO"
              ELSE
                 DISPLAY "REPROVADO"
              END-IF
           END-IF
           IF ATIVO
              DISPLAY "CONTA ATIVA"
           END-IF
           EVALUATE TRUE
              WHEN WS-DIA = 1 OR WS-DIA = 7
                 DISPLAY "FIM DE SEMANA"
              WHEN WS-DIA >= 2 AND WS-DIA <= 6
                 DISPLAY "DIA UTIL"
              WHEN OTHER
                 DISPLAY "DIA INVALIDO"
           END-EVALUATE
           STOP RUN.
```

**A armadilha do ponto final (compila no GnuCOBOL):** a segunda linha era para rodar *só* quando `WS-X = 2`, mas o ponto encerrou o `IF` e ela roda sempre.
```cobol
       IDENTIFICATION DIVISION.
       PROGRAM-ID. PONTO.
       DATA DIVISION.
       WORKING-STORAGE SECTION.
       01 WS-X PIC 9 VALUE 1.
       PROCEDURE DIVISION.
       0000-PRINCIPAL.
           IF WS-X = 2
              DISPLAY "X E DOIS".
              DISPLAY "DEVERIA SAIR SO QUANDO X = 2".
           STOP RUN.
```

- **Exercícios:**
  - **Fácil:** Classifique a nota de um aluno (aprovado/recuperação/reprovado) lendo-a com `ACCEPT`, validando `IS NUMERIC` antes.
  - **Intermediário:** Use `EVALUATE TRUE` para converter o número do dia da semana em nome e em "útil/fim de semana"; reproduza a armadilha do ponto final e corrija-a com `END-IF`.
  - **Difícil:** Construa uma máquina de decisão de crédito com condições compostas (idade, renda e *score*), nomes de condição `88` e `EVALUATE` aninhado, com uma tabela de 15 casos de teste que cubra todas as fronteiras.

### 0.5 Repetições (`PERFORM`) e Parágrafos
- **Explicação Detalhada:**  
  - **Parágrafo:** bloco com **nome**, terminado em ponto; é a "função" do COBOL clássico. O programa executa os parágrafos **em sequência**, a menos que você use `PERFORM` — e **cai** no parágrafo seguinte se faltar um `STOP RUN`/`GOBACK`/`EXIT`.
  - **`PERFORM` de parágrafo:** `PERFORM 1000-CALCULA`; intervalo com `PERFORM 3000-A THRU 3000-A-EXIT` (a saída costuma ser um parágrafo `EXIT` vazio).
  - **`PERFORM` com repetição:** `PERFORM n TIMES`; `PERFORM UNTIL condição` (testa **antes**; `WITH TEST AFTER` testa depois); `PERFORM VARYING i FROM 1 BY 1 UNTIL i > n` (contador), com `AFTER` para laços aninhados. Pode ser **inline** (com `END-PERFORM`) ou chamar um parágrafo.
  - **Estrutura-padrão de programa:** `0000-PRINCIPAL` chama `1000-INICIALIZA`, `2000-PROCESSA` e `3000-FINALIZA` e termina com `STOP RUN`; os números mostram a ordem lógica.
  - **`GO TO`:** reconheça (aparece no legado), mas **não escreva**.
  - **Padrões de lógica:** contador, acumulador, sentinela e *flag* — os mesmos de qualquer linguagem.

**Exemplo (compila no GnuCOBOL):**
```cobol
       IDENTIFICATION DIVISION.
       PROGRAM-ID. LACOS.
       DATA DIVISION.
       WORKING-STORAGE SECTION.
       01 WS-I     PIC 99.
       01 WS-SOMA  PIC 9(4) VALUE 0.
       PROCEDURE DIVISION.
       0000-PRINCIPAL.
           PERFORM 1000-INICIALIZA
           PERFORM 2000-PROCESSA
           PERFORM 3000-FINALIZA THRU 3000-FINALIZA-EXIT
           STOP RUN.
       1000-INICIALIZA.
           MOVE 0 TO WS-SOMA.
       2000-PROCESSA.
           PERFORM VARYING WS-I FROM 1 BY 1 UNTIL WS-I > 10
              ADD WS-I TO WS-SOMA
           END-PERFORM.
       3000-FINALIZA.
           DISPLAY "SOMA DE 1 A 10: " WS-SOMA.
       3000-FINALIZA-EXIT.
           EXIT.
```

- **Exercícios:**
  - **Fácil:** Imprima a tabuada de um número lido do teclado com `PERFORM VARYING`.
  - **Intermediário:** Escreva um programa que demonstre a diferença entre `PERFORM PARAGRAFO` (execução simples), `PERFORM PARAGRAFO THRU PARAGRAFO-EXIT` e `PERFORM VARYING`, implementando uma tabela de amortização de financiamento.
  - **Difícil:** Implemente um menu de console que repete até a opção `0` (cada opção em seu parágrafo), com validação de entrada e um acumulador de operações; documente o fluxo com pseudocódigo e teste de mesa.

### 0.6 Tabelas (`OCCURS`), Índices e Busca (`SEARCH`)
- **Explicação Detalhada:**  
  - **Tabela** = array: `05 WS-NOTA OCCURS 5 TIMES PIC 99.` Em COBOL o primeiro elemento é o **1** (não 0): `WS-NOTA(1)` a `WS-NOTA(5)`. **Duas dimensões:** `OCCURS` dentro de `OCCURS` (`WS-COL(i, j)`).
  - **Subscript × índice:** o *subscript* é uma variável numérica comum (`WS-I`); o **índice** (`INDEXED BY IX-AG`) é otimizado para tabelas e manipulado com `SET IX-AG TO 1` e `SET IX-AG UP BY 1`.
  - **Busca:** `SEARCH` (linear; comece com `SET ix TO 1`) e `SEARCH ALL` (**binária**: a tabela precisa estar **ordenada** pela chave declarada em `ASCENDING KEY`). Se a pré-condição não for cumprida, o resultado não é confiável; o runtime pode não detectar o erro.
  - **Sem rede de proteção:** acessar fora do limite pode passar **em silêncio** (corrompendo memória) ou virar o ABEND `S0C4` (módulo 11.1). Compile com `-debug` enquanto estuda: ele para o programa com a mensagem `subscript of 'WS-V' out of bounds: 7` (no mainframe, a opção equivalente é `SSRANGE`).
  - **Tabela de grupos:** cada elemento pode ser um registro (código + nome + saldo).

**Exemplo (compila no GnuCOBOL):**
```cobol
       IDENTIFICATION DIVISION.
       PROGRAM-ID. TABELAS.
       DATA DIVISION.
       WORKING-STORAGE SECTION.
       01 WS-I     PIC 99.
       01 WS-J     PIC 99.
       01 WS-NOTAS.
          05 WS-NOTA OCCURS 5 TIMES PIC 99.
       01 WS-MATRIZ.
          05 WS-LIN OCCURS 2 TIMES.
             10 WS-COL OCCURS 3 TIMES PIC 99.
       01 WS-AGENCIAS.
          05 WS-AG OCCURS 3 TIMES ASCENDING KEY IS WS-AG-COD
                   INDEXED BY IX-AG.
             10 WS-AG-COD  PIC 9(3).
             10 WS-AG-NOME PIC X(8).
       PROCEDURE DIVISION.
       0000-PRINCIPAL.
           PERFORM VARYING WS-I FROM 1 BY 1 UNTIL WS-I > 5
              COMPUTE WS-NOTA(WS-I) = WS-I * 10
           END-PERFORM
           PERFORM VARYING WS-I FROM 1 BY 1 UNTIL WS-I > 2
              AFTER WS-J FROM 1 BY 1 UNTIL WS-J > 3
              COMPUTE WS-COL(WS-I, WS-J) = WS-I * 10 + WS-J
           END-PERFORM
           DISPLAY "NOTA(3) = " WS-NOTA(3)
           DISPLAY "MATRIZ(2,3) = " WS-COL(2, 3)
           MOVE 100 TO WS-AG-COD(1)
           MOVE "CENTRO  " TO WS-AG-NOME(1)
           MOVE 200 TO WS-AG-COD(2)
           MOVE "NORTE   " TO WS-AG-NOME(2)
           MOVE 300 TO WS-AG-COD(3)
           MOVE "SUL     " TO WS-AG-NOME(3)
           SEARCH ALL WS-AG
              AT END DISPLAY "AGENCIA NAO ENCONTRADA"
              WHEN WS-AG-COD(IX-AG) = 200
                 DISPLAY "ACHOU: " WS-AG-NOME(IX-AG)
           END-SEARCH
           STOP RUN.
```

- **Exercícios:**
  - **Fácil:** Leia 10 notas em uma tabela e mostre soma, média, maior e menor.
  - **Intermediário:** Monte uma tabela de 12 meses × 3 produtos (duas dimensões) com totais por linha e por coluna.
  - **Difícil:** Carregue uma tabela de agências ordenada e faça buscas com `SEARCH` e com `SEARCH ALL`; demonstre que `SEARCH ALL` pode produzir resultado incorreto ou não encontrar o item quando a tabela **não** está ordenada; não espere necessariamente uma mensagem de erro, e rode um acesso fora do limite com e sem `-debug`.

### 0.7 Depuração, Organização do Código e Algoritmos Clássicos
- **Explicação Detalhada:**  
  - **Ler as mensagens do compilador:** erros de coluna (texto na Área errada ou além da coluna 72), ponto faltando ou sobrando, `END-IF` esquecido, variável não definida. Corrija **de cima para baixo** — um erro costuma gerar vários.
  - **Depurar:** `DISPLAY` de variáveis intermediárias (com rótulos), **teste de mesa** e `cobc -debug` para checagens em execução. Antes de depurar, reproduza o erro com a **menor entrada possível**.
  - **Organização e convenções:** prefixos de variáveis (`WS-` para *working-storage*), parágrafos numerados e com um único propósito, comentários que explicam o *porquê*, e nomes de condição `88` em vez de "números mágicos". Versione no **Git** desde o início.
  - **Algoritmos para treinar a lógica:** tabuada, FizzBuzz, fatorial, Fibonacci, primos, MDC, ordenação simples (*bubble sort*) e totais por grupo.
- **Exercícios:**
  - **Fácil:** FizzBuzz de 1 a 100 e a tabuada de 1 a 10 com `PERFORM VARYING`.
  - **Intermediário:** Liste os primos até N e calcule o MDC (Euclides) de dois números, com teste de mesa documentado.
  - **Difícil:** Ordene uma tabela de 10 notas com *bubble sort* (laços aninhados) e imprima o ranking de cada aluno, tratando empates.

---

# 🚀 Projeto Prático 0 — Mini-Banco em Console (COBOL)
> **Desafio:** um programa de console que gerencie contas **em memória** (ainda sem arquivos).
> - Menu: `1` depósito, `2` saque, `3` extrato, `0` sair (parágrafos separados, `PERFORM UNTIL`).
> - Tabela de 5 contas (`OCCURS`) com número, titular e saldo; localizar a conta por `SEARCH`.
> - Validações: `IS NUMERIC`, saldo insuficiente, conta inexistente; cálculos com `ON SIZE ERROR`.
> - Roda limpo com `cobc -debug`, está versionado no Git e traz um README com o pseudocódigo e o teste de mesa dos casos principais.

## ✅ Teste de Nivelamento / Critérios de Saída da Fase 0
Você pode seguir para a Fase 1 quando, **sem consultar**, conseguir:
1. Escrever um programa em formato fixo, sem erros de coluna.
2. Declarar um grupo com `PIC X`, `PIC 9` e `PIC 9(n)V99` e explicar o que o `V` faz.
3. Demonstrar o truncamento de um `MOVE` (texto à direita; número à esquerda).
4. Usar `COMPUTE ... ROUNDED ... ON SIZE ERROR` e explicar por que o COBOL não "erra" `0.1 + 0.2`.
5. Escrever um `EVALUATE TRUE` e explicar por que o ponto encerra todos os `IF`.
6. Escrever `PERFORM VARYING` (uma e duas dimensões) e `PERFORM ... THRU`.
7. Declarar uma tabela `OCCURS` e usar `SEARCH` e `SEARCH ALL`, explicando o pré-requisito de ordenação.
8. Compilar com `-debug` e interpretar um erro de subscript.

---

# Fase 1: Arquitetura Mainframe (z/OS), Ferramentas e o COBOL no Ambiente Real

### 1.1 O Ecossistema IBM z/OS, EBCDIC vs ASCII e Estrutura de um Programa COBOL
- **Explicação Detalhada:**  
  Diferente de servidores Linux/Windows (x86/ARM), que normalmente usam codificação **ASCII/UTF-8** e, em x86, ordem de bytes *Little-Endian*, o Mainframe IBM Z opera sob **z/OS** e arquitetura **Big-Endian**. A codificação de caracteres **EBCDIC** (*Extended Binary Coded Decimal Interchange Code*) é outro conceito: **encoding de texto e endianness são independentes**. Essa distinção é essencial ao converter campos textuais e numéricos binários separadamente.
  - **Impacto na Integração com Java:** No ASCII, os números `'0'` a `'9'` vêm antes das letras `'A'` a `'Z'`. No EBCDIC, as letras vêm **antes** dos números — e as minúsculas antes das maiúsculas —, o que muda a **ordem de classificação** (`SORT`, `ORDER BY`, comparações `>`/`<`). As letras também **não são contíguas** (há "buracos" entre `I`/`J` e `R`/`S`), então um intervalo como `'A'` a `'Z'` inclui bytes que não são letras. Existem várias *code pages* (CCSID): a `037` (EUA/Canadá/Brasil), a `1140` (037 + euro), a `1047` (z/OS UNIX) e a `500` (internacional) diferem em alguns sinais de pontuação (como `[`, `]`, `^`, `¬`, `!`).
  - **A armadilha clássica do FTP:** transferir o arquivo em **modo texto/ASCII** converte *todos* os bytes e **destrói** campos `COMP` e `COMP-3`; em **modo binário** nada é convertido, e a conversão EBCDIC→Unicode precisa ser feita **campo a campo** no Java (módulo 9.1).
  - **Estrutura Rígida das 80 Colunas (Formato Fixo)** — a Fase 0 apresentou o essencial; aqui estão o porquê e o detalhe:
    - Colunas `1-6`: Número de sequência (área ignorada na compilação).
    - Coluna `7`: Indicador (`*` para comentário, `-` para continuação de literal alfanumérico, `/` para salto de página na listagem de compilação).
    - Colunas `8-11` (**Área A**): Nomes de Divisões (`DIVISION`), Seções (`SECTION`), Parágrafos e níveis `01` e `77`.
    - Colunas `12-72` (**Área B**): Comandos executáveis (`MOVE`, `COMPUTE`, `PERFORM`, `IF`) e níveis subordinados (`05`, `10`, `15`, etc.).
    - Colunas `73-80`: Área de identificação (ignorada pelo compilador).
  - **As 4 Divisões de Todo Programa COBOL** (na prática, todo programa executável usa as quatro; a `ENVIRONMENT DIVISION` pode ser omitida quando não há arquivos nem configurações especiais):
    1. `IDENTIFICATION DIVISION`: Metadados (`PROGRAM-ID`, `AUTHOR`).
    2. `ENVIRONMENT DIVISION`: Configuração de ambiente e mapeamento entre nomes lógicos de arquivos e dispositivos físicos (`INPUT-OUTPUT SECTION`, `FILE-CONTROL`).
    3. `DATA DIVISION`: Declaração de layouts de arquivos (`FILE SECTION`), variáveis em memória (`WORKING-STORAGE SECTION`) e parâmetros recebidos via chamada externa (`LINKAGE SECTION`).
    4. `PROCEDURE DIVISION`: Lógica executável estruturada em parágrafos e seções.
  - **Término e Retorno:** `STOP RUN` encerra a *run unit* inteira; em **subprogramas** use `GOBACK` (devolve o controle ao chamador). O `RETURN-CODE` é o código que o JCL enxerga (convenção: 0 = sucesso; 4 = aviso; 8 = erro; 12 = erro grave; 16 = erro terminal). Em CICS não se usa `STOP RUN` (módulo 6.1). `CALL 'LITERAL'` é **estático** (resolvido no link-edit, com a opção padrão `NODYNAM`); `CALL identificador` é **dinâmico** (resolvido em execução).
- **Exercícios:**
  - **Fácil:** **Formato fixo de verdade:** pegue o Projeto 0 (ou qualquer exercício da Fase 0) e confira-o linha a linha contra as regras de coluna (Área A/B, coluna 7 e colunas 73–80); provoque de propósito 3 erros de coluna (ex.: `DISPLAY` na Área A, texto além da coluna 72, comentário sem `*` na coluna 7) e leia as mensagens do `cobc -x -fixed`.
  - **Intermediário:** **EBCDIC na prática** (em Java, a sua zona de conforto): converta strings para EBCDIC (`IBM037`) e mostre os bytes em hexadecimal; demonstre que `'A'` vem antes de `'1'` e que a ordenação de `["abc", "ABC", "123"]` difere entre ASCII e EBCDIC. (O componente reutilizável vem no módulo 9.1.)
  - **Difícil:** Crie uma arquitetura modularizada composta por um **Programa Principal** e um **Subprograma** compilados separadamente e acionados via `CALL 'SUBPROG' USING BY REFERENCE ... BY CONTENT ...`, demonstrando na prática a diferença entre passagem por referência (mutável pelo subprograma) e por conteúdo (protegida) através da `LINKAGE SECTION`, e devolvendo um `RETURN-CODE` (0/4/8) ao chamador com `GOBACK`.

### 1.2 z/OS na Prática: TSO/ISPF, Datasets, JES/SDSF e Ferramentas Modernas (Zowe/VS Code)
- **Explicação Detalhada:**  
  A visão geral original prometia "TSO/ISPF", mas nenhum módulo o ensinava — e é isso que o mercado cobra no primeiro dia de trabalho.
  - **Datasets (os "arquivos" do z/OS):** nomes qualificados (`HLQ.PROJ.COBOL`: até 44 caracteres, qualificadores de até 8); tipos **PS** (sequencial), **PDS/PDSE** (bibliotecas com *membros*: fontes COBOL, copybooks, JCL), **VSAM** e **GDG** (módulo 4.2). Atributos que você declara/aloca: `RECFM` (`F`, `FB`, `V`, `VB`), `LRECL` e `BLKSIZE`. O **catálogo** localiza o dataset sem que você precise saber o volume.
  - **TSO/ISPF:** a interface clássica (emulador 3270): *ISPF Edit* para editar membros e o comando `SUB` para submeter o JCL; `=3.4` (lista de datasets) para navegar; **SDSF** para acompanhar jobs e suas saídas.
  - **JES e o ciclo de vida de um job:** entrada → conversão → execução → saída (*spool*) → purge. A saída fica em `JESMSGLG`, `JESJCL`, `JESYSMSG` e nos `SYSOUT` dos seus `DD`s. Todo job termina com um **Condition Code (RC)** ou com um **ABEND** — coisas diferentes (módulo 11.1).
  - **Ferramentas modernas:** **Zowe** (CLI com `zowe zos-files`/`zos-jobs` e *Zowe Explorer* no VS Code) e extensões de linguagem (ex.: *IBM Z Open Editor*) permitem editar, versionar e submeter sem o 3270 — é o fluxo do Z Xplore. Muitas empresas ainda usam ISPF: **domine os dois**.
  - **Ambientes e mudança:** DEV → QA → PROD; nada vai para produção sem processo de gestão de mudança (módulo 11.2).
- **Exercícios:**
  - **Fácil:** No **Z Xplore**, aloque um PDS (`RECFM=FB`, `LRECL=80`), crie um membro com um "Hello" em COBOL, submeta o JCL de compilação/execução e localize a saída e o RC no SDSF (ou no Zowe Explorer).
  - **Intermediário:** Use o **Zowe CLI** para listar datasets, baixar/subir um membro e submeter um job, automatizando o ciclo editar → compilar → testar com um script local.
  - **Difícil:** Escreva um *runbook* de 1 página explicando o ciclo de vida de um job, onde achar cada `ddname` no spool, a diferença entre RC e ABEND e como diagnosticar um job que "não termina" versus um que "abenda"; valide-o provocando um RC=8 e um ABEND proposital.

### 1.3 Manipulação de Dados e Controle de Fluxo em COBOL (STRING, INSPECT, EVALUATE, JSON/XML)
- **Explicação Detalhada:**  
  Sem estes comandos você não consegue **ler** código legado de verdade — e é nele que moram as regras de negócio.
  - **Texto:** `STRING`/`UNSTRING` (concatena/divide por delimitador, com `POINTER`), `INSPECT ... TALLYING/REPLACING/CONVERTING`, *reference modification* (`CAMPO(início:tamanho)`) e funções intrínsecas (`FUNCTION CURRENT-DATE`, `NUMVAL`, `UPPER-CASE`, `LENGTH`).
  - **Fluxo:** `EVALUATE ... WHEN` (equivalente a `switch`), `IF/ELSE` com terminadores explícitos (`END-IF`, `END-PERFORM`, `END-READ`), `PERFORM UNTIL`, condições `88`, `SET ... TO TRUE`, `INITIALIZE`. Reconheça — mas **não escreva** — `GO TO` e `ALTER` (legado).
  - **O que quebra em produção:** campo numérico com lixo (espaços/`LOW-VALUES`) usado em cálculo → `S0C7` (módulo 11.1); `MOVE` alfanumérico↔numérico; **truncamento à esquerda** em `MOVE`; `COMPUTE` sem `ON SIZE ERROR`. Valide com `IF campo IS NUMERIC` **antes** de usar.
  - **JSON/XML nativos:** o Enterprise COBOL 6.x tem `JSON PARSE`/`JSON GENERATE` e `XML PARSE`/`XML GENERATE`; o GnuCOBOL 3.x oferece `JSON GENERATE` e `XML GENERATE`. O COBOL pode "falar JSON" direto com o Java, evitando parsers binários — ao custo de CPU (MIPS) e de mapear nomes de campo COBOL para nomes JSON legíveis.
- **Exercícios:**
  - **Fácil:** Valide e normalize uma linha de entrada delimitada por `;` com `UNSTRING`, `INSPECT` e `IF NUMERIC`, rejeitando registros inválidos **sem** provocar `S0C7` (ou erro equivalente).
  - **Intermediário:** Refatore um parágrafo com `GO TO` e `IF` aninhados para `EVALUATE`/`PERFORM` estruturado com condições `88`, **mantendo o comportamento** (prove com testes de caracterização: arquivos de entrada/saída *golden*).
  - **Difícil:** Gere JSON a partir de um registro (copybook) com `JSON GENERATE` no GnuCOBOL, consuma-o em um `record` Java e compare com a abordagem binária do módulo 9.1 em tamanho, CPU, manutenção e risco de erro de offset, registrando a conclusão em um mini-ADR (consulte o suporte do seu compilador ao mapeamento de nomes de campo).

---

# Fase 2: Representação de Dados, Precisão Decimal e Copybooks

### 2.1 Cláusula PICTURE (PIC), Sinais e Tipos Computacionais (USAGE)
- **Explicação Detalhada:**  
  Em sistemas bancários, tipos de ponto flutuante (`float` e `double` do Java/PHP) sofrem erros de arredondamento binário (ex.: `0.1 + 0.2 = 0.30000000000000004`). COBOL oferece **aritmética decimal de ponto fixo** por meio de campos `PIC` com escala decimal; isso evita a aproximação binária, mas o resultado continua limitado pela capacidade dos campos, escala e precisão intermediária do compilador. `ROUNDED`, `TRUNC`, `ARITH` e `ON SIZE ERROR` são parte da regra de negócio, não detalhes opcionais:
  - `PIC X(n)`: Alfanumérico (1 byte por caractere).
  - `PIC 9(n)`: Numérico zonado (`DISPLAY` - padrão, ocupa 1 byte por dígito).
  - `PIC S9(7)V99`: Numérico com sinal (`S`) e vírgula decimal implícita (`V` — não ocupa espaço físico no registro, apenas instrui o compilador sobre o alinhamento decimal).
  - **Cláusulas USAGE (Armazenamento Físico em Memória):**
    - `USAGE DISPLAY`: Padrão legível em texto (1 dígito = 1 byte). Quando há sinal, ele vai no *zone* do **último** byte (***overpunch***): `+123` = `F1 F2 C3` e `-123` = `F1 F2 D3` em EBCDIC. Lido como texto, o último dígito "vira letra" (`+123` → `12C`; `-123` → `12L`; `{` e `}` representam `+0` e `-0`) — armadilha comum ao ler arquivos no Java.
    - `USAGE COMP` (ou `BINARY`): Inteiro binário puro (Big-Endian). O tamanho segue os dígitos do `PIC`: `S9(1)`–`S9(4)` → 2 bytes; `S9(5)`–`S9(9)` → 4 bytes; `S9(10)`–`S9(18)` → 8 bytes. Equivale a `short`, `int` e `long` do Java — **com uma pegadinha:** com a opção de compilação `TRUNC(STD)` (padrão) o valor é truncado aos dígitos do `PIC` (um `PIC S9(4) COMP` guarda até `9999`, não `32767`); `TRUNC(BIN)` usa a faixa binária completa. O GnuCOBOL tem comportamento análogo (`binary-truncate`).
    - `USAGE COMP-3` (**Packed Decimal**): Formato mais crítico do universo financeiro Mainframe! Armazena **2 dígitos decimais por byte** (cada nibble de 4 bits guarda um dígito de `0` a `9`) e o último nibble à direita guarda o sinal (`C` = positivo, `D` = negativo, `F` = sem sinal; `A`/`E` também valem como positivo e `B` como negativo). Fórmula de tamanho em bytes: $\lceil (N + 1) / 2 \rceil$. Exemplo: `PIC S9(9)V99 COMP-3` (11 dígitos + 1 nibble de sinal = 12 nibbles) ocupa exatamente **6 bytes** na memória! Com número **par** de dígitos, um nibble `0` de preenchimento vai à esquerda (`PIC 9(4) COMP-3` ocupa 3 bytes).
    - `COMP-1` / `COMP-2`: ponto flutuante (4/8 bytes) — **evite em finanças**. Em z/OS podem estar em *hexadecimal floating point*, formato diferente do IEEE 754 do Java.
- **Exercícios:**
  - **Fácil:** Declare variáveis na `WORKING-STORAGE SECTION` usando `PIC`, `V` (decimal implícito), `S` (sinal) e máscaras de edição (`PIC ZZZ,ZZ9.99-` e `PIC $$$,$$9.99CR`) para formatar valores monetários negativos e positivos com supressão de zeros à esquerda; use `DECIMAL-POINT IS COMMA` (em `SPECIAL-NAMES`) para obter o formato brasileiro `1.234,56`.
  - **Intermediário:** Escreva um programa que realize cálculos financeiros complexos usando `COMPUTE ... ROUNDED ON SIZE ERROR` e demonstre o truncamento silencioso que ocorre quando `ROUNDED` e `ON SIZE ERROR` são omitidos; compare também `TRUNC(STD)` vs `TRUNC(BIN)` (ou `binary-truncate` no GnuCOBOL) em um campo `PIC S9(4) COMP`.
  - **Difícil:** Crie um programa COBOL que grave em um arquivo **binário** (`ORGANIZATION IS SEQUENTIAL` — não `LINE SEQUENTIAL`, que acrescenta quebras de linha) um registro contendo `PIC X(10)`, `PIC S9(9) COMP` e `PIC S9(11)V99 COMP-3` (calcule o tamanho de cada campo e do registro: 10 + 4 + 7 = 21 bytes), com valores positivos, negativos e zero. Em seguida, escreva uma classe em **Java 25** que leia os bytes brutos e decodifique os nibbles do `COMP-3` para `java.math.BigDecimal` (escala 2), o `COMP` como inteiro *big-endian* e o texto (ASCII se vier do GnuCOBOL; EBCDIC `IBM037` se vier de um z/OS), **validando o nibble de sinal**.

### 2.2 Copybooks e Redefinição de Memória (`REDEFINES` e `88-Levels`)
- **Explicação Detalhada:**  
  - **Copybooks (`.cpy`):** São trechos de código compartilhados (equivalentes a DTOs/Records/Contratos) incluídos em múltiplos programas através da diretiva `COPY NOME-COPYBOOK REPLACING ...`. Eles definem o layout exato de registros de arquivos, tabelas DB2 e mensagens IBM MQ. São o **contrato de dados** do legado: mudar um copybook propaga para todos os programas que o incluem (recompilação em cascata), para arquivos, tabelas e mensagens — trate-o como uma **API versionada**.
  - **`REDEFINES`:** Permite que duas ou mais descrições de dados compartilhem exatamente o **mesmo endereço físico de memória** (semelhante a uma `union` em C). Muito usado quando um arquivo possui múltiplos tipos de registro (Header, Detalhe, Trailer) na mesma área de buffer. *Cuidado:* no nível `01` da `FILE SECTION` o `REDEFINES` é proibido — vários `01` sob o mesmo `FD` já se sobrepõem implicitamente; use `REDEFINES` na `WORKING-STORAGE` ou em níveis subordinados.
  - **Nível `88` (Condition Names):** Define condições booleanas semânticas associadas a uma variável, tornando o código legível (`IF CONTA-ATIVA` em vez de `IF WS-STATUS = 'A'`).
  - **`SYNCHRONIZED` e *slack bytes*:** a cláusula `SYNC` alinha itens binários em fronteiras de meia-palavra/palavra e pode inserir **bytes de preenchimento** invisíveis no registro, mudando os offsets — o parser Java precisa conhecê-los.
  - **Copybook → Java:** cada copybook corresponde a um `record`/DTO Java (trilha Java, módulo 4.5) — mas com offsets, tamanhos em bytes, EBCDIC e `COMP-3` (módulo 9.1).
- **Exercícios:**
  - **Fácil:** Crie um Copybook `CPYCONTA.cpy` contendo a estrutura hierárquica de uma conta bancária com níveis `01`, `05`, `10` e condições de nível `88` para status (`ATIVA`, `BLOQUEADA`, `ENCERRADA`), e importe-o em um programa usando `COPY`.
  - **Intermediário:** Modele um layout de arquivo de remessa bancária de 100 bytes utilizando a cláusula `REDEFINES` (na `WORKING-STORAGE`) para interpretar dinamicamente o mesmo buffer como `REG-HEADER` (tipo `0`), `REG-TRANSACAO` (tipo `1`) ou `REG-TRAILER` (tipo `9`).
  - **Difícil:** Implemente uma tabela em memória unidimensional e bidimensional usando `OCCURS ... TIMES` e `OCCURS ... DEPENDING ON` (tabela de tamanho variável), realizando buscas binárias de alta velocidade com `SEARCH ALL` (que exige `ASCENDING KEY`) e comparando com busca sequencial `SEARCH`; inclua um teste demonstrando que, quando a tabela **não** está ordenada, `SEARCH ALL` pode retornar resultado incorreto ou não localizar um item; não dependa de uma mensagem de erro explícita.

---

# Fase 3: Processamento de Arquivos, VSAM e Lógica Batch Corporativa

### 3.1 Arquivos Sequenciais, VSAM (KSDS, ESDS, RRDS) e `FILE STATUS`
- **Explicação Detalhada:**  
  No Mainframe, além de bancos relacionais, sistemas de altíssimo throughput utilizam **VSAM (Virtual Storage Access Method)**:
  - **ESDS (Entry-Sequenced Data Set):** Arquivo sequencial puro (logs, trilhas de auditoria).
  - **KSDS (Key-Sequenced Data Set):** Arquivo indexado por chave primária (e chaves alternativas), com índice hierárquico (estrutura do tipo B+), permitindo leitura sequencial e acesso direto por chave (`READ ... KEY IS ...`), além de posicionamento com `START` para navegar (*browse*) a partir de uma chave.
  - **RRDS (Relative Record Data Set):** Acesso direto pelo número relativo do registro.
  - **Arquivos sequenciais no z/OS:** são arquivos de **registros** (QSAM) cujos atributos (`RECFM`, `LRECL`, `BLKSIZE`) vêm do JCL/catálogo; `LINE SEQUENTIAL` é uma extensão do GnuCOBOL.
  - **`FILE STATUS`:** Variável `PIC X(2)`. A linguagem não a exige, mas qualquer padrão de qualidade sério sim (sem ela, um erro de I/O pode virar ABEND). Nunca confie apenas em `AT END` ou `INVALID KEY`; todo comando de I/O (`OPEN`, `READ`, `WRITE`, `REWRITE`, `DELETE`, `CLOSE`) deve verificar o código de retorno (`00` = sucesso, `10` = fim de arquivo, `21` = erro de sequência, `22` = chave duplicada, `23` = registro não encontrado, `35` = arquivo inexistente no `OPEN`, `39` = atributos do arquivo diferentes do `FD`, `41`–`49` = erros de estado/uso, como abrir um arquivo já aberto). Em VSAM, declare também o **segundo item de status** (`FILE STATUS IS FS FS-VSAM`: *return code*, *function code* e *feedback code*) para descobrir a causa real.
- **Exercícios:**
  - **Fácil:** Crie um programa COBOL que leia um arquivo sequencial de clientes (`ORGANIZATION IS LINE SEQUENTIAL` no GnuCOBOL; no z/OS seria um QSAM `RECFM=FB`), valide os dados e grave um arquivo de saída contendo apenas os clientes elegíveis, verificando o `FILE STATUS` após cada operação.
  - **Intermediário:** Crie um programa que manipule um arquivo indexado (**KSDS** — `ORGANIZATION IS INDEXED`, `ACCESS MODE IS DYNAMIC`), executando operações de inserção (`WRITE`), leitura direta por chave (`READ`), posicionamento (`START`), atualização (`REWRITE`) e exclusão (`DELETE`) com tratamento completo de `FILE STATUS` (`22`, `23`).
  - **Difícil:** Implemente o algoritmo clássico mais importante do mundo Batch Mainframe: o **Balance Line (Batimento / Merge de Dois Arquivos Sequenciais Ordenados)** — onde um arquivo Mestre (`MASTER-OLD`) e um arquivo de Movimento (`MOVIMENTOS`) ordenados pela mesma chave são percorridos simultaneamente em uma única passada $O(N + M)$ para gerar um novo arquivo Mestre atualizado (`MASTER-NEW`) e um relatório de rejeições. Use `HIGH-VALUES` como sentinela de fim de arquivo, trate **movimentos com chave duplicada** (várias transações para o mesmo mestre) e **movimentos sem mestre** (rejeição) e emita **totais de controle** (lidos/gravados/rejeitados).

---

# Fase 4: JCL (Job Control Language), Utilitários e Batch Corporativo

> **Ambiente:** esta fase exige z/OS real — pratique no **IBM Z Xplore** (módulo 1.2).

### 4.1 Estrutura de JCL: JOB, EXEC, DD, Condicionais e Utilitários
- **Explicação Detalhada:**  
  No z/OS, programas Batch não são executados diretamente pela linha de comando como no Linux; eles são submetidos ao subsistema **JES2/JES3** através de scripts **JCL**:
  - `//JOBNAME JOB ...`: Identifica o trabalho, conta de faturamento, classe de execução e limites de tempo/memória.
  - `//STEP01 EXEC PGM=...`: Executa um programa compilado ou uma Procedure catalogada (`PROC`, com parâmetros simbólicos).
  - `//DDNAME DD DSN=...,DISP=(NEW,CATLG,DELETE)`: Conecta o nome lógico declarado no `SELECT ... ASSIGN TO DDNAME` do COBOL ao arquivo físico real (*Dataset*) no disco/fita. O `DISP=(status,normal,anormal)` tem **três** partes: o estado inicial do dataset (`NEW`, `OLD`, `SHR`, `MOD`), o que fazer no **fim normal** (`KEEP`, `DELETE`, `CATLG`, `UNCATLG`, `PASS`) e o que fazer em **fim anormal/ABEND** (`KEEP`, `DELETE`, `CATLG`, `UNCATLG`). Dados in-stream: `//SYSIN DD *`; saídas de spool: `SYSOUT=*`.
  - **Fluxo condicional:** prefira o bloco `IF/THEN/ELSE/ENDIF`. O parâmetro `COND=` tem lógica **invertida** (o step é *pulado* quando o teste é verdadeiro) e, sem o nome do step, avalia **todos** os steps anteriores.
  - **Utilitários Padrão:**
    - `IEFBR14`: Programa "nulo" usado para alocar ou deletar datasets via parâmetros `DISP`.
    - `IDCAMS`: Gerenciador de arquivos VSAM e catálogo (criação via `DEFINE CLUSTER`, cópia/backup via `REPRO`, inspeção via `LISTCAT`).
    - `DFSORT` / `SYNCSORT` (Precisely): Ordenação, filtragem e reformatação de dezenas de milhões de registros em segundos fora do COBOL; `ICETOOL` para operações compostas (contagens, comparações, divisão de arquivos).
- **Exercícios:**
  - **Fácil:** Escreva um JCL completo documentado contendo 3 steps: Step 1 deletando arquivos temporários antigos com `IEFBR14`, Step 2 executando um programa COBOL (`PGM=ATUALIZA`) com mapeamento de `DD` de entrada e saída, e Step 3 condicional — `//IF1 IF (STEP02.RC = 0) THEN ... //ENDIF` (preferível) ou `COND=(0,NE,STEP02)` — que só executa se o Step 2 terminar com `RETURN-CODE = 0`. Explique, em um comentário, por que `COND` é lógica de *bypass*.
  - **Intermediário:** Escreva um script de comandos para o utilitário **IDCAMS** criando um cluster VSAM KSDS (`DEFINE CLUSTER`) definindo tamanho de registro, posição e tamanho da chave (`KEYS`), espaço em cilindros e carregando dados iniciais com `REPRO`; confira o resultado com `LISTCAT`.
  - **Difícil:** Escreva um step JCL utilizando **DFSORT** (com parâmetros `SORT FIELDS`, `INCLUDE COND`, `OUTREC FIELDS`) para ordenar um arquivo de $10$ milhões de transações por agência e conta, filtrar apenas débitos acima de R$ 5.000,00 e reformatar o layout de saída antes de entregá-lo ao programa COBOL.

### 4.2 Batch Corporativo: Códigos de Retorno, Restart/Checkpoint, GDG e Schedulers
- **Explicação Detalhada:**  
  Batch sênior não é "um programa que roda": é um **fluxo reiniciável, auditável e dentro da janela**.
  - **Janela batch, dependências e schedulers:** o processamento noturno é orquestrado por schedulers (Control-M, IBM Workload Scheduler, CA-7) com dependências entre jobs e SLAs de término.
  - **GDG (*Generation Data Group*):** versões de um dataset acessadas por geração relativa — `(+1)` cria a nova, `(0)` é a atual, `(-1)` a anterior; o `LIMIT` define quantas gerações são mantidas (`IDCAMS DEFINE GDG`).
  - **Códigos de retorno padronizados:** o programa define `RETURN-CODE` (0/4/8/12/16) e o JCL decide o fluxo; **ABEND** é falha não tratada (módulo 11.1) — nunca confunda os dois.
  - **Restart/Checkpoint:** todo batch longo precisa ser **reiniciável**: grave a posição (última chave/contador) em uma tabela/arquivo de controle **no mesmo commit** dos dados e retome dali; o JCL oferece `RESTART=` para reiniciar a partir de um step. Reprocessar não pode duplicar efeitos (**idempotência**).
  - **Totais de controle e reconciliação:** contadores de lidos/gravados/rejeitados, *hash totals* e trailer com totais (módulo 2.2); rejeições vão para um arquivo próprio com o **motivo**.
- **Exercícios:**
  - **Fácil:** Defina um GDG com `IDCAMS` (`LIMIT(7)`), execute o job três vezes gerando `(+1)` e depois leia `(0)` e `(-1)`.
  - **Intermediário:** Torne o **Balance Line** (módulo 3.1) reiniciável: grave um checkpoint a cada N registros, simule um ABEND no meio e retome **sem duplicar** saídas.
  - **Difícil:** Projete o fluxo noturno de 5 jobs (extração → validação → processamento → relatório → arquivamento) com dependências, códigos de retorno, tratamento de falha, reprocessamento e totais de controle; documente os SLAs e o plano de contingência para "o job 3 falhou às 03h".

---

# Fase 5: DB2 para z/OS e COBOL Embebido (Embedded SQL)

> **Ambiente:** a lógica de SQL embutido (cursores, `SQLCODE`, *host variables*) pode ser treinada com GnuCOBOL + GixSQL + PostgreSQL; DCLGEN, BIND/DBRM e DSNTIAR só no **Z Xplore**. O container "Db2 Community Edition" é Db2 **LUW**, não z/OS (veja o Mapa de Ambientes).

### 5.1 Coprocessador SQL, DCLGEN, Cursores, `SQLCODE` e Concorrência no DB2
- **Explicação Detalhada:**  
  O DB2 no Mainframe possui particularidades arquiteturais críticas:
  - **Ciclo de Preparação:** O código fonte contém blocos `EXEC SQL ... END-EXEC`. O modo recomendado hoje é o **Db2 coprocessor**: o próprio compilador COBOL (opção `SQL`) processa os blocos, gera o código equivalente e grava o **DBRM** (*Database Request Module*) no `DBRMLIB`. O **Db2 Precompiler** (passo separado, antes do compilador) continua suportado, mas é o caminho legado. O DBRM segue para o **BIND**, que o transforma em um **Package** (e, se usado, em um **Plan** via `PKLIST`) com o **plano de acesso** gravado no catálogo do DB2. *Atenção:* recompilar gera um **novo DBRM** (novo *timestamp*) — é preciso refazer o BIND (o mesmo raciocínio vale para a tradução dos `EXEC CICS`, módulo 6.1).
  - **DCLGEN:** Ferramenta que lê a tabela no DB2 e gera automaticamente o Copybook COBOL correspondente (declaração da tabela e *host variables*) e, opcionalmente, a estrutura de **Variáveis Indicadoras de Nulo** (`NULL Indicators` - `PIC S9(4) COMP`, onde `-1` indica `NULL` no banco).
  - **Cursores:** Como o COBOL processa um registro por vez, consultas que retornam múltiplas linhas exigem `DECLARE CURSOR`, `OPEN`, `FETCH` em loop até `SQLCODE = +100` (*Not Found*), e `CLOSE`.
  - **Locks e Concorrência:** Níveis de isolamento (`UR` - leitura não confirmada, `CS` - Cursor Stability, `RS` - Read Stability, `RR` - Repeatable Read), cláusula `FOR UPDATE OF` / `WHERE CURRENT OF`, e tratamento de `SQLCODE -911` (Deadlock/Timeout **com** rollback automático da unidade de trabalho) e `-913` (Deadlock/Timeout **sem** rollback da unidade de trabalho — o programa decide). Use `SQLCODE` (específico do Db2) e `SQLSTATE` (portável).
  - **SQL estático é a regra** em batch e CICS: o plano de acesso é definido no BIND (previsível e auditável); SQL dinâmico só com justificativa (módulo 5.2).
- **Exercícios:**
  - **Fácil:** Escreva a estrutura completa de um programa COBOL com SQL embebido que consulte uma conta pelo número (`SELECT ... INTO :HOST-VARS`), tratando campos anuláveis com **Null Indicators** e verificando `SQLCODE` (`0`, `+100`, negativos).
  - **Intermediário:** Implemente uma rotina de atualização em lote usando um **Cursor DB2** declarado com `WITH HOLD` (para manter o cursor aberto após commits intermediários) e `FOR UPDATE OF SALDO`, realizando `COMMIT` controlado a cada $1.000$ registros processados para evitar estourar a tabela de locks do DB2. Após o `COMMIT`, o cursor continua aberto, mas é preciso um novo `FETCH` antes do próximo `UPDATE ... WHERE CURRENT OF`; grave o checkpoint (última chave) na mesma unidade de trabalho para permitir restart (módulo 4.2).
  - **Difícil:** Desenvolva um subprograma centralizado de tratamento de erros DB2 que receba a `SQLCA` (*SQL Communication Area*), decodifique códigos críticos (`-803` chave duplicada, `-811` mais de uma linha no SELECT INTO, `-911` deadlock, `-904` recurso indisponível), formate a mensagem diagnóstica com `DSNTIAR` e acione uma rotina controlada de *ABEND* (ex: `CEE3ABD`).

### 5.2 Db2 for z/OS na Prática: SQL Estático vs Dinâmico, EXPLAIN/RUNSTATS e Performance
- **Explicação Detalhada:**  
  Um desenvolvedor sênior de Db2 não é DBA — mas escreve SQL que o DBA consegue otimizar.
  - **Estático vs dinâmico:** *estático* = *access path* escolhido no **BIND** (estável, auditável, com autorização por package); *dinâmico* = preparado em execução (flexível, mas com variação de plano e custo de *prepare*).
  - **EXPLAIN e estatísticas:** o `EXPLAIN` mostra se o otimizador usa índice ou varre o *tablespace*; as decisões dependem das estatísticas do catálogo (`RUNSTATS`) — após mudar volumes/estatísticas, um `REBIND` pode alterar o plano (para melhor ou pior: mantenha *baselines* do plano anterior).
  - **SQL que o otimizador entende:** predicados **sargable** (sem função sobre a coluna indexada, sem `LIKE '%X'`), evite `SELECT *`, use `FETCH FIRST n ROWS ONLY`, prefira operações **por conjunto** (um `UPDATE ... WHERE`, `INSERT ... SELECT`) a loops de `FETCH` + `UPDATE` linha a linha e controle a frequência de `COMMIT`.
  - **Tipos e mapeamento:** `DECIMAL(p,s)` ↔ `COMP-3`; `VARCHAR` → *host variable* com nível `49` (tamanho + texto); `DATE`/`TIMESTAMP` ↔ texto formatado; **indicadores de nulo** sempre.
- **Exercícios:**
  - **Fácil:** Para `WHERE UPPER(NOME) = 'ANA'` e `WHERE NOME LIKE '%ANA'`, explique por que impedem o uso de índice e reescreva-as de forma *sargable* (ex.: coluna normalizada e indexada; busca por prefixo).
  - **Intermediário:** No Z Xplore (se o desafio de Db2 permitir) — ou no Db2 LUW do container, cujo conceito de plano de acesso é equivalente —, gere o plano (`EXPLAIN`) de uma consulta antes e depois de criar um índice composto e interprete a diferença (a ordem das colunas importa).
  - **Difícil:** Converta um loop de `FETCH` + `UPDATE` linha a linha em um único `UPDATE ... WHERE` (ou `INSERT ... SELECT`), comparando número de chamadas, tempo e locks; explique quando o cursor continua sendo necessário (ex.: regra que depende de estado entre linhas).

---

# Fase 6: Processamento Transacional Online — CICS

> **Ambiente:** o GnuCOBOL não executa `EXEC CICS`; pratique no **Z Xplore** (módulo de CICS no z/OS 3.1).

### 6.1 Arquitetura CICS, Pseudo-Conversacional, `COMMAREA` e `CHANNELS/CONTAINERS`
- **Explicação Detalhada:**  
  Enquanto o Batch processa milhões de registros offline durante a madrugada, o **CICS** é o monitor transacional online que atende milhares de transações por segundo em tempo real (caixas eletrônicos, PIX, internet banking, APIs).
  - **Preparação do programa:** os comandos `EXEC CICS` precisam ser **traduzidos** (opção `CICS` do compilador — *coprocessor* — ou tradutor separado), o módulo é link-editado e o programa/transação é **definido** ao CICS (RDO/`CEDA`).
  - **Programação Pseudo-Conversacional:** Regra padrão do terminal 3270. O programa CICS não fica parado esperando o usuário responder (isso prenderia recursos). Ele processa a requisição, envia a resposta e encerra a tarefa (`EXEC CICS RETURN TRANSID('TX01') COMMAREA(WS-COMM) END-EXEC`), salvando o estado na `COMMAREA` (limitada a ~32 KB) ou nos modernos **Channels e Containers** (sem esse teto). Chamadas vindas de API/MQ/z/OS Connect nem têm "conversa": são requisição-resposta.
  - **Quase-Reentrância:** Múltiplos usuários executam o mesmo programa carregado na memória simultaneamente; o CICS aloca uma cópia isolada da `WORKING-STORAGE` para cada tarefa, mas exige que o código nunca se auto-modifique. Programas **threadsafe** (`CONCURRENCY(THREADSAFE)`) podem rodar em TCBs abertos (menos contenção no TCB principal) — pré-requisito para escalar com Db2 e Java.
  - **Término:** programas CICS terminam com `EXEC CICS RETURN` (ou `GOBACK`); **não** use `STOP RUN`.
  - **Controle Transacional:** `EXEC CICS SYNCPOINT` (commit) e `EXEC CICS SYNCPOINT ROLLBACK`; o CICS coordena a unidade de trabalho entre VSAM, Db2 e MQ.
  - **Erros:** trate sempre o `RESP`/`RESP2` de cada comando (constantes `DFHRESP(...)`); o legado `HANDLE CONDITION` deve ser apenas reconhecido, não escrito.
- **Exercícios:**
  - **Fácil:** Escreva um programa transacional CICS simples que receba uma requisição via `DFHCOMMAREA`, consulte um dado e retorne a resposta atualizada no `COMMAREA` utilizando `EXEC CICS RETURN`.
  - **Intermediário:** Refatore uma transação CICS limitada pelo teto de 32KB da `COMMAREA` para utilizar **Channels e Containers** (`EXEC CICS GET CONTAINER`, `EXEC CICS PUT CONTAINER`), permitindo trafegar payloads grandes de forma estruturada com múltiplos containers tipados.
  - **Difícil:** Implemente uma transação CICS **modular** que invoque outro programa via `EXEC CICS LINK PROGRAM('SUBCICS') CHANNEL('CH-PAGTO')` (e, opcionalmente, em outra região via DPL com `SYSID`), trate condições de erro via `RESP` e `RESP2` (nunca use `HANDLE CONDITION` legado) e garanta atomicidade entre operações VSAM e DB2 usando `SYNCPOINT` e `SYNCPOINT ROLLBACK`.

### 6.2 CICS no Dia a Dia: Transações Utilitárias, BMS, `EIB` e Diagnóstico
- **Explicação Detalhada:**  
  - **Transações fornecidas pela IBM:** `CEDA` (definição de recursos), `CEMT` (consulta e comandos sobre programas, transações e arquivos — ex.: `NEWCOPY`/`PHASEIN` para carregar uma nova versão), `CECI` (interpretador de comandos), `CEDF` (depurador de execução: mostra cada `EXEC CICS`, seus argumentos e o `RESP`), `CEBR` (navegar em filas de *temporary storage*) e `CESN` (sign-on).
  - **BMS e 3270:** mapas de tela (macros `DFHMSD`/`DFHMDI`/`DFHMDF`; `SEND MAP`/`RECEIVE MAP`). É legado, mas onipresente: na modernização, **exponha a regra como API** (z/OS Connect/Liberty) em vez de reescrever as telas.
  - **EIB (*EXEC Interface Block*):** campos como `EIBCALEN` (tamanho da `COMMAREA`; `0` = primeira entrada na transação), `EIBTRNID` e `EIBRESP`. O padrão pseudo-conversacional começa com `IF EIBCALEN = 0`.
  - **Recursos auxiliares:** *Temporary Storage* (TS) e *Transient Data* (TD) para filas internas; `START` para transações assíncronas.
  - **Abend típico:** `ASRA` = interrupção de programa (o equivalente CICS dos `S0Cx`, como `S0C7`/`S0C4`) — investigue com `CEDF`, dump e listagem de compilação (módulo 11.1).
- **Exercícios:**
  - **Fácil:** Use o `CEDF` para depurar a transação do módulo 6.1: acompanhe cada `EXEC CICS`, os valores de `EIBRESP` e o conteúdo da `COMMAREA`.
  - **Intermediário:** Implemente uma transação pseudo-conversacional com um mapa BMS simples (entrada do número da conta → saída do saldo), usando `EIBCALEN` para distinguir a primeira entrada, e trate `PF3` e erros de entrada.
  - **Difícil:** Provoque um `ASRA` (ex.: dado numérico inválido), localize o offset da instrução na listagem de compilação e o campo culpado, corrija e documente a análise de causa-raiz.

---

# Fase 7: Mensageria Corporativa — IBM MQ no Mainframe e no Java 25

> **Ambiente:** use o container do **IBM MQ (Developer)** + MQ JMS no Java. A API (MQI/JMS) é a mesma do MQ for z/OS, mas a administração difere.

### 7.1 Filas Persistentes, Triggering, Correlação e Integração Assíncrona
- **Explicação Detalhada:**  
  O **IBM MQ** é o middleware de mensageria mais usado para conectar Mainframes a plataformas distribuídas (**Java 25 / Spring Boot 4.2.0**). Entrega mensagens **persistentes** e oferece garantias transacionais de enfileiramento/consumo com *syncpoint* e unidade de trabalho; pode participar de transações coordenadas (CICS, RRS, Db2). Não transforme isso na promessa de entrega exatamente uma vez em todo o fluxo. **Exactly-once ponta a ponta** entre MQ, Java e PostgreSQL não existe "de graça" — projete **idempotência**, controle de duplicatas e reconciliação (módulo 10.1):
  - **Padrão Request/Reply Assíncrono:** O serviço Java publica uma mensagem em uma fila de requisição (`QL.PAGTO.REQ`) informando no cabeçalho MQMD (`MQ Message Descriptor`) a fila de resposta (`ReplyToQ`/`ReplyToQMgr`); o `MsgId` é gerado pelo queue manager (`MQPMO_NEW_MSG_ID`). O programa COBOL CICS (acionado por *MQ Triggering* — tipos `FIRST`, `EVERY` e `DEPTH` — ou por um listener contínuo) lê a mensagem, processa no DB2 e grava a resposta na `ReplyToQ` copiando o `MsgId` da requisição para o `CorrelId` da resposta; o requisitante recebe a resposta com um seletor por `CorrelId` (`JMSCorrelationID`).
  - **Conversão de Dados no MQ:** o MQMD carrega o `CodedCharSetId` (CCSID) e o `Encoding` do corpo. A conversão automática no `MQGET` (`MQGMO_CONVERT`) vale para formatos conhecidos como `MQFMT_STRING`; **estruturas com campos binários** (`COMP`/`COMP-3`) exigem um *exit* de conversão de dados ou, mais simples, **não converter no MQ** (`MQFMT_NONE`) e fazer o *parse* explícito no Java (módulo 9.1). Alternativa: o COBOL gerar JSON em UTF-8 (CCSID 1208; módulo 1.3).
  - **Mensagens venenosas e DLQ:** configure o limite de *backout* na fila (`BOTHRESH`) e a fila de reenvio (`BOQNAME`); o `BackoutCount` do MQMD aparece no JMS como `JMSXDeliveryCount`. A *Dead-Letter Queue* é um atributo do queue manager (`DEADQ`).
  - **Spring Boot:** use `com.ibm.mq:mq-jms-spring-boot-starter` na **linha 4.x**, alinhada ao Spring Boot 4 / Jakarta Messaging (a 4.0.x depende do cliente Jakarta do MQ 9.4).
- **Exercícios:**
  - **Fácil:** Escreva os comandos MQSC para definir uma Fila Local (`DEFINE QLOCAL`), configurar a Dead-Letter Queue do queue manager (`ALTER QMGR DEADQ(...)`) e uma fila configurada para *Triggering* automático de uma transação CICS (`TRIGGER TRIGTYPE(FIRST) INITQ(...) PROCESS(...)`).
  - **Intermediário:** Implemente o lado COBOL (usando chamadas `MQOPEN`, `MQGET`, `MQPUT`, `MQCLOSE` — e `MQCONN`/`MQDISC` fora do CICS) de um serviço servidor que lê mensagens de requisição, processa uma regra de negócio e devolve a resposta correlacionada copiando `MQMD-MSGID` para `MQMD-CORRELID`. *(No GnuCOBOL local as chamadas MQI exigem as bibliotecas cliente do MQ e os copybooks do MQ; se isso for inviável, simule o servidor por processo/socket e mantenha a **mesma semântica de correlação**.)*
  - **Difícil:** Implemente o lado cliente em **Java 25 + Spring Boot 4.2.0** (utilizando Virtual Threads e `com.ibm.mq:mq-jms-spring-boot-starter` 4.x) que envia uma mensagem com payload formatado em layout posicional COBOL, aguarda a resposta correlacionada pelo `JMSCorrelationID` com timeout estrito, trata mensagens venenosas (*poison messages*) via `JMSXDeliveryCount`/`BOTHRESH` e implementa **consumo idempotente**.

---

# 🚀 Projeto Prático Sugerido 1 (Opcional)
> **Desafio:** Crie um **Simulador de Autorizador de Cartões Híbrido (Java 25 / Spring Boot 4.2.0 + GnuCOBOL)**.
> - Um endpoint REST em **Spring Boot 4.2.0** recebe uma transação de compra em JSON.
> - O serviço Java serializa o payload para um registro posicional de tamanho fixo (incluindo campos decimais formatados segundo o Copybook) e aciona o núcleo autorizador escrito em **COBOL** (via fila IBM MQ — container — ou processo/socket, já que o GnuCOBOL não executa CICS).
> - O programa COBOL valida o limite, atualiza o saldo com precisão decimal exata, gera um código de autorização e devolve o buffer de resposta ao Java, que o converte de volta para JSON com respostas de erro em RFC 9457 (`ProblemDetail`).

---

# Fase 8: Engenharia de Modernização (Legado para Cloud/Java 25)

### 8.1 Padrões Arquiteturais de Modernização: Strangler Fig, ACL e CDC
- **Explicação Detalhada:**  
  Reescrever um sistema Mainframe de 30 anos do zero ("Big Bang Rewrite") é uma das apostas mais arriscadas da engenharia de software. Engenheiros seniores aplicam estratégias evolutivas seguras:
  1. **Strangler Fig Application (Figueira Estranguladora):** Coloca-se uma camada de roteamento (API Gateway / Proxy) na frente do legado. Novas funcionalidades e domínios migrados passam a ser atendidos pelos novos microsserviços Java 25, enquanto o restante continua fluindo para o COBOL até que o legado seja gradualmente esvaziado. Roteie por **capacidade de negócio** (ou por cliente/percentual), com *feature flags* e *dark launch* (tráfego espelhado) antes de virar a chave.
  2. **Anti-Corruption Layer (ACL):** Camada tradutora escrita em Java que isola o modelo de domínio limpo do novo sistema contra os conceitos arcaicos, siglas crípticas (`WS-CD-CLI-01`) e códigos de status numéricos do COBOL.
  3. **Change Data Capture (CDC) & Offloading:** Leituras pesadas no DB2 consomem CPU do Mainframe (**MIPS / MSU**) e podem elevar o custo de software, que depende desse consumo (ex.: o pico da média móvel de 4 horas no modelo MLC; existem modelos alternativos, como o *Tailored Fit Pricing*). Usam-se ferramentas de CDC — **IBM Data Replication** (ex-InfoSphere CDC/IIDR), **Qlik Replicate** e **Debezium** — para replicar alterações para bancos Cloud (PostgreSQL) ou tópicos **Apache Kafka**, permitindo que aplicações Java 25 consultem dados sem consumir MIPS. *Nuances:* o conector Db2 do Debezium usa a infraestrutura de captura ASN, exige licença do IIDR e, para Db2 *for z/OS*, a propriedade `db2.platform=ZOS` (suportada desde a 2.7) — há relatos de arestas em z/OS, então valide em uma POC. O CDC resolve **leitura** (réplicas), não escrita; considere latência, ordenação, *schema drift* e **LGPD** (cópia de dados sensíveis).
  4. **Dono único do dado:** durante a convivência, cada entidade tem **um único sistema dono (*system of record*)** por vez; sincronização bidirecional é a exceção, não a regra.
- **Exercícios:**
  - **Fácil:** Projete um diagrama (em Mermaid dentro de um `.md`) e documente o fluxo de decisão de um **API Gateway** aplicando o padrão *Strangler Fig* para migrar gradualmente o módulo de consulta de extrato de um Mainframe CICS para um microsserviço Java 25 / Spring Boot 4.2.0.
  - **Intermediário:** Implemente em **Java 25** (usando `Records`, `Sealed Interfaces` e `Pattern Matching`) uma **Anti-Corruption Layer (ACL)** completa que receba um registro bruto legado cheio de códigos numéricos e datas no formato juliano/invertido (`YYYYMMDD` ou `CYYDDD`), traduzindo-o para um modelo de domínio Java limpo com `LocalDate`, `Enums` expressivos e `BigDecimal`.
  - **Difícil:** Implemente uma **Sincronização Bidirecional Controlada** para a fase de convivência entre COBOL e Java: quando uma conta é atualizada no Java, um evento Kafka atualiza o DB2 via MQ; quando o Batch COBOL atualiza o DB2 à noite, um evento CDC atualiza o PostgreSQL do Java, usando uma flag/origem de evento (`origin-system`) para evitar **loops infinitos de replicação** e **detecção de conflitos** (versão/timestamp) com política de resolução explícita. Registre em um ADR por que um **dono único do dado** não bastou (ou, se bastar, simplifique).

### 8.2 Estratégias de Migração e Prova de Equivalência (Golden Master, Parallel Run)
- **Explicação Detalhada:**  
  - **Quatro caminhos (não excludentes):** (1) **Wrap/Extend** — expor o COBOL como API (z/OS Connect/MQ) e mantê-lo; (2) **Replatform** — rodar o COBOL em outra plataforma com mínima mudança de código; (3) **Refactor/Transpile** — conversão automatizada para Java (cuidado com um Java "em forma de COBOL", ilegível e difícil de evoluir); (4) **Rewrite** — reescrever por domínio sob *Strangler Fig*. A escolha depende de risco, custo (MIPS), conhecimento do domínio, regulação e prazo — não existe resposta única.
  - **Prova de equivalência:** ***characterization/golden master tests*** (capture entradas e saídas reais do COBOL e use-as como oráculo); ***parallel run*** (processe o mesmo fluxo nos dois sistemas e compare, reconciliando centavos, arredondamentos e datas); *shadow traffic* e *diff* automático com tolerâncias **explícitas**.
  - **Armadilhas de semântica:** arredondamento (o `ROUNDED` do COBOL arredonda ao mais próximo, afastando de zero — `RoundingMode.HALF_UP` no `BigDecimal`), truncamento em `MOVE`/`COMPUTE`, `COMP` com `TRUNC`, **precisão de resultados intermediários** (opção de compilação `ARITH(COMPAT|EXTEND)`), datas (janelamento Y2K, formatos julianos), `SIGN`, ordenação EBCDIC vs Unicode e dados "sujos" (espaços em campos numéricos).
  - **IA no legado:** assistentes (ex.: IBM watsonx Code Assistant for Z) aceleram o *entendimento* e a *documentação* de COBOL — mas nunca substituem o oráculo de testes acima.
- **Exercícios:**
  - **Fácil:** Escolha um programa COBOL (ex.: o Balance Line) e escreva *characterization tests* que capturem entradas/saídas (arquivos *golden*) em um repositório; documente as regras de negócio descobertas.
  - **Intermediário:** Reimplemente em Java uma rotina de cálculo (juros/tarifa) do COBOL e rode um **parallel run** com 100 mil casos gerados (incluindo bordas: centavos, negativos, datas), comparando resultados; investigue cada divergência (`ROUNDED`, `TRUNC`, `ARITH`).
  - **Difícil:** Construa um *harness* de comparação em Java que execute o COBOL (GnuCOBOL via processo) e a versão Java sobre o mesmo lote, classifique as divergências (arredondamento, truncamento, data, ordenação) e gere um relatório; defina o critério de "pronto para virar a chave".

---

# Fase 9: Integração Direta COBOL <-> Java 25, Parsers Binários, Observabilidade e Segurança

### 9.1 IBM z/OS Connect, CICS Liberty, JZOS, Kafka Connect e Conversão de Copybooks
- **Explicação Detalhada:**  
  Existem cinco formas principais de conectar Java 25 e COBOL no ecossistema IBM Z moderno:
  1. **IBM z/OS Connect** (V3.0; chamado "Enterprise Edition" nas versões antigas): Expõe programas COBOL CICS/IMS, serviços Db2, MQ e outros como APIs REST/OpenAPI (JSON) **sem alterar o código COBOL**, convertendo automaticamente JSON ↔ Copybook (`COMMAREA`/Containers), com autenticação (JWT/mTLS) e **mapeamento de identidade** para o usuário RACF.
  2. **CICS Liberty (JVM Server dentro do CICS):** Roda Java/Jakarta EE/Spring Boot **dentro do mesmo espaço de endereçamento do CICS**, invocando programas COBOL localmente via API **JCICS** (`Program.link()`), sem rede (latência sub-milissegundo). *Versões:* o CICS TS 6.3 suporta Java 17 e 21 e Spring Boot 3; o **Java 25** chegou por APAR (PH70466: IBM Semeru 25.0.1.0 ou superior + Liberty 26.0.0.3; **não** suportado em JVM servers SAML) e **Jakarta EE 11 / Spring Boot 4** por outro APAR (PH73084, nov/2026). Confirme o **nível de manutenção do seu CICS, Liberty, Semeru, APARs e a matriz de compatibilidade da IBM** antes de planejar Spring Boot 4.2.0 lá dentro. A existência de suporte a Java 25/Jakarta EE 11 não significa que qualquer combinação de Spring Boot 4.x esteja certificada; valide a versão exata em POC e consulte a documentação IBM vigente.
  3. **JZOS (Batch Launcher & Toolkit):** Executa Java como *step* de JCL, com acesso a datasets (QSAM/PDS/VSAM) via `ZFile`, **classes que convertem campos COBOL/Assembler em objetos Java**, repasse de *condition code* entre steps Java e não-Java e chamadas a utilitários como DFSORT e IDCAMS. (A interoperabilidade direta COBOL ↔ Java no mesmo processo é um recurso à parte, do Enterprise COBOL/Language Environment.)
  4. **Parsers de Copybook em Java:** **JRecord** (+ **cb2xml**), **legstar-v3** (o `legstar-core2` está em manutenção) e, para Spark, **Cobrix** — leem o `.cpy` e mapeiam offsets, EBCDIC, `COMP` e `COMP-3` para objetos Java. Avalie manutenção, licença e cobertura antes de adotar; para formatos simples, um parser próprio com `ByteBuffer` costuma bastar.
  5. **MQ ↔ Kafka:** para levar eventos do Mainframe a um *backbone* de eventos, use os conectores do Kafka Connect para IBM MQ (source/sink) em vez de pontes artesanais.
- **Exercícios:**
  - **Fácil:** Transforme o experimento do módulo 1.1 em um componente reutilizável `EbcdicCodec` em Java 25 (CCSID configurável: `IBM037` — EUA/Brasil —, `IBM1047` — z/OS UNIX —, `IBM500` — internacional — e `IBM01140`), com testes que cubram acentuação (`ç`, `ã`, `é`), os caracteres que mudam de byte entre as páginas de código (`[ ] ^ ¬ !`) e **erro explícito** para caracteres não mapeáveis (nada de `?` silencioso). *(Em imagens `jlink`, inclua o módulo `jdk.charsets`, onde ficam esses charsets.)*
  - **Intermediário:** Utilizando a biblioteca **JRecord** (ou um parser binário próprio baseado em `ByteBuffer` configurado como `ByteOrder.BIG_ENDIAN`), leia um arquivo binário gerado por COBOL contendo múltiplos registros com campos `PIC X`, `PIC S9(9) COMP` e `PIC S9(13)V99 COMP-3` (15 dígitos → 8 bytes) e mapeie-os para uma lista de `Records` Java 25; calcule o `LRECL` do registro e prove os offsets com um *dump* hexadecimal.
  - **Difícil:** Crie um **Gerador/Serializador Bidirecional de Copybook em Java 25** orientado a anotações customizadas (`@CobolField(offset = 0, length = 10, type = CobolType.PIC_X)`, `@CobolField(offset = 10, length = 6, scale = 2, type = CobolType.COMP_3)` — o `length` é em **bytes**: 6 bytes comportam `PIC S9(9)V99`) que serialize qualquer `Record` Java em um array de bytes (`byte[]`) pronto para ser enviado via IBM MQ para o Mainframe, e desserialize a resposta binária de volta para um `Record` Java; inclua testes de *round-trip* e comparação com *golden files* gerados pelo GnuCOBOL.

### 9.2 Observabilidade e Segurança na Fronteira Híbrida (OpenTelemetry, RACF, TLS)
- **Explicação Detalhada:**  
  - **Rastreamento ponta a ponta:** o IBM Z passou a emitir telemetria **OpenTelemetry** (via *z/OS Data Gatherer* e *OTel Emitter*) para o z/OS Connect (3.0.96), CICS TS 6.3 e IBM MQ 9.4.3 e, com APARs, para Db2 13 e IMS — o que viabiliza um **único trace** Java → z/OS Connect/MQ → CICS → Db2. Propague o contexto W3C (`traceparent`) como cabeçalho HTTP (z/OS Connect) ou como **propriedade da mensagem** (MQ) e imprima o mesmo `traceId` nos logs.
  - **Sem OTel no legado?** Propague um `correlationId` próprio no payload/MQMD e registre-o em logs e tabelas de auditoria: é o mínimo para reconstruir um fluxo.
  - **Identidade e acesso:** a identidade no mainframe é gerida pelo **RACF** (ou ACF2/Top Secret). A chamada vinda do Java deve ser **mapeada** para um usuário/perfil de **menor privilégio** (z/OS Connect e CICS fazem essa propagação de identidade a partir de JWT/mTLS); segredos fora de JCL e código (cofre, *PassTickets*).
  - **Canais seguros:** TLS (no z/OS, **AT-TLS**); no MQ, canais com TLS + regras `CHLAUTH`/`CONNAUTH`. Dados de cartão/PII **não** podem aparecer em logs, dumps ou `SYSOUT`.
  - **Proteger o legado da sobrecarga:** *timeouts*, *circuit breaker*, *bulkhead* e *rate limit* no lado Java impedem que uma enxurrada de chamadas esgote as regiões CICS (`MAXTASKS`) ou eleve o consumo de MIPS.
- **Exercícios:**
  - **Fácil:** Instrumente o Spring Boot (Micrometer Tracing/OTel) e propague o `traceparent` como **propriedade da mensagem MQ**; no lado COBOL (simulado), copie o `traceId` para o log, provando a correlação.
  - **Intermediário:** Envolva o cliente do legado com **circuit breaker + bulkhead + timeout** (trilha Java, módulo 9.2: `resilience4j-spring-boot4`) e prove, com teste de carga/caos, que uma lentidão do COBOL **não** derruba a API.
  - **Difícil:** Faça o **threat model (STRIDE)** da fronteira Java ↔ z/OS Connect/MQ: autenticação, mapeamento de identidade para o RACF, TLS, segredos, PII em logs/dumps; liste controles e riscos residuais.

---

# Fase 10: Arquitetura Híbrida, Transações Distribuídas e Governança

### 10.1 Consistência Eventual (Saga Pattern) vs Transações XA (2PC)
- **Explicação Detalhada:**  
  Quando uma operação de negócio atravessa um microsserviço Java 25 (com PostgreSQL) e um sistema COBOL (com DB2/VSAM):
  - **Two-Phase Commit (2PC / XA):** Garante consistência imediata travando recursos nos dois ambientes simultaneamente. No entanto, cria alto acoplamento temporal, reduz disponibilidade e throughput e pode deixar **unidades de trabalho *in-doubt*** (travas retidas) se um participante cair entre as fases. Evite atravessar a fronteira Java ↔ Mainframe com XA, salvo cenários específicos (ex.: Java *dentro* do CICS/z/OS com RRS).
  - **Saga Pattern (Orquestrada ou Coreografada):** Padrão preferido em modernizações modernas. Divide a transação distribuída em transações locais sequenciais; se o passo no Mainframe falhar após o passo no Java ter sido concluído, o orquestrador Java dispara uma **transação de compensação** para desfazer o estado anterior de forma consistente. No COBOL, a compensação é uma **nova transação de negócio** (um estorno), não um `ROLLBACK`.
  - **Resultado desconhecido (*unknown outcome*):** após um *timeout* você **não sabe** se o legado processou a mensagem. Resolva com **idempotência** (chave única — `UNIQUE` no Db2 / tabela de mensagens processadas), **consulta de status** por chave de correlação e reprocessamento seguro; nunca reenvie "às cegas".
- **Exercícios:**
  - **Fácil:** Modele o fluxo de estados e eventos de compensação de uma **Saga Orquestrada** para abertura de conta digital onde a validação de crédito ocorre no COBOL/DB2 e o cadastro de perfil ocorre no Java 25 / PostgreSQL.
  - **Intermediário:** Implemente em **Spring Boot 4.2.0** uma máquina de estados de Saga persistida em banco de dados que envie comandos para uma fila MQ simulando o Mainframe, aguarde a confirmação ou rejeição (usando Virtual Threads e Scoped Values para rastreabilidade), e execute automaticamente o passo de compensação em caso de falha ou timeout do legado — tratando explicitamente o ***unknown outcome*** (consulta de status por `correlationId` antes de compensar).
  - **Difícil:** Projete e implemente um **Reconciliador Automático (Batimento Híbrido Java 25 <-> Mainframe)** utilizando **Spring Batch** que receba diariamente o arquivo de fechamento contábil gerado pelo Batch COBOL (em layout posicional/EBCDIC), compare-o com os registros persistidos no PostgreSQL do microsserviço Java e gere relatórios automáticos de divergências (órfãos no Java, órfãos no Mainframe, divergência de centavos). Se o arquivo contiver `COMP-3`/binário, **não** use `FlatFileItemReader`: leia os bytes com JRecord ou um parser próprio (módulo 9.1); se for texto EBCDIC de largura fixa, a leitura de largura fixa com charset `Cp037` resolve.

---

# Fase 11: Produção no Mainframe — ABENDs, Depuração, DevOps e Ecossistema Adjacente

### 11.1 ABENDs, Dumps e Depuração
- **Explicação Detalhada:**  
  Em produção, o trabalho sênior é **diagnosticar** — e quase tudo começa em um ABEND.
  - **RC ≠ ABEND:** o RC (*condition code*) é um resultado **declarado** pelo programa/step; o **ABEND** é uma terminação anormal. Abends de sistema aparecem como `Sxxx` e os de usuário como `Uxxxx`.
  - **Os mais comuns:** `S0C7` (*data exception*: dado numérico inválido — o clássico `COMP-3`/zonado com espaços), `S0C4` (exceção de proteção/endereçamento: subscript fora do limite, `CALL` com parâmetros errados), `S0C9`/`S0CB` (divisão por zero binária/decimal), `S806` (módulo não encontrado), `S322` (limite de CPU excedido), `S222` (job cancelado), `S913` (violação de segurança RACF) e `B37`/`D37`/`E37` (falta de espaço em dataset).
  - **Como investigar:** mensagens do Language Environment (`CEE3xxx`), `SYSUDUMP`/`CEEDUMP`, o **offset** da instrução ↔ **listagem de compilação** (opções `LIST`, `OFFSET`, `MAP`, `XREF`); ferramentas: IBM Debug, IBM Fault Analyzer, Abend-AID e Xpediter.
  - **Prevenção:** validar com `IF NUMERIC`, checar limites de tabela, tratar `FILE STATUS`/`SQLCODE`, compilar com `SSRANGE` em DEV/QA (checagem de subscripts) e manter *runbooks* dos abends recorrentes.
- **Exercícios:**
  - **Fácil:** No Z Xplore, provoque um `S0C7` (dado numérico inválido em um cálculo), identifique o campo culpado pelo dump/listagem e corrija com `IF NUMERIC`.
  - **Intermediário:** Provoque um `S0C4` por subscript fora do limite, compilando com e sem `SSRANGE`, e compare o comportamento; use `OFFSET`/`MAP` para localizar a linha.
  - **Difícil:** Receba um dump + listagem de um abend preparado por você (ou por um colega) e escreva o relatório de causa-raiz (sintoma, evidência, linha/campo, correção, prevenção) em formato de postmortem sem culpa.

### 11.2 DevOps para Mainframe: Git, Zowe, Build (DBB), Testes (COBOL Check/zUnit) e Gestão de Mudança
- **Explicação Detalhada:**  
  Mainframe não está fora do DevOps — e as vagas atuais pedem isso.
  - **Fluxo moderno:** fontes COBOL/JCL/copybooks em **Git** (branches, pull requests); edição em VS Code (Zowe Explorer, IBM Z Open Editor); **build** com IBM **Dependency Based Build (DBB)** ou scripts Zowe; **pipelines** (Jenkins, Azure DevOps, GitHub Actions/GitLab CI); promoção entre ambientes sob **gestão de mudança** (ferramentas como Endevor e ChangeMan, muito citadas nas vagas).
  - **Testes:** testes unitários de COBOL com **COBOL Check** (Open Mainframe Project) ou **zUnit** (IBM); testes de integração via Zowe/CICS; **dados de teste mascarados** (LGPD).
  - **Qualidade:** análise estática de COBOL, listagens e *gates* no pipeline; revisão de código por pares também no legado.
  - **IA e legado:** assistentes de IA (ex.: IBM watsonx Code Assistant for Z) ajudam a **explicar, documentar e transformar** COBOL, mas a saída só vale se passar nos testes de equivalência (módulo 8.2).
- **Exercícios:**
  - **Fácil:** Versione os fontes, JCL e copybooks do projeto em Git (README, convenções de nomes) e automatize a compilação do GnuCOBOL com `make` ou GitHub Actions.
  - **Intermediário:** Escreva testes unitários de uma rotina COBOL com **COBOL Check** (ou equivalente) e rode-os no CI.
  - **Difícil:** Monte um pipeline que (1) compila com GnuCOBOL, (2) roda os testes unitários, (3) roda os *golden-master tests* do módulo 8.2 e (4) publica o relatório; desenhe (em Mermaid) o equivalente com DBB + Zowe + z/OS real.

### 11.3 Ecossistema Adjacente do Mainframe (Awareness): Easytrieve, IMS, Natural/Adabas, Assembler e REXX
- **Explicação Detalhada:**  
  Você não precisa dominar tudo — mas precisa **reconhecer** o que aparece nos sistemas e nas vagas:
  - **Easytrieve:** linguagem de relatórios e extrações batch, muito presente em ambientes bancários.
  - **IMS (DB/TM):** banco hierárquico (DL/I) e monitor transacional; integra-se via IMS Connect/z/OS Connect. O Z Xplore já oferece desafios de IMS.
  - **Natural/Adabas:** stack da Software AG, comum em órgãos públicos e bancos.
  - **Assembler (HLASM):** leitura de dumps e rotinas de sistema (desejável em vagas sênior).
  - **REXX:** automação em TSO/ISPF (scripts de rotina).
  - **Para cada um:** onde aparece, como se integra com Java e qual o risco na migração.
- **Exercícios:**
  - **Fácil:** Para cada tecnologia, escreva uma ficha de 5 linhas: propósito, onde aparece, como se integra com Java e risco na migração.
  - **Intermediário:** Escreva um REXX simples (no Z Xplore) que liste datasets por padrão de nome e compare com o equivalente via Zowe CLI + script local.
  - **Difícil:** Escolha um sistema legado hipotético (COBOL + IMS + Easytrieve) e proponha a estratégia de modernização (qual pedaço primeiro, qual interface, riscos), registrando-a em um ADR.

---

# 🏆 Desafio Final de Certificação Prática (Arquiteto de Modernização COBOL + Java 25)

> **Objetivo:** Construir uma **Plataforma Híbrida de Liquidação de Boletos e Transferências (Core COBOL + Camada Moderna Java 25 / Spring Boot 4.2.0)**.
>
> **Requisitos Obrigatórios da Arquitetura:**
> 1. **Núcleo Legado (GnuCOBOL):**
>    - Um Copybook mestre (`CPYTRANS.cpy`) definindo layouts de entrada e saída com campos `PIC X`, `COMP` e `COMP-3` (precisão decimal exata).
>    - Um programa COBOL "motor" (o GnuCOBOL não executa CICS: use processo/socket ou o cliente MQ) que receba o buffer de transação, valide regras de saldo e limites, aplique cálculos com `COMPUTE ... ROUNDED` e retorne códigos de retorno estruturados (`00` aprovado, `51` saldo insuficiente, `99` erro interno) — **sem ABEND** (validação `IF NUMERIC`, `ON SIZE ERROR`, `FILE STATUS`).
>    - Um programa Batch COBOL **reiniciável** (checkpoint, totais de controle e arquivo de rejeições) que processe um arquivo sequencial de movimento diário aplicando o algoritmo **Balance Line** e gerando o arquivo de conciliação.
> 2. **Camada de Integração e Modernização (Java 25 LTS + Spring Boot 4.2.0):**
>    - API RESTful recebendo requisições JSON modernas, protegida com Spring Security 7 e respostas de erro padronizadas em **RFC 9457 (`ProblemDetail`)**.
>    - **Anti-Corruption Layer (ACL)** traduzindo o domínio rico Java 25 para o payload binário/posicional definido pelo Copybook COBOL (com conversão EBCDIC e `COMP-3`), com **testes de *round-trip*** e *golden files*.
>    - Comunicação assíncrona via fila (IBM MQ em container) sob **Virtual Threads** e **Scoped Values (JEP 506)** (com propagação explícita onde houver executores comuns), com correlação por `CorrelationId`, *timeout*, tratamento de *dead-letter/poison messages*, **consumo idempotente**, `traceparent` na mensagem e **resiliência** no cliente do legado (`resilience4j-spring-boot4`).
>    - Implementação do padrão **Saga** com compensação automática (estorno) caso o motor COBOL rejeite a operação e tratamento explícito de *unknown outcome*.
>    - Rotina Batch em Java (**Spring Batch**) para realizar a reconciliação final entre o banco PostgreSQL do microsserviço Java e o arquivo de fechamento gerado pelo Batch COBOL.
> 3. **Prova de Equivalência e Qualidade:**
>    - Testes ***golden master*** e *parallel run* (módulo 8.2) entre o COBOL e a versão Java do cálculo crítico, com relatório de divergências.
>    - Pipeline de CI (módulo 11.2) e **mini-ADRs** (por que ACL, por que Saga, por que *não* XA).
> 4. **(Diferencial) Operação:** um *runbook* dos abends que o seu COBOL poderia gerar (módulo 11.1) e de como a camada Java reage a cada falha do legado.

---

## 📈 Tabela de Progresso Pessoal — COBOL, Mainframe & Modernização

| Módulo | Status | Revisão com IA Local | Data de Conclusão |
| :--- | :--- | :--- | :--- |
| **Fase 0: Lógica e Sintaxe Básica de COBOL (+ Projeto 0)** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase 1: z/OS, TSO/ISPF, EBCDIC & COBOL no Ambiente Real** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase 2: PIC, COMP-3 & Copybooks** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase 3: Arquivos, VSAM & Balance Line** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase 4: JCL, DFSORT/IDCAMS & Batch Corporativo** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase 5: DB2 z/OS, Embedded SQL & Performance** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase 6: CICS Online, Channels & Diagnóstico** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase 7: IBM MQ (COBOL & Java 25)** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase 8: Strangler Fig, ACL, CDC & Prova de Equivalência** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase 9: z/OS Connect, Parsers Binários, Observabilidade & Segurança** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase 10: Sagas & Reconciliação Híbrida** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase 11: ABENDs, DevOps & Ecossistema Adjacente** | ⚪ Pendente | ⚪ Não iniciada | |
| **🏆 Capstone Final Híbrido** | ⚪ Pendente | ⚪ Não iniciada | |


---

## 🔎 Fontes oficiais de versão — integração Java (consulta em 20/nov/2026)

- [Spring Boot 4.2.0 — anúncio GA (19/nov/2026)](https://spring.io/blog/2026/11/19/spring-boot-4-2-0-available-now/)
- [Spring Boot 4.2 — release notes e guia de migração](https://github.com/spring-projects/spring-boot/wiki/Spring-Boot-4.2-Release-Notes)
- [Spring Boot 4.1.3 — anúncio (20/nov/2026)](https://spring.io/blog/2026/11/20/spring-boot-4-1-3-available-now/)
- [Compatibilidade entre gerações dos projetos Spring](https://spring.io/projects/generations/)
