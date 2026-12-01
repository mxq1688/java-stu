# Java 快速入门

分章节的 Java 核心语法示例，每个文件独立运行。

## 运行

```bash
./run.sh              # 跑全部章节
./run.sh 01           # 只跑 01-basics
./run.sh 02 03        # 跑 02 和 03
# 或直接运行
java 01-basics/Basics.java
```

## 章节

| 目录 | 文件 | 主题 | 重点 |
|------|------|------|------|
| 01-basics | Basics.java | 语法基础 | 类型、运算、条件、循环、switch 表达式、文本块 |
| 02-oop | Oop.java | 面向对象 | 封装、static、继承、多态、接口、record、enum |
| 03-collections | CollectionsDemo.java | 集合与泛型 | List / Map / Set、排序、== vs equals |
| 04-exceptions-io | ExceptionsAndIo.java | 异常与 IO | try-catch-finally、try-with-resources、Files 读写 |
| 05-stdlib | StdLib.java | 常用标准库 | String / StringBuilder、Optional、Stream、日期时间、正则 |
| 06-concurrency | Concurrency.java | 并发 | synchronized、AtomicInteger、线程池、CompletableFuture |

## 环境要求

- JDK 21+（用到了 switch 表达式、record、文本块等新特性）
