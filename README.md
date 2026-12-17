# O Rango dos Filósofos

> em construção: a parte das rodadas e do placar ainda tá sendo feita

## O desafio

Na aula do professor Marco Câmara, no 2º semestre de Engenharia de Software na UCSAL, o assunto era deadlock e como evitar. Nas aulas ele explicou o conceito teórico e formas diferentes de resolver. O desafio prático era achar um código em **Java** em que o deadlock não acontecesse, ou seja, que removesse as condições de deadlock.

Depois que o semestre acabou, decidi criar o meu próprio, usando o que aprendi em aula junto com o que aprendi de POO com o professor Arthur. Juntei os dois e fiz esse repositório com o código do **Jantar dos Filósofos**.

## Como funciona

São 5 filósofos numa mesa redonda e 5 garfos, um entre cada um. Pra comer, o filósofo precisa dos dois garfos do lado dele, então cada garfo é disputado por dois vizinhos.

O jantar roda em rodadas. Em cada rodada, a ordem dos filósofos é sorteada, e cada um tenta pegar primeiro o garfo da direita e depois o da esquerda. Se pegar os dois, ele come. Se pegar só o da direita e o da esquerda tiver ocupado, ele devolve o da direita e fica pra próxima rodada.

No final aparece um placar com quantas vezes cada filósofo comeu e quantas vezes pegou garfo.

## Por que não trava

Pro deadlock acontecer, 4 condições precisam existir ao mesmo tempo. Aqui eu quebrei a de **posse e espera**: nenhum filósofo fica parado segurando um garfo esperando o outro. Ou ele pega os dois, ou solta o que pegou.

Pra isso usei o `tryLock()` do `ReentrantLock`. Ele tenta pegar o garfo e, se não conseguir, devolve `false` na hora em vez de ficar esperando. Com um `boolean` comum isso não funcionaria, porque duas threads podem ver o garfo livre ao mesmo tempo e as duas pegarem.

## Como rodar

Abre no IntelliJ e roda o `Main.java`.

## Créditos

O código foi escrito por mim, com ajuda do Claude (correcao e melhoria do readme + guia de diagramas e duvidas), principalmente sobre `Runnable` e threads. 
