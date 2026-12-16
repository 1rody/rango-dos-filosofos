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
    public RandomPhilosopher(int id, Fork leftFork, Fork rightFork) {
        this.id = id;
        this.leftFork = leftFork;
        this.rightFork = rightFork;
    }
}
