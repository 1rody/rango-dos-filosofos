# O Rango dos Filósofos 

Implementação em Java do problema do **Jantar dos Filósofos**, sem deadlock.

## De onde veio

Na disciplina do professor Marco Câmara (2º semestre de Engenharia de Software, UCSAL), estudamos deadlock: o que é, as condições pra ele acontecer e formas de evitar. O desafio prático era encontrar um código em Java que removesse essas condições.

Depois do semestre, resolvi escrever o meu, juntando o que aprendi nessa disciplina com POO, que estudei com o professor Arthur.

## Como funciona

- 5 filósofos, 5 garfos, mesa redonda: cada garfo é dividido entre dois vizinhos
- A simulação roda em **rodadas**; em cada uma, a ordem dos filósofos é **embaralhada**
- Cada filósofo tenta pegar o garfo da **direita** e depois o da **esquerda**
- Se não conseguir o segundo, **devolve o primeiro** e espera a próxima rodada
- No final, um placar mostra quantas vezes cada filósofo comeu e quantas vezes pegou garfos

## Por que não dá deadlock

Pra ter deadlock, as 4 condições precisam acontecer juntas. Este código quebra a de **posse e espera** nenhum filósofo fica parado segurando um garfo enquanto espera o outro. O `tryLock()` do `ReentrantLock` tenta pegar sem bloquear, e se falhar ele solta o que já tinha.

## Estrutura

src/
├── Main.java
├── models/Philosopher.java          → interface (contrato do filósofo)
└── entities/
    ├── Fork.java                    → garfo com ReentrantLock
    ├── RandomPhilosopher.java       → filósofo que tenta e desiste
    └── Table.java                   → controla as rodadas

## Como rodar

Abra no IntelliJ, rode o `Main.java`.

## Créditos

Código escrito por mim, com orientação do Claude, Grok e DeepSeek pra tirar dúvidas (principalmente sobre `Runnable` e threads).
