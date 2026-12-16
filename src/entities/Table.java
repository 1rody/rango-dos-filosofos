package entities;
import java.util.ArrayList;
import java.util.List;
import models.Philosopher;

public class Table {
    //list para ter mais de um objeto filosofo e garfo
    private final List<Philosopher> philosophers;
    private final List<Fork> forks;

    public Table(int quantity) {        this.philosophers = new ArrayList<>();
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


}
