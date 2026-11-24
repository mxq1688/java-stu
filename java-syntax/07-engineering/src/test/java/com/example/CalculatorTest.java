package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * 单元测试：目录必须是 src/test/java，类名以 Test 结尾才能被 surefire 自动发现。
 * 运行: mvn test
 */
@DisplayName("计算器")
class CalculatorTest {

    private Calculator calculator;

    @BeforeEach                 // 每个测试方法执行前都会跑
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    @DisplayName("加法")
    void add() {
        assertEquals(3, calculator.add(1, 2));
        assertEquals(-1, calculator.add(1, -2));
    }

    @Test
    @DisplayName("除法：正常与除零")
    void divide() {
        assertEquals(3, calculator.divide(10, 3));      // 整数除法截断
        IllegalArgumentException e = assertThrows(
                IllegalArgumentException.class,
                () -> calculator.divide(1, 0));
        assertEquals("除数不能为 0", e.getMessage());
    }

    @Test
    @DisplayName("阶乘")
    void factorial() {
        assertEquals(1, calculator.factorial(0));
        assertEquals(120, calculator.factorial(5));
        assertThrows(IllegalArgumentException.class, () -> calculator.factorial(-1));
    }
}
