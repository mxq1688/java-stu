import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;

/**
 * 04 - 异常与 IO
 *
 * 运行: ./run.sh 04  或  java 04-exceptions-io/ExceptionsAndIo.java
 */
public class ExceptionsAndIo {

    public static void main(String[] args) {

        // try-catch-finally
        try {
            int r = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("捕获: " + e.getMessage());
        } finally {
            System.out.println("finally 一定执行");
        }

        // 自定义异常
        try {
            withdraw(100);
        } catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage() + "，还差 " + e.getShortage() + " 元");
        }

        // try-with-resources：自动关闭
        try (BufferedReader reader = new BufferedReader(new StringReader("第一行\n第二行"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println("读到: " + line);
            }
        } catch (IOException e) {
            System.out.println("IO 异常: " + e.getMessage());
        }

        // Files 读写
        try {
            Path dir = Files.createTempDirectory("java-qk");
            Path file = dir.resolve("demo.txt");
            Files.writeString(file, "你好，世界\n", StandardCharsets.UTF_8);
            System.out.print(Files.readString(file));
            System.out.println("行数: " + Files.readAllLines(file).size());
            Files.delete(file);
        } catch (IOException e) {
            System.out.println("文件操作失败: " + e.getMessage());
        }

        // 安全解析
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
        if (s == null || s.isBlank()) return null;
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }
}

class InsufficientBalanceException extends Exception {
    private final double shortage;
    InsufficientBalanceException(String message, double shortage) {
        super(message);
        this.shortage = shortage;
    }
    double getShortage() { return shortage; }
}
