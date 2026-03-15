package livelock;

import java.util.concurrent.locks.ReentrantLock;

import static java.lang.Thread.sleep;

public class ResourceA {
    private Integer x = 10;
    private Integer y = 5;


    public Integer getX() {
        return x;
    }

    public Integer getY() {
        return y;
    }

    public void methodS(ReentrantLock lock1, ReentrantLock lock2) {
        while(true) {
            if (lock1.tryLock()) {
                try {
                    System.out.println("Lock 1 is active, activating lock 2");
                    sleep(100);

                    if (lock2.tryLock()) {
                        try {
                            System.out.println("Lock 2 is active");
                            System.out.println("Sum" + x + y);
                            break;
                        } finally {
                            lock2.unlock();
                        }
                    } else {
                        System.out.println("Cannot aquire lock 2, releasing lock 1");
                    }
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                } finally {
                    lock1.unlock();
                }
            }
        }
    }

    public void methodM(ReentrantLock lock1, ReentrantLock lock2) {
        while (true) {
            if (lock2.tryLock()) {
                try {
                    System.out.println("Lock 2 is active, activating lock 1");
                    sleep(100);

                    if (lock1.tryLock()) {
                        try {
                            System.out.println("Lock 1 is active");
                            System.out.println("Multiplication" + x * y);
                            break;
                        } finally {
                            lock1.unlock();
                        }
                    } else {
                        System.out.println("Cannot acquire lock 1, releasing lock2");
                    }
                } catch (InterruptedException e) {
                } finally {
                    lock2.unlock();
                }
            }
        }
    }
}
