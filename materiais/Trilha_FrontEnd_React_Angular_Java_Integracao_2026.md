# 🎨 Trilha Complementar de Front-End: React & Angular Integrados ao Backend Java 25

> **Guia do Mentor:**
> Esta trilha separada reúne os conteúdos do módulo **3 — Fundamentos de Front-End com React** da ementa de referência e adiciona uma trilha completa e moderna de **Angular**, projetada especificamente para um desenvolvedor backend (**Java 25 / Spring Boot 4.2.0 / Quarkus**) que deseja construir, integrar e publicar interfaces web profissionais sem misturar o aprendizado de front-end com a formação principal de backend.
>
> **Quando iniciar:** esta trilha é independente e recomendada **após** consolidar a base de Java e APIs REST (ou em paralelo quando precisar construir telas para seus projetos backend). Você pode estudar apenas React, apenas Angular, ou os dois em sequência para dominar os dois principais ecossistemas corporativos do mercado.
>
> **Fluxo de Trabalho Local:**
> 1. Leia a explicação conceitual do módulo (fazendo pontes mentais entre o modelo backend Java/PHP e o modelo reativo do navegador).
> 2. Implemente os 3 exercícios propostos (**Fácil**, **Intermediário**, **Difícil**) usando **TypeScript**, **Node.js LTS** e as ferramentas modernas de cada ecossistema.
> 3. Submeta para revisão com o prompt:
>    `"Atue como meu mentor sênior Full-Stack (Java + Front-End). Avalie minha implementação do Exercício [X] do Módulo [Y]. Analise tipagem TypeScript, separação entre UI/estado/serviços HTTP, prevenção de re-renderizações desnecessárias ou memory leaks (unsubscribes/effects), validação de formulários, tratamento de erros RFC 9457, segurança (XSS, armazenamento de tokens, CORS) e acessibilidade básica."`
> 4. **Definition of Done (exercícios "Difícil"):** código sem `any` implícito/explícito injustificado, tratamento de estados *loading / error / empty / success*, testes automatizados de componente/serviço, lint limpo e nenhum segredo ou token sensível hardcoded.

---

## 📌 Visão Geral dos Módulos

### Base Web, Estilização & TypeScript
- [ ] **Fase F0:** HTML5 Semântico, CSS3 (Flexbox/Grid), **SASS/SCSS**, **Tailwind CSS**, Runtime do Navegador e **TypeScript** para Devs Backend
  - `F0.1` HTML5 Semântico, Acessibilidade (a11y) e Como Funciona o Navegador (DOM & Event Loop)
  - `F0.2` CSS3 Moderno: Box Model, Especificidade, Flexbox, CSS Grid, Responsividade e Variáveis CSS
  - `F0.3` Pré-processadores (**SASS/SCSS**) vs Utility-First (**Tailwind CSS**) e Design Tokens
  - `F0.4` **TypeScript** Profundo para Desenvolvedores Java/PHP (Tipagem Estrutural, Generics, Narrowing e DTOs)

### Parte I — React (Ementa 3 + Prática Corporativa)
- [ ] **Fase R1:** React para Desenvolvedores Back-End (Componentes, Props, Eventos, Estado, Ciclo de Vida e Hooks)
- [ ] **Fase R2:** Construção de Interfaces, Formulários, Validações e Consumo de APIs Java (`Fetch` / `Axios`)
- [ ] **Fase R3:** Gerenciamento de Estado (Local vs Global, Context API, Redux Toolkit e Estado de Servidor)
- [ ] **Fase R4:** Estruturação de Projetos React (Vite, Arquitetura, ESLint/Prettier, Testes) e Deploy (Vercel, Netlify, Docker/Nginx)

### Parte II — Angular (Ecossistema Corporativo Moderno)
- [ ] **Fase A1:** Fundamentos do Angular Moderno para Devs Back-End (CLI, Standalone Components, Templates, Binding, Control Flow e Signals)
- [ ] **Fase A2:** Roteamento, Formulários Reativos, RxJS e Integração com APIs Java (`HttpClient` e Interceptors)
- [ ] **Fase A3:** Gerenciamento de Estado (`Signals` / `NgRx`), Arquitetura Corporativa, Testes e Deploy (+ Comparativo React vs Angular)

### Capstone Full-Stack
- [ ] **🏆 Projeto Integrador:** Portal Financeiro (Extrato, Transferências e Autenticação JWT) conectado à API Java

---

# Fase F0: Base Web (HTML5, CSS3, SASS, Tailwind), Navegador e TypeScript

### F0.1 HTML5 Semântico, Acessibilidade (a11y) e Como Funciona o Navegador (DOM & Event Loop)
- **Explicação Detalhada:**
  - **Mudança de modelo mental (Backend vs Front-End):** no PHP tradicional (renderização no servidor) ou em APIs Java *stateless*, cada requisição processa entrada e devolve HTML/JSON. Em uma **SPA (Single-Page Application)** moderna, o navegador baixa um `index.html` mínimo e um *bundle* JavaScript que passa a controlar rotas, estado em memória e renderização dinâmica no **DOM (*Document Object Model*)**, comunicando-se com o backend Java via HTTP/JSON (REST) ou WebSockets/SSE.
  - **HTML5 Semântico:** não use `<div>` para tudo! Estruture páginas com `<header>`, `<nav>`, `<main>`, `<section>`, `<article>`, `<aside>` e `<footer>`; domine formulários nativos (`<form>`, `<label for="...">`, `type="email|number|date"`, `required`, `aria-*`), tabelas de dados (`<table>`, `<thead>`, `<tbody>`, `<th scope="col">`) e diferença entre `<button>` (ação) e `<a href>` (navegação).
  - **Acessibilidade (a11y) na prática:** navegação por teclado (`Tab`, foco visível), atributos `aria-label` / `aria-live` para mensagens de erro em formulários e contraste mínimo — isso também facilita testes automatizados (`getByRole` no Testing Library).
  - **CSR vs SSR vs SSG e o runtime do navegador:** *Client-Side Rendering* vs *Server-Side Rendering* vs *Static Site Generation*. O navegador roda JavaScript em *single-thread* com **Event Loop**, *Call Stack*, *Microtask Queue* (`Promise`) e *Macrotask Queue* (`setTimeout`, eventos de UI). Bloquear a *main thread* congela a interface — análogo a bloquear *carrier threads* no Java.
  - **Ferramental base:** **Node.js LTS** (para build/dev), `npm`/`pnpm`, `package.json` vs `pom.xml`/`build.gradle.kts`, e *bundlers* modernos (**Vite**, **esbuild**).
- **Exercícios:**
  - **Fácil:** Construa a estrutura HTML5 puramente semântica (sem CSS) de um **Painel de Conta Digital** (cabeçalho com navegação, resumo de saldo, tabela acessível de extrato e formulário de transferência Pix com `<label>` associado a cada `<input>`), validando apenas com teclado (`Tab` / `Enter`).
  - **Intermediário:** Demonstre na prática o Event Loop do navegador ordenando logs síncronos, `Promise.then()` (microtask) e `setTimeout(..., 0)` (macrotask), e consuma um endpoint `GET` simulado com `fetch` + `async/await` tratando erros de rede e status HTTP `>= 400` (lembre que `fetch` **não** rejeita a Promise em HTTP 404/500!).
  - **Difícil:** Implemente um formulário acessível de transferência em HTML5 + JS/TS que valide campos com a Constraint Validation API nativa (`setCustomValidity`), anuncie erros via região `aria-live="polite"` e gerencie foco automático no primeiro campo inválido no envio.

### F0.2 CSS3 Moderno: Box Model, Especificidade, Flexbox, Grid e Responsividade
- **Explicação Detalhada:**
  - **Fundamentos essenciais:** **Box Model** (`content`, `padding`, `border`, `margin` e a regra de ouro `box-sizing: border-box`), **Cascata e Especificidade** (inline > ID > classe/atributo/pseudo-classe > tag; por que evitar `!important`), unidades relativas (`rem`, `em`, `%`, `vh`/`dvh`) vs `px`.
  - **Layout moderno:**
    - **Flexbox (`display: flex`):** alinhamento unidimensional (eixo principal vs transversal, `justify-content`, `align-items`, `gap`, `flex-wrap`, `flex: 1`) — ideal para barras de navegação, cards horizontais e formulários.
    - **CSS Grid (`display: grid`):** layout bidimensional (`grid-template-columns: repeat(auto-fit, minmax(260px, 1fr))`, `grid-template-areas`, `gap`) — ideal para estrutura inteira de dashboards e grades de métricas.
  - **Responsividade e CSS Custom Properties:** abordagem *Mobile-First* com `@media (min-width: ...)`, pseudo-classes de estado (`:hover`, `:focus-visible`, `:disabled`), **Variáveis CSS nativas (`--color-primary`, `--spacing-md`)** para temas claro/escuro sem depender de framework.
- **Exercícios:**
  - **Fácil:** Estilize o formulário de transferência da F0.1 usando CSS3 puro com `box-sizing: border-box`, variáveis CSS para paleta/espaçamento e estados visuais claros para `:focus-visible`, `:disabled` e erro.
  - **Intermediário:** Monte o layout completo de um **Dashboard Bancário Responsivo** utilizando **CSS Grid** (sidebar fixa em desktop que colapsa no mobile + área principal + grade de 3 cards de saldo) e **Flexbox** dentro dos cards e da barra superior, sem usar bibliotecas externas.
  - **Difícil:** Implemente suporte a **Tema Claro / Tema Escuro** dinâmico usando apenas CSS Custom Properties (`[data-theme="dark"]`) + `prefers-color-scheme`, garantindo contraste acessível e responsividade de tabela de extrato em telas pequenas (`360px` até `1440px`) sem *overflow* horizontal.

### F0.3 Pré-processadores (SASS/SCSS) vs Utility-First (Tailwind CSS) e Design Tokens
- **Explicação Detalhada:**
  - **Por que o CSS puro cresce mal em equipes:** repetição de valores, falta de organização modular e risco de conflito de nomes globais. Duas grandes respostas do mercado convivem nos projetos React e Angular:
  - **SASS / SCSS (muito comum em projetos Angular corporativos e legados):**
    - Sintaxe `.scss` (superset do CSS), **variáveis** (`$primary`), **aninhamento (*nesting*) consciente** (evite mais de 3 níveis para não inflar especificidade!), **partials (`_tokens.scss`, `_buttons.scss`)**, sistema de módulos moderno **`@use` e `@forward`** (substituindo o depreciado `@import`), **`@mixin` / `@include`** (ex.: responsividade ou estilos reutilizáveis parametrizados) e funções/laços quando pertinentes.
    - Combina naturalmente com convenções como **BEM** (`card__header--highlighted`) ou *encapsulamento de estilo* nativo do Angular e **CSS Modules** no React.
  - **Tailwind CSS (dominante em projetos React modernos e crescente no Angular):**
    - Filosofia **Utility-First** (`flex items-center justify-between gap-4 rounded-xl bg-white p-6 shadow-sm`): em vez de inventar centenas de nomes de classes semânticas, você compõe interfaces diretamente com classes utilitárias consistentes baseadas em **Design Tokens** (escala de cores, espaçamento, tipografia e *breakpoints* `sm:`, `md:`, `lg:`, `dark:`).
    - Como funciona em build: o compilador (v3/v4 com `@import "tailwindcss";` e `@theme`) escaneia seus arquivos e gera **apenas** o CSS das classes realmente usadas (bundle final minúsculo).
    - Boas práticas e armadilhas: extraia **componentes** (React/Angular) para não repetir 20 classes no mesmo botão em 15 telas, evite montar nomes de classe dinamicamente por concatenação de string (`bg-${cor}-500` quebra o scanner!) e conheça *clsx* / *tailwind-merge* (ou `@apply` com parcimônia).
  - **Decisão arquitetural:** quando escolher **SASS/SCSS** (design system próprio bem estruturado, times Angular acostumados a estilos separados) vs **Tailwind CSS** (velocidade de prototipação/entrega, consistência visual sem alternar entre arquivos `.tsx`/`.scss`, fácil integração com bibliotecas *headless* como Radix/shadcn).
- **Exercícios:**
  - **Fácil:** Refatore os estilos do Dashboard da F0.2 para **SASS (`.scss`)** dividindo em *partials* (`_tokens.scss`, `_layout.scss`, `_components.scss`) conectados via `@use`/`@forward` e crie pelo menos um `@mixin` reutilizável (ex.: *breakpoint* responsivo ou card padrão).
  - **Intermediário:** Reconstrua exatamente a mesma tela de **Extrato + Formulário de Transferência** utilizando **Tailwind CSS** com Vite, aplicando layout responsivo (`md:` / `lg:`), modo escuro (`dark:`) e estados (`hover:`, `focus-visible:`, `disabled:`), inspecionando o tamanho do CSS final gerado no `npm run build`.
  - **Difícil:** Crie um pequeno catálogo de 4 componentes reutilizáveis (Botão com variantes `primary`/`danger`/`ghost`, Input com mensagem de erro, Badge de status de transação e Card de Saldo) implementando-os **em SASS (com BEM)** e **em Tailwind CSS**, e registre em um mini-ADR qual abordagem você escolheria para um portal corporativo conectado ao backend Java — justificando manutenção, curva de aprendizado e tamanho de bundle.

### F0.4 TypeScript Profundo para Desenvolvedores Java/PHP
- **Explicação Detalhada:**
  - **Tipagem Nominal (Java) vs Tipagem Estrutural (TypeScript):** diferente do Java (onde `ContaDTO` e `ContaResumo` são incompatíveis mesmo com campos idênticos), o TypeScript verifica a **forma** (*shape*) dos objetos em compilação — e toda informação de tipo desaparece após a transpilação para JS (por isso dados vindos de APIs externas ainda exigem validação em runtime na borda!).
  - **Sistema de tipos essencial:** tipos primitivos (`string`, `number`, `boolean`, `bigint`, `null`, `undefined`), `unknown` (seguro — obriga *narrowing*) vs `any` (desliga o compilador — proibido salvo casos raros), `never` (exaustividade em `switch`, análogo a `sealed` no Java!), `interface` vs `type`, **Union Types & Discriminated Unions** (ex.: `type Resultado = { ok: true; dados: Extrato } | { ok: false; erro: ProblemDetail }`), **Generics** (`ApiResponse<T>`, *constraints* `extends`), e **Utility Types** (`Partial<T>`, `Required<T>`, `Readonly<T>`, `Pick<T, K>`, `Omit<T, K>`, `Record<K, V>`).
  - **Configuração estrita (`tsconfig.json`):** ative `"strict": true`, `"noUncheckedIndexedAccess": true` (acessar `lista[0]` retorna `T | undefined`, evitando bugs silenciosos!) e `"exactOptionalPropertyTypes"`.
  - **Integração segura com DTOs Java:** modelagem de valores monetários (centavos `number`/`bigint` ou string decimal), datas ISO-8601, paginação (`PagedModel<T>`) e decodificação segura de respostas JSON e erros **RFC 9457 (`ProblemDetail`)** com *type guards* ou schemas **Zod**.
- **Exercícios:**
  - **Fácil:** Crie um projeto TypeScript estrito com Vite (`"strict": true` e `"noUncheckedIndexedAccess": true`), modele os tipos `ContaResumo`, `Transacao`, `StatusTransacao` e `PageResponse<T>` equivalentes aos `record`s da sua API Java, e implemente funções puras de formatação monetária (`Intl.NumberFormat("pt-BR", ...)`).
  - **Intermediário:** Modele um fluxo de pagamento usando **Discriminated Unions** (`Criado | Autorizado | Liquidado | Estornado`) com uma função de resumo usando `switch` exaustivo verificado por `never` no `default`, além de um wrapper genérico `fetchJson<T>(url: string): Promise<Result<T, ProblemDetail>>`.
  - **Difícil:** Implemente uma camada completa de validação de contratos HTTP de entrada/saída com **Type Guards** manuais (`isProblemDetail(data: unknown): data is ProblemDetail`) **e** com **Zod** (inferindo tipos via `z.infer<typeof Schema>`), garantindo zero `any` e cobrindo os cenários com testes unitários no **Vitest**.

---

# Parte I — React (Fundamentos da Ementa + Prática Corporativa)

# Fase R1: React para Desenvolvedores Back-End

### R1.1 Como Funciona uma Aplicação React: Componentes, Props, Eventos, Estado e Ciclo de Vida
- **Explicação Detalhada:**
  - **Modelo declarativo e Virtual DOM:** em vez de manipular o DOM imperativamente (`document.getElementById(...).innerText = ...`), você descreve **o que** a interface deve exibir em função do estado atual (`UI = f(state)`). O React compara a árvore virtual (*reconciliation*) e aplica no DOM real apenas as diferenças necessárias.
  - **Componentes funcionais e JSX/TSX:** componentes são funções TypeScript que recebem `props` (somente leitura — imutabilidade!) e retornam JSX. **Nunca mute `props` diretamente.**
  - **Propriedades (`props`) e Eventos:** passagem de dados do pai para o filho via *props* e comunicação do filho para o pai via *callbacks* (`onTransferenciaCriada`, `onClick`, `onChange`).
  - **Estado vs Variáveis Comuns e Ciclo de Vida:** uma variável local comum é zerada a cada re-renderização e não dispara atualização visual. O estado persistente entre renderizações controla o **ciclo de vida** do componente: *Mount* (montagem), *Update* (atualização por mudança de estado/props) e *Unmount* (desmontagem e limpeza).
  - **Hooks essenciais:**
    - `useState<T>`: armazena estado local e agenda nova renderização quando atualizado de forma imutável (`setItems(prev => [...prev, novo])`).
    - `useEffect(fn, deps)`: sincroniza o componente com sistemas externos (chamadas HTTP, timers, listeners, assinaturas). Atenção ao **array de dependências** (`[]` vs `[id]`) e à **função de *cleanup*** (`AbortController` para cancelar requisições em voo quando o componente desmonta ou `id` muda).
    - `useRef`, `useMemo` e `useCallback` (visão prática: quando fazem sentido e quando são otimização prematura).
    - **Custom Hooks (`useExtrato`, `useDebounce`):** extraindo lógica reutilizável sem acoplar ao JSX.
- **Exercícios:**
  - **Fácil:** Crie os componentes funcionais tipados `SaldoCard` (recebe `titular`, `saldoCentavos` e `ativo` via `props`) e `BotaoAcao` (evento `onClick`), exibindo um badge visual condicional de conta ativa/bloqueada.
  - **Intermediário:** Construa um simulador de **Extrato Interativo** com `useState` para filtro por tipo (`TODOS`, `CREDITO`, `DEBITO`) e campo de busca, adicionando e removendo lançamentos sem mutar o array original.
  - **Difícil:** Implemente um hook customizado `useConsultaConta(contaId: string)` usando `useState` e `useEffect` com **`AbortController`** no *cleanup*, demonstrando (com atraso simulado de rede) que trocar rapidamente de conta cancela a requisição antiga e evita *race condition* na tela.

---

# Fase R2: Construção de Interfaces, Formulários, Validações e Consumo de APIs Java

### R2.1 Formulários, Validações, `Fetch` vs `Axios` e Integração com Aplicações Java
- **Explicação Detalhada:**
  - **Formulários no React:** componentes controlados (`value` + `onChange`) vs não controlados (`ref`). Para formulários reais com muitas regras e validações de esquema, conheça **React Hook Form** integrado a **Zod** (equivalente conceitual ao Bean Validation do Spring na borda da UI). **Regra de ouro:** validação no front-end melhora a UX, mas **nunca substitui** a validação no backend Java.
  - **Consumo de APIs REST (`Fetch` vs `Axios`):**
    - `Fetch API`: nativa do navegador, leve, exige checagem explícita de `response.ok` e `AbortController` para timeout/cancelamento.
    - `Axios`: cliente HTTP com transformação automática de JSON, suporte nativo a **interceptors** (ex.: injetar `Authorization: Bearer <token>` na saída e tratar `401 Unauthorized` ou mapear **RFC 9457 `ProblemDetail`** na entrada), *timeouts* e cancelamento.
  - **Integração Front-End React × Back-End Java (Spring Boot / Quarkus):**
    - **CORS (*Cross-Origin Resource Sharing*):** por que o navegador bloqueia `localhost:5173` chamando `localhost:8080` e como configurar `CorsConfigurationSource` de forma restritiva no Spring Security (nunca `*` com credenciais).
    - **Contratos e DTOs:** alinhamento com os DTOs do Java (ISO-8601 para datas, precisão monetária, `PagedModel` para paginação) e tratamento elegante de erros de validação por campo (`400`/`422`).
    - **Segurança no Front-End:** mitigação de **XSS** (nunca use `dangerouslySetInnerHTML` com entrada de usuário), riscos de guardar JWT em `localStorage` vs `HttpOnly; Secure; SameSite` cookies / BFF (*Backend for Frontend*).
- **Exercícios:**
  - **Fácil:** Crie um formulário de **Cadastro de Chave Pix / Transferência** com validação síncrona (valor positivo, chave obrigatória, feedback de erro por campo e desabilitação do botão durante o envio).
  - **Intermediário:** Construa uma camada de serviço HTTP (`apiClient`) usando **Axios** (e compare com um wrapper em **Fetch**) que configure `baseURL` por variável de ambiente, timeout, interceptor de token JWT e tradução de erros **RFC 9457 (`ProblemDetail`)** da API Java para mensagens amigáveis por campo.
  - **Difícil:** Conecte o front-end React a uma API Java real (Spring Boot ou Quarkus) com CORS configurado para a origem do Vite, implementando listagem paginada, criação de transferência com `Idempotency-Key` gerado no cliente (`crypto.randomUUID()`), estados completos (*loading*, erro recuperável com retry, vazio, sucesso) e tratamento de `401`/`409`/`422`.

---

# Fase R3: Gerenciamento de Estado em Aplicações React

### R3.1 Estado Local vs Global, Context API e Noções de Redux (Redux Toolkit)
- **Explicação Detalhada:**
  - **Quando usar estado local vs global:** comece sempre pelo **estado local** (`useState`) o mais próximo possível de onde é usado; faça *lifting state up* quando irmãos precisarem compartilhar. Só promova para **estado global** o que realmente atravessa muitas telas (usuário autenticado, tema, notificações globais, carrinho/fluxo complexo).
  - **Distinção crucial — Estado de Cliente (UI) vs Estado de Servidor (Cache de API):** dados vindos do backend (extrato, lista de contas) são *cache assíncrono* com ciclo de vida próprio (*stale*, *refetch*, *invalidation*). Conheça ferramentas como **TanStack Query (React Query)** para evitar reinventar loading/cache/retries na mão.
  - **Context API:** nativo do React (`createContext`, `Provider`, `useContext`) para injetar dados globais sem *prop drilling*. **Cuidado:** toda atualização no valor do `Provider` re-renderiza todos os consumidores — não o use como banco de dados de alta frequência sem particionar contextos ou memoizar.
  - **Noções de Redux para aplicações maiores:** fluxo unidirecional previsível (**Store → View → Action → Reducer → Store**), imutabilidade, **Redux Toolkit (`configureStore`, `createSlice`)** para eliminar *boilerplate* e *Redux DevTools* para auditoria temporal de estado (*time-travel debugging*). Conheça também alternativas leves modernas como **Zustand**.
- **Exercícios:**
  - **Fácil:** Refatore uma árvore de 4 níveis de componentes que sofre de *prop drilling* do usuário autenticado e tema visual usando **Context API** + um hook `useAuth()`.
  - **Intermediário:** Modele um fluxo multi-etapas de **Pagamento/Checkout** (dados do favorecido → valor/agendamento → confirmação) usando **Redux Toolkit (`createSlice`)** com actions tipadas e seletores, inspecionando as transições de estado no Redux DevTools.
  - **Difícil:** Compare na prática em uma mini-aplicação dois tipos de estado: gerencie sessão/tema em **Context API** (ou **Zustand**/**Redux Toolkit**) e sincronize listagem + mutação com invalidação automática via **TanStack Query** contra a API Java, documentando em um breve registro técnico os critérios para escolher cada abordagem.

---

# Fase R4: Estruturação de Projetos, Qualidade, Testes e Deploy no React

### R4.1 Vite, Arquitetura de Pastas, ESLint/Prettier, Testes e Deploy em Produção
- **Explicação Detalhada:**
  - **Criação e configuração com Vite:** `npm create vite@latest`, `vite.config.ts`, variáveis de ambiente (`import.meta.env.VITE_*` — **lembrete crítico:** qualquer variável `VITE_*` vai para o *bundle* público do navegador; **jamais** coloque segredos de API/chaves privadas nela!), *proxy* de desenvolvimento (`server.proxy`) para evitar CORS local.
  - **Organização de componentes e estrutura de código:** organização por **feature/domínio** (`src/features/transferencias/...`, `src/shared/ui/...`, `src/services/http/...`) em vez de jogar 100 arquivos em `components/` e `hooks/`. Separação entre componentes de apresentação (*dumb/presentational*) e componentes conectados/páginas.
  - **Padronização com ESLint e Prettier:** regras estáticas para pegar dependências faltantes em `useEffect` (`eslint-plugin-react-hooks`), acessibilidade básica (`jsx-a11y`), código morto e formatação determinística integrada ao editor e ao CI.
  - **Testes no React (visão prática):** **Vitest** + **React Testing Library** (testando comportamento visível pelo usuário, `getByRole`, `userEvent`, mock de HTTP com **MSW — Mock Service Worker**).
  - **Preparação para produção e Deploy:**
    - `npm run build` (*tree-shaking*, *minification*, *code splitting* por rota com `React.lazy`, *content hashing* para cache).
    - **Deploy em Vercel e Netlify:** configuração de variáveis de ambiente de build, *preview deploys* por PR e **regra de *rewrite/fallback* para `index.html`** (sem ela, recarregar `/contas/123` direto na URL retorna `404`!).
    - **Deploy integrado ao backend / Docker:** empacotamento dos arquivos estáticos (`dist/`) com **Nginx** multi-stage atuando também como *reverse proxy* para a API Java (eliminando problemas de CORS em produção), e configuração de HTTPS/CORS quando publicados em domínios separados.
- **Exercícios:**
  - **Fácil:** Estruture um projeto React + TypeScript com **Vite**, configure **ESLint + Prettier** com scripts `npm run lint` e `npm run format:check` falhando em violações, e organize as pastas por *feature*.
  - **Intermediário:** Escreva testes automatizados com **Vitest + React Testing Library + MSW** para o formulário de transferência (cenário de sucesso `201` e erro de validação `422 ProblemDetail`).
  - **Difícil:** Prepare o build de produção do projeto React e publique-o em **Vercel ou Netlify** (configurando `vercel.json`/`_redirects` para roteamento SPA) **e** crie um `Dockerfile` multi-stage (`node` build → `nginx:alpine` servindo `dist/` com proxy `/api` apontando para o backend Java), validando a integração ponta a ponta com CORS/HTTPS ou proxy reverso.

---

# Parte II — Angular (Solicitado Além do React)

# Fase A1: Fundamentos do Angular Moderno para Desenvolvedores Back-End

### A1.1 Arquitetura Angular, Standalone Components, Templates, Control Flow, DI e Signals
- **Explicação Detalhada:**
  - **Por que times Java corporativos amam Angular:** enquanto React é uma biblioteca focada na camada de UI (onde você escolhe roteador, HTTP, formulários e estrutura), o **Angular** é um **framework opinativo completo ("baterias incluídas")** mantido pelo Google, construído nativamente em **TypeScript**, com **Injeção de Dependência (DI)** inspirada em padrões corporativos semelhantes ao Spring, roteador oficial, cliente HTTP oficial e formulários reativos integrados.
  - **Angular moderno (v17–v21+):**
    - **Standalone Components** como padrão (sem necessidade obrigatória de `NgModule` para tudo).
    - **Angular CLI (`ng new`, `ng generate`, `ng build`, `ng test`)** e estrutura padronizada (`angular.json`).
    - **Templates e Data Binding:** interpolação `{{ valor }}`, *property binding* `[disabled]="..."`, *event binding* `(click)="..."`, *two-way binding* `[(ngModel)]` e **Pipes** (`currency`, `date`, pipes customizados).
    - **Control Flow nativo moderno:** `@if (...) { ... } @else { ... }`, `@for (item of lista; track item.id) { ... }` e `@switch`, substituindo as diretivas antigas `*ngIf` / `*ngFor`.
    - **Injeção de Dependência (`@Injectable({ providedIn: 'root' })` e `inject()`):** hierarquia de injetores e paralelismo direto com Beans Singleton/escopados no Spring IoC.
    - **Reatividade moderna com `Signals`:** `signal()`, `computed()`, `effect()`, `input()` e `output()` — reatividade granular sem depender exclusivamente de *Zone.js* (rumo ao Angular *zoneless*).
    - **Ciclo de vida:** `ngOnInit`, `ngOnChanges`, `afterNextRender`, `DestroyRef` (`takeUntilDestroyed()`).
- **Exercícios:**
  - **Fácil:** Crie um workspace Angular moderno (`ng new`) com *Standalone Components* e construa um componente `SaldoCardComponent` usando `input()` / `output()`, `@if` / `@for` (com `track`) e `CurrencyPipe` configurado para `pt-BR`.
  - **Intermediário:** Implemente um `ExtratoComponent` reativo com **Signals** (`signal` para lista de lançamentos e filtro ativo, `computed` para saldo total filtrado e contagem de itens), sem mutar arrays e sem lógica de negócio dentro do template HTML.
  - **Difícil:** Crie um serviço singleton `@Injectable({ providedIn: 'root' })` com `inject()` que mantenha o estado da conta selecionada via `Signal` compartilhado entre múltiplos componentes irmãos e use `effect()` / `DestroyRef` para registrar auditoria local com limpeza segura ao destruir o componente.

---

# Fase A2: Roteamento, Formulários Reativos, RxJS e Consumo de APIs Java

### A2.1 Angular Router, Reactive Forms, RxJS e `HttpClient` com Interceptors
- **Explicação Detalhada:**
  - **Angular Router:** rotas declarativas (`Routes`), parâmetros de rota (`withComponentInputBinding()`), **Lazy Loading** com `loadComponent` / `loadChildren` (reduz o bundle inicial), **Functional Route Guards** (`canActivate` para rotas autenticadas) e **Resolvers**.
  - **Formulários no Angular:** *Template-driven Forms* (simples) vs **Reactive Forms** (`FormGroup`, `FormControl`, `FormBuilder`, `Validators`, validadores síncronos/assíncronos tipados — **Typed Reactive Forms**). Ideal para formulários financeiros complexos e dinâmicos.
  - **RxJS essencial para devs Java:** `Observable` (fluxo *push* assíncrono com múltiplos valores — análogo conceitual ao `Flux` do Reactor/WebFlux, enquanto `Promise` lembra `CompletableFuture`), `Subscription`, *operators* essenciais (`map`, `filter`, `switchMap` para cancelar requisições anteriores em busca/navegação, `catchError`, `retry`), `async` pipe (que faz *subscribe* e *unsubscribe* automaticamente!) e **interoperabilidade com Signals** (`toSignal`, `toObservable`).
  - **`HttpClient` e Interceptors Funcionais (`HttpInterceptorFn`):**
    - Configuração com `provideHttpClient(withInterceptors([...]))`.
    - Interceptor de autenticação (anexa `Authorization: Bearer <token>` e trata `401` / refresh).
    - Interceptor de erros traduzindo **RFC 9457 (`ProblemDetail`)** do Spring Boot / Quarkus.
    - Configuração de `proxy.conf.json` em dev e CORS no Spring Security.
- **Exercícios:**
  - **Fácil:** Configure o roteamento de uma aplicação com páginas `/contas`, `/contas/:id`, `/transferencias` e fallback `**`, usando **Lazy Loading (`loadComponent`)** e um *Functional Guard* (`authGuard`) simulando bloqueio de rota sem sessão.
  - **Intermediário:** Construa um formulário de **Transferência Bancária** com **Typed Reactive Forms** (`FormGroup` + `NonNullableFormBuilder`), incluindo um validador customizado (ex.: chave Pix válida por tipo e saldo suficiente em `computed`/validador cruzado) e exibindo erros dinâmicos por campo.
  - **Difícil:** Implemente uma camada de integração com a API Java usando **`HttpClient`**, um **`HttpInterceptorFn`** para `Authorization` + `Idempotency-Key` + tratamento de **`ProblemDetail` (RFC 9457)**, e uma busca reativa de favorecidos com **`switchMap` + `debounceTime` + `distinctUntilChanged` + `toSignal()`**, garantindo zero *memory leaks* e cancelamento automático de requisições antigas.

---

# Fase A3: Estado Corporativo, Qualidade, Testes, Deploy e Comparativo React vs Angular

### A3.1 Gerenciamento de Estado (`Signals` / `NgRx`), Padronização, Testes, Deploy e Decisão Arquitetural
- **Explicação Detalhada:**
  - **Gerenciamento de estado em Angular:**
    - Escala pequena/média: **Services com Signals** privados (`asReadonly()`) expostos aos componentes.
    - Escala grande/corporativa: **NgRx Store** (Redux pattern com RxJS/Effects) e **NgRx SignalStore** (ergonomia moderna baseada em Signals com fluxo previsível e tipado).
  - **Estruturação corporativa:** arquitetura *feature-based* (`core/`, `shared/`, `features/contas/`, `features/pagamentos/`), barrel exports conscientes, **ESLint (`angular-eslint`) + Prettier** e *strict mode* no `tsconfig.json`.
  - **Testes em Angular:** testes unitários de serviços/guards e testes de componentes (`TestBed`, `HttpTestingController` para validar chamadas HTTP reais emitidas pelo `HttpClient`, e testes com Vitest/Jasmine).
  - **Build e Deploy:** `ng build` (compilação **AOT** nativa do Angular, otimização de CSS/JS, `environments`/configuração em runtime via `APP_INITIALIZER` ou `assets/config.json` para não precisar rebuildar imagem Docker por ambiente!), deploy em **Vercel / Netlify** (fallback para `index.html`) e **Docker + Nginx** integrado ao backend Java.
  - **Comparativo arquitetural para Tech Leads Java (React vs Angular):**
    - Quando escolher **React** (flexibilidade máxima, ecossistema gigante, integração gradual, SSR com Next.js, times que preferem compor bibliotecas).
    - Quando escolher **Angular** (padronização forte entre múltiplos squads, TypeScript/DI familiares a devs Java/C#, formulários e roteamento oficiais já integrados, menor fadiga de decisão).
- **Exercícios:**
  - **Fácil:** Configure `angular-eslint` e `Prettier` no projeto Angular com `strictTemplates: true` no `tsconfig.json` e organize as pastas em `core/`, `shared/` e `features/`.
  - **Intermediário:** Escreva testes automatizados para o `TransferenciaService` e seu `HttpInterceptorFn` usando `TestBed` + `HttpTestingController` (verificando headers enviados, URL e tratamento de erro `422 ProblemDetail`).
  - **Difícil:** Empacote a aplicação Angular em **Docker + Nginx** com configuração externa de URL da API sem rebuild por ambiente, publique também uma versão em **Vercel ou Netlify**, e redija um **ADR (Architecture Decision Record)** comparando **React vs Angular** para o portal administrativo e de clientes de um sistema financeiro com backend Java 25.

---

# 🏆 Projeto Integrador Full-Stack — Portal Financeiro (React ou Angular + API Java 25)

> **Objetivo:** Construir a interface web de um **Portal de Conta Digital e Transferências** consumindo uma API REST em Java 25 (Spring Boot 4.2.0 ou Quarkus), aplicando autenticação JWT/OAuth2, tratamento de erros RFC 9457 e deploy em produção.
>
> **Requisitos Obrigatórios:**
> 1. **Escolha Tecnológica Justificada:** Implemente o portal em **React** ou **Angular** (ou construa um módulo em cada para comparar na prática) com TypeScript estrito, ESLint e Prettier configurados.
> 2. **Autenticação e Segurança:** Fluxo de login integrado à API Java (ou Keycloak), proteção de rotas autenticadas (*Protected Routes* / *Route Guard*), tratamento de `401`/`403`, zero segredos no código-fonte e política de CORS restritiva no backend.
> 3. **Funcionalidades de Domínio:** Dashboard de saldo e resumo, extrato com filtros e paginação integrada ao backend, e fluxo de transferência com validação de formulário no cliente, geração de `Idempotency-Key` e exibição de erros de domínio/validação vindos em **RFC 9457 (`ProblemDetail`)**.
> 4. **Estado e Qualidade:** Separação clara entre estado de UI e estado de servidor, cobertura de testes para fluxos críticos e validações.
> 5. **Deploy Real:** Build de produção rodando atrás de **Docker + Nginx** (proxy reverso para a API Java) **ou** publicado em **Vercel/Netlify** apontando para o backend publicado com HTTPS e CORS válidos.

---

## 📈 Tabela de Progresso Pessoal — Front-End (React & Angular)

| Módulo | Status | Revisão | Data de Conclusão |
| :--- | :--- | :--- | :--- |
| **Fase F0: HTML5, CSS3 (Flex/Grid), SASS/SCSS, Tailwind CSS & TypeScript** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase R1: React Fundamentos, Estado, Ciclo de Vida & Hooks** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase R2: Formulários, Fetch/Axios & Integração Java** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase R3: Gerenciamento de Estado (Context, Redux, Server State)** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase R4: Vite, ESLint/Prettier, Testes & Deploy React** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase A1: Angular Moderno, Standalone, Control Flow, DI & Signals** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase A2: Angular Router, Reactive Forms, RxJS & HttpClient** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase A3: Estado (`Signals`/`NgRx`), Testes, Deploy & React vs Angular** | ⚪ Pendente | ⚪ Não iniciada | |
| **🏆 Projeto Integrador Full-Stack** | ⚪ Pendente | ⚪ Não iniciada | |
