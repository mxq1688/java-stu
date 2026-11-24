package com.example;

/**
 * 入口类：演示如何调用。
 * 运行: mvn -q compile 然后 java -cp target/classes com.example.App
 * 更简单: ./run.sh 07
 */
public class App {

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        System.out.println("1 + 2 = " + calculator.add(1, 2));
        System.out.println("10 / 3 = " + calculator.divide(10, 3));
        System.out.println("5! = " + calculator.factorial(5));
        System.out.println("测试请运行: mvn test");
    }
}
