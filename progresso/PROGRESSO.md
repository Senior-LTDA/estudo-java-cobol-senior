# Progresso da Formação Java

## Fase atual

- **Fase:** 0 — Lógica de Programação e Sintaxe Básica de Java
- **Assunto atual:** revisão das lacunas do módulo 0.2 — tipos, variáveis, operadores e expressões
- **Metodologia:** exercícios práticos implementados diretamente em Java 25; pseudocódigo e fluxogramas são recursos opcionais. Aulas e quizzes seguem `progresso/PROTOCOLO_AULA_E_QUIZ.md`: primeiro ensinar e exemplificar, depois avaliar apenas o que já foi apresentado. Não cobrar explicação de conteúdo não ensinado. Ao concluir uma fase inteira pelos critérios oficiais e evidências do aluno, registrar a aprovação e criar um novo chat para a próxima fase no projeto Codex **Estudos Java + Cobol**; nunca abrir chat por subfase.
- **Conferência da trilha:** no início de cada módulo, reler a seção correspondente em `materiais/Trilha_Java_25_Spring_Boot_4_2_0_Final_2026.md`, decompor os conteúdos e exercícios previstos em uma checklist de acompanhamento e só avançar após cobrir os itens da sequência. Não omitir conteúdos do documento.
- **Organização dos exercícios:** antes de cada exercício prático, indicar o caminho exato da pasta e do arquivo que o aluno deve criar para depois enviar/revisar; não criar nem editar arquivos de código do aluno.

## Conteúdos demonstrados

- **0.1 — Lógica e primeiro programa Java:** criou classes executáveis, usou `main` e `System.out.println`, compilou com `javac --release 25` e executou com `java`. Distinguiu compilação de execução.
- **0.2 — Tipos, variáveis, operadores e expressões:** previu e verificou divisão inteira (`7 / 2`), resto (`7 % 2`), divisão com `double` (`7.0 / 2`) e cast de `double` para `int`. Implementou cálculo de moedas de 25 centavos e centavos restantes, validando os totais 137, 24 e 25.
- **0.3 — Controle de fluxo: condicionais e laços:** demonstrou contadores, acumuladores, limites de repetição e condições compostas em exercícios de soma, validação de saque e contagem/soma de números. Os programas foram revisados e executados; explicou corretamente a diferença entre contador e acumulador.
- **0.4 — Métodos, escopo, sobrecarga e recursão:** implementou métodos com parâmetros e retorno, sobrecarga por listas de parâmetros diferentes e recursão com caso base. Os exercícios de soma recursiva e fatorial foram compilados e executados; explicou a propagação do acumulador e os casos base `0` e `1` do fatorial.
- **Lambdas introdutórias e referências a métodos:** implementou e executou `Predicate<Integer>`, `Function<Integer, Integer>`, `Consumer<Integer>` e `Supplier<Integer>`; comparou lambda com referência a método estático e explicou compatibilidade pela assinatura da interface funcional.
- **Varargs:** implementou soma de zero, um ou vários valores e busca do maior valor; revisou a necessidade de tratar a ausência de argumentos antes de acessar o primeiro elemento. A busca atual percorre os valores em O(n); o comportamento para chamada vazia foi discutido, sem exigir tratamento de exceções ainda não ensinado.
- **Primeira verificação sem framework:** escreveu `assert` para testar os três casos em que cada posição é o maior argumento de `maiorDeTres`; os asserts passaram quando executados com `-ea`. O aprofundamento de testes fica para o ponto apropriado da formação.
- **0.5 — Arrays (fundamentos):** implementou e executou um array de cinco valores `long`, percorreu-o com `for-each`, imprimiu cada elemento e acumulou a soma (1.855 centavos). Explicou corretamente tamanho, índices de 0 a 4 e o erro de acessar `array[array.length]`.
- **0.5 — `String` e `StringBuilder` (conteúdo apresentado antes da hora):** demonstrou que `String.concat` retorna texto novo sem modificar a string original e montou um resumo com depósito e saque no mesmo `StringBuilder`, convertendo-o para `String` antes da impressão. A sequência será retomada após completar arrays.
- **0.5 — Listas (`List`/`ArrayList`):** conteúdo introdutório apresentado antes de completar arrays; ainda sem exercício ou demonstração do aluno. Será retomado na ordem oficial.
- **Revisão 0.1 — modos de execução e fonte compacta:** criou e executou um arquivo compacto com `void main()`, `IO.readln` e `IO.println` usando `java Arquivo.java`; explicou que esse comando compila e executa em uma única chamada e descreveu o uso interativo do `jshell`.
- **Revisão 0.1 — forma clássica, entrada e formatação:** criou e executou uma classe com `public static void main(String[] args)`, leu nome e ano de nascimento com `Scanner`, e usou `String.format`, `printf`, `%n` e `Locale.of("pt", "BR")` para formatar uma saída. Explicou o papel de `main`, `System.in`, `nextLine`, `nextInt`, `printf`, `String.format` e `Locale`.
- **Revisão 0.1 — categorias de erro na prática:** produziu e classificou um erro de compilação (`incompatible types`), um erro de execução (`ArithmeticException` por divisão inteira por zero) e um erro de lógica (saldo de 1.000 centavos mais saque de 200 resultando incorretamente em 1.200, em vez de 800). Explicou em qual etapa cada problema é percebido.

## Dificuldades e revisões

- No desafio do troco, corrigiu o cálculo do restante para usar o operador `%` e ajustou a mensagem para indicar centavos restantes.
- Diferenciou operandos `int` de expressões que envolvem `double`.
- Nos primeiros exercícios de laço, confundiu acumular o valor atual com incrementar o acumulador em 1; corrigiu a implementação e explicou a distinção.
- Teve dificuldade inicial com a passagem de acumulador entre chamadas recursivas; implementou primeiro a variante com acumulador explícito e depois uma versão que combina os valores no retorno da recursão.

## Auditoria da trilha oficial — conteúdos ainda sem evidência de ensino/demonstração

- **0.1:** algoritmo e entrada/processamento/saída, erros em nível conceitual, `javac` e `java` foram abordados. Ainda precisam ser ensinados/verificados `jshell`, `java Ola.java` (source launcher), sintaxe compacta Java 25/JEP 512 (`void main`, `IO.println/readln`), componentes da forma clássica (`public`, `class`, `static`, `void`, `String[] args`), entrada com `Scanner`/`IO.readln`, formatação (`printf`/`String.format` e `Locale`) e exercícios com entrada e reprodução prática das categorias de erro. Pseudocódigo/fluxograma permanece opcional por decisão do aluno.
- **0.2:** divisão inteira, `%`, divisão envolvendo `double`, narrowing/cast e centavos inteiros foram praticados. Ainda faltam comprovação de `var`, `final`, convenções de nomes, catálogo de primitivos, overflow, widening, operadores de atribuição/relacionais/lógicos/curto-circuito/ternário, precedência, operações básicas de `String`, métodos de `Math`, leitura/formatação de entrada e exercícios completos de calculadora/conversão/troco da trilha.
- **0.3:** `if`/`else`, laços, contadores, acumuladores e condição de parada foram praticados. Ainda faltam `switch` clássico e expressão, `do-while`, `break`, `continue`, flag, sentinela, busca linear, laços aninhados, erros clássicos de limite e algoritmos/exercícios previstos (FizzBuzz/tabuada, primos, MDC, CPF e adivinhação), sem evidência de conclusão.
- **0.4:** métodos, escopo, argumentos/retorno, sobrecarga, recursão, lambdas, interfaces funcionais, referências a métodos e varargs foram praticados. Ainda falta ensinar passagem por valor para primitivos e referências de objetos/arrays, e demonstrar uma função manual `verificar(esperado, obtido)`; vários exercícios intermediários/difíceis oficiais ainda não foram feitos. O `assert` básico foi executado com `-ea`.
- **0.5:** arrays básicos e `String`/`StringBuilder` foram praticados, mas fora de ordem. Ainda faltam `Arrays.toString`, `sort`, `fill`, `copyOf`, `equals`, matrizes `int[][]`, e concluir/aprofundar a sequência oficial de coleções: `List`, `Set`, `Map`, generics/wrappers, percorrer e ordenar (`list.sort`/`Collections.sort`). O tópico de listas foi apenas apresentado, sem exercício do aluno.

## Próximo objetivo

- Retomar as lacunas do módulo 0.2, começando por variáveis, `var`, `final`, convenções de nomes e tipos primitivos; avançar na sequência oficial antes de retornar aos utilitários de arrays e às coleções.

## Status

- Fase 0 permanece em andamento. Nenhuma fase foi aprovada ou concluída.
