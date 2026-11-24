/**
 * 01 - 语法基础
 *
 * 运行: ./run.sh 01   或   java java-syntax/01-basics/Basics.java
 *
 * 本章目标：能读懂并写出最基本的 Java 代码。
 *   - Java 是静态类型语言，变量必须先声明类型
 *   - 所有代码都在类里，程序入口是 main 方法
 *   - 语句以分号结束，代码块用大括号
 */
public class Basics {

    public static void main(String[] args) {

        // ===== 1. 注释 =====
        // 单行注释
        /*
         * 多行注释
         */
        // /** ... */ 是 Javadoc 注释，可用 javadoc 命令生成 API 文档

        // ===== 2. 变量与基本类型 =====
        // 8 种基本类型：byte short int long float double char boolean
        int age = 25;                 // 整数字面量默认 int
        long big = 9_000_000_000L;    // 超出 int 范围要加 L
        double height = 1.68;         // 小数字面量默认 double
        float weight = 60.5f;         // float 必须加 f
        char grade = 'A';             // 单个字符，单引号
        boolean isStudent = true;     // 只能 true / false
        byte small = 100;
        short mid = 32000;

        // String 是引用类型（对象），不是基本类型
        String name = "Alice";
        String nothing = null;        // "空引用"

        System.out.println("--- 变量与类型 ---");
        System.out.println(name + " " + age + " " + height + " " + isStudent);
        System.out.println(grade + " " + big + " " + weight + " " + small + " " + mid + " " + nothing);
        System.out.println(name.getClass().getSimpleName()
                + ", " + ((Object) age).getClass().getSimpleName());

        // var：局部变量类型推断（Java 10+），编译后类型依然固定
        var city = "北京";
        var numbers = new int[]{1, 2, 3};
        System.out.println(city + " " + numbers.length);

        // 常量：final 表示赋值后不可修改
        final double PI = 3.14159;
        // PI = 3;   // 编译错误

        // ===== 3. 类型转换 =====
        System.out.println("\n--- 类型转换 ---");
        int i = Integer.parseInt("42");          // 字符串 → int
        double d = Double.parseDouble("3.14");
        String text = String.valueOf(100);       // 数字 → 字符串
        System.out.println(i + 1);
        System.out.println(d * 2);
        System.out.println(text + "分");

        long widen = i;              // 小范围 → 大范围：自动转换
        int narrow = (int) 3.99;     // 大范围 → 小范围：必须强转，小数截断
        System.out.println(widen + " " + narrow);

        // 基本类型 ↔ 包装类：自动装箱 / 拆箱
        Integer boxed = 10;          // int → Integer
        int unboxed = boxed;         // Integer → int
        System.out.println(boxed + " " + unboxed);

        // ===== 4. 运算符 =====
        System.out.println("\n--- 运算符 ---");
        System.out.println(7 + 3);
        System.out.println(7 - 3);
        System.out.println(7 * 3);
        System.out.println(7 / 3);       // 2：整数相除截断小数
        System.out.println(7 / 3.0);     // 2.3333：有一边是 double 才是真除法
        System.out.println(7 % 3);       // 取余
        System.out.println(Math.pow(2, 10));   // 幂运算用 Math.pow，没有 ** 运算符

        System.out.println(1 < 2 && 2 <= 2);   // 逻辑与
        System.out.println(false || true);     // 逻辑或
        System.out.println(!true);             // 逻辑非
        System.out.println((5 & 3) + " " + (5 | 3) + " " + (5 ^ 3) + " " + (5 << 1));  // 位运算

        // 优先级：括号 > 乘除 > 加减
        System.out.println(1 + 2 * 3);
        System.out.println((1 + 2) * 3);

        int num = 10;
        num += 5;      // 复合赋值
        num++;         // 自增
        System.out.println("num = " + num);

        // ===== 5. 字符串基础 =====
        System.out.println("\n--- 字符串 ---");
        String who = "小明";
        int years = 18;
        System.out.printf("我叫%s，今年%d岁%n", who, years);               // %n 是换行
        System.out.println(String.format("我叫%s，今年%d岁", who, years));
        System.out.printf("%.2f%n", 3.14159);    // 保留 2 位小数
        System.out.printf("%,d%n", 1000000);     // 千分位
        System.out.printf("|%-6s|%n", "左对齐");

        // 文本块（Java 15+）：多行字符串
        String block = """
                第一行
                第二行
                """;
        System.out.print(block);

        // 拼接：+ 会产生新字符串，循环里大量拼接应该用 StringBuilder（见 05 章）
        System.out.println("a" + "-" + "b");

        // ===== 6. 输入输出 =====
        System.out.println("\n--- 输入输出 ---");
        System.out.print("不换行 ");
        System.out.println("换行");

        // 从键盘读取（会阻塞等待输入，取消注释体验）
        // java.util.Scanner sc = new java.util.Scanner(System.in);
        // System.out.print("请输入你的名字: ");
        // String user = sc.nextLine();
        // System.out.println("你好, " + user);

        // ===== 7. 条件分支 =====
        System.out.println("\n--- if ---");
        int score = 85;
        if (score >= 90) {
            System.out.println("优秀");
        } else if (score >= 60) {
            System.out.println("及格");
        } else {
            System.out.println("不及格");
        }

        // 三元运算：条件 ? 真值 : 假值
        String level = age >= 18 ? "成年" : "未成年";
        System.out.println("level = " + level);

        // switch 语句：每个 case 需要 break，否则会"穿透"
        int day = 3;
        switch (day) {
            case 1:
                System.out.println("周一");
                break;
            case 2:
            case 3:
                System.out.println("周二或周三");
                break;
            default:
                System.out.println("其他");
        }

        // switch 表达式（Java 14+）：不穿透，可直接赋值
        String type = switch (day) {
            case 1, 2, 3, 4, 5 -> "工作日";
            case 6, 7 -> "周末";
            default -> "未知";
        };
        System.out.println(type);

        // ===== 8. 循环 =====
        System.out.println("\n--- 循环 ---");
        for (int k = 0; k < 5; k++) {
            System.out.print(k + " ");
        }
        System.out.println();

        for (int k = 1; k < 6; k += 2) {      // 步长 2
            System.out.print(k + " ");
        }
        System.out.println();

        int[] arr = {10, 20, 30};
        for (int v : arr) {                   // 增强 for：遍历数组
            System.out.print(v + " ");
        }
        System.out.println();

        int n = 0;
        while (n < 3) {
            n++;
            if (n == 2) {
                continue;      // 跳过本次
            }
            System.out.println("n = " + n);
        }

        int m = 0;
        do {                   // 至少执行一次
            m++;
        } while (m < 2);
        System.out.println("m = " + m);

        int count = 0;
        while (true) {         // 死循环靠 break 退出
            count++;
            if (count > 2) {
                break;
            }
        }
        System.out.println("count = " + count);

        // 标签：一次跳出多层循环
        outer:
        for (int a = 0; a < 3; a++) {
            for (int b = 0; b < 3; b++) {
                if (a * b == 2) {
                    break outer;
                }
                System.out.println(a + "*" + b + "=" + a * b);
            }
        }

        // ===== 9. 小练习：九九乘法表 =====
        System.out.println("\n--- 小练习: 九九乘法表 ---");
        for (int a = 1; a <= 9; a++) {
            for (int b = 1; b <= a; b++) {
                System.out.printf("%dx%d=%-3d", b, a, a * b);
            }
            System.out.println();
        }
    }
}
