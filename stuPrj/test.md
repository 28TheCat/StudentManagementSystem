# 项目开发

## 一、项目概述

本项目是一个基于文件存储的教学管理系统，采用分层架构设计，实现学生、课程、成绩的管理功能。

## 二、技术栈

| 技术 | 版本 | 说明 |
| :--- | :--- | :--- |
| Java | 17 | 开发语言 |
| Maven | 4.0.0 | 项目管理工具 |
| 文件存储 | - | 数据持久化方式（序列化） |

## 三、项目结构

```
stuPrj/
├── src/main/java/com/wyt/
│   ├── biz/              # 业务逻辑层
│   │   ├── CourseBiz.java
│   │   ├── GradeBiz.java
│   │   └── StudentBiz.java
│   ├── dao/              # 数据访问层
│   │   ├── CourseDao.java
│   │   ├── GradeDao.java
│   │   └── StudentDao.java
│   ├── domain/           # 实体层
│   │   ├── Course.java
│   │   ├── Grade.java
│   │   └── Student.java
│   ├── exception/        # 异常处理
│   │   └── MyException.java
│   ├── util/             # 工具类
│   │   ├── DisPlayUtil.java
│   │   ├── OperationUtil.java
│   │   ├── PropertiesUtil.java
│   │   ├── SerializeUtil.java
│   │   └── TestDataGenerator.java
│   ├── view/             # 视图层
│   │   ├── CourseView.java
│   │   ├── GradeView.java
│   │   ├── MainView.java
│   │   └── StudentView.java
│   └── Main.java         # 入口类（示例）
├── src/main/resources/
│   ├── data/             # 数据文件存储目录
│   ├── sql/              # SQL脚本（预留）
│   └── filepath.properties  # 文件路径配置
└── pom.xml               # Maven配置文件
```

## 四、分层职责

### 📦 Domain（实体层）

定义数据模型，包含学生、课程、成绩三个实体类：

- **Student**：学生信息（学号、姓名、年龄、性别、专业）
- **Course**：课程信息（课程号、课程名、学分、授课教师）
- **Grade**：成绩信息（学号、课程号、成绩）

### 📊 DAO（数据访问层）

负责数据的持久化操作，通过文件序列化实现：

- **CourseDao**：课程数据的增删改查
- **GradeDao**：成绩数据的增删改查
- **StudentDao**：学生数据的增删改查

### 🧠 Biz（业务逻辑层）

处理业务逻辑，进行数据校验：

- **CourseBiz**：课程业务逻辑
- **GradeBiz**：成绩业务逻辑
- **StudentBiz**：学生业务逻辑

### 👁️ View（视图层）

用户交互界面，控制台菜单操作：

- **MainView**：主菜单入口
- **StudentView**：学生管理菜单
- **CourseView**：课程管理菜单
- **GradeView**：成绩管理菜单

## 五、核心工具类

| 工具类 | 功能 |
| :--- | :--- |
| **SerializeUtil** | 对象序列化与反序列化，实现文件读写 |
| **PropertiesUtil** | 读取配置文件 |
| **DisPlayUtil** | 格式化输出显示 |
| **OperationUtil** | 用户输入操作工具 |
| **TestDataGenerator** | 测试数据生成器 |

## 六、运行方式

### 编译项目

```bash
mvn clean compile
```

### 运行项目

```bash
mvn exec:java -Dexec.mainClass="com.wyt.view.MainView"
```

### 直接运行

在 IDE 中运行 `MainView.java` 的 `main` 方法。

## 七、功能模块

| 模块 | 功能 |
| :--- | :--- |
| 学生管理 | 添加、删除、修改、查询学生信息 |
| 课程管理 | 添加、删除、修改、查询课程信息 |
| 成绩管理 | 添加、删除、修改、查询学生成绩 |

## 八、数据存储

数据通过序列化方式存储在 `src/main/resources/data/` 目录下：

- `students.data`：学生数据
- `courses.data`：课程数据
- `grades.data`：成绩数据

首次运行时，系统会自动创建数据文件。
