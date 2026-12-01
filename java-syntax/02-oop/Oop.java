import java.util.List;

/**
 * 02 - 面向对象
 *
 * 运行: ./run.sh 02  或  java 02-oop/Oop.java
 */
public class Oop {

    public static void main(String[] args) {

        // 封装：private 字段 + 公开方法
        Person p = new Person("小明", 18);
        p.setAge(-5);
        p.setAge(19);
        System.out.println(p.getName() + " " + p.getAge());

        // static：属于类，不属于对象
        System.out.println("已创建人数: " + Person.count);
        System.out.println("工具方法: " + MathUtil.square(6));

        // 继承与多态
        List<Animal> animals = List.of(new Dog("旺财"), new Cat("咪咪"));
        for (Animal a : animals) {
            a.speak();
        }

        // 接口：可以多实现
        Circle circle = new Circle(2);
        System.out.println(circle.area() + " " + circle.draw());

        // record：不可变数据类
        Point pt = new Point(3, 5);
        System.out.println(pt + " " + pt.x() + "," + pt.y());

        // enum
        for (Level lv : Level.values()) {
            System.out.println(lv + " 权重 " + lv.weight());
        }

        // equals / hashCode
        Money m1 = new Money("CNY", 100);
        Money m2 = new Money("CNY", 100);
        System.out.println("== : " + (m1 == m2) + ", equals: " + m1.equals(m2));
    }
}

class Person {
    private String name;
    private int age;
    static int count;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
        count++;
    }

    String getName() { return name; }
    int getAge() { return age; }

    void setAge(int age) {
        if (age < 0) {
            System.out.println("年龄不能为负数，忽略设置");
            return;
        }
        this.age = age;
    }
}

class MathUtil {
    private MathUtil() {}
    static int square(int x) { return x * x; }
}

abstract class Animal {
    protected String name;
    Animal(String name) { this.name = name; }
    abstract void speak();
}

class Dog extends Animal {
    Dog(String name) { super(name); }
    @Override void speak() { System.out.println(name + ": 汪汪"); }
}

class Cat extends Animal {
    Cat(String name) { super(name); }
    @Override void speak() { System.out.println(name + ": 喵喵"); }
}

interface Shape {
    double area();
    default String describe() { return getClass().getSimpleName() + " 面积 = " + String.format("%.2f", area()); }
}

interface Drawable {
    String draw();
}

class Circle implements Shape, Drawable {
    private final double r;
    Circle(double r) { this.r = r; }
    @Override public double area() { return Math.PI * r * r; }
    @Override public String draw() { return "画一个圆"; }
}

record Point(int x, int y) {
    Point { if (x < 0 || y < 0) throw new IllegalArgumentException("坐标不能为负"); }
}

enum Level {
    LOW(1), MEDIUM(2), HIGH(3);
    private final int weight;
    Level(int weight) { this.weight = weight; }
    int weight() { return weight; }
}

final class Money {
    private final String currency;
    private final int cents;
    Money(String currency, int cents) { this.currency = currency; this.cents = cents; }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Money m)) return false;
        return cents == m.cents && currency.equals(m.currency);
    }
    @Override public int hashCode() { return java.util.Objects.hash(currency, cents); }
    @Override public String toString() { return currency + " " + (cents / 100.0); }
}
