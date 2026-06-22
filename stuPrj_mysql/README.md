# 学生管理系统 - MySQL 版本

> 从文件系统迁移到 MySQL 数据库的教学管理系统升级版本。

---

## 📖 项目简介

这一部分将带大家把之前基于文件存储实现的教学管理系统，升级为基于 **MySQL 数据库** 的版本。

同时，如果你还不了解 MySQL 的基础使用，可以先阅读项目中的：

**mysql.md**

该文档包含：

- MySQL 安装与配置
- 数据库和数据表的创建
- 常用 SQL 语句
- 增删改查操作示例

---

## 💡 为什么要从文件存储迁移到 MySQL？

在第一版 stuPrj 项目中，我们使用文件来保存数据。虽然这种方式实现简单，但随着数据量增加，会逐渐暴露出一些问题：

| 问题类型 | 具体描述 |
| :--- | :--- |
| 查询效率 | 数据查询效率低 |
| 维护成本 | 数据结构不易维护 |
| 数据一致性 | 数据一致性难以保证 |
| 查询能力 | 无法支持复杂查询 |
| 扩展性 | 不利于后续系统扩展 |

因此，我们将项目升级为：

```
stuPrj  →  stuPrj_mysql
```

使用 **MySQL** 作为底层数据存储，实现真正的数据持久化。

---

## 📁 项目结构

首先来看 stuPrj_mysql 的项目结构：

```
stuPrj_mysql/
├── src/
│   └── main/
│       ├── java/com/wyt/
│       │   ├── biz/          # 业务逻辑层
│       │   ├── dao/          # 数据访问层
│       │   ├── domain/       # 实体类
│       │   ├── util/         # 工具类
│       │   └── view/         # 视图层
│       └── resources/
│           ├── db.sql        # 数据库初始化脚本
│           └── sql.properties # 数据库连接配置
├── pom.xml                   # Maven 依赖配置
└── README.md                 # 项目说明文档
```

---

## 📦 引入 MySQL 驱动

项目使用 **Maven** 管理依赖，因此首先需要导入 MySQL 驱动。

在 `pom.xml` 中添加：

```xml
<!-- mysql驱动 -->
<dependency>
    <groupId>mysql</groupId>
    <artifactId>mysql-connector-java</artifactId>
    <version>5.1.49</version>
</dependency>
```

> **注意**：本项目使用的是 MySQL 5.7，如果使用 MySQL 8.0 或其他版本，请根据实际情况更换驱动版本。

---

## 🗄️ 创建数据库

项目中已经提供了数据库脚本：

```
resources/db.sql
```

可以直接执行脚本创建数据库和数据表，也可以自行创建对应的数据表结构。

---

## ⚙️ 配置数据库连接信息

在 `resources` 目录下创建配置文件：

**sql.properties**

配置内容如下：

```properties
url=jdbc:mysql://localhost:3306/stuprj
username=root
password=123456
```

> **注意修改以下配置**：
> - **url**：修改为自己的数据库地址和数据库名称
> - **username**：修改为自己的数据库用户名
> - **password**：修改为自己的数据库密码

---

## 🔌 添加数据库连接工具类

接下来，在 `util` 包中创建数据库连接工具类。

该工具类负责：

1. 读取配置文件
2. 获取数据库连接
3. 管理连接池
4. 关闭资源

本项目采用：

**DBCP（Database Connection Pool）**

技术实现数据库连接池。

---

## 🔄 修改项目结构

### domain 包

实体类不需要修改。

因为数据库中的表结构与之前文件中的数据结构保持一致，所以：

```
domain 包保持不变
```

### dao 包

这一部分改动最大。

原来的 `StudentDao` 是直接操作本地文件，现在需要改造为直接操作 MySQL 数据库。

下面以 `StudentDao` 为例，详细讲解 DAO 层的实现步骤和原理。

---

## 📚 StudentDao 实现详解

### 1. 类结构与单例模式

```java
public class StudentDao {
    private static StudentDao instance = null;
    private Connection connection = null;
    
    public StudentDao() throws SQLException {
        connection = ConnectionUtil.getConnection();
    }
    
    public static StudentDao getInstance() throws SQLException {
        if (instance == null) {
            instance = new StudentDao();
        }
        return instance;
    }
}
```

**设计原理**：

| 设计要点 | 说明 |
| :--- | :--- |
| **单例模式** | 整个应用只有一个 `StudentDao` 实例，避免重复创建对象和数据库连接 |
| **私有构造方法** | 防止外部直接 `new StudentDao()`，必须通过 `getInstance()` 获取 |
| **懒汉式加载** | 第一次调用时才创建实例，节省资源 |
| **静态实例变量** | 保证实例在类级别唯一 |

---

### 2. 增删改操作（INSERT / DELETE / UPDATE）

#### 2.1 添加学生 - `add()` 方法

```java
public int add(Student student) throws SQLException {
    String sql = "INSERT INTO student(s_no, s_name, s_age) VALUES(?, ?, ?)";
    PreparedStatement preparedStatement = connection.prepareStatement(sql);
    preparedStatement.setString(1, student.getSno());
    preparedStatement.setString(2, student.getName());
    preparedStatement.setString(3, String.valueOf(student.getSage()));
    return preparedStatement.executeUpdate();
}
```

#### 2.2 删除学生 - `delete()` 方法

```java
public int delete(String sno) throws SQLException {
    String sql = "DELETE FROM student WHERE s_no = ?";
    PreparedStatement preparedStatement = connection.prepareStatement(sql);
    preparedStatement.setString(1, sno);
    return preparedStatement.executeUpdate();
}
```

#### 2.3 更新学生 - `update()` 方法

```java
public int update(String sno, int sage, String name) throws SQLException {
    String sql = "UPDATE student SET s_age=?, s_name=? WHERE s_no=?";
    PreparedStatement preparedStatement = connection.prepareStatement(sql);
    preparedStatement.setString(1, String.valueOf(sage));
    preparedStatement.setString(2, name);
    preparedStatement.setString(3, sno);
    return preparedStatement.executeUpdate();
}
```

**增删改的共同特点**：

- 使用 `executeUpdate()` 方法执行
- 返回值类型：`int`（受影响的行数）
- 操作结果：成功返回 1，失败返回 0（或抛异常）

---

### 3. 查询操作（SELECT）

#### 3.1 根据学号查询单个学生 - `queryBySno()`

```java
public Student queryBySno(String sno) throws SQLException {
    String sql = "SELECT * FROM student WHERE s_no=?";
    try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
        preparedStatement.setString(1, sno);
        try (ResultSet rs = preparedStatement.executeQuery()) {
            if (rs.next()) {
                String name = rs.getString("s_name");
                String snoValue = rs.getString("s_no");
                int age = rs.getInt("s_age");
                return new Student(name, snoValue, age);
            }
        }
    }
    return null;
}
```

#### 3.2 查询所有学生 - `queryAll()`

```java
public List<Student> queryAll() throws SQLException {
    List<Student> result = new ArrayList<>();
    String sql = "SELECT * FROM student";
    try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
        try (ResultSet rs = preparedStatement.executeQuery()) {
            while (rs.next()) {
                String studentName = rs.getString("s_name");
                String studentNo = rs.getString("s_no");
                int studentAge = rs.getInt("s_age");
                result.add(new Student(studentName, studentNo, studentAge));
            }
        }
    }
    return result;
}
```

**查询操作的特点**：

- 使用 `executeQuery()` 方法执行
- 返回值类型：`Student` 或 `List<Student>`（实体对象或对象列表）
- 需要遍历 `ResultSet` 将数据库记录转换为 Java 对象

---

### 4. 🔑 核心原理：`executeUpdate()` vs `executeQuery()`

#### 为什么要区分两种执行方法？

| 维度 | `executeUpdate()` | `executeQuery()` |
| :--- | :--- | :--- |
| **适用 SQL** | INSERT / DELETE / UPDATE | SELECT |
| **返回值** | `int`（受影响行数） | `ResultSet`（查询结果集） |
| **数据流向** | Java → 数据库 | 数据库 → Java |
| **操作性质** | 写操作（修改数据） | 读操作（获取数据） |

#### 底层原理

**executeUpdate()**：
```
Java程序 → SQL语句 → MySQL执行 → 返回受影响行数
```
- 数据库执行后只返回一个数字，表示有多少行被修改
- 不需要返回具体数据，效率更高

**executeQuery()**：
```
Java程序 → SQL语句 → MySQL执行 → 返回结果集 → Java遍历解析
```
- 数据库执行后返回一个 `ResultSet` 对象
- `ResultSet` 是一个游标（Cursor），指向查询结果的当前行
- 需要调用 `rs.next()` 逐行遍历，`rs.getString()` 获取字段值
- 将每行数据转换为对应的 Java 对象（ORM 映射的简化版）

#### 资源管理

```java
// ✅ 推荐：使用 try-with-resources 自动关闭资源
try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
    try (ResultSet rs = preparedStatement.executeQuery()) {
        // 使用资源...
    } // ResultSet 自动关闭
} // PreparedStatement 自动关闭
```

**为什么必须关闭资源？**
- `PreparedStatement` 和 `ResultSet` 都占用数据库游标资源
- 如果不关闭，会导致数据库连接池耗尽
- `try-with-resources` 语法在 Java 7+ 支持，自动调用 `close()`

---

### 5. 预编译语句（PreparedStatement）

```java
// 使用占位符 ?
String sql = "INSERT INTO student(s_no, s_name, s_age) VALUES(?, ?, ?)";
PreparedStatement pstmt = connection.prepareStatement(sql);
pstmt.setString(1, student.getSno());  // 第1个占位符
pstmt.setString(2, student.getName()); // 第2个占位符
pstmt.setString(3, String.valueOf(student.getSage())); // 第3个占位符
```

**预编译的优势**：

| 优势 | 说明 |
| :--- | :--- |
| **防止 SQL 注入** | 占位符会自动转义特殊字符，避免恶意 SQL |
| **性能优化** | 相同 SQL 模板只需编译一次，重复执行效率更高 |
| **代码清晰** | 参数与 SQL 分离，可读性更好 |

**SQL 注入示例**（如果使用字符串拼接）：
```java
// ❌ 危险：可能被注入恶意SQL
String sql = "SELECT * FROM student WHERE s_no='" + sno + "'";
// 如果 sno = "1' OR '1'='1"，则变为：
// SELECT * FROM student WHERE s_no='1' OR '1'='1'
// 结果：查询出所有学生！
```

---

### 6. 其他 DAO 模块

掌握 `StudentDao` 后，其他模块的实现方式基本相同：

- **GradeDao**：成绩数据访问，操作 `grade` 表
- **CourseDao**：课程数据访问，操作 `course` 表

它们的结构都是：
1. 单例模式获取实例
2. 使用 `PreparedStatement` 执行 SQL
3. `executeUpdate()` 处理增删改
4. `executeQuery()` 处理查询，遍历 `ResultSet` 转换为对象

---

## 🏢 Biz 层实现详解

### 1. Biz 层的作用

**Biz（Business Logic Layer）** 是业务逻辑层，位于 View 层和 DAO 层之间，负责处理业务规则和数据验证。

```
View层（界面） → Biz层（业务逻辑） → DAO层（数据库操作）
```

**为什么需要 Biz 层？**

| 职责 | 说明 |
| :--- | :--- |
| **数据验证** | 在插入数据库前检查数据合法性（如学号是否重复） |
| **业务规则** | 实现业务逻辑（如删除学生时级联删除成绩） |
| **事务管理** | 保证多个操作的原子性（要么都成功，要么都失败） |
| **异常处理** | 将底层异常转换为业务异常，提供友好提示 |
| **解耦** | View 层不直接操作数据库，降低耦合度 |

---

### 2. StudentBiz 类结构

```java
public class StudentBiz {
    private StudentDao studentDao;
    private GradeDao gradeDao;
    private static StudentBiz instance = null;
    
    public StudentBiz() throws SQLException {
        studentDao = StudentDao.getInstance();
        gradeDao = GradeDao.getInstance();
    }
    
    public static synchronized StudentBiz getInstance() throws SQLException {
        if (instance == null) {
            instance = new StudentBiz();
        }
        return instance;
    }
}
```

**设计要点**：

| 要点 | 说明 |
| :--- | :--- |
| **依赖注入** | Biz 层持有 DAO 层对象，通过 `getInstance()` 获取 |
| **多 DAO 协作** | 一个 Biz 可以调用多个 DAO（如 StudentBiz 同时使用 StudentDao 和 GradeDao） |
| **线程安全** | `getInstance()` 添加 `synchronized` 关键字，保证线程安全 |

---

### 3. 业务方法实现

#### 3.1 添加学生 - `add()`

```java
public int add(Student student) throws MyException, SQLException {
    if (studentDao.queryBySno(student.getSno()) != null) {
        throw new MyException("该生已经在学生列表中");
    }
    return studentDao.add(student);
}
```

**业务逻辑**：
1. 先检查学号是否已存在
2. 如果存在，抛出业务异常 `MyException`
3. 如果不存在，调用 DAO 执行插入

#### 3.2 删除学生 - `delete()`

```java
public int delete(String sno) throws MyException, SQLException {
    if (studentDao.queryBySno(sno) == null) {
        throw new MyException("该生不在学生列表中");
    }
    gradeDao.deleteAll(sno);
    studentDao.delete(sno);
    return 1;
}
```

**业务逻辑**：
1. 先检查学生是否存在
2. 如果不存在，抛出业务异常
3. 如果存在，**级联删除**：先删除该学生的所有成绩，再删除学生记录
4. 返回成功

#### 3.3 查询学生 - `queryBySno()`

```java
public Student queryBySno(String sno) throws MyException, SQLException {
    Student student = studentDao.queryBySno(sno);
    if (student == null) {
        throw new MyException("该生不在学生列表中");
    }
    return student;
}
```

**业务逻辑**：
1. 调用 DAO 查询学生
2. 如果查询结果为 null，抛出业务异常
3. 如果存在，返回学生对象

#### 3.4 更新学生 - `update()`

```java
public int update(String sno, int sage, String name) throws MyException, SQLException {
    if (studentDao.queryBySno(sno) == null) {
        throw new MyException("该生不在学生列表中");
    }
    return studentDao.update(sno, sage, name);
}
```

**业务逻辑**：
1. 先检查学生是否存在
2. 如果不存在，抛出业务异常
3. 如果存在，调用 DAO 更新记录

---

### 4. 🔑 核心原理：事务管理

#### 什么是事务？

事务是一组数据库操作，要么全部成功，要么全部失败。

**ACID 特性**：

| 特性 | 说明 |
| :--- | :--- |
| **原子性（Atomicity）** | 事务中的操作不可分割，要么全部执行，要么全部不执行 |
| **一致性（Consistency）** | 事务执行前后，数据库的完整性约束不变 |
| **隔离性（Isolation）** | 多个事务并发执行时，彼此隔离，互不干扰 |
| **持久性（Durability）** | 事务提交后，对数据库的修改永久保存 |

#### 删除学生的事务流程

```java
public int delete(String sno) throws MyException, SQLException {
    ConnectionUtil.beginTransaction();  // 开启事务
    try {
        if (studentDao.queryBySno(sno) == null) {
            throw new MyException("该生不在学生列表中");
        }
        gradeDao.deleteAll(sno);         // 步骤1：删除成绩
        studentDao.delete(sno);          // 步骤2：删除学生
        ConnectionUtil.commit();         // 提交事务
        return 1;
    } catch (Exception e) {
        ConnectionUtil.rollback();       // 回滚事务
        throw e;
    }
}
```

**事务流程**：

```
开始事务 → 删除成绩 → 删除学生 → 提交事务（成功）
                          ↓
                    如果任何一步失败
                          ↓
                    回滚事务（恢复到事务开始前的状态）
```

#### 为什么需要事务？

考虑删除学生的场景：
- 如果先删除成绩成功，但删除学生失败
- 数据库中会存在"没有学生的成绩记录"，导致数据不一致
- 使用事务后，只要有一步失败，所有操作都会回滚

---

### 5. 🔑 核心原理：自定义业务异常

#### MyException 的作用

```java
public class MyException extends Exception {
    public MyException(String message) {
        super(message);
    }
}
```

**为什么使用自定义异常？**

| 目的 | 说明 |
| :--- | :--- |
| **区分异常类型** | 区分业务异常和技术异常（如 SQLException） |
| **友好提示** | 提供用户可理解的错误信息（如"该生已经在学生列表中"） |
| **统一处理** | View 层可以统一捕获 `MyException`，显示友好提示 |

#### 异常处理流程

```
DAO层抛出 SQLException
    ↓
Biz层捕获并判断是业务问题还是技术问题
    ↓
如果是业务问题 → 抛出 MyException（友好提示）
如果是技术问题 → 直接抛出 SQLException（记录日志）
    ↓
View层捕获 MyException，显示错误提示给用户
```

---

### 6. DAO 层 vs Biz 层

| 维度 | DAO 层 | Biz 层 |
| :--- | :--- | :--- |
| **职责** | 执行 SQL，操作数据库 | 业务逻辑处理，数据验证 |
| **数据验证** | 不做验证，直接执行 | 验证数据合法性 |
| **事务管理** | 不管理事务 | 管理事务的开启、提交、回滚 |
| **异常处理** | 抛出 SQLException | 转换为 MyException |
| **调用关系** | 被 Biz 层调用 | 调用 DAO 层 |
| **示例** | `studentDao.add(student)` | 先验证再调用 `studentDao.add()` |

---

### 7. 其他 Biz 模块

掌握 `StudentBiz` 后，其他模块的实现方式基本相同：

- **CourseBiz**：课程业务逻辑，处理课程的增删改查和验证
- **GradeBiz**：成绩业务逻辑，处理成绩的录入和查询

它们的结构都是：
1. 单例模式获取实例
2. 持有对应的 DAO 对象
3. 在方法中实现业务规则和数据验证
4. 调用 DAO 层执行数据库操作

---

## 🚀 快速开始

### 环境要求

- Java 8 或更高版本
- Maven 3.6+
- MySQL 5.7+

### 运行步骤

1. **创建数据库**：执行 `resources/db.sql` 脚本
2. **配置连接**：修改 `resources/sql.properties` 中的数据库连接信息
3. **编译项目**：`mvn clean compile`
4. **运行项目**：`mvn exec:java "-Dexec.mainClass=com.wyt.view.MainView"`

---

## 🔍 数据库连接测试

在运行项目之前，**强烈建议先测试数据库连接是否正常**。这一步非常重要，可以提前发现以下问题：
- 数据库名称写错了
- 用户名或密码写错了
- MySQL 服务未启动
- 防火墙阻止了连接

### 1. 创建测试类

在 `src/main/java/com/wyt/test/` 目录下创建 `DBConnectionTest.java` 文件：

```java
package com.wyt.test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnectionTest {

    public static void main(String[] args) {
        System.out.println("===== 数据库连接测试 =====");
        
        Properties properties = new Properties();
        
        try {
            // 步骤1：加载配置文件
            properties.load(DBConnectionTest.class.getClassLoader().getResourceAsStream("sql.properties"));
            
            // 步骤2：读取配置信息
            String driverClassName = properties.getProperty("driverClassName");
            String url = properties.getProperty("url");
            String username = properties.getProperty("username");
            String password = properties.getProperty("password");
            
            // 步骤3：打印配置信息（用于检查是否正确读取）
            System.out.println("配置信息:");
            System.out.println("  driverClassName: " + driverClassName);
            System.out.println("  url: " + url);
            System.out.println("  username: " + username);
            System.out.println("  password: " + (password != null && !password.isEmpty() ? "******" : "空"));
            System.out.println();
            
            // 步骤4：加载 JDBC 驱动
            Class.forName(driverClassName);
            System.out.println("✅ 驱动加载成功: " + driverClassName);
            
            // 步骤5：建立数据库连接
            Connection connection = DriverManager.getConnection(url, username, password);
            System.out.println("✅ 数据库连接成功!");
            System.out.println("  Connection对象: " + connection);
            System.out.println("  数据库名称: " + connection.getCatalog());
            System.out.println("  数据库版本: " + connection.getMetaData().getDatabaseProductVersion());
            
            // 步骤6：关闭连接
            connection.close();
            System.out.println("✅ 连接已关闭");
            System.out.println();
            System.out.println("===== 测试通过 =====");
            
        } catch (java.io.IOException e) {
            // 配置文件加载失败
            System.err.println("❌ 配置文件加载失败: " + e.getMessage());
            System.err.println("请检查 sql.properties 文件是否存在于 resources 目录下");
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            // JDBC 驱动加载失败
            System.err.println("❌ 驱动加载失败: " + e.getMessage());
            System.err.println("请检查 pom.xml 中是否添加了 MySQL 驱动依赖");
            e.printStackTrace();
        } catch (SQLException e) {
            // 数据库连接失败
            System.err.println("❌ 数据库连接失败: " + e.getMessage());
            System.err.println();
            System.err.println("========================================");
            System.err.println("可能的原因分析:");
            System.err.println("========================================");
            System.err.println("  1. 用户名或密码错误");
            System.err.println("     - 检查 sql.properties 中的 username 和 password");
            System.err.println("     - 默认值: username=root, password=123456");
            System.err.println();
            System.err.println("  2. 数据库不存在");
            System.err.println("     - URL 中的数据库名是: studentdb");
            System.err.println("     - 请执行: CREATE DATABASE studentdb;");
            System.err.println();
            System.err.println("  3. MySQL 服务未启动");
            System.err.println("     - Windows: net start mysql");
            System.err.println("     - Linux: systemctl start mysql");
            System.err.println();
            System.err.println("  4. 防火墙阻止了 3306 端口");
            System.err.println("     - 确保防火墙允许 3306 端口访问");
            System.err.println();
            System.err.println("  5. root 用户没有远程访问权限");
            System.err.println("     - 如果 MySQL 在 Docker 中运行，需要授权远程访问");
            System.err.println("     - 执行: GRANT ALL ON studentdb.* TO 'root'@'%' IDENTIFIED BY '你的密码';");
            System.err.println("     - 执行: FLUSH PRIVILEGES;");
            System.err.println();
            e.printStackTrace();
        }
    }
}
```

### 2. 测试代码逐行解析

| 步骤 | 代码 | 作用 |
| :--- | :--- | :--- |
| 1 | `properties.load(...)` | 从 `resources/sql.properties` 加载配置 |
| 2 | `properties.getProperty(...)` | 读取驱动类、URL、用户名、密码 |
| 3 | `System.out.println(...)` | 打印配置信息，方便检查是否正确 |
| 4 | `Class.forName(...)` | 加载 JDBC 驱动，注册到 DriverManager |
| 5 | `DriverManager.getConnection(...)` | 建立数据库连接 |
| 6 | `connection.close()` | 关闭连接，释放资源 |

### 3. 运行测试

```bash
# 先编译项目
mvn clean compile

# 运行测试类
mvn exec:java "-Dexec.mainClass=com.wyt.test.DBConnectionTest"
```

### 4. 测试结果解读

#### ✅ 连接成功

```
===== 数据库连接测试 =====
配置信息:
  driverClassName: com.mysql.jdbc.Driver
  url: jdbc:mysql://127.0.0.1:3306/studentdb?useSSL=false&characterEncoding=utf8&serverTimezone=Asia/Shanghai
  username: root
  password: ******

✅ 驱动加载成功: com.mysql.jdbc.Driver
✅ 数据库连接成功!
  Connection对象: com.mysql.jdbc.JDBC4Connection@12345678
  数据库名称: studentdb
  数据库版本: 5.7.44
✅ 连接已关闭

===== 测试通过 =====
```

#### ❌ 连接失败 - 密码错误

```
❌ 数据库连接失败: Access denied for user 'root'@'localhost' (using password: YES)

可能的原因分析:
  1. 用户名或密码错误
     - 检查 sql.properties 中的 username 和 password
```

**解决方法**：修改 `sql.properties` 中的 `password` 为正确的密码。

#### ❌ 连接失败 - 数据库不存在

```
❌ 数据库连接失败: Unknown database 'studentdb'

可能的原因分析:
  2. 数据库不存在
     - URL 中的数据库名是: studentdb
     - 请执行: CREATE DATABASE studentdb;
```

**解决方法**：在 MySQL 中执行 `CREATE DATABASE studentdb;`。

#### ❌ 连接失败 - 服务未启动

```
❌ 数据库连接失败: Connection refused

可能的原因分析:
  3. MySQL 服务未启动
     - Windows: net start mysql
```

**解决方法**：启动 MySQL 服务。

### 5. 为什么要先测试？

在运行完整项目之前测试数据库连接，可以避免以下麻烦：
- 避免运行主程序时出现难以定位的错误
- 提前发现配置问题，节省调试时间
- 确认 MySQL 环境正常，可以专注于业务逻辑开发

---

## ❓ 常见问题

### 1. Access denied for user 'root'@'xxx'

**错误信息**：
```
Access denied for user 'root'@'172.17.0.1' (using password: YES)
```

**原因**：root 用户没有远程访问权限，或密码错误。

**解决方法**：

在 MySQL 中执行以下命令：

```sql
-- 授予 root 用户从任意 IP 访问的权限
GRANT ALL ON studentdb.* TO 'root'@'%' IDENTIFIED BY '你的密码';

-- 刷新权限
FLUSH PRIVILEGES;
```

### 2. Unknown database 'studentdb'

**原因**：数据库 `studentdb` 不存在。

**解决方法**：

```sql
CREATE DATABASE studentdb DEFAULT CHARACTER SET utf8;
```

然后执行 `resources/db.sql` 创建数据表。

### 3. Connection refused

**原因**：MySQL 服务未启动，或端口被防火墙阻止。

**解决方法**：
- 启动 MySQL 服务：`net start mysql`（Windows）
- 检查防火墙是否允许 3306 端口

### 4. The server time zone value is unrecognized

**原因**：MySQL 时区配置问题。

**解决方法**：
确保 URL 中包含 `serverTimezone` 参数：
```properties
url=jdbc:mysql://127.0.0.1:3306/studentdb?useSSL=false&characterEncoding=utf8&serverTimezone=Asia/Shanghai
```

---

## 📝 许可证

本项目仅供学习使用。
