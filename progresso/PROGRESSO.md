# Progresso da Formação Java

## Fase atual

- **Fase:** 0 — Lógica de Programação e Sintaxe Básica de Java
- **Assunto atual:** `toUpperCase()` — módulo 0.2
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
- **Revisão 0.2 — declarações e `var`:** implementou titular `String`, saldo e depósito `long`, status `boolean` e descrição inferida com `var`; compilou e executou, atualizando o saldo de 200 para 300 centavos. Explicou que Java verifica os tipos na compilação, que o tipo declarado não muda e que `var` infere o tipo a partir da expressão inicial.
- **Revisão 0.2 — `final` e nomenclatura:** implementou uma constante `static final`, classe em PascalCase, método e variáveis em camelCase e constante em MAIUSCULAS_COM_UNDERSCORE. Compilou e executou o cálculo do saldo; explicou que `final` impede reatribuição e distinguiu variável local `final` de membro `static final` da classe.
- **Revisão 0.2 — tipos primitivos e `String`:** implementou e executou exemplos de `byte`, `short`, `int`, `long`, `float`, `double`, `char`, `boolean` e `String`; também executou o desafio de autorização com valor monetário em `long` centavos. Identificou os tipos e explicou o uso de inteiro para dinheiro e as aspas de `char` versus `String`.
- **Revisão 0.2 — overflow de `int`:** executou o caso partindo de `Integer.MAX_VALUE - 1`; observou a sequência `2147483646`, `2147483647` e `-2147483648`. Explicou o efeito no saldo e que `long` aumenta, mas não elimina, a faixa finita.
- **Revisão 0.2 — widening:** compilou e executou `int` atribuído a `long` e `double`, e passou um argumento `int` para método que recebe `long`. Explicou que todos os valores de `int` cabem em `long`, que a variável de origem mantém seu tipo e que alguns valores grandes de `long` perdem precisão ao serem convertidos para `double`.
- **Revisão 0.2 — atribuição e atualização:** implementou `=`, `+=` e `++` no saldo e no contador; o laço executou duas movimentações e ambas as formas de soma produziram 1.400 centavos. Explicou corretamente a atribuição, a equivalência simples de `+=` e `saldo = saldo + deposito`, e o incremento. No exercício, usou `int` onde a instrução pedia `long`; demonstrou os operadores, mas fica registrada a divergência do tipo solicitado.
- **Revisão 0.2 — operadores relacionais:** implementou e executou as seis comparações. Demonstrou igualdade em `100 == 100`, um centavo acima (`101 > 100`) e um abaixo (`99 < 100`); a resposta explica que comparação produz `boolean`.
- **Revisão 0.2 — operadores lógicos e curto-circuito:** implementou `&&`, `||` e `!` em condições de saque, atendimento e estado de conta; compilou e executou. A expressão `saldo > 0 && (12 / saldo) > 0` protege a divisão por zero por curto-circuito. Explicou quando `&&` e `||` pulam a avaliação do lado direito e que `!` inverte `true`/`false`.
- **Revisão 0.2 — operador ternário:** implementou a escolha de mensagem com `saldo >= saque ? ... : ...`, compilou e executou, obtendo a mensagem do ramo verdadeiro. Identificou a condição, o valor escolhido com condição verdadeira e a mensagem para saque acima do saldo.
- **Revisão 0.2 — precedência e parênteses:** implementou e executou expressões com `&&`, `||` e parênteses; comparou a expressão sem agrupamento com a regra correta `conta ativa && (saldo suficiente || saque isento)`. Explicou que `>=` e `&&` são avaliados antes de `||` e que o agrupamento impede que a isenção autorize uma conta inativa.
- **Revisão 0.2 — consulta de `String`:** implementou `length()` e `charAt()` para uma referência com espaços, números e caractere acentuado. Previu o tamanho `36`, o primeiro caractere `P` e o último `o`; compilação e execução confirmaram os três valores.
- **Revisão 0.2 — `substring()`:** extraiu o identificador `5842` com `substring(4, 8)` e o ano `2026` a partir da referência `PIX-5842-2026`; compilou e executou. Explicou que os índices 4–7 são incluídos e que o limite final 8 é exclusivo.

## Dificuldades e revisões

- No desafio do troco, corrigiu o cálculo do restante para usar o operador `%` e ajustou a mensagem para indicar centavos restantes.
- Diferenciou operandos `int` de expressões que envolvem `double`.
- Nos primeiros exercícios de laço, confundiu acumular o valor atual com incrementar o acumulador em 1; corrigiu a implementação e explicou a distinção.
- Teve dificuldade inicial com a passagem de acumulador entre chamadas recursivas; implementou primeiro a variante com acumulador explícito e depois uma versão que combina os valores no retorno da recursão.

## Auditoria da trilha oficial — conteúdos ainda sem evidência de ensino/demonstração

- **0.1:** algoritmo e entrada/processamento/saída, erros em nível conceitual, `javac` e `java` foram abordados. Ainda precisam ser ensinados/verificados `jshell`, `java Ola.java` (source launcher), sintaxe compacta Java 25/JEP 512 (`void main`, `IO.println/readln`), componentes da forma clássica (`public`, `class`, `static`, `void`, `String[] args`), entrada com `Scanner`/`IO.readln`, formatação (`printf`/`String.format` e `Locale`) e exercícios com entrada e reprodução prática das categorias de erro. Pseudocódigo/fluxograma permanece opcional por decisão do aluno.
- **0.2:** variáveis, `var`, `final`, convenções de nomes, catálogo de primitivos, overflow de `int`, divisão inteira, `%`, divisão envolvendo `double`, narrowing/cast, widening, centavos inteiros, atribuição (`=`, `+=`, `++`), operadores relacionais, operadores lógicos/curto-circuito, ternário, precedência/parênteses, `length()`, `charAt()` e `substring()` foram praticados. Ainda faltam outras operações de `String`, métodos de `Math`, leitura/formatação de entrada e exercícios completos de calculadora/conversão/troco da trilha.
- **0.3:** `if`/`else`, laços, contadores, acumuladores e condição de parada foram praticados. Ainda faltam `switch` clássico e expressão, `do-while`, `break`, `continue`, flag, sentinela, busca linear, laços aninhados, erros clássicos de limite e algoritmos/exercícios previstos (FizzBuzz/tabuada, primos, MDC, CPF e adivinhação), sem evidência de conclusão.
- **0.4:** métodos, escopo, argumentos/retorno, sobrecarga, recursão, lambdas, interfaces funcionais, referências a métodos e varargs foram praticados. Ainda falta ensinar passagem por valor para primitivos e referências de objetos/arrays, e demonstrar uma função manual `verificar(esperado, obtido)`; vários exercícios intermediários/difíceis oficiais ainda não foram feitos. O `assert` básico foi executado com `-ea`.
- **0.5:** arrays básicos e `String`/`StringBuilder` foram praticados, mas fora de ordem. Ainda faltam `Arrays.toString`, `sort`, `fill`, `copyOf`, `equals`, matrizes `int[][]`, e concluir/aprofundar a sequência oficial de coleções: `List`, `Set`, `Map`, generics/wrappers, percorrer e ordenar (`list.sort`/`Collections.sort`). O tópico de listas foi apenas apresentado, sem exercício do aluno.

## Próximo objetivo

- Estudar `toUpperCase()` na seção 0.2, seguindo a ordem oficial e sem avançar sem demonstração do aluno.

## Status

- Fase 0 permanece em andamento. Nenhuma fase foi aprovada ou concluída.
