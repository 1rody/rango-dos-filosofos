package entities;

import models.Philosopher;

public class RandomPhilosopher implements Philosopher {
    //importa de interface e implementa
    private final int id;
    private final Fork leftFork;
    private final Fork rightFork;
    int mealsCount;
    int forksPickCount;

    //constructor
    public RandomPhilosopher(Fork rightFork, int mealsCount, int forksPickCount, int id, Fork leftFork) {
        this.rightFork = rightFork;
        this.mealsCount = mealsCount;
        this.forksPickCount = forksPickCount;
        this.id = id;
        this.leftFork = leftFork;
    }
}
