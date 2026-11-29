# Progresso da Formação Java

## Fase atual

- **Fase:** 0 — Lógica de Programação e Sintaxe Básica de Java
- **Assunto atual:** tópico restante do módulo 0.4 — interfaces funcionais `Consumer` e `Supplier`
- **Metodologia:** exercícios práticos implementados diretamente em Java 25; pseudocódigo e fluxogramas são recursos opcionais. Antes de fazer perguntas de compreensão, explicar o conceito e dar exemplos suficientes; nunca cobrar uma explicação sobre conteúdo ainda não ensinado.

## Conteúdos demonstrados

- **0.1 — Lógica e primeiro programa Java:** criou classes executáveis, usou `main` e `System.out.println`, compilou com `javac --release 25` e executou com `java`. Distinguiu compilação de execução.
- **0.2 — Tipos, variáveis, operadores e expressões:** previu e verificou divisão inteira (`7 / 2`), resto (`7 % 2`), divisão com `double` (`7.0 / 2`) e cast de `double` para `int`. Implementou cálculo de moedas de 25 centavos e centavos restantes, validando os totais 137, 24 e 25.
- **0.3 — Controle de fluxo: condicionais e laços:** demonstrou contadores, acumuladores, limites de repetição e condições compostas em exercícios de soma, validação de saque e contagem/soma de números. Os programas foram revisados e executados; explicou corretamente a diferença entre contador e acumulador.
- **0.4 — Métodos, escopo, sobrecarga e recursão:** implementou métodos com parâmetros e retorno, sobrecarga por listas de parâmetros diferentes e recursão com caso base. Os exercícios de soma recursiva e fatorial foram compilados e executados; explicou a propagação do acumulador e os casos base `0` e `1` do fatorial.
- **Lambdas introdutórias e referências a métodos:** implementou e executou `Predicate<Integer>` e `Function<Integer, Integer>`; comparou lambda com referência a método estático e explicou compatibilidade pela assinatura da interface funcional.

## Dificuldades e revisões

- No desafio do troco, corrigiu o cálculo do restante para usar o operador `%` e ajustou a mensagem para indicar centavos restantes.
- Diferenciou operandos `int` de expressões que envolvem `double`.
- Nos primeiros exercícios de laço, confundiu acumular o valor atual com incrementar o acumulador em 1; corrigiu a implementação e explicou a distinção.
- Teve dificuldade inicial com a passagem de acumulador entre chamadas recursivas; implementou primeiro a variante com acumulador explícito e depois uma versão que combina os valores no retorno da recursão.

## Próximo objetivo

- Estudar `Consumer` e `Supplier` e consolidar interfaces funcionais, implementando exemplos diretamente em Java 25.

## Status

- Fase 0 permanece em andamento. Nenhuma fase foi aprovada ou concluída.
