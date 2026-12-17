package entities;
import models.Philosopher;
import java.util.concurrent.ThreadLocalRandom;

public class RandomPhilosopher implements Philosopher {
    //importa de interface e implementa
    //vars privadas
    private final int id;
    private final Fork leftFork;
    private final Fork rightFork;
    private int mealsCount;
    private int forksPickCount;
    private boolean ateLastRound;


    //para garantir maior igualdade de resultados vou implementar aging
    private static final int aging = 50;


    //constructor
    public RandomPhilosopher(int id, Fork leftFork, Fork rightFork) {
        this.id = id;
        this.leftFork = leftFork;
        this.rightFork = rightFork;
    }


    //implement methods
    @Override
    public void think() throws InterruptedException {
        System.out.println("Filosofo "+ id + " Esta pensando...");
        //apos exibir deixa a thread dormindo por um sortieo aleatorio unido ao metodo de aging.
        int base = ThreadLocalRandom.current().nextInt(100, 1000);
        int agingc = mealsCount * aging;
        Thread.sleep(base + agingc);
    }

    @Override
    public boolean pickForks() {
        //if condiciona dse se o trypick foir malsucedido = retorna como tentou e nao conseguiu
        if (!rightFork.tryPick()) {
            System.out.println("Filosofo " + id + " Tentou pegar o garfo mas ele nao estava disponivel.");
            return false;
        }
        forksPickCount++;
        System.out.println("Filosofo " + id + " Tentou e conseguiu pegar o garfo a sua direita.");

        //lembrete o conceito dese method e early return -> tenta o primeiro if retorna false e sai do method se false se nao valida o 2 e se o 2 true = method true se o 2 false devovle e sai.
        if(!leftFork.tryPick()) {
            System.out.println("Filosofo " + id +" tentou pegar o garfo a sua esquerda, porem nao estava disponivel");
            rightFork.release();
            return false;
        }

        forksPickCount++;
        System.out.println("Filosofo " + id + " Tentou e conseguiu pegar o garfo a sua esquerda.");

        return true;
    }

    @Override
    public void eat() throws InterruptedException {
        System.out.println("O filosofo " + id + " Esta comendo");
        //aumenta +1 no contador de quantas vezes o filosofo comeu
        mealsCount++;
        //joga a thread para dormir por tempo aleatorio

        //uso o threadolcoarandom para ser um tmepo aleatorio de alimentacao assim reduzindo
        // o risco de starvation
        int waiting = ThreadLocalRandom.current().nextInt(100, 1000);
        Thread.sleep(waiting);
    }
    @Override
    public void run() {
        //trycach ja iniicia a tentativa de pensamento do filosofo depois tenta pegar os garfos apos o filosofo pensar.
        try {
            think();
            if(pickForks()) {
                eat();
                releaseForks();
                System.out.println("O filosofo " + id + " terminou de comer e soltou os garfos.");
            }

        } catch (InterruptedException e) {
            System.out.println("Processo interrompido " + id);

        }
    }

    @Override
    public void releaseForks() {
        //libera fork esquerdo e fork direito
        leftFork.release();
        rightFork.release();
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public int getMealsCount() {
        return mealsCount;
    }

    @Override
    public int getForksPickCount() {
       return forksPickCount;
    }

}
