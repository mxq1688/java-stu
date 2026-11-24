import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

/**
 * 04 - 异常与 IO
 *
 * 运行: ./run.sh 04
 *
 * 异常体系：
 *   Throwable
 *    ├── Error                     严重错误（OOM），不要捕获
 *    └── Exception
 *         ├── RuntimeException     非受检：可以不处理，运行时才暴露
 *         │     NullPointerException / ArithmeticException /
 *         │     IndexOutOfBoundsException / NumberFormatException
 *         └── 其他                 受检：必须 try-catch 或 throws，否则编译不过
 *              IOException / InterruptedException ...
 */
public class ExceptionsAndIo {

    public static void main(String[] args) {

        // ===== 1. try-catch =====
        System.out.println("--- try-catch ---");
        try {
            int result = 10 / 0;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("捕获: " + e.getMessage());
        }

        // ===== 2. finally：一定会执行，用于释放资源 =====
        System.out.println("\n--- finally ---");
        try {
            System.out.println("try");
            throw new RuntimeException("出错了");
        } catch (RuntimeException e) {
            System.out.println("catch: " + e.getMessage());
        } finally {
            System.out.println("finally");
        }

        // ===== 3. 多个 catch：子类异常写在父类前面 =====
        System.out.println("\n--- 多重 catch ---");
        String[] inputs = {"1", "abc", null};
        for (String input : inputs) {
            try {
                System.out.println(input.length() * Integer.parseInt(input));
            } catch (NullPointerException e) {
                System.out.println("空值");
            } catch (NumberFormatException e) {
                System.out.println("不是数字: " + input);
            }
        }

        // 合并捕获（Java 7+）
        try {
            Object obj = "hello";
            Integer n = (Integer) obj;
            System.out.println(n);
        } catch (ClassCastException | NullPointerException e) {
            System.out.println("合并捕获: " + e.getClass().getSimpleName());
        }

        // ===== 4. throw 与自定义异常 =====
        System.out.println("\n--- 自定义异常 ---");
        try {
            withdraw(100);
        } catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage() + "，还差 " + e.getShortage() + " 元");
        }

        // ===== 5. try-with-resources：自动关闭 =====
        System.out.println("\n--- try-with-resources ---");
        // 资源必须实现 AutoCloseable，离开代码块时自动 close()
        try (BufferedReader reader = new BufferedReader(new StringReader("第一行\n第二行"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println("读到: " + line);
            }
        } catch (IOException e) {
            System.out.println("IO 异常: " + e.getMessage());
        }

        // ===== 6. 文件：Path 与 Files =====
        System.out.println("\n--- 文件读写 ---");
        try {
            Path dir = Files.createTempDirectory("java-syntax-io");   // 临时目录，不污染项目
            Path file = dir.resolve("demo.txt");

            Files.writeString(file, "第一行\n第二行\n", StandardCharsets.UTF_8);   // 写
            Files.writeString(file, "追加行\n", java.nio.file.StandardOpenOption.APPEND);
            System.out.print(Files.readString(file));                              // 一次读全部

            List<String> lines = Files.readAllLines(file);                         // 按行读
            System.out.println("行数: " + lines.size());

            try (Stream<String> stream = Files.lines(file)) {                      // 流式读
                System.out.println("包含'行'的行数: "
                        + stream.filter(l -> l.contains("行")).count());
            }

            // 缓冲流：读写大文件推荐
            Path log = dir.resolve("log.txt");
            try (BufferedWriter writer = Files.newBufferedWriter(log)) {
                for (int i = 1; i <= 3; i++) {
                    writer.write("日志 " + i);
                    writer.newLine();
                }
            }
            try (BufferedReader reader = Files.newBufferedReader(log)) {
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println("log: " + line);
                }
            }

            // 目录操作
            Path sub = Files.createDirectories(dir.resolve("a/b"));   // 自动建多级目录
            Files.writeString(sub.resolve("x.txt"), "x");
            try (Stream<Path> paths = Files.list(dir)) {               // 只列一层
                paths.sorted().forEach(p -> System.out.println("  条目: " + p.getFileName()));
            }
            try (Stream<Path> walked = Files.walk(dir)) {              // 递归遍历
                walked.filter(Files::isRegularFile)
                        .forEach(p -> System.out.println("  文件: " + dir.relativize(p)));
            }

            System.out.println("存在: " + Files.exists(file) + "，大小: " + Files.size(file));
            Files.delete(file);
            System.out.println("删除后存在: " + Files.exists(file));
        } catch (IOException e) {
            System.out.println("文件操作失败: " + e.getMessage());
        }

        // ===== 7. 什么时候捕获异常 =====
        // 能处理的异常才捕获；处理不了就往外抛（throws），不要 catch 了什么都不做

        // ===== 8. 小练习：安全解析 =====
        System.out.println("\n--- 小练习: 安全解析 ---");
        String[] values = {"42", "3.14", "", null, " 100 "};
        for (String v : values) {
            System.out.println(v + " -> " + parseIntSafe(v));
        }
    }

    static double withdraw(double amount) throws InsufficientBalanceException {
        double balance = 50;
        if (amount > balance) {
            throw new InsufficientBalanceException("余额不足", amount - balance);
        }
        return balance - amount;
    }

    static Integer parseIntSafe(String s) {
        if (s == null || s.isBlank()) {
            return null;
        }
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }
}

/**
 * 受检异常：继承 Exception，调用方必须处理
 * （业务异常通常继承 RuntimeException，避免方法签名到处都是 throws）
 */
class InsufficientBalanceException extends Exception {
    private final double shortage;

    InsufficientBalanceException(String message, double shortage) {
        super(message);
        this.shortage = shortage;
    }

    double getShortage() {
        return shortage;
    }
}
