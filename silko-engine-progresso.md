# Silko-Engine: resumo para continuar em outra conversa

Situação em 25/12/2026. Repositório: https://github.com/enzocapitani/Silko-Engine

## O projeto

Rede neural feita do zero em Java, para o portfólio, que aprende a prever meu humor do dia (1 a 5).

**Etapa atual:** fazer a rede aprender XOR, só para provar que o código funciona. O humor vem depois.

## Como quero ser ajudado

- Não me dê a resposta do código. Dê pistas e valores para eu conferir, e mostre o código só se eu pedir.
- Nunca fiz backpropagation. Explique uma parte por vez, com contas pequenas.

## Onde parei

| Parte | Situação |
|---|---|
| `Neuronio`: construtor, `calcular`, `sigmoid` | Pronto |
| `RedeNeural`: construtor, `prever` | Pronto, conferido no repositório |
| `Neuronio`: `ajustar`, `setDelta`, `getSaida`, `getPesos` | Pronto, conferido |
| `treinar`: delta da saída | Pronto, conferido |
| `treinar`: `for` dos deltas dos ocultos | Pronto, os quatro batem com a tabela |
| `treinar`: ajuste dos pesos | **Falta, é o próximo passo.** O array `saidasNeuronios` já foi criado, mas ainda está vazio |
| Laço de treino do XOR na `Main` | Falta |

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

## Próximo passo: terminar o `treinar`

Falta só o ajuste dos pesos:

1. Dentro do `for` dos deltas, guardar a saída de cada oculto na posição `i` do `saidasNeuronios`.
2. Depois desse `for`, ajustar a `saida` usando o `saidasNeuronios`.
3. Em um segundo `for`, ajustar cada oculto usando as `entradas` originais.

Os ajustes vêm só depois de todos os deltas, porque os deltas dos ocultos usam os pesos antigos da saída.

**Para conferir:** na `Main`, trocar a taxa de 0,1 para 0,5 e imprimir o `prever` antes e depois do `treinar`. Tem que ir de 0,2043 para 0,1985.

Depois disso, fazer o laço do XOR completo na `Main`.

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

## Depois do XOR: o humor

- **Entradas sugeridas para a primeira versão:** sono, treino, cansaço, chuva, fim de semana e humor de ontem.
- **Normalizar** tudo para 0 a 1. Humor: (humor - 1) / 4.
- **Todo dia:** a rede dá o palpite, eu informo o humor real e ela treina com todo o histórico.
- **Medir** só com palpites feitos antes de ver a resposta, e comparar com a média dos últimos 7 dias.
- **Clima:** API Open-Meteo.
- **Privacidade:** só dados fictícios no repositório público.
- **Anotar os dados desde já** em uma planilha, mesmo sem a rede pronta.
- **Experimento opcional:** ReLU nos ocultos e sigmoid na saída, comparando com sigmoid em tudo.
