import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * 02 - 面向对象
 *
 * 运行: ./run.sh 02
 *
 * 这是 Java 的核心。Java 里几乎所有东西都是对象，
 * 面试和实际开发中被问得最多的也是这一章：
 *   封装 / 继承 / 多态 / 抽象类 / 接口
 */
public class Oop {

    public static void main(String[] args) {

        // ===== 1. 类与对象 =====
        System.out.println("--- 对象 ---");
        Person p = new Person("小明", 18);    // new 调用构造器
        p.sayHello();
        System.out.println(p.getName() + " " + p.getAge());

        // 构造器重载：同一个类可以有多个构造器
        Person anonymous = new Person();
        anonymous.sayHello();

        // ===== 2. 封装 =====
        System.out.println("\n--- 封装 ---");
        // 字段是 private，只能通过方法访问，setter 里可以校验
        p.setAge(-5);
        p.setAge(19);
        System.out.println("setAge 后: " + p.getAge());

        // ===== 3. static：属于类，不属于对象 =====
        System.out.println("\n--- static ---");
        System.out.println("已创建人数: " + Person.count);
        System.out.println("工具方法: " + MathUtil.square(6));

        // ===== 4. 继承与多态 =====
        System.out.println("\n--- 继承与多态 ---");
        List<Animal> animals = new ArrayList<>();
        animals.add(new Dog("旺财"));
        animals.add(new Cat("咪咪"));
        for (Animal a : animals) {
            a.speak();     // 编译时看 Animal，运行时执行子类版本 → 多态
        }
        // 多态的价值：新增一种动物，调用方代码不用改
        for (Animal a : animals) {
            System.out.println(a.name + " 会叫吗: " + (a instanceof Dog ? "会汪汪" : "会喵喵"));
        }

        // ===== 5. 抽象类 =====
        System.out.println("\n--- 抽象类 ---");
        // Animal 不能 new，只能通过子类使用
        Animal dog = new Dog("阿黄");
        dog.introduce();

        // ===== 6. 接口 =====
        System.out.println("\n--- 接口 ---");
        List<Shape> shapes = List.of(new Circle(2), new Rectangle(2, 3));
        for (Shape shape : shapes) {
            System.out.println(shape.describe());     // default 方法
        }
        // 接口可以多实现，弥补单继承的限制
        Circle circle = new Circle(1);
        System.out.println(circle instanceof Shape);
        System.out.println(circle instanceof Drawable);
        System.out.println(circle.draw());

        // 面向接口编程：参数写接口类型，可以传入任意实现
        System.out.println("总面积 = " + totalArea(shapes));

        // ===== 7. record：不可变数据类 =====
        System.out.println("\n--- record ---");
        Point pt = new Point(3, 5);
        System.out.println(pt);                       // 自动 toString
        System.out.println(pt.x() + "," + pt.y());    // 自动访问器
        System.out.println(pt.equals(new Point(3, 5)));  // 自动 equals
        try {
            new Point(-1, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("校验生效: " + e.getMessage());
        }

        // ===== 8. enum =====
        System.out.println("\n--- enum ---");
        for (Level level : Level.values()) {
            System.out.println(level + " 权重 " + level.weight());
        }
        Level lv = Level.HIGH;
        switch (lv) {
            case HIGH -> System.out.println("高级");
            case MEDIUM -> System.out.println("中级");
            case LOW -> System.out.println("低级");
        }

        // ===== 9. equals / hashCode / toString =====
        System.out.println("\n--- equals / hashCode ---");
        Money m1 = new Money("CNY", 100);
        Money m2 = new Money("CNY", 100);
        System.out.println(m1 == m2);          // false：比较引用
        System.out.println(m1.equals(m2));     // true：比较内容（自己实现的）
        System.out.println(m1.hashCode() == m2.hashCode());   // equals 相等必须 hashCode 相等
        System.out.println(m1);

        // ===== 10. 小练习：用接口做策略切换 =====
        System.out.println("\n--- 小练习: 折扣策略 ---");
        List<Discount> discounts = List.of(new NoDiscount(), new PercentDiscount(0.8));
        for (Discount discount : discounts) {
            System.out.printf("%s: 100 元 → %.2f 元%n", discount.name(), discount.apply(100));
        }
    }

    // 面向接口编程：不关心具体是什么形状
    static double totalArea(List<? extends Shape> shapes) {
        double sum = 0;
        for (Shape s : shapes) {
            sum += s.area();
        }
        return sum;
    }
}

// ===================== 类型定义 =====================
// 一个文件只能有一个 public 类，其余类不加 public

/**
 * 封装：字段 private + 公开方法
 */
class Person {
    private String name;
    private int age;
    static int count;          // 类变量，所有实例共享

    // 构造器：和类同名，没有返回类型
    Person(String name, int age) {
        this.name = name;      // this 区分字段与参数
        this.age = age;
        count++;
    }

    // 无参构造器（重载）
    Person() {
        this("匿名", 0);       // 用 this(...) 调用本类另一个构造器
    }

    String getName() {
        return name;
    }

    int getAge() {
        return age;
    }

    void setAge(int age) {
        if (age < 0) {
            System.out.println("年龄不能为负数，忽略设置");
            return;
        }
        this.age = age;
    }

    void sayHello() {
        System.out.println("我是 " + name + "，今年 " + age + " 岁");
    }
}

class MathUtil {
    private MathUtil() {
    }                              // 工具类不允许 new

    static int square(int x) {
        return x * x;
    }
}

/**
 * 抽象类：不能实例化，可以包含抽象方法和普通方法
 */
abstract class Animal {
    protected String name;         // protected：子类可访问

    Animal(String name) {
        this.name = name;
    }

    abstract void speak();         // 子类必须实现

    void introduce() {
        System.out.println("我是一只动物，叫 " + name);
    }
}

class Dog extends Animal {         // Java 只能单继承
    Dog(String name) {
        super(name);               // 必须调用父类构造器
    }

    @Override
    void speak() {
        System.out.println(name + ": 汪汪");
    }
}

class Cat extends Animal {
    Cat(String name) {
        super(name);
    }

    @Override
    void speak() {
        System.out.println(name + ": 喵喵");
    }
}

/**
 * 接口：定义能力，方法默认是 public abstract
 * 一个类可以实现多个接口
 */
interface Shape {
    double area();

    default String describe() {     // default 方法有默认实现
        return getClass().getSimpleName() + " 面积 = " + String.format("%.2f", area());
    }
}

interface Drawable {
    String draw();
}

class Circle implements Shape, Drawable {
    private final double r;

    Circle(double r) {
        this.r = r;
    }

    @Override
    public double area() {
        return Math.PI * r * r;
    }

    @Override
    public String draw() {
        return "画一个圆";
    }
}

class Rectangle implements Shape {
    private final double w;
    private final double h;

    Rectangle(double w, double h) {
        this.w = w;
        this.h = h;
    }

    @Override
    public double area() {
        return w * h;
    }
}

/**
 * record：不可变数据类
 * 自动生成：全参构造器、访问器、equals、hashCode、toString
 */
record Point(int x, int y) {
    // 紧凑构造器：只写校验逻辑
    Point {
        if (x < 0 || y < 0) {
            throw new IllegalArgumentException("坐标不能为负数");
        }
    }
}

/**
 * enum：固定常量集合，本质是类，可以有字段和方法
 */
enum Level {
    LOW(1), MEDIUM(2), HIGH(3);     // 常量后加分号

    private final int weight;

    Level(int weight) {
        this.weight = weight;
    }

    int weight() {
        return weight;
    }
}

/**
 * 手写 equals / hashCode / toString（record 会自动生成这三个）
 */
final class Money {
    private final String currency;
    private final int cents;

    Money(String currency, int cents) {
        this.currency = currency;
        this.cents = cents;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Money money)) {     // Java 16+ 模式匹配
            return false;
        }
        return cents == money.cents && currency.equals(money.currency);
    }

    @Override
    public int hashCode() {
        return Objects.hash(currency, cents);
    }

    @Override
    public String toString() {
        return currency + " " + (cents / 100.0);
    }
}

// ===== 小练习用到的接口与实现 =====
interface Discount {
    double apply(double price);

    String name();
}

class NoDiscount implements Discount {
    @Override
    public double apply(double price) {
        return price;
    }

    @Override
    public String name() {
        return "不打折";
    }
}

class PercentDiscount implements Discount {
    private final double rate;

    PercentDiscount(double rate) {
        this.rate = rate;
    }

    @Override
    public double apply(double price) {
        return price * rate;
    }

    @Override
    public String name() {
        return "打 " + (int) (rate * 10) + " 折";
    }
}
