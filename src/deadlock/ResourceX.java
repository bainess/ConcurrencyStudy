package deadlock;

import java.util.concurrent.locks.ReentrantLock;

public class ResourceX {
    public int x = 3;
    private final ReentrantLock lock = new ReentrantLock();

    public Integer getX() {
        return x;
    }

    public void methodX(ResourceY y) {
        lock.lock();
        try {
            System.out.println("ResourceX is locked");
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
            }
            y.last();
            System.out.println("x + y = " + x + y.getY());
        } finally {
            lock.unlock();
        }
    }

    public void last() {
        lock.lock();
        try {
            System.out.println("ResourceA is locked in last()");
        } finally {
            lock.unlock();
        }
    }
}
