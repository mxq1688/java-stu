import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 06 - 并发
 *
 * 运行: ./run.sh 06
 *
 * 这是 Java 相比脚本语言更强的地方，也是最容易写错的地方：
 *   线程创建 → 共享数据 → 加锁 → 线程池 → 异步编排
 * 记住一条：实际项目里不要手动 new Thread，一律用线程池。
 */
public class Concurrency {

    public static void main(String[] args) throws Exception {

        // ===== 1. 创建线程的两种方式 =====
        System.out.println("--- 创建线程 ---");

        Thread t1 = new Thread(() -> System.out.println("线程 A 在跑: " + Thread.currentThread().getName()));
        t1.start();                 // start() 才是启动新线程，run() 只是普通方法调用
        t1.join();                  // 等 t1 执行完

        // 实现 Runnable 接口（推荐，不占用继承名额）
        Runnable task = () -> System.out.println("线程 B 在跑");
        new Thread(task, "worker-B").start();

        // ===== 2. 共享可变数据的竞态问题 =====
        System.out.println("\n--- 竞态条件 ---");
        Counter unsafe = new Counter();
        runConcurrently(unsafe::increment, 4, 1000);
        System.out.println("未加锁结果: " + unsafe.value + "（通常小于 4000）");

        Counter safe = new Counter();
        runConcurrently(safe::incrementSync, 4, 1000);
        System.out.println("synchronized 结果: " + safe.value);

        AtomicInteger atomic = new AtomicInteger();
        runConcurrently(atomic::incrementAndGet, 4, 1000);
        System.out.println("AtomicInteger 结果: " + atomic.get());

        // ===== 3. 线程池：固定大小 + 复用线程 =====
        System.out.println("\n--- 线程池 ---");
        ExecutorService pool = Executors.newFixedThreadPool(3);
        try {
            List<Future<Integer>> futures = new ArrayList<>();
            for (int i = 1; i <= 5; i++) {
                int id = i;
                futures.add(pool.submit(() -> {          // 提交 Callable，有返回值
                    Thread.sleep(50);
                    return id * id;
                }));
            }
            int total = 0;
            for (Future<Integer> f : futures) {
                total += f.get();                        // get() 会阻塞直到结果就绪
            }
            System.out.println("5 个任务平方和: " + total);
        } finally {
            pool.shutdown();                             // 不关闭程序不会退出
        }

        // ===== 4. CompletableFuture：异步编排 =====
        System.out.println("\n--- CompletableFuture ---");
        String result = CompletableFuture.supplyAsync(() -> "用户:小明")
                .thenApply(s -> s + " 的订单")
                .thenApply(String::toUpperCase)
                .exceptionally(e -> "出错: " + e.getMessage())
                .join();                                 // join 等待结果（不抛受检异常）
        System.out.println(result);

        CompletableFuture<String> a = CompletableFuture.supplyAsync(() -> "A 完成");
        CompletableFuture<String> b = CompletableFuture.supplyAsync(() -> "B 完成");
        CompletableFuture.allOf(a, b).join();
        System.out.println(a.join() + " | " + b.join());

        // ===== 5. 并发容器 =====
        System.out.println("\n--- 并发容器 ---");
        Map<String, Integer> concurrentMap = new ConcurrentHashMap<>();
        runConcurrently(() -> concurrentMap.merge("count", 1, Integer::sum), 4, 500);
        System.out.println("ConcurrentHashMap: " + concurrentMap);

        // ===== 6. 虚假唤醒 / 等待-通知用 CountDownLatch 更简单 =====
        System.out.println("\n--- CountDownLatch ---");
        CountDownLatch latch = new CountDownLatch(3);
        ExecutorService waiters = Executors.newFixedThreadPool(3);
        for (int i = 1; i <= 3; i++) {
            waiters.submit(() -> {
                try {
                    Thread.sleep(100);
                    System.out.println(Thread.currentThread().getName() + " 准备好");
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    latch.countDown();                   // 计数减一
                }
            });
        }
        latch.await();                                   // 等计数归零
        waiters.shutdown();
        System.out.println("全部就绪，继续执行");

        // ===== 7. 小练习：并行求和 =====
        System.out.println("\n--- 小练习: 并行求和 ---");
        int[] data = new int[1000];
        for (int i = 0; i < data.length; i++) {
            data[i] = i + 1;
        }
        // 用 parallelStream 一行搞定，底层就是 ForkJoinPool
        long parallelSum = java.util.Arrays.stream(data).parallel().asLongStream().sum();
        System.out.println("1~1000 的和: " + parallelSum);
    }

    /**
     * 启动 threads 个线程，每个执行 times 次 action，然后等待全部结束
     */
    static void runConcurrently(Runnable action, int threads, int times) throws InterruptedException {
        List<Thread> list = new ArrayList<>();
        for (int i = 0; i < threads; i++) {
            Thread t = new Thread(() -> {
                for (int k = 0; k < times; k++) {
                    action.run();
                }
            });
            list.add(t);
            t.start();
        }
        for (Thread t : list) {
            t.join();
        }
    }
}

class Counter {
    int value;                       // 共享可变状态

    void increment() {
        value++;                     // 读-改-写 三步，不是原子操作
    }

    // synchronized 锁住 this，同一时刻只有一个线程能进入
    synchronized void incrementSync() {
        value++;
    }
}
