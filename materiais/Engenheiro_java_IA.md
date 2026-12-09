# Ementa Engenharia de Software com Java + IA (Referência)

> Transcrição integral da ementa da Pós-Graduação **Engenharia de Software com Java + IA** (UNIPDS Educação), usada como referência de auditoria e complementação da trilha Java e da trilha separada de Front-End.

---

## 1 - Fundamentos Avançados de Java para Programadores

- **Evolução do Java e da plataforma**
  - Como Java evoluiu de uma linguagem tradicional para uma das principais plataformas corporativas
  - Principais mudanças da linguagem e da JVM nas versões modernas
- **Estruturas de Dados e Collections Framework**
  - Quando utilizar `List`, `Set` e `Map` e as principais implementações
  - `ArrayList`, `LinkedList`, `HashMap`, `TreeMap`, `HashSet` e estruturas concorrentes
  - Como escolher estruturas pensando em performance, ordenação e concorrência
- **Orientação a Objetos além do básico**
  - Encapsulamento, abstração, herança e polimorfismo aplicados a sistemas reais
  - Composição vs. herança e como reduzir acoplamento
  - Interfaces, classes abstratas e princípios para criação de código extensível
- **APIs essenciais da plataforma Java**
  - Streams, Lambda Expressions e Functional Interfaces
  - `Optional`, Date and Time API e Regular Expressions
  - Reflection, Annotations e processamento de anotações
  - File I/O com NIO 2, Networking e Serialization
- **Tratamento de erros e código robusto**
  - Checked vs. unchecked exceptions e quando utilizar cada abordagem
  - Criação de exceções customizadas e estratégias de tratamento
  - Boas práticas para propagação, logging e diagnóstico de erros
- **Build, dependências e ambiente profissional**
  - Maven para gerenciamento de dependências e ciclo de build
  - Introdução ao Gradle e diferenças em relação ao Maven
  - Organização e configuração de projetos em IntelliJ IDEA e Eclipse

---

## 2 - Desenvolvimento de Aplicações Back-End + IA

- **Spring Framework e Spring Boot**
  - Estruturação e configuração de aplicações modernas com Spring Boot
  - Desenvolvimento de APIs REST e boas práticas de integração
  - Segurança com OAuth2 e JWT
  - Persistência de dados com Spring Data JPA e gerenciamento de transações
  - Programação reativa com WebFlux
- **Quarkus para aplicações modernas**
  - Criação de APIs REST com Quarkus
  - Segurança com Quarkus Security e JWT
  - Persistência de dados com Panache
  - Compilação nativa com GraalVM e otimização de performance
  - Desenvolvimento de microsserviços Kubernetes Native
- **IA Corporativa com Java e LangChain4j**
  - O papel do desenvolvedor Java na nova geração de aplicações com IA
  - Diferença entre IA preditiva e IA generativa
  - Como integrar LLMs a aplicações corporativas sem se tornar um cientista de dados
  - Arquitetura de uma aplicação de IA e o papel do Java nesse ecossistema
- **RAG, embeddings e busca semântica**
  - O que é Retrieval-Augmented Generation e quando utilizar RAG
  - Embeddings e busca por similaridade
  - Ingestão, recuperação e aumento de contexto
  - Bancos vetoriais e estratégias para melhorar a qualidade das respostas
- **Agents e aplicações inteligentes**
  - Como agentes utilizam LLMs para tomar decisões e executar ações
  - Tools como extensão das capacidades de um agente
  - Memória, contexto e gerenciamento de estado
  - Orquestração de tarefas e fluxos de múltiplos passos
- **MCP – Model Context Protocol**
  - Como o MCP padroniza a integração entre agentes, ferramentas e sistemas
  - Desacoplamento entre aplicações de IA e serviços corporativos
  - Agentes consumindo capacidades remotas de forma distribuída
  - Aplicações do MCP em arquiteturas empresariais
- **Segurança, resiliência e produção em IA**
  - Prompt injection, vazamento de dados e novos vetores de ataque
  - Guardrails e validação de entradas e saídas
  - Cache, retries, timeouts e tolerância a falhas
  - Observabilidade, tracing e métricas em sistemas não determinísticos

---

## 3 - Fundamentos de Front-End com React *(movido para trilha separada + Angular)*

- **React para desenvolvedores back-end**
  - Como funciona uma aplicação front-end moderna
  - Componentes funcionais, propriedades e eventos
  - Estado e ciclo de vida dos componentes
  - Hooks essenciais como `useState` e `useEffect`
- **Construção de interfaces**
  - Criação de formulários e validações
  - Consumo de APIs REST com Axios e Fetch
  - Integração entre front-end React e aplicações Java
- **Gerenciamento de estado**
  - Introdução ao Context API
  - Quando utilizar estado local ou global
  - Noções de Redux para aplicações maiores
- **Estruturação de projetos React**
  - Criação e configuração de projetos com Vite
  - Organização de componentes e estrutura de código
  - ESLint e Prettier para padronização do projeto
- **Deploy de aplicações front-end**
  - Preparação do projeto para produção
  - Deploy utilizando plataformas como Vercel e Netlify
  - Integração do front-end publicado com APIs back-end

---

## 4 - Arquitetura de Sistemas

- **Fundamentos de arquitetura de software**
  - Diferença entre Software Architecture e Software Design
  - Como decisões arquiteturais impactam evolução e manutenção do sistema
  - Identificação de trade-offs em decisões técnicas
- **Arquitetura em camadas e Clean Architecture**
  - Separação de responsabilidades entre as diferentes camadas
  - Organização de dependências e limites arquiteturais
  - Como construir sistemas mais testáveis e desacoplados
- **Arquitetura orientada a eventos**
  - Fundamentos de arquiteturas event-driven
  - Utilização de Apache Kafka e RabbitMQ
  - Comunicação assíncrona entre componentes
- **CQRS e Event Sourcing**
  - Separação entre operações de leitura e escrita
  - Modelagem de sistemas orientados a eventos
  - Cenários em que CQRS e Event Sourcing fazem sentido
- **Acoplamento e refatoração arquitetural**
  - Coupling e decoupling em sistemas de software
  - Identificação de dependências problemáticas
  - Refatoração para aumentar modularidade e manutenibilidade

---

## 5 - Software Design & System Design

- **Design Patterns na prática**
  - Como padrões de projeto ajudam a resolver problemas recorrentes de software
  - Singleton, Factory, Strategy e Observer
  - Builder, Prototype, Adapter, Decorator e Proxy
  - Quando utilizar um padrão e quando evitar complexidade desnecessária
- **Domain-Driven Design**
  - Fundamentos de DDD estratégico
  - Bounded Context, Context Mapping e Linguagem Ubíqua
  - Como dividir sistemas de acordo com os domínios do negócio
  - Integração entre diferentes contextos
- **DDD tático**
  - Entities, Aggregates e Repositories
  - Organização da lógica de domínio
  - Modelagem de regras de negócio complexas
- **Fundamentos de System Design**
  - Componentes de sistemas modernos: aplicações, bancos, caches e serviços
  - Escalabilidade vertical vs. horizontal
  - Disponibilidade, consistência e CAP theorem
  - Latência, throughput e principais trade-offs
- **Projetando sistemas escaláveis**
  - Sharding e particionamento de dados
  - Load Balancers e distribuição de tráfego
  - Caching com Redis e Memcached
  - Replicação e bancos de dados distribuídos
- **Comunicação entre componentes**
  - APIs síncronas com REST e gRPC
  - Comunicação assíncrona com Kafka e RabbitMQ
  - Design de interfaces robustas para integração
- **Alta disponibilidade e tolerância a falhas**
  - Circuit Breakers, retries e estratégias de resiliência
  - Replicação, failover e recuperação automática
  - Como projetar sistemas preparados para falhas
- **System Design na prática**
  - Projeto de sistemas de reserva de alta escala
  - Design de feeds de redes sociais
  - Arquitetura de plataformas de e-commerce

---

## 6 - Concorrência e Multithreading em Java

> *Nota da ementa:* O programa atual inclui exatamente threads, Executors, Fork/Join, CompletableFuture, locks, semáforos, synchronizers e Virtual Threads.

- **Fundamentos de Threads em Java**
  - Como threads funcionam dentro de uma aplicação Java
  - Execução concorrente e paralela
  - Principais problemas de concorrência em sistemas reais
- **Executors e Fork/Join Framework**
  - Gerenciamento de pools de threads
  - Executors para controle de execução concorrente
  - Fork/Join para divisão e processamento paralelo de tarefas
- **CompletableFuture e programação assíncrona**
  - Criação de fluxos assíncronos com `CompletableFuture`
  - Composição de tarefas e tratamento de resultados
  - Tratamento de erros em operações assíncronas
- **Controle de concorrência**
  - Locks, semáforos e synchronizers
  - Como evitar race conditions e problemas de sincronização
  - Controle seguro de acesso a recursos compartilhados
- **Virtual Threads**
  - Como Virtual Threads mudam o modelo de concorrência em Java
  - Diferença entre threads tradicionais e virtuais
  - Cenários de aplicação em sistemas modernos

---

## 7 - Infraestrutura e Cloud Computing

> *Nota da ementa:* O módulo de infraestrutura da versão atual concentra Docker, Podman, Kubernetes, AWS, S3, Lambda, DynamoDB, Jenkins e GitHub Actions.

- **Docker para aplicações Java**
  - Fundamentos de containers e imagens Docker
  - Construção e otimização de imagens
  - Containerização de aplicações Java
  - Introdução ao Podman e alternativas ao Docker
- **Kubernetes para desenvolvedores**
  - Pods, ReplicaSets, Deployments e Services
  - Configuração de aplicações e gerenciamento de Secrets
  - Como aplicações Java são executadas e escaladas em clusters Kubernetes
  - Fundamentos necessários para conversar de igual para igual com times de DevOps e Cloud
- **AWS para desenvolvedores Java**
  - Fundamentos de cloud computing aplicados ao desenvolvimento
  - Integração com serviços AWS
  - Utilização de S3 para armazenamento
  - Lambda para workloads serverless
  - DynamoDB para armazenamento distribuído
- **CI/CD e automação de deploy**
  - Conceitos de integração e entrega contínua
  - Construção de pipelines com Jenkins
  - Automação com GitHub Actions
  - Do commit ao deploy em produção

---

## 8 - Bancos de Dados Relacionais e NoSQL

- **Modelagem de bancos relacionais**
  - Fundamentos de modelagem de dados
  - Relacionamentos e organização de entidades
  - Como decisões de modelagem impactam performance e manutenção
- **Persistência de dados em Java**
  - JPA e Hibernate
  - Jakarta Data e evolução do ecossistema de persistência
  - Consultas nativas vs. JPQL
  - Boas práticas na camada de persistência
- **Bancos de dados NoSQL**
  - Quando utilizar bancos relacionais ou NoSQL
  - Redis para cache e estruturas em memória
  - Cassandra para cenários distribuídos
  - MongoDB para documentos
  - Neo4j para dados orientados a grafos
- **Migração e versionamento de banco**
  - Controle de evolução do schema
  - Migrações com Flyway
  - Migrações com Liquibase
  - Integração de migrations ao ciclo de desenvolvimento e deploy

---

## 9 - Testes Automatizados e Qualidade de Código

- **TDD – Test-Driven Development**
  - Fundamentos do desenvolvimento orientado por testes
  - Red, Green, Refactor na prática
  - Como utilizar testes para guiar o design do código
- **Testes unitários em Java**
  - Criação de testes com JUnit Jupiter
  - Assertions com AssertJ
  - Mocks e isolamento de dependências com Mockito
- **Testes de integração**
  - Integração de testes com Spring e Quarkus
  - Testes de componentes reais da aplicação
  - Utilização de Testcontainers para ambientes reproduzíveis
- **Qualidade e análise estática**
  - Identificação automática de problemas no código
  - SpotBugs e PMD
  - Métricas de qualidade com Sonar
- **Testes de arquitetura e dados**
  - Test Data Driven Approach
  - ArchUnit para validação da arquitetura do código
  - Como impedir violações arquiteturais através de testes automatizados
- **Performance e benchmarking**
  - Estratégias para testar desempenho
  - Identificação de gargalos
  - Benchmarking de diferentes implementações

---

## 10 - Como Atrair as Melhores Vagas do Mercado

> *Nota da ementa:* Esses tópicos seguem o módulo de carreira atual, inclusive a progressão de Junior até Staff, Principal e Software Manager.

- **LinkedIn para desenvolvedores**
  - Como estruturar um perfil que atraia recrutadores
  - Utilização estratégica de palavras-chave
  - Otimização de headline, experiência e seção Sobre
- **Social Selling e autoridade profissional**
  - Como aumentar o Social Selling Index
  - Criação de presença profissional consistente
  - Estratégias para ser encontrado por empresas e recrutadores
- **Networking estratégico**
  - Como se conectar com recrutadores e líderes técnicos
  - Abordagens que geram relacionamento sem parecer spam
  - Como utilizar sua rede para ampliar oportunidades
- **Marca pessoal e posicionamento**
  - Como transformar experiência técnica em percepção de autoridade
  - Construção de um posicionamento profissional claro
  - Como comunicar especialização e diferenciais técnicos
- **GitHub e portfólio técnico**
  - Estruturação de um portfólio profissional
  - Como apresentar projetos e decisões técnicas
  - Utilização do GitHub como prova de capacidade
- **O que o mercado espera em cada nível**
  - Junior, Pleno e Senior Developer
  - Tech Lead, Staff Engineer e Principal Engineer
  - Software Manager e evolução para posições de maior responsabilidade

---

## 11 - Como Passar em Entrevistas e Acelerar sua Carreira

- **Entrevistas de RH**
  - Como estruturar respostas utilizando a metodologia STAR
  - Storytelling para apresentar experiências profissionais
  - Como transmitir confiança e alinhamento cultural
  - Estratégias para responder perguntas sobre pontos fracos
- **Entrevistas técnicas em Java**
  - Preparação para live coding
  - Resolução de problemas em tempo real
  - Como pensar em voz alta durante desafios técnicos
  - Simulações de entrevistas com foco em Java
- **Arquitetura e decisões técnicas em entrevistas**
  - Como explicar escolhas de arquitetura
  - Como justificar padrões, frameworks e tecnologias utilizadas
  - Comunicação clara de trade-offs e alternativas consideradas
- **Expectativa salarial e proposta de valor**
  - Como responder perguntas sobre pretensão salarial
  - Como comunicar seu valor para a empresa
  - Pesquisa de mercado e preparação para uma proposta
- **Negociação salarial**
  - Como negociar salários e contratos competitivos
  - Timing e posicionamento durante a negociação
  - Como pedir aumento ou renegociar um contrato atual
- **Diferenciação como candidato**
  - Como se destacar além das habilidades técnicas
  - Comunicação, posicionamento e demonstração de resultados
  - Estratégias para aumentar sua percepção de senioridade
