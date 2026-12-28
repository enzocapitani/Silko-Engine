# Silko-Engine

![Java](https://img.shields.io/badge/Java-21-orange)
![Dependências](https://img.shields.io/badge/depend%C3%AAncias-nenhuma-brightgreen)
![Status](https://img.shields.io/badge/status-em%20desenvolvimento-yellow)

Rede neural feita **do zero em Java**, sem nenhuma biblioteca de machine learning, que aprende a prever o meu humor do dia em uma escala de 1 a 5.

Escrevi à mão o neurônio, a sigmoid, o backpropagation e o ajuste dos pesos. O objetivo é entender como uma rede neural aprende de verdade, e não só usar uma pronta.

## Como funciona

1. Eu informo como foi o dia: clima, sono, treino, cansaço e outros dados.
2. Os valores são normalizados, quase todos para uma escala de 0 a 1.
3. A rede dá um palpite de humor, de 1 a 5.
4. Se ela errar, eu digo o humor real e ela ajusta os pesos.

```mermaid
flowchart LR
    A[8 dados do dia] --> B[Normalização]
    B --> C[8 neurônios ocultos<br/>sigmoid]
    C --> D[1 neurônio de saída<br/>sigmoid]
    D --> E[Humor de 1 a 5]
    E -. erro .-> F[Backpropagation]
    F -. ajusta pesos e bias .-> C
    F -. ajusta pesos e bias .-> D
```

### Entradas da rede

| Entrada | Como é informada | Faixa usada |
|---|---|---|
| Clima | sol = 0, nublado = 1, chuva = 2 | 0 a 2 |
| Temperatura | máxima do dia, em °C | 29 a 37 |
| Sono | horas | 2 a 10 |
| Treino | não = 0, sim = 1 | 0 ou 1 |
| Cansaço | nota | 1 a 5 |
| Horas na rua | horas | 0 a 12 |
| Lazer | horas | 0 a 6 |
| Humor de ontem | nota | 1 a 5 |

### A matemática

| Conta | Fórmula |
|---|---|
| Saída do neurônio | `sigmoid(soma(entrada * peso) + bias)` |
| Erro | `palpite - real` |
| Delta da saída | `erro * palpite * (1 - palpite)` |
| Delta do oculto | `deltaSaida * pesoDeLigacao * h * (1 - h)`, em que `h` é a saída do oculto |
| Ajuste do peso | `peso - taxa * delta * entrada` |
| Ajuste do bias | `bias - taxa * delta` |

## Resultados

### XOR

Antes do humor, a rede precisou aprender o XOR, um problema clássico que um neurônio sozinho não resolve. Configuração: 4 neurônios ocultos e taxa de aprendizado 0,5.

| Entrada | Esperado | Antes do treino | Após 10 mil épocas |
|---|---|---|---|
| 1, 1 | 0 | 0,204 | **0,019** |
| 1, 0 | 1 | 0,147 | **0,984** |
| 0, 1 | 1 | 0,256 | **0,983** |
| 0, 0 | 0 | 0,218 | **0,010** |

### Humor

Exemplo com um dia fictício em que o humor real era 2:

| Momento | Palpite |
|---|---|
| Antes de corrigir | 4,0 |
| 1ª correção | 2,5 |
| 2ª correção | 2,2 |
| 3ª correção | 2,1 |

Isso mostra que a rede aprende com a correção, mas ainda para um único dia. Medir a qualidade da previsão depende do treino com vários dias, que está nos próximos passos.

## Como rodar

Você precisa do JDK 21 ou mais recente.

```bash
git clone https://github.com/enzocapitani/Silko-Engine.git
cd Silko-Engine
javac -d out -sourcepath src src/Main.java
java -cp out Main
```

A demonstração é escolhida no método `main`, em `src/Main.java`:

- `humor()`: pergunta os dados do dia e dá o palpite.
- `tabelaXor()`: treina o XOR e mostra o progresso a cada mil épocas.

## Estrutura

```
src/
├── Main.java                  demonstrações do humor e do XOR
├── file/
│   └── GuardarPesos.java      salva pesos e bias em um arquivo
├── model/
│   └── RegistroDiario.java    dados de um dia
└── redeneural/
    ├── Neuronio.java          pesos, bias, sigmoid e ajuste
    ├── Normalizador.java      converte os valores para a escala da rede e de volta
    └── RedeNeural.java        previsão e backpropagation
```

## Próximos passos

- [x] Previsão e backpropagation
- [x] Aprender o XOR
- [x] Palpite de humor com correção do usuário
- [x] Salvar pesos e bias em arquivo
- [ ] Carregar os pesos salvos ao iniciar
- [ ] Treinar com vários dias, e não só um
- [ ] Comparar os palpites com a média dos últimos 7 dias
- [ ] Buscar o clima automaticamente pela API Open-Meteo

## Privacidade

Este repositório usa apenas dados fictícios.

## Autor

Feito por [Enzo Capitani](https://github.com/enzocapitani).
