package entities;

//rentrant lock valida que apenas uma thread pega o fork por vez, verficar e pegar acontecme me uma so operacao sem race condition
// (o boolean nao garante isso por isso esse retrantlock)

import java.util.concurrent.locks.ReentrantLock;

public class Fork {
    private final int id;
    private final ReentrantLock lock = new ReentrantLock();

    public Fork(int id) {
        this.id = id;
    }

    public boolean tryPick() {
        return lock.tryLock();
    }
    public void release() {
        lock.unlock();
    }

    public int getId() {
        return id;
    }
}
