import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class EndlessThreadPrint {
    private Lock lock1 = new ReentrantLock(true);
    private Lock lock2 = new ReentrantLock(true);

    public static void main(String[] args) {

        ExecutorService executor = Executors.newFixedThreadPool(2);

        while (true) {
            executor.execute(() -> System.out.println(1));
            executor.execute(() -> System.out.println(2));
        }

    }




}
