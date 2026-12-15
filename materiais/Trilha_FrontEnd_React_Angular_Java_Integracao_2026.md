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

### Base Web, JavaScript Moderno, Estilização & TypeScript
- [ ] **Fase F0:** HTML5 Semântico, **JavaScript ES2025+**, CSS3 (Flexbox/Grid), **SASS/SCSS**, **Tailwind CSS** e **TypeScript** para Devs Backend
  - `F0.1` HTML5 Semântico, Acessibilidade (WCAG/a11y) e Como Funciona o Navegador (DOM & Event Loop)
  - `F0.2` **JavaScript ES2025+** para Devs Backend (Closures, Imutabilidade, Array Funcional, Promises/Async, ESM, Storage & WebSockets/SSE)
  - `F0.3` CSS3 Moderno: Box Model, Especificidade, Flexbox, CSS Grid, Responsividade e Variáveis CSS
  - `F0.4` Pré-processadores (**SASS/SCSS**) vs Utility-First (**Tailwind CSS**) e Design Tokens
  - `F0.5` **TypeScript** Profundo para Desenvolvedores Java/PHP (Tipagem Estrutural, Generics, Narrowing e DTOs)

### Parte I — React (Ementa 3 + Padrões de Mercado 2026)
- [ ] **Fase R1:** React 19 Moderno para Devs Back-End (Componentes, Props, Estado, Hooks, Actions, `use()` e React Compiler)
- [ ] **Fase R2:** Formulários (RHF + Zod), Consumo de APIs Java (`Fetch`/`Axios`), Streaming SSE e Autenticação (OAuth2 PKCE / BFF)
- [ ] **Fase R3:** Roteamento (`React Router` / `TanStack Router`) e Gerenciamento de Estado (Context API, Redux Toolkit, Zustand e TanStack Query)
- [ ] **Fase R4:** Design Systems (**Radix / shadcn/ui + Storybook**), Vite, ESLint/Prettier, Testes (`Vitest` + RTL + MSW) e Deploy
- [ ] **Fase R5:** **Next.js (App Router, SSR, React Server Components e Server Actions)** como Camada BFF/Full-Stack e SEO

### Parte II — Angular (Ecossistema Corporativo Moderno 2026 — v20/v21+)
- [ ] **Fase A1:** Angular Moderno (**Zoneless**, Standalone, Control Flow, `@defer`, DI, Signals, `linkedSignal` e `model`)
- [ ] **Fase A2:** Roteamento, Formulários Reativos (+ visão **Signal Forms**), RxJS, **`httpResource`** e `HttpClient` com Interceptors
- [ ] **Fase A3:** Estado (`Signals`/`NgRx SignalStore`), Design Systems (Material/ARIA/Storybook), Testes (**Vitest**), SSR/Hydration, Deploy e **React vs Angular**

### Parte III — Qualidade, Performance & Segurança Transversal (Mercado 2026)
- [ ] **Fase Q1:** **Core Web Vitals (LCP, INP, CLS)**, Segurança Web (XSS, CSRF, CSP, OAuth2 PKCE vs BFF), **WCAG (`axe-core`)** e **E2E com Playwright**

### Capstone Full-Stack
- [ ] **🏆 Projeto Integrador:** Portal Financeiro (Extrato, Transferências, Auth OAuth2 PKCE/BFF, E2E Playwright e Core Web Vitals) conectado à API Java

---

# Fase F0: Base Web (HTML5, JS ES2025+, CSS3, SASS, Tailwind) e TypeScript

### F0.1 HTML5 Semântico, Acessibilidade (WCAG/a11y) e Como Funciona o Navegador (DOM & Event Loop)
- **Explicação Detalhada:**
  - **Mudança de modelo mental (Backend vs Front-End):** no PHP tradicional (renderização no servidor) ou em APIs Java *stateless*, cada requisição processa entrada e devolve HTML/JSON. Em uma **SPA (Single-Page Application)** moderna, o navegador baixa um `index.html` mínimo e um *bundle* JavaScript que passa a controlar rotas, estado em memória e renderização dinâmica no **DOM (*Document Object Model*)**, comunicando-se com o backend Java via HTTP/JSON (REST) ou WebSockets/SSE.
  - **HTML5 Semântico:** não use `<div>` para tudo! Estruture páginas com `<header>`, `<nav>`, `<main>`, `<section>`, `<article>`, `<aside>` e `<footer>`; domine formulários nativos (`<form>`, `<label for="...">`, `type="email|number|date"`, `required`, `aria-*`), tabelas de dados (`<table>`, `<thead>`, `<tbody>`, `<th scope="col">`) e diferença entre `<button>` (ação) e `<a href>` (navegação).
  - **Acessibilidade (WCAG / a11y) na prática:** navegação por teclado (`Tab`, foco visível), atributos `aria-label` / `aria-live` para mensagens de erro em formulários e contraste mínimo — isso também facilita testes automatizados (`getByRole` no Testing Library e Playwright).
  - **CSR vs SSR vs SSG e o runtime do navegador:** *Client-Side Rendering* vs *Server-Side Rendering* vs *Static Site Generation*. O navegador roda JavaScript em *single-thread* com **Event Loop**, *Call Stack*, *Microtask Queue* (`Promise`) e *Macrotask Queue* (`setTimeout`, eventos de UI). Bloquear a *main thread* congela a interface — análogo a bloquear *carrier threads* no Java.
  - **Ferramental base:** **Node.js LTS** (para build/dev), `npm`/`pnpm`, `package.json` vs `pom.xml`/`build.gradle.kts`, e *bundlers* modernos (**Vite**, **esbuild**).
- **Exercícios:**
  - **Fácil:** Construa a estrutura HTML5 puramente semântica (sem CSS) de um **Painel de Conta Digital** (cabeçalho com navegação, resumo de saldo, tabela acessível de extrato e formulário de transferência Pix com `<label>` associado a cada `<input>`), validando apenas com teclado (`Tab` / `Enter`).
  - **Intermediário:** Demonstre na prática o Event Loop do navegador ordenando logs síncronos, `Promise.then()` (microtask) e `setTimeout(..., 0)` (macrotask), e consuma um endpoint `GET` simulado com `fetch` + `async/await` tratando erros de rede e status HTTP `>= 400` (lembre que `fetch` **não** rejeita a Promise em HTTP 404/500!).
  - **Difícil:** Implemente um formulário acessível de transferência em HTML5 + JS/TS que valide campos com a Constraint Validation API nativa (`setCustomValidity`), anuncie erros via região `aria-live="polite"` e gerencie foco automático no primeiro campo inválido no envio.

### F0.2 JavaScript ES2025+ para Devs Backend (Closures, Imutabilidade, Async, ESM & Tempo Real)
- **Explicação Detalhada:**
  Mesmo usando TypeScript, React ou Angular, todo código executado no navegador é **JavaScript**. Muitos bugs de hooks, reatividade e assincronismo vêm de lacunas em JS moderno:
  - **Escopo, `let`/`const`, *Closures* e `this`:** por que `var` é evitado, como funções capturam variáveis do escopo léxico (*closures* — a base de *stale closures* em `useEffect`!) e comparação referencial (`===` vs `Object.is`, igualdade por referência em objetos/arrays explicando por que mutações silenciosas não disparam re-renderização).
  - **Sintaxe expressiva e imutabilidade:** *destructuring* de objetos/arrays, *spread/rest* (`...`), *optional chaining* (`?.`), *nullish coalescing* (`??` vs `||` — cuidado com valor `0` em saldo!), `Map`/`Set` nativos, métodos funcionais de array (`map`, `filter`, `reduce`, `some`, `every`, `find`) e métodos não-mutantes modernos (`toSorted()`, `toReversed()`, `with()`).
  - **Assincronismo além do básico:** `Promise.all` vs `Promise.allSettled` vs `Promise.race`, `async/await` com `try/catch/finally` e cancelamento via `AbortController`.
  - **ES Modules (`ESM`), Storage e Tempo Real:** `import`/`export` estático (*tree-shaking*) vs dinâmico (`import()` para *lazy loading*), diferenças de segurança entre `localStorage`, `sessionStorage` e Cookies, e noções de **WebSockets** vs **Server-Sent Events (`EventSource` / `ReadableStream`)** para atualizar cotações, notificações e *streaming* de IA vindos do backend Java.
- **Exercícios:**
  - **Fácil:** Escreva funções puras em JavaScript moderno (sem mutar entradas!) que transformem um array de lançamentos financeiros em extrato agrupado por categoria (`reduce`), ordenado com `toSorted()` e protegido contra campos ausentes com `?.` e `??`.
  - **Intermediário:** Reproduza uma *stale closure* em um contador/timer simples e corrija-a; em seguida, implemente uma chamada agregadora com `Promise.allSettled` + `AbortController` (timeout de 2 segundos) lidando com sucesso parcial de microserviços simulados.
  - **Difícil:** Construa um cliente leve em JS puro que consuma um fluxo **SSE (`text/event-stream`)** simulado (ou de um endpoint Spring WebFlux/Spring AI), acumulando *chunks* de texto em tempo real na UI com botão de cancelar (`AbortController`) e reconexão segura.

### F0.3 CSS3 Moderno: Box Model, Especificidade, Flexbox, Grid e Responsividade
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

### F0.4 Pré-processadores (SASS/SCSS) vs Utility-First (Tailwind CSS) e Design Tokens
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

### F0.5 TypeScript Profundo para Desenvolvedores Java/PHP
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

# Parte I — React (Ementa 3 + Padrões de Mercado 2026)

# Fase R1: React 19 Moderno para Desenvolvedores Back-End

### R1.1 Componentes, Props, Eventos, Estado, Ciclo de Vida, Hooks e React 19 + Compiler
- **Explicação Detalhada:**
  - **Modelo declarativo e Virtual DOM:** em vez de manipular o DOM imperativamente (`document.getElementById(...).innerText = ...`), você descreve **o que** a interface deve exibir em função do estado atual (`UI = f(state)`). O React compara a árvore virtual (*reconciliation*) e aplica no DOM real apenas as diferenças necessárias.
  - **Componentes funcionais e JSX/TSX:** componentes são funções TypeScript que recebem `props` (somente leitura — imutabilidade!) e retornam JSX. **Nunca mute `props` diretamente.**
  - **Propriedades (`props`) e Eventos:** passagem de dados do pai para o filho via *props* e comunicação do filho para o pai via *callbacks* (`onTransferenciaCriada`, `onClick`, `onChange`).
  - **Estado vs Variáveis Comuns e Ciclo de Vida:** uma variável local comum é zerada a cada re-renderização e não dispara atualização visual. O estado persistente entre renderizações controla o **ciclo de vida** do componente: *Mount* (montagem), *Update* (atualização por mudança de estado/props) e *Unmount* (desmontagem e limpeza).
  - **Hooks essenciais:**
    - `useState<T>`: armazena estado local e agenda nova renderização quando atualizado de forma imutável (`setItems(prev => [...prev, novo])`).
    - `useEffect(fn, deps)`: sincroniza o componente com sistemas externos (chamadas HTTP, timers, listeners, assinaturas). Atenção ao **array de dependências** (`[]` vs `[id]`), *stale closures* e à **função de *cleanup*** (`AbortController` para cancelar requisições em voo quando o componente desmonta ou `id` muda). No React 19.2+, **`useEffectEvent`** isola lógica não reativa dentro de efeitos sem poluir dependências.
    - `useRef`, `useMemo` e `useCallback`: quando fazem sentido — e como o **React Compiler** (padrão moderno no ecossistema React 19+) automatiza a memoização no build, reduzindo a necessidade de espalhar `useMemo`/`useCallback` manualmente.
    - **Hooks de React 19 para Actions e Suspense:** **`useActionState`** (rastreia resultado e `isPending` de mutações), **`useFormStatus`**, **`useOptimistic`** (UI otimista com rollback automático se a API falhar) e **`use()`** (leitura de Promises/Context integrado a `<Suspense>`).
    - **Custom Hooks (`useExtrato`, `useDebounce`):** extraindo lógica reutilizável sem acoplar ao JSX.
- **Exercícios:**
  - **Fácil:** Crie os componentes funcionais tipados `SaldoCard` (recebe `titular`, `saldoCentavos` e `ativo` via `props`) e `BotaoAcao` (evento `onClick`), exibindo um badge visual condicional de conta ativa/bloqueada.
  - **Intermediário:** Construa um simulador de **Extrato Interativo** com `useState` para filtro por tipo (`TODOS`, `CREDITO`, `DEBITO`) e campo de busca, adicionando e removendo lançamentos sem mutar o array original, além de favoritar transações usando **`useOptimistic`** com simulação de erro e reversão automática.
  - **Difícil:** Implemente um hook customizado `useConsultaConta(contaId: string)` usando `useState` e `useEffect` com **`AbortController`** no *cleanup*, demonstrando que trocar rapidamente de conta cancela a requisição antiga; em outro componente, demonstre **`use()` + `<Suspense>` + ErrorBoundary** e inspecione re-renders no React DevTools (com e sem React Compiler).

---

# Fase R2: Construção de Interfaces, Formulários, Streaming e Consumo de APIs Java

### R2.1 Formulários (RHF + Zod), `Fetch` vs `Axios`, Streaming SSE e Integração Segura
- **Explicação Detalhada:**
  - **Formulários no React:** componentes controlados (`value` + `onChange`) vs não controlados (`ref`) vs **Actions** do React 19 (`useActionState`). Para formulários corporativos complexos e performáticos, domine **React Hook Form** integrado a **Zod** (equivalente conceitual ao Bean Validation do Spring na borda da UI). **Regra de ouro:** validação no front-end melhora a UX, mas **nunca substitui** a validação no backend Java.
  - **Consumo de APIs REST (`Fetch` vs `Axios`) e Streaming de IA:**
    - `Fetch API`: nativa do navegador, leve, exige checagem explícita de `response.ok` e `AbortController`; essencial também para consumir **respostas em *streaming* (`ReadableStream` / SSE)** vindas de endpoints Java **Spring AI / LangChain4j / WebFlux**.
    - `Axios`: cliente HTTP com transformação automática de JSON, suporte nativo a **interceptors** (ex.: injetar `Authorization: Bearer <token>` na saída, gerenciar *refresh* e mapear **RFC 9457 `ProblemDetail`** na entrada) e *timeouts*.
  - **Integração Front-End React × Back-End Java (Spring Boot / Quarkus):**
    - **CORS (*Cross-Origin Resource Sharing*):** por que o navegador bloqueia `localhost:5173` chamando `localhost:8080` e como configurar `CorsConfigurationSource` de forma restritiva no Spring Security (nunca `*` com credenciais).
    - **Contratos e DTOs:** alinhamento com os DTOs do Java (ISO-8601 para datas, precisão monetária, `PagedModel` para paginação) e tratamento elegante de erros de validação por campo (`400`/`422`).
    - **Autenticação e Segurança (visão aplicada):** mitigação de **XSS**, riscos de guardar JWT em `localStorage` versus **OAuth2 Authorization Code + PKCE** ou padrão **BFF (*Backend-for-Frontend*)** com cookies `HttpOnly; Secure; SameSite` (aprofundado na Fase Q1).
- **Exercícios:**
  - **Fácil:** Crie um formulário de **Cadastro de Chave Pix / Transferência** com **React Hook Form + Zod** (valor positivo, chave obrigatória por tipo, feedback acessível por campo com `aria-invalid`/`aria-describedby` e estado `isSubmitting`).
  - **Intermediário:** Construa uma camada de serviço HTTP (`apiClient`) usando **Axios** (e compare com um wrapper em **Fetch**) que configure `baseURL` por variável de ambiente, timeout, interceptor de token e tradução de erros **RFC 9457 (`ProblemDetail`)** da API Java para mensagens amigáveis por campo; inclua também um componente que consome um fluxo **SSE** simulando resposta em *streaming* de um assistente Spring AI com botão de cancelar.
  - **Difícil:** Conecte o front-end React a uma API Java real (Spring Boot ou Quarkus) com CORS configurado para a origem do Vite, implementando listagem paginada, criação de transferência com `Idempotency-Key` gerado no cliente (`crypto.randomUUID()`), estados completos (*loading*, erro recuperável com retry, vazio, sucesso) e tratamento de `401`/`409`/`422`.

---

# Fase R3: Roteamento e Gerenciamento de Estado em Aplicações React

### R3.1 Roteamento (`React Router` / `TanStack Router`), Estado Local vs Global, Context, Redux e TanStack Query
- **Explicação Detalhada:**
  - **Roteamento em SPAs React:** domine **React Router** (ou **TanStack Router**, cada vez mais valorizado em 2026 pela tipagem estrita de rotas e *search params*): rotas aninhadas com `<Outlet />`, parâmetros dinâmicos (`/contas/:id`), *URL Search Params* para filtros compartilháveis (`?tipo=PIX&pagina=2`), **Protected Routes** (redirecionamento para login), *loaders* e **Lazy Loading** de rotas (`React.lazy` + `Suspense`) para reduzir o bundle inicial.
  - **Quando usar estado local vs global:** comece sempre pelo **estado local** (`useState`) o mais próximo possível de onde é usado; faça *lifting state up* quando irmãos precisarem compartilhar. Só promova para **estado global** o que realmente atravessa muitas telas (usuário autenticado, tema, notificações globais, fluxo complexo).
  - **Distinção crucial — Estado de Cliente (UI) vs Estado de Servidor (Cache de API):** dados vindos do backend (extrato, lista de contas) são *cache assíncrono* com ciclo de vida próprio (*stale*, *refetch*, *invalidation*, *optimistic updates*). **TanStack Query (React Query)** é o padrão de mercado em 2026 para não reinventar loading/cache/retries na mão.
  - **Context API:** nativo do React (`createContext`, `Provider`, `useContext`) para injetar dados globais sem *prop drilling*. **Cuidado:** toda atualização no valor do `Provider` re-renderiza todos os consumidores — particione contextos ou use bibliotecas especializadas.
  - **Redux Toolkit e Zustand:** fluxo unidirecional previsível (**Store → View → Action → Reducer → Store**), **Redux Toolkit (`configureStore`, `createSlice`)** + *Redux DevTools* para aplicações grandes/complexas, e **Zustand** como alternativa minimalista amplamente adotada em 2026 para estado global de UI.
- **Exercícios:**
  - **Fácil:** Estruture a navegação de um portal com **React Router** (ou TanStack Router) contendo `/login`, `/contas`, `/contas/:id` (com *lazy loading*) e `/transferencias`, protegendo as rotas autenticadas com um componente guardião e sincronizando filtros de extrato com *URL Search Params*.
  - **Intermediário:** Modele um fluxo multi-etapas de **Pagamento/Checkout** (dados do favorecido → valor/agendamento → confirmação) usando **Redux Toolkit (`createSlice`)** (e compare a ergonomia criando uma fatia equivalente em **Zustand**), inspecionando as transições no Redux DevTools.
  - **Difícil:** Compare na prática em uma mini-aplicação os três pilares de estado: sessão/tema em **Context API** (ou **Zustand**), filtros na **URL** e listagem + mutação com invalidação automática via **TanStack Query** contra a API Java, documentando os critérios de escolha.

---

# Fase R4: Design Systems (`shadcn/ui` & Storybook), Vite, Testes e Deploy

### R4.1 Design Systems, Arquitetura Vite, ESLint/Prettier, Testes (`Vitest`) e Deploy
- **Explicação Detalhada:**
  - **Design Systems no mercado 2026:** empresas Pleno/Sênior esperam que você saiba construir e manter bibliotecas de componentes consistentes e acessíveis. No ecossistema React moderno, domine primitivas *headless* acessíveis (**Radix UI**) combinadas com Tailwind CSS no modelo **code-owned (`shadcn/ui`)**, variantes tipadas (`class-variance-authority`), e documentação isolada com **Storybook** (estados, controles e `@storybook/addon-a11y`).
  - **Criação e configuração com Vite:** `npm create vite@latest`, `vite.config.ts`, variáveis de ambiente (`import.meta.env.VITE_*` — **lembrete crítico:** qualquer variável `VITE_*` vai para o *bundle* público do navegador; **jamais** coloque segredos privados nela!), *proxy* de desenvolvimento (`server.proxy`).
  - **Organização de código:** arquitetura por **feature/domínio** (`src/features/transferencias/...`, `src/shared/ui/...`, `src/services/http/...`).
  - **Padronização:** ESLint (`eslint-plugin-react-hooks`, `jsx-a11y`, regras do React Compiler) + Prettier integrados ao CI.
  - **Testes unitários e de integração de UI:** **Vitest** + **React Testing Library** (testando comportamento visível pelo usuário via *roles* acessíveis: `getByRole`, `userEvent`, mock de HTTP com **MSW — Mock Service Worker**).
  - **Preparação para produção e Deploy:** `npm run build` (*tree-shaking*, *minification*, *code splitting*), deploy em **Vercel e Netlify** (com **regra de *rewrite/fallback* para `index.html`** para não dar `404` ao recarregar `/contas/123`) e **Docker + Nginx** com proxy reverso `/api` para o backend Java.
- **Exercícios:**
  - **Fácil:** Estruture um projeto React + TypeScript com **Vite**, configure **ESLint + Prettier** (`npm run lint` e `npm run format:check`), crie 3 componentes reutilizáveis acessíveis (inspirados em Radix/`shadcn/ui`) e documente suas variantes e estados no **Storybook**.
  - **Intermediário:** Escreva testes automatizados com **Vitest + React Testing Library + MSW** para o formulário de transferência (cenário de sucesso `201`, erro de validação `422 ProblemDetail` e falha de rede `503`).
  - **Difícil:** Prepare o build de produção do projeto React e publique-o em **Vercel ou Netlify** (configurando `vercel.json`/`_redirects` para roteamento SPA) **e** crie um `Dockerfile` multi-stage (`node` build → `nginx:alpine` servindo `dist/` com proxy `/api` apontando para o backend Java), validando a integração ponta a ponta.

---

# Fase R5: Next.js (App Router, SSR, React Server Components e BFF)

### R5.1 Arquitetura Server-First com Next.js Integrada ao Backend Java
- **Explicação Detalhada:**
  A grande maioria das vagas React Pleno/Sênior em 2026 pede **Next.js (App Router)** — não para substituir o backend Java corporativo, mas para atuar como camada de **SSR (*Server-Side Rendering*), SEO, otimização de carregamento e BFF (*Backend-for-Frontend*)**.
  - **App Router & File-System Routing:** `layout.tsx`, `page.tsx`, `loading.tsx` (Suspense automático), `error.tsx` e `not-found.tsx`.
  - **React Server Components (RSC) vs Client Components (`"use client"`):** Server Components executam exclusivamente no servidor (zero JavaScript enviado ao navegador para esse componente!) e buscam dados direto da API Java com tokens seguros; Client Components são usados apenas onde há interatividade de navegador (`useState`, eventos, hooks).
  - **Server Actions & Route Handlers:** mutações seguras disparadas do formulário para o servidor Next.js (validando com Zod e repassando ao Spring Boot), *Route Handlers* (`app/api/.../route.ts`) atuando como proxy/BFF para isolar tokens OAuth2 do navegador.
  - **Renderização e Cache:** SSR dinâmico vs SSG/ISR (*Static/Incremental Regeneration*), *Streaming* com `<Suspense>` e otimização nativa (`next/image`, `next/font`).
- **Exercícios:**
  - **Fácil:** Crie uma aplicação **Next.js (App Router + TypeScript)** com layout compartilhado, página pública estática/ISR (ex.: tabela de tarifas) e página dinâmica de detalhes com `loading.tsx` e `error.tsx`.
  - **Intermediário:** Implemente uma página de **Extrato** onde um **Server Component** busca os dados na API Java (sem expor a URL interna ou segredo de serviço ao bundle do cliente) e passa os dados serializáveis para um **Client Component** interativo de filtro.
  - **Difícil:** Construa um fluxo de **Autenticação + Transferência** usando Next.js como camada **BFF**: um *Route Handler* / *Server Action* guarda o token JWT da API Java em cookie `HttpOnly; Secure; SameSite=Lax`, executa a mutação com `Idempotency-Key` e revalida os dados na tela sem que o navegador jamais toque no token bruto.

---

# Parte II — Angular (Ecossistema Corporativo Moderno 2026 — v20/v21+)

# Fase A1: Fundamentos do Angular Moderno (Zoneless, Signals e `@defer`)

### A1.1 Arquitetura Angular, Zoneless, Standalone Components, Control Flow, `@defer`, DI e Signals
- **Explicação Detalhada:**
  - **Por que times Java corporativos amam Angular:** enquanto React é uma biblioteca focada na camada de UI (onde você escolhe roteador, HTTP, formulários e estrutura), o **Angular** é um **framework opinativo completo ("baterias incluídas")** mantido pelo Google, construído nativamente em **TypeScript**, com **Injeção de Dependência (DI)** inspirada em padrões corporativos semelhantes ao Spring, roteador oficial, cliente HTTP oficial e formulários reativos integrados.
  - **Angular moderno (v20–v21+ em 2026):**
    - **Zoneless por padrão (Angular 21+):** novas aplicações não dependem mais de `Zone.js` por padrão — menos peso de bundle e detecção de mudanças granular guiada por **Signals**, inputs e eventos de template (combine com `ChangeDetectionStrategy.OnPush`).
    - **Standalone Components** como padrão (sem necessidade obrigatória de `NgModule`) e **Angular CLI** (`ng new`, `ng generate`, `ng build`, `ng test`).
    - **Templates, Data Binding e Control Flow nativo:** interpolação `{{ }}`, `[prop]`, `(event)`, `[(ngModel)]`, **Pipes** (`currency`, `date`), `@if` / `@else`, `@for (...; track item.id)` e `@switch`.
    - **Deferrable Views (`@defer`):** carregamento preguiçoso declarativo direto no template para componentes pesados (`@defer (on viewport) { <app-grafico-extrato /> } @placeholder { ... } @loading { ... }`), melhorando LCP/INP sem código manual.
    - **Injeção de Dependência (`@Injectable({ providedIn: 'root' })` e `inject()`):** paralelismo direto com Beans Singleton/escopados no Spring IoC.
    - **Reatividade completa com `Signals`:** `signal()`, `computed()`, `effect()`, `input()`, `output()`, `model()` (*two-way signal binding*) e `linkedSignal()` (estado derivado reajustável).
    - **Ciclo de vida:** `ngOnInit`, `afterNextRender`, `DestroyRef` (`takeUntilDestroyed()`).
- **Exercícios:**
  - **Fácil:** Crie um workspace Angular moderno (`ng new`) **zoneless** com *Standalone Components* e construa um componente `SaldoCardComponent` usando `input()` / `output()` / `model()`, `@if` / `@for` (com `track`) e `CurrencyPipe` configurado para `pt-BR`.
  - **Intermediário:** Implemente um `ExtratoComponent` reativo com **Signals** (`signal`, `computed`, `linkedSignal` para paginação que reseta quando o filtro muda) e carregue um gráfico pesado sob demanda usando **`@defer (on viewport)`** com blocos `@placeholder` e `@loading`.
  - **Difícil:** Crie um serviço singleton `@Injectable({ providedIn: 'root' })` com `inject()` que mantenha o estado da conta selecionada via `Signal` compartilhado entre múltiplos componentes irmãos e use `effect()` / `DestroyRef` para registrar auditoria local com limpeza segura sem `Zone.js`.

---

# Fase A2: Roteamento, Formulários, RxJS, `httpResource` e Consumo de APIs Java

### A2.1 Angular Router, Typed Reactive Forms (e Signal Forms), RxJS, `httpResource` e `HttpClient`
- **Explicação Detalhada:**
  - **Angular Router:** rotas declarativas (`Routes`), parâmetros de rota (`withComponentInputBinding()`), **Lazy Loading** com `loadComponent` / `loadChildren`, **Functional Route Guards** (`canActivate`) e **Resolvers**.
  - **Formulários no Angular:** *Template-driven Forms* vs **Typed Reactive Forms** (`FormGroup`, `FormControl`, `NonNullableFormBuilder`, `Validators` síncronos/assíncronos — padrão sólido em produção) e visão das **Signal Forms (`@angular/forms/signals`, experimental no Angular 21+)** com validação baseada em schema e zero acoplamento a RxJS.
  - **RxJS essencial e Resource API (`httpResource`):**
    - `Observable` (análogo ao `Flux` do Reactor/WebFlux), operadores (`map`, `filter`, `switchMap`, `catchError`, `retry`), `async` pipe e interoperabilidade (`toSignal`, `toObservable`).
    - **`resource()` e `httpResource()` (Signals assíncronos):** busca HTTP declarativa reativa a sinais (ex.: ao mudar `contaId()`, cancela a chamada anterior e expõe `isLoading()`, `value()` e `error()` automaticamente sem `subscribe` manual).
  - **`HttpClient` e Interceptors Funcionais (`HttpInterceptorFn`):**
    - `provideHttpClient(withInterceptors([...]))`, interceptor de autenticação (ou integração com cookie BFF), tradução de **RFC 9457 (`ProblemDetail`)**, `proxy.conf.json` em dev e CORS no Spring Security.
- **Exercícios:**
  - **Fácil:** Configure o roteamento de uma aplicação com páginas `/contas`, `/contas/:id`, `/transferencias` e fallback `**`, usando **Lazy Loading (`loadComponent`)** e um *Functional Guard* (`authGuard`).
  - **Intermediário:** Construa um formulário de **Transferência Bancária** com **Typed Reactive Forms** (`NonNullableFormBuilder`) + validador cruzado customizado (e compare em um pequeno experimento isolado com **Signal Forms** no Angular 21+).
  - **Difícil:** Implemente uma tela de consulta de conta usando **`httpResource`** reativo a filtro/página **e** uma camada de mutação com **`HttpClient` + `HttpInterceptorFn`** (`Authorization` + `Idempotency-Key` + **`ProblemDetail` RFC 9457**), além de busca com **`switchMap` + `debounceTime` + `distinctUntilChanged` + `toSignal()`** garantindo zero *memory leaks*.

---

# Fase A3: Estado Corporativo, Design Systems, Vitest, SSR, Deploy e React vs Angular

### A3.1 `NgRx SignalStore`, Angular Material/ARIA, Storybook, `Vitest`, SSR e Decisão Arquitetural
- **Explicação Detalhada:**
  - **Gerenciamento de estado em Angular:** **Services com Signals** (`asReadonly()`) em escala pequena/média; **NgRx SignalStore** (ergonomia moderna baseada em Signals, tipagem forte e fluxo previsível) e **NgRx Store** (Redux + Effects) em grandes aplicações corporativas.
  - **Design Systems no Angular:** **Angular Material** (oficial e alinhado a Signals/zoneless), primitivas *headless* (**Angular ARIA** / *spartan/ui* com Tailwind CSS; atenção à mudança de licenciamento comercial do PrimeNG a partir da v22) e catalogação de componentes no **Storybook**.
  - **Estruturação e Padronização:** arquitetura *feature-based* (`core/`, `shared/`, `features/`), **ESLint (`angular-eslint`) + Prettier** e `strictTemplates: true` no `tsconfig.json`.
  - **Testes modernos em Angular:** **Vitest** como test runner padrão (substituindo o legado Karma no Angular 21+), `TestBed` e **`HttpTestingController`** para validar chamadas HTTP reais emitidas pelo `HttpClient`.
  - **SSR, Incremental Hydration, Build AOT e Deploy:** `ng build` AOT, **Angular SSR + Incremental Hydration** (hidratando componentes sob demanda para melhorar LCP/INP), configuração externa em runtime (`assets/config.json` sem rebuild por ambiente), deploy em **Vercel / Netlify** e **Docker + Nginx** integrado ao backend Java.
  - **Comparativo arquitetural para Tech Leads Java (React vs Angular):** quando escolher **React/Next.js** (ecossistema amplo, RSC/SSR avançado, *shadcn/ui*, times que preferem compor bibliotecas) vs **Angular** (padronização forte entre múltiplos squads, TypeScript/DI familiares a devs Java, bateria completa oficial e menor fadiga de decisão).
- **Exercícios:**
  - **Fácil:** Configure `angular-eslint`, `Prettier` e `strictTemplates: true`; organize as pastas em `core/`, `shared/` e `features/` e crie 2 componentes reutilizáveis com **Angular Material** (ou primitiva *headless* + Tailwind) documentados no **Storybook**.
  - **Intermediário:** Escreva testes automatizados com **Vitest** (`TestBed` + `HttpTestingController`) para o `TransferenciaService`, o `HttpInterceptorFn` e um `NgRx SignalStore` de extrato (verificando headers enviados, URL e tratamento de `422 ProblemDetail`).
  - **Difícil:** Empacote a aplicação Angular (com SSR/Hydration ou SPA AOT) em **Docker + Nginx** com configuração externa de URL da API sem rebuild por ambiente, publique também em **Vercel ou Netlify**, e redija um **ADR** comparando **React/Next.js vs Angular** para o portal corporativo de um sistema financeiro com backend Java 25.

---

# Parte III — Qualidade, Performance & Segurança Transversal (Mercado 2026)

# Fase Q1: Core Web Vitals, Segurança Web (OAuth2 PKCE/BFF), WCAG e Playwright E2E

### Q1.1 Engenharia de Performance Web, Segurança Aplicada, Acessibilidade Automatizada e E2E
- **Explicação Detalhada:**
  O que diferencia um desenvolvedor front-end Pleno/Sênior no mercado de 2026 vai além de saber hooks ou signals — é garantir que a aplicação seja **rápida, segura, acessível e verificada ponta a ponta**:
  - **Core Web Vitals e Performance:**
    - **LCP (*Largest Contentful Paint* ≤ 2,5s):** carregamento do maior elemento visível (otimizar imagens, fontes, SSR/pré-carregamento, eliminar CSS/JS bloqueantes).
    - **INP (*Interaction to Next Paint* ≤ 200ms — substituiu o FID):** responsividade a cliques/digitação (não travar a *main thread*, evitar re-renderizações em cascata, virtualizar listas grandes com `@tanstack/react-virtual` ou `@angular/cdk/scrolling`).
    - **CLS (*Cumulative Layout Shift* ≤ 0,1):** reservar dimensões de imagens, skeletons e banners para a tela não "pular".
    - **Diagnóstico:** **Lighthouse**, **Chrome DevTools Performance** e **React Performance Tracks** / Angular DevTools.
  - **Segurança Web & Autenticação Corporativa:**
    - **OAuth2 Authorization Code + PKCE** (fluxo padrão para SPAs públicas com Keycloak/IdP — o antigo *Implicit Flow* é obsoleto e inseguro) vs **Padrão BFF (*Backend-for-Frontend*)** com Spring Cloud Gateway / Next.js Route Handlers mantendo Access/Refresh Tokens fora do navegador em cookies `HttpOnly; Secure; SameSite`.
    - **Defesas obrigatórias:** mitigação de **XSS** (escape padrão, DOMPurify se houver HTML rico), **CSRF** (proteção quando usa cookies via `SameSite` + token CSRF do Spring Security), e **CSP (*Content Security Policy*)** restringindo scripts confiáveis.
  - **Acessibilidade (WCAG 2.1/2.2 AA) verificável:** *focus trap* em modais/drawers, atalhos de teclado, contraste e varredura automatizada com **`axe-core`**.
  - **Testes End-to-End (E2E) com Playwright:** o padrão dominante de mercado em 2026 para validar fluxos críticos no navegador real (Chromium/Firefox/WebKit) integrado ao backend Java via Docker Compose no CI — com *auto-waiting*, *storageState* para reutilizar autenticação e `@axe-core/playwright` para bloquear regressões de acessibilidade.
- **Exercícios:**
  - **Fácil:** Audite uma tela do seu projeto React ou Angular com **Lighthouse** e **Chrome DevTools**, registre os números iniciais de **LCP, INP e CLS** e aplique pelo menos 3 otimizações mensuráveis (ex.: *code splitting* de rota, skeleton para zerar CLS e virtualização de uma tabela com 5.000 lançamentos).
  - **Intermediário:** Integre seu front-end React ou Angular ao **Keycloak** (local via Docker) usando **OAuth2 Authorization Code + PKCE** (ou ao **BFF** Spring/Next.js com cookies `HttpOnly`), configurando headers de segurança (**CSP**, **CORS** restritivo) e provando no DevTools que nenhum segredo/token sensível fica exposto indevidamente.
  - **Difícil:** Monte uma suíte **Playwright** em TypeScript conectada à aplicação front-end + backend Java reais (subidos em Docker Compose no CI) cobrindo: (1) login e proteção de rota, (2) criação de transferência com verificação do extrato atualizado e (3) varredura automática **WCAG** com **`@axe-core/playwright`** falhando o pipeline diante de violações críticas/sérias.

---

# 🏆 Projeto Integrador Full-Stack — Portal Financeiro (React/Next.js ou Angular + API Java 25)

> **Objetivo:** Construir a interface web de um **Portal de Conta Digital e Transferências** consumindo uma API REST em Java 25 (Spring Boot 4.2.0 ou Quarkus), aplicando arquitetura moderna de 2026, segurança OAuth2 PKCE/BFF, Core Web Vitals validados, testes E2E com Playwright e deploy em produção.
>
> **Requisitos Obrigatórios:**
> 1. **Escolha Tecnológica Justificada:** Implemente o portal em **React (+ Vite ou Next.js)** ou **Angular (Zoneless + Signals)** com TypeScript estrito, Tailwind CSS ou SASS/Design System documentado no Storybook, ESLint e Prettier configurados.
> 2. **Autenticação e Segurança:** Fluxo **OAuth2 + PKCE** ou **BFF** integrado à API Java/Keycloak, proteção de rotas, tratamento de `401`/`403`, headers CSP e política de CORS restritiva no backend.
> 3. **Funcionalidades de Domínio:** Dashboard de saldo e resumo, extrato com filtros na URL, virtualização/paginação integrada ao backend, e fluxo de transferência com validação no cliente, geração de `Idempotency-Key` e exibição de erros vindos em **RFC 9457 (`ProblemDetail`)**.
> 4. **Qualidade, Acessibilidade & Performance:** Testes unitários/componente (**Vitest** + MSW ou `HttpTestingController`), suíte **Playwright E2E + `@axe-core/playwright` (WCAG)** no CI e auditoria **Lighthouse (LCP/INP/CLS)** aprovada.
> 5. **Deploy Real:** Build de produção rodando atrás de **Docker + Nginx** (proxy reverso para a API Java) **ou** publicado em **Vercel/Netlify** apontando para o backend publicado com HTTPS e CORS válidos.

---

## 📈 Tabela de Progresso Pessoal — Front-End (React & Angular)

| Módulo | Status | Revisão | Data de Conclusão |
| :--- | :--- | :--- | :--- |
| **Fase F0: HTML5, JS ES2025+, CSS3, SASS/SCSS, Tailwind CSS & TypeScript** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase R1: React 19, Hooks, Actions, `use()` & React Compiler** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase R2: Formulários (RHF+Zod), Fetch/Axios, Streaming SSE & Integração Java** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase R3: React Router/TanStack Router & Estado (Context, Redux, Zustand, TanStack Query)** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase R4: Design Systems (`shadcn/ui` + Storybook), Vite, Vitest & Deploy** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase R5: Next.js (App Router, SSR, RSC, Server Actions & BFF)** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase A1: Angular Moderno (Zoneless, Standalone, `@defer`, DI & Signals)** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase A2: Angular Router, Reactive/Signal Forms, RxJS, `httpResource` & HttpClient** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase A3: `NgRx SignalStore`, Material/ARIA/Storybook, Vitest, SSR & React vs Angular** | ⚪ Pendente | ⚪ Não iniciada | |
| **Fase Q1: Core Web Vitals, Segurança (OAuth2 PKCE/BFF/CSP), WCAG & Playwright E2E** | ⚪ Pendente | ⚪ Não iniciada | |
| **🏆 Projeto Integrador Full-Stack** | ⚪ Pendente | ⚪ Não iniciada | |
