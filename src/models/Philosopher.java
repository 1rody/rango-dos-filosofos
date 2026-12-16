package models;

//runnable obriga o filosof a ter run que obriga ele a ser passado necessariamentep ara uma thread
public interface Philosopher {
    void think() throws InterruptedException;
    boolean pickForks();
    void eat() throws InterruptedException;
    void releaseForks();
    int getId();
    int getMealsCount();
    int getForksPickCount();
}
