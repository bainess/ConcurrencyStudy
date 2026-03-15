package deadlock;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class DeadlockManager {
    public static void main(String[] args) {
        ResourceX x = new ResourceX();
        ResourceY y = new ResourceY();

        ExecutorService ex = Executors.newFixedThreadPool(2);

        ex.execute(() -> x.methodX(y));
        ex.execute(() -> y.methodY(x));

        ex.shutdown();
    }
}
