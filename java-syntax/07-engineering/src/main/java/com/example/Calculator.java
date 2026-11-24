package com.example;

/**
 * 被测的普通类。
 * 目录结构必须是 src/main/java/com/example/Calculator.java，
 * 包名 com.example 与目录一一对应 —— 这是 Maven 的约定，不能改。
 */
public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("除数不能为 0");
        }
        return a / b;
    }

    public long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n 不能为负数");
        }
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}
