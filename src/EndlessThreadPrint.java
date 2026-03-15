import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class EndlessThreadPrint {
    public static void main(String[] args) {

        ExecutorService executor = Executors.newFixedThreadPool(2);

        while (true) {
            executor.execute(() -> System.out.println(1));
            executor.execute(() -> System.out.println(2));
        }

    }




}
