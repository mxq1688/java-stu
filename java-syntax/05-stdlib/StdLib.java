import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * 05 - 常用标准库
 *
 * 运行: ./run.sh 05  或  java 05-stdlib/StdLib.java
 */
public class StdLib {

    public static void main(String[] args) {

        // String 常用方法
        String s = "  Hello, Java  ";
        System.out.println("[" + s.strip() + "]");
        System.out.println("Java".repeat(3));
        System.out.println(String.join("-", "a", "b", "c"));

        // StringBuilder：大量拼接必用
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= 3; i++) {
            sb.append(i).append(i < 3 ? "-" : "");
        }
        System.out.println("StringBuilder: " + sb);

        // Optional：明确表达"可能没有值"
        List<String> names = List.of("小明", "小红");
        System.out.println(findName(names, "小明").orElse("查无此人"));
        System.out.println(findName(names, "张三").orElse("查无此人"));

        // Stream：集合处理的流水线
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);
        List<Integer> evenSquares = numbers.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * n)
                .collect(Collectors.toList());
        System.out.println("偶数的平方: " + evenSquares);

        // Stream 常用操作
        System.out.println("sum: " + numbers.stream().mapToInt(Integer::intValue).sum());
        System.out.println("anyMatch(>5): " + numbers.stream().anyMatch(n -> n > 5));
        System.out.println("reduce: " + numbers.stream().reduce(0, Integer::sum));

        // 分组
        Map<Boolean, List<Integer>> parity = numbers.stream()
                .collect(Collectors.groupingBy(n -> n % 2 == 0));
        System.out.println("奇偶分组: " + parity);

        // 日期时间（用 java.time，别用 Date/Calendar）
        LocalDate today = LocalDate.now();
        System.out.println("今天: " + today);
        System.out.println("格式化: " + LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));

        // 正则
        String text = "联系我: 13812345678 或 010-1234567";
        Pattern phone = Pattern.compile("1[3-9]\\d{9}");
        Matcher matcher = phone.matcher(text);
        while (matcher.find()) {
            System.out.println("手机号: " + matcher.group());
        }
    }

    static Optional<String> findName(List<String> names, String target) {
        return names.stream().filter(n -> n.equals(target)).findFirst();
    }
}
