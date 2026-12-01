/**
 * 01 - 语法基础
 *
 * 运行: ./run.sh 01  或  java 01-basics/Basics.java
 */
public class Basics {

    public static void main(String[] args) {

        // 变量与类型
        int age = 25;
        long big = 9_000_000_000L;
        double height = 1.68;
        boolean ok = true;
        String name = "Alice";
        var city = "北京";                    // 局部变量类型推断 (Java 10+)
        final double PI = 3.14159;           // 常量

        // 类型转换
        int n = Integer.parseInt("42");
        String s = String.valueOf(100);
        long widen = n;                       // 小→大 自动
        int narrow = (int) 3.99;              // 大→小 强转

        // 运算符
        System.out.println(7 / 3.0);          // 2.3333（一边是 double 才是真除法）
        System.out.println((5 & 3) + " " + (5 | 3));   // 位运算

        // 字符串
        System.out.printf("我叫%s，今年%d岁%n", name, age);
        String block = """
                第一行
                第二行
                """;
        System.out.print(block);

        // 条件
        int score = 85;
        if (score >= 90) {
            System.out.println("优秀");
        } else if (score >= 60) {
            System.out.println("及格");
        }
        String level = age >= 18 ? "成年" : "未成年";

        // switch 表达式 (Java 14+)
        int day = 3;
        String type = switch (day) {
            case 1, 2, 3, 4, 5 -> "工作日";
            case 6, 7 -> "周末";
            default -> "未知";
        };
        System.out.println("type = " + type);

        // 循环
        for (int i = 0; i < 3; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        int[] arr = {10, 20, 30};
        for (int v : arr) {
            System.out.print(v + " ");
        }
        System.out.println();

        // 九九乘法表
        for (int a = 1; a <= 9; a++) {
            for (int b = 1; b <= a; b++) {
                System.out.printf("%dx%d=%-3d", b, a, a * b);
            }
            System.out.println();
        }
    }
}
