package entities;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import models.Philosopher;

public class Table {
    //list para ter mais de um objeto filosofo e garfo
    private final List<Philosopher> philosophers;
    private final List<Fork> forks;

    public Table(int quantity) {
        this.philosophers = new ArrayList<>();
        this.forks = new ArrayList<>();

        for (int i = 0; i < quantity; i++) {
            forks.add(new Fork(i));
        }
        for (int i = 0; i < quantity; i++) {
            Fork left = forks.get(i);
            Fork right = forks.get((i + 1) % quantity);
            philosophers.add(new RandomPhilosopher(i, left, right));
        }
    }
    private void playRound() throws InterruptedException {
        Collections.shuffle(philosophers);
        //threads

        //lista que armazena a thread
        List<Thread> threads = new ArrayList<>();

        //adiciona a thread
        for (Philosopher philosopher : philosophers) {
            Thread t = new Thread(philosopher);
            t.start();
            threads.add(t);
        }
        for (Thread thread : threads) {
            thread.join();
        }

    }
    public void runRounds(int rounds) throws InterruptedException {
        for (int round = 1; round <= rounds; round++) {
            System.out.println("Rodada " + round + " ");
            playRound();
        }
    }


    public void printScore() {
        System.out.println("Resultado");
        for (Philosopher philosopher : philosophers ) {
            System.out.println("FIlosofo " + philosopher.getId() + " comeu " +philosopher.getMealsCount()+ " x " + " pegou os garfos "+ philosopher.getForksPickCount() + " vezes ");
        }
    }
}
