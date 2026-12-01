# Protocolo de Aula e Quiz

Este protocolo adapta os formatos `lesson` e `quiz` do projeto [ganeko-skills](https://github.com/YudiG12/ganeko-skills) ao Codex e às regras desta formação. As trilhas oficiais continuam definindo conteúdo, sequência e aprovação.

## Aula

Use quando o aluno pedir uma aula ou introdução a um assunto.

1. Consulte a fase e o assunto atual em `progresso/PROGRESSO.md` e leia o trecho correspondente da trilha oficial. Ensine um conceito por vez e não antecipe módulos futuros.
2. Comece com um problema simples e concreto, de preferência do domínio financeiro quando isso couber ao nível atual.
3. Apresente um exemplo com nomes e valores. Mostre o que acontece, onde o raciocínio ou a solução falha e por que isso ocorre.
4. Só então introduza o nome técnico do conceito e explique como ele resolve o problema. Use um diagrama Mermaid ou uma representação visual curta quando ela ajudar a enxergar o fluxo ou as partes envolvidas.
5. Defina os termos técnicos usados. Quando houver risco de confusão, indique também a expressão imprecisa que deve ser evitada.
6. Use fontes primárias confiáveis para afirmações técnicas externas ou sujeitas a mudança. Para objetivos, sequência e exercícios, cite o arquivo e a seção da trilha oficial.
7. Depois de ensinar e demonstrar o fundamento, proponha o exercício orientado conforme a trilha, indicando o caminho exato do arquivo que o aluno deve criar. Aguarde a tentativa; dê dicas progressivas e não entregue a solução completa antes da tentativa.
8. Termine a interação com o que foi ensinado, o que o aluno demonstrou, o que falta praticar e o próximo objetivo permitido pela sequência. Não atualize aprovação sem evidência.

Formato para pedir: `Aula: <conceito ou subfase>`.

## Quiz

Use somente quando o aluno pedir uma verificação de compreensão. O quiz avalia conteúdo já ensinado; não substitui a aula nem serve para cobrar assunto ainda não apresentado.

1. Leia o conteúdo-fonte relevante: seção da trilha, notas de progresso e, se for revisão de código, os arquivos e requisitos diretamente relacionados.
2. Prepare de 5 a 8 perguntas de aplicação, priorizando raciocínio, limites, falhas, consequências e trade-offs. Vincule cada pergunta ao trecho ou arquivo de referência.
3. Faça uma pergunta por mensagem e espere a resposta antes de continuar. Se o aluno não souber, dê uma dica curta ou uma pergunta menor antes de explicar.
4. Depois da tentativa, classifique a resposta como completa, parcial ou incorreta. Aponte o que está correto e o que falta: o que acontece, por que acontece, qual alternativa existe e qual é seu custo ou quando não deve ser usada. Corrija erros factuais com apoio da fonte e dê uma resposta-modelo concisa.
5. Ao encerrar, informe o resultado por pergunta, os principais pontos a revisar e onde estudá-los. Não edite código durante o quiz e não marque tópicos como aprovados sem evidência suficiente.

Formato para pedir: `Quiz: <assunto já estudado>` ou `Me teste sobre <assunto>`.

## Encerramento de uma fase e abertura da próxima

Esta transição acontece uma vez por fase inteira, depois de concluir todas as subfases e os critérios obrigatórios da trilha. Não abra chats ao terminar cada subfase.

1. Releia os critérios oficiais de saída/conclusão da fase ativa e confronte cada requisito com evidências do aluno registradas em `progresso/PROGRESSO.md`. Se houver requisito obrigatório sem demonstração, a fase continua em andamento.
2. Registre a aprovação da fase e as evidências; atualize a fase atual e o próximo objetivo. Preserve as dificuldades úteis para o novo chat. Não mude as trilhas oficiais.
3. Identifique a próxima fase e suas subfases diretamente no documento oficial da mesma trilha. Se a fase encerrada for a última, não invente uma próxima.
4. No Codex, localize o projeto salvo **Estudos Java + Cobol** e confira que seu caminho é `/home/daniel/estudos`. Crie ali um chat local, com título como `Java — Fase 1: Fundamentos da JVM 25` ou `COBOL — Fase 1: Arquitetura Mainframe`.
5. Escreva o prompt inicial do novo chat com: trilha ativa; fase recém-aprovada e evidências resumidas; fase seguinte e todos os números/títulos de suas subfases; caminhos dos documentos oficiais e de progresso; instrução para reler `AGENTS.md`, preparar a checklist da fase e começar pela primeira subfase. Reforce que deve ensinar um assunto por vez, aguardar a tentativa do aluno e não inferir domínio sem demonstração.
6. Avise no chat atual que a fase foi concluída e informe o nome do novo chat. Só diga que ele foi criado depois de receber confirmação positiva da ferramenta do Codex.

O projeto Java tem Fases 0 a 13. A trilha COBOL tem sua própria sequência, atualmente de Fases 0 a 11; não misture fases das duas trilhas nem inicie COBOL sem decisão do aluno.
