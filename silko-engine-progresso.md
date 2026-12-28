# Silko-Engine: resumo para continuar em outra conversa

Situação em 26/12/2026. Repositório: https://github.com/enzocapitani/Silko-Engine

## O projeto

Rede neural feita do zero em Java, para o portfólio, que aprende a prever meu humor do dia (1 a 5).

**Etapa atual:** o XOR está concluído, a rede aprende. Agora começa a parte do humor.

## Como quero ser ajudado

- Não me dê a resposta do código. Dê pistas e valores para eu conferir, e mostre o código só se eu pedir.
- O XOR foi meu primeiro backpropagation. Explique uma parte por vez, com contas pequenas.

## Onde parei

| Parte | Situação |
|---|---|
| `Neuronio`: construtor, `calcular`, `sigmoid` | Pronto |
| `RedeNeural`: construtor, `prever` | Pronto, conferido no repositório |
| `Neuronio`: `ajustar`, `setDelta`, `getSaida`, `getPesos` | Pronto, conferido |
| `treinar`: delta da saída | Pronto, conferido |
| `treinar`: `for` dos deltas dos ocultos | Pronto, os quatro batem com a tabela |
| `treinar`: ajuste dos pesos | Pronto, conferido com 1 e com 1000 treinos |
| Laço de treino do XOR na `Main` | Pronto, conferido. Está no método `tabelaXor`, que o `main` não chama no momento |
| Humor: entradas, faixas e horário do palpite | Decidido |
| `Normalizador`: `normalizar` e `normalizarSaida` | Pronto, a conta está certa |
| Método que monta o `double[]` de um dia (`normalizarRegistro`) | Pronto, falta decidir as faixas de temperatura e sono |
| Laço da `Main` que pergunta o humor real e treina | **Começado, com bug:** o palpite sempre sobe e para em 5 |
| Treinar com dias fictícios | Falta |

A `RedeNeural` tem `neuronios` (os ocultos) e `saida` (um `Neuronio`). Cada `Neuronio` guarda `pesos`, `bias`, `saida` e `delta`.

## O que já entendi

- **Erro** = palpite - resposta certa, sempre nessa ordem. Negativo: o palpite tem que subir. Positivo: tem que descer.
- **Correção do peso** = peso - taxa * delta * entrada.
- **Correção do bias** = bias - taxa * delta. É uma por neurônio, fora do `for`.
- **Delta** = o erro adaptado para cada neurônio. Cada neurônio guarda o seu.
- **Delta da saída** = erro * palpite * (1 - palpite).
- **Delta do oculto** = delta da saída * peso de ligação * h * (1 - h), em que h é a saída do oculto.
- **Peso de ligação** do oculto `i` = posição `i` dos pesos do neurônio de **saída**.
- O oculto não tem resposta certa. O "erro" dele é emprestado da saída: delta da saída * peso de ligação.
- **Ordem no `treinar`:** a `saida` só é ajustada depois do `for`, porque os deltas dos ocultos usam os pesos antigos dela. Cada oculto pode ser ajustado no mesmo `for` do delta.
- **Época** = uma passada por todos os casos. O `for` das épocas fica por fora e o dos casos por dentro, para a rede não esquecer os casos anteriores.
- **Matriz:** `entradas.length` é a quantidade de casos e `entradas[0].length` é a quantidade de entradas da rede.
- **Normalizar** = (valor - mínimo) / (máximo - mínimo). Diz quanto do caminho entre o mínimo e o máximo o valor já andou. A faixa deve ser a que acontece de verdade, para não desperdiçar a escala.

## Próximo passo: corrigir o humor que só sobe

1. **Corrigir o `humorReal` que vai para o treino, na `Main`.**
   - Causa: a rede só devolve de 0 a 1, mas o humor chega ao `treinar` cru, de 1 a 5. Exemplo: 0,76 - 2 = -1,24. O erro fica sempre negativo, então o palpite sempre sobe.
   - Pista: em que escala o humor precisa estar quando chega no `treinar`? Já existe um método que faz isso.
   - Conferir com a tabela "Correção do humor", mais abaixo.
2. **Decidir as faixas de temperatura e sono.** No código estão 29 a 37 e 2 a 10. Neste arquivo estão 22 a 35 e 4 a 10. Deixar os dois iguais. Com a faixa do código, 28 graus dá um valor negativo.
3. **Treinar com vários dias fictícios**, com épocas por fora e dias por dentro, como no XOR. Hoje o laço treina sempre o mesmo dia, e a rede só decora aquele dia.

## Valores para conferir

**`ajustar` sozinho:** pesos 0,5 e 0,5, bias 0, delta 0,1, taxa 0,5, entradas (1, 0). Deve dar pesos 0,45 e 0,5 e bias -0,05.

**`treinar`:** 2 entradas, 4 ocultos, seed 40, taxa 0,5, treinando só (1, 1) com resposta certa 0.

| Momento | Valor |
|---|---|
| Palpite antes de treinar | 0,2043 |
| Delta da saída | 0,0332 |
| Deltas dos ocultos | -0,0069 / -0,0024 / -0,0030 / -0,0044 |
| h dos ocultos (`getSaida`) | 0,3539 / 0,4984 / 0,4067 / 0,6512 |
| Pesos de ligação | -0,9104 / -0,2939 / -0,3683 / -0,5871 |
| Palpite após 1 treino | 0,1985 |
| Palpite após 1000 treinos | 0,0188 |

**XOR completo:** rede nova com a mesma seed e taxa, 10 mil épocas, na ordem (0,0), (0,1), (1,0), (1,1). Deve dar perto de 0,015 / 0,981 / 0,984 / 0,017.

**XOR na `Main`:** a ordem lá é (1,1), (1,0), (0,1), (0,0), por isso os valores mudam um pouco. Na época 10000 aparece perto de 0,019 / 0,984 / 0,983 / 0,010.

**Dia de exemplo do humor:**

| Entrada | Valor cru | Normalizado |
|---|---|---|
| Clima | 1 (nublado) | 0,5 |
| Temperatura | 28 | 0,4615 |
| Sono | 7 | 0,5 |
| Treino | 1 | 1 |
| Cansaço | 2 | 0,25 |
| Horas na rua | 9 | 0,75 |
| Lazer | 2 | 0,3333 |
| Humor de ontem | 4 | 0,75 |

Temperatura e sono desta tabela usam as faixas 22 a 35 e 4 a 10.

**Correção do humor:** 8 ocultos, seed 42, taxa 0,5, 10 treinos por correção, faixas que estão no código (29 a 37 e 2 a 10). Dia: clima 1, temperatura 33, sono 7, treino 1, cansaço 2, rua 9, lazer 2, humor de ontem 4. O primeiro palpite é 4,04 (na tela, 4,0).

| Humor digitado | Com o bug, após 1 / 2 / 3 correções | Corrigido, após 1 / 2 / 3 correções |
|---|---|---|
| 1 | 4,43 / 4,56 / 4,64 | 1,94 / 1,56 / 1,42 |
| 2 | 4,85 / 4,92 / 4,95 | 2,55 / 2,17 / 2,06 |
| 3 | 4,92 / 4,96 / 4,97 | 3,33 / 3,08 / 3,02 |

## Plano para o humor

**Entradas da primeira versão, nesta ordem (decidido):**

| Entrada | Como anotar | Faixa |
|---|---|---|
| Clima | sol = 0, nublado = 1, chuva = 2 | 0 a 2 |
| Temperatura | máxima do dia, em graus | 22 a 35 |
| Sono | horas | 4 a 10 |
| Treino | não = 0, sim = 1 | já pronto |
| Cansaço | 1 a 5 | 1 a 5 |
| Horas na rua | horas | 0 a 12 |
| Lazer | horas | 0 a 6 |
| Humor de ontem | 1 a 5 | 1 a 5 |

- **Resposta certa:** humor de hoje, de 1 a 5, normalizado com (humor - 1) / 4.
- **Horário do palpite:** à noite, quando os dados do dia já são conhecidos.
- **Todo dia:** eu informo como foi o dia, a rede dá o palpite, eu informo o humor real e ela treina com todo o histórico.
- **Ficaram de fora:** fome e fim de semana.
- **Medir** só com palpites feitos antes de ver a resposta, e comparar com a média dos últimos 7 dias.
- **Clima:** API Open-Meteo.
- **Privacidade:** só dados fictícios no repositório público.
- **Anotar os dados desde já** em uma planilha fora do repositório, com a data e os valores crus.
- **Experimento opcional:** ReLU nos ocultos e sigmoid na saída, comparando com sigmoid em tudo.
