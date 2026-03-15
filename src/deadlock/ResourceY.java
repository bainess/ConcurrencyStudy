package deadlock;

import java.util.concurrent.locks.ReentrantLock;

public class ResourceY {
    private int y = 5;
    private final ReentrantLock lock = new ReentrantLock();

    public void methodY(ResourceX x) {
        lock.lock();
        try {
            System.out.println("ResourceY is locked");
             try {
                 Thread.sleep(100);
             } catch (InterruptedException e) {}

             x.last();
            System.out.println("x * y = " + x.getX() * y);
        } finally {
            lock.unlock();
        }
    }

    public void last() {
        lock.lock();
        try {
            System.out.println("ResourceY is locked in last()");
        } finally {
            lock.unlock();
        }
    }

    public Integer getY() {
        return y;
    }

}
