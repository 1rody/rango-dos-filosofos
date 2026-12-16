package entities;

import models.Philosopher;

public class RandomPhilosopher implements Philosopher {
    //importa de interface e implementa
    //vars privadas
    private final int id;
    private final Fork leftFork;
    private final Fork rightFork;
    private int mealsCount;
    private int forksPickCount;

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
        //apos exibir deixa a thread dormindo por 1000ms -> 1 seg
        Thread.sleep(1000);
    }

    @Override
    public boolean pickForks() {
        return false;
    }

    @Override
    public void eat() throws InterruptedException {

    }

    @Override
    public void releaseForks() {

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
