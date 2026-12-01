# Java 学习项目合集

Java / Kotlin / Spring Boot 学习与实践项目。

## 项目结构

```
java-stu/
├── docker-env/                    # Docker 开发环境（MySQL + Redis）
├── java-syntax/                   # Java 语法示例
│   ├── 01-basics/                 # 基础语法
│   ├── 02-oop/                    # 面向对象
│   ├── 03-collections/            # 集合框架
│   ├── 04-exceptions-io/          # 异常与 IO
│   ├── 05-stdlib/                 # 标准库
│   ├── 06-concurrency/            # 并发编程
│   └── 07-engineering/            # 工程化示例（Maven + JUnit）
├── my-java-maven-app/             # Java + Maven + Spring Boot + MyBatis-Plus
├── my-java-gradle-app/            # Java + Gradle + Spring Boot
├── my-jave-gradle-dsl-app/        # Java + Gradle (Kotlin DSL) + Spring Boot
├── my-kotlin-maven-app/           # Kotlin + Maven + Spring Boot
├── my-kotlin-gradle-app/          # Kotlin + Gradle + Spring Boot
├── CLI-使用指南.md                  # Spring Boot CLI 速查
└── .gitignore
```

## 环境要求

| 工具 | 版本 |
|------|------|
| JDK | 21+ |
| Maven | 3.9+ |
| Gradle | 8.x（各项目自带 wrapper） |
| Docker | 24+（可选，用于 docker-env） |

## 快速开始

### 1. 启动开发环境（MySQL + Redis）

```bash
cd docker-env
cp env.example .env
docker compose up -d
```

### 2. 运行语法示例

```bash
cd java-syntax
./run.sh
```

### 3. 运行 Spring Boot 项目

**Maven：**
```bash
cd my-java-maven-app
./mvnw spring-boot:run
```

**Gradle：**
```bash
cd my-java-gradle-app
./gradlew bootRun
```

## 项目说明

| 项目 | 构建工具 | 语言 | 说明 |
|------|---------|------|------|
| my-java-maven-app | Maven | Java | 含 MyBatis-Plus、多环境配置、全局异常处理 |
| my-java-gradle-app | Gradle | Java | 标准 Spring Boot Web 项目 |
| my-jave-gradle-dsl-app | Gradle (Kotlin DSL) | Java | Kotlin DSL 构建脚本示例 |
| my-kotlin-maven-app | Maven | Kotlin | Kotlin + Spring Boot |
| my-kotlin-gradle-app | Gradle (Kotlin DSL) | Kotlin | Kotlin 全栈 |

## 常用命令

详见 [CLI-使用指南.md](./CLI-使用指南.md)。
