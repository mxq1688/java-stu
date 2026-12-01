import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 06 - 并发
 *
 * 运行: ./run.sh 06  或  java 06-concurrency/Concurrency.java
 */
public class Concurrency {

    public static void main(String[] args) throws Exception {

        // 创建线程
        new Thread(() -> System.out.println("线程 A: " + Thread.currentThread().getName())).start();

        // 竞态问题：未加锁 vs synchronized vs AtomicInteger
        Counter unsafe = new Counter();
        runConcurrently(unsafe::increment, 4, 1000);
        System.out.println("未加锁: " + unsafe.value + "（通常 < 4000）");

        Counter safe = new Counter();
        runConcurrently(safe::incrementSync, 4, 1000);
        System.out.println("synchronized: " + safe.value);

        AtomicInteger atomic = new AtomicInteger();
        runConcurrently(atomic::incrementAndGet, 4, 1000);
        System.out.println("AtomicInteger: " + atomic.get());

        // 线程池：实际项目不要手动 new Thread
        ExecutorService pool = Executors.newFixedThreadPool(3);
        try {
            List<Future<Integer>> futures = new ArrayList<>();
            for (int i = 1; i <= 5; i++) {
                int id = i;
                futures.add(pool.submit(() -> id * id));
            }
            int total = 0;
            for (Future<Integer> f : futures) {
                total += f.get();
            }
            System.out.println("5 个任务平方和: " + total);
        } finally {
            pool.shutdown();
        }

        // CompletableFuture：异步编排
        String result = CompletableFuture.supplyAsync(() -> "用户:小明")
                .thenApply(s -> s + " 的订单")
                .thenApply(String::toUpperCase)
                .join();
        System.out.println(result);

        // 并行求和
        long parallelSum = Arrays.stream(new int[1000]).parallel().asLongStream().sum();
        System.out.println("并行求和（空数组示例）: " + parallelSum);
    }

    static void runConcurrently(Runnable action, int threads, int times) throws InterruptedException {
        List<Thread> list = new ArrayList<>();
        for (int i = 0; i < threads; i++) {
            Thread t = new Thread(() -> {
                for (int k = 0; k < times; k++) action.run();
            });
            list.add(t);
            t.start();
        }
        for (Thread t : list) t.join();
    }
}

class Counter {
    int value;
    void increment() { value++; }
    synchronized void incrementSync() { value++; }
}
