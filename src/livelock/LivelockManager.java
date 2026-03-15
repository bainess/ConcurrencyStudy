package livelock;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReentrantLock;

public class LivelockManager {
    private ReentrantLock lock1 = new ReentrantLock();
    private ReentrantLock lock2 = new ReentrantLock();

    public static void main(String[] args) {
        LivelockManager livelockManager = new LivelockManager();
        ResourceA resource = new ResourceA();
        ExecutorService ex = Executors.newFixedThreadPool(2);

        ex.execute(() -> resource.methodS(livelockManager.lock1, livelockManager.lock2));
        ex.execute(() -> resource.methodM(livelockManager.lock1, livelockManager.lock2));
        ex.shutdown();
    }

}