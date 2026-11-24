import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * 05 - 常用标准库
 *
 * 运行: ./run.sh 05
 *
 * Java 真正的生产力在这一章：
 *   String / StringBuilder、Optional、Stream、日期时间、正则
 * 尤其是 Stream，几乎替代了所有 for 循环处理集合的写法。
 */
public class StdLib {

    public static void main(String[] args) {

        // ===== 1. String 常用方法 =====
        System.out.println("--- String ---");
        String s = "  Hello, Java  ";
        System.out.println("[" + s.strip() + "]");              // 去首尾空白
        System.out.println(s.trim().length() + " / " + s.strip().length());
        System.out.println("Hello, Java".substring(7));          // Java
        System.out.println("a,b,c".split(",").length);           // 3
        System.out.println(String.join("-", "a", "b", "c"));
        System.out.println("Java".repeat(3));
        System.out.println("hello".equalsIgnoreCase("HELLO"));
        System.out.println("abc".chars().count());               // 3

        // 大量拼接用 StringBuilder（String 不可变，+ 每次都会产生新对象）
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= 3; i++) {
            sb.append(i).append(i < 3 ? "-" : "");
        }
        System.out.println("StringBuilder: " + sb);

        // ===== 2. Optional：明确表达"可能没有值" =====
        System.out.println("\n--- Optional ---");
        List<String> names = List.of("小明", "小红", "小李");
        Optional<String> found = findName(names, "小明");
        Optional<String> missing = findName(names, "张三");

        System.out.println(found.orElse("查无此人"));
        System.out.println(missing.orElse("查无此人"));
        System.out.println(missing.orElseGet(() -> "空值"));
        System.out.println("是否存在: " + missing.isPresent());
        found.ifPresent(n -> System.out.println("找到: " + n));
        System.out.println(found.map(String::length).orElse(0));

        // ===== 3. Stream：集合处理的流水线 =====
        System.out.println("\n--- Stream ---");
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

        // filter + map + collect
        List<Integer> evenSquares = numbers.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * n)
                .collect(Collectors.toList());
        System.out.println("偶数的平方: " + evenSquares);

        // 常用终端操作
        System.out.println("sum: " + numbers.stream().mapToInt(Integer::intValue).sum());
        System.out.println("count: " + numbers.stream().count());
        System.out.println("anyMatch(>5): " + numbers.stream().anyMatch(n -> n > 5));
        System.out.println("allMatch(>0): " + numbers.stream().allMatch(n -> n > 0));
        System.out.println("noneMatch(>10): " + numbers.stream().noneMatch(n -> n > 10));
        System.out.println("reduce: " + numbers.stream().reduce(0, Integer::sum));
        System.out.println("max: " + numbers.stream().max(Comparator.naturalOrder()).orElse(-1));
        System.out.println("sorted desc: "
                + numbers.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList()));
        System.out.println("limit/skip: "
                + numbers.stream().skip(2).limit(2).collect(Collectors.toList()));

        // 字符串处理
        List<String> words = List.of("banana", "apple", "cherry");
        System.out.println("拼接: " + words.stream().collect(Collectors.joining(", ", "[", "]")));
        System.out.println("转大写: "
                + words.stream().map(String::toUpperCase).collect(Collectors.toList()));

        // 分组与统计
        Map<Boolean, List<Integer>> parity = numbers.stream()
                .collect(Collectors.groupingBy(n -> n % 2 == 0));
        System.out.println("奇偶分组: " + parity);
        Map<Integer, Long> byLength = words.stream()
                .collect(Collectors.groupingBy(String::length, Collectors.counting()));
        System.out.println("按长度分组: " + byLength);

        // IntStream：数字序列
        System.out.println("1~10 偶数和: "
                + IntStream.rangeClosed(1, 10).filter(n -> n % 2 == 0).sum());
        System.out.println("range 生成: " + IntStream.range(1, 6).boxed().collect(Collectors.toList()));

        // ===== 4. 日期时间（Java 8+ java.time，不再用 Date/Calendar）=====
        System.out.println("\n--- 日期时间 ---");
        LocalDate today = LocalDate.now();
        LocalDateTime now = LocalDateTime.now();
        System.out.println("今天: " + today);
        System.out.println("现在: " + now.withNano(0));
        System.out.println("一周后: " + today.plusWeeks(1));
        System.out.println("今年天数: " + today.lengthOfYear());
        System.out.println("格式化: " + now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));

        LocalDate start = LocalDate.of(2026, 1, 1);
        Duration duration = Duration.between(start.atStartOfDay(), today.atStartOfDay());
        System.out.println("距 2026-01-01 已过 " + duration.toDays() + " 天");

        // ===== 5. 正则 =====
        System.out.println("\n--- 正则 ---");
        String text = "联系我: 13812345678 或 010-1234567";
        Pattern phone = Pattern.compile("1[3-9]\\d{9}");
        Matcher matcher = phone.matcher(text);
        while (matcher.find()) {
            System.out.println("手机号: " + matcher.group());
        }
        System.out.println("整串匹配: " + "13812345678".matches("1[3-9]\\d{9}"));
        System.out.println("替换: " + text.replaceAll("\\d", "*"));

        // ===== 6. 小练习：词频 Top 3 =====
        System.out.println("\n--- 小练习: 词频 Top 3 ---");
        String sentence = "java python java go rust java python kotlin go java";
        Map<String, Long> freq = Stream.of(sentence.split(" "))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        freq.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(3)
                .forEach(e -> System.out.println(e.getKey() + ": " + e.getValue()));
    }

    static Optional<String> findName(List<String> names, String target) {
        return names.stream().filter(n -> n.equals(target)).findFirst();
    }
}
