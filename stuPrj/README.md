# 三层架构说明

> 理解分层设计的核心思想，掌握各层职责与数据流向

---

## 🏗️ 架构分层

本项目采用经典的三层架构设计，包含以下四个层次：

| 层级 | 名称 | 职责 |
| :--- | :--- | :--- |
| 📦 **Domain** | 实体层 | 数据模型，与数据文件映射 |
| 📊 **DAO** | 数据访问层 | 操作本地文件数据 |
| 🧠 **Biz** | 业务逻辑层 | 业务处理与数据校验 |
| 👁️ **View** | 视图层 | 用户交互界面 |

---

## 📝 分层职责详解

### 📦 Domain（实体层）

domain 是最先创建的，由数据文件或数据库结构抽象而来，是整个系统中的基础的数据模型。

domain 层负责定义数据模型，与数据文件进行映射。

### 📊 DAO（数据访问层）

在实体类创建之后，我们创建 dao 层。

dao 层负责数据的持久化操作，主要实现对数据的增删改查（CRUD）。它直接与数据源（如文件或 MySQL）交互，但不涉及任何业务逻辑，只提供统一的数据访问接口，供上层调用。

### 🧠 Biz（业务逻辑层）

在完成 dao 层设计之后，系统进入解耦的核心阶段——biz 层（业务逻辑层）。

biz 层是整个系统的核心控制层（业务规则层），负责处理所有业务逻辑，而不直接操作数据存储。

**biz 层主要负责以下几个方面：**

- ✅ **数据校验**：确保用户输入的数据符合业务规则
- ✅ **业务逻辑处理**：根据业务需求，对数据进行处理和操作
- ✅ **异常处理**：在业务不合法时抛出异常，阻止非法操作
- ✅ **数据交互**：调用 dao 层的方法，对数据进行增删改查操作

> **关键点**：这一层并不直接与数据存储交互，而是通过 dao 层进行数据操作。

### 👁️ View（视图层）

在 view 层中，系统作为用户交互入口，负责与使用者进行直接交互。

view 层是系统的表现层（用户界面层），用于展示信息并接收用户输入，不参与任何业务逻辑处理。

**view 层主要职责：**

- 🖥️ 展示系统菜单与操作界面
- 📝 接收用户输入数据
- 🔗 调用 biz 层完成具体业务操作
- 📤 将处理结果反馈给用户
- ❌ 不包含任何业务判断逻辑

**📈 视图层的演进：**

```
控制台视图层（Console）
        ↓
前端页面（Web UI / 前端应用）
```

---

## 🔄 数据流向

```
┌─────────────────────────────────────────────────────────────┐
│                        用户操作                             │
└─────────────────────────────────────────────────────────────┘
                              ↓
┌─────────────────────────────────────────────────────────────┐
│   View 层（展示界面 / 接收输入 / 调用 biz）                   │
└─────────────────────────────────────────────────────────────┘
                              ↓
┌─────────────────────────────────────────────────────────────┐
│   Biz 层（业务处理 / 数据校验 / 调用 dao）                    │
└─────────────────────────────────────────────────────────────┘
                              ↓
┌─────────────────────────────────────────────────────────────┐
│   DAO 层（文件读写 / 数据库操作 / CRUD）                      │
└─────────────────────────────────────────────────────────────┘
                              ↓
┌─────────────────────────────────────────────────────────────┐
│   Domain 层（实体对象 / 数据模型）                            │
└─────────────────────────────────────────────────────────────┘
                              ↓
┌─────────────────────────────────────────────────────────────┐
│                    本地数据文件 / 数据库                     │
└─────────────────────────────────────────────────────────────┘
```

---

## ✨ 架构优势

| 优势 | 说明 |
| :--- | :--- |
| 🧩 **解耦** | 各层职责清晰，便于维护和扩展 |
| 🔄 **复用** | DAO 层可被多个 Biz 层复用 |
| 🧪 **测试** | Biz 层可独立进行单元测试 |
| 🔒 **安全** | 数据校验在 Biz 层统一处理 |
| 🔄 **可替换** | 数据源变更只需修改 DAO 层 |

---

## � 项目开发流程

我们先来看项目结构

### 项目结构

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
│   │   ├── students.data
│   │   ├── courses.data
│   │   └── grades.data
│   ├── sql/              # SQL脚本（预留）
│   └── filepath.properties  # 文件路径配置
└── pom.xml               # Maven配置文件
```

---

### 第一步：建立辅助代码

首先，我们需要建立资源文件夹和配置文件：

#### 1. 创建 `resources` 文件夹

```
src/main/resources/
```

#### 2. 创建 `filepath.properties` 配置文件

在 `resources` 文件夹下创建 `filepath.properties`，用来存放学生列表、课程列表和成绩列表的数据文件路径：

```properties
# 学生数据文件路径
student_filepath=src/main/resources/data/students.data
# 课程数据文件路径
course_filepath=src/main/resources/data/courses.data
# 成绩数据文件路径
grade_filepath=src/main/resources/data/grades.data
```

#### 3. 创建 `data` 目录

```
src/main/resources/data/
```

该目录用于存放实际的数据文件：
- `students.data`：学生列表数据（序列化文件）
- `courses.data`：课程列表数据（序列化文件）
- `grades.data`：成绩列表数据（序列化文件）

### 第二步：创建异常包

在 `exception` 包下创建 `MyException.java` 文件：

```java
/**
 * 自定义异常类
 * 用于处理业务逻辑中的异常情况
 */
public class MyException extends Exception {
    // 序列化版本号
    private static final long serialVersionUID = 1L;

    /**
     * 构造方法
     * @param description 异常描述信息
     */
    public MyException(String description) {
        super(description);
    }
}
```

### 第三步：创建工具包

#### 3.1 DisPlayUtil（显示工具类）

```java
/**
 * 显示工具类
 * 提供数据展示的通用方法
 */
public class DisPlayUtil {

    /**
     * 私有构造方法，防止实例化
     */
    private DisPlayUtil() {
    }

    /**
     * 显示操作结果统计信息
     * @param results 结果数组，results[0]为主表影响记录数，results[1]为级联表影响记录数
     * @param operation 操作类型（如"添加"、"删除"、"修改"）
     * @param tableName 表名
     */
    public static void display(int[] results, String operation, String tableName) {
        System.out.println("已" + operation + "了" + tableName + "中的" + results[0] + "条记录");
        if (results[1] > 0) {
            System.out.println("同时级联" + operation + "了成绩表中的" + results[1] + "条记录");
        }
    }

    /**
     * 显示对象列表
     * 如果列表为空，显示提示信息
     * @param objects 对象列表
     */
    public static void display(List<?> objects) {
        if (objects == null || objects.isEmpty()) {
            System.out.println("暂无数据");
            return;
        }
        for (Object object : objects) {
            System.out.println(object);
        }
    }

    /**
     * 显示单个对象
     * 如果对象为null，显示提示信息
     * @param object 对象
     */
    public static void display(Object object) {
        if (object == null) {
            System.out.println("暂无数据");
        } else {
            System.out.println(object.toString());
        }
    }
}
```

#### 3.2 PropertiesUtil（配置文件工具类）

```java
/**
 * 属性文件工具类
 * 用于读取配置文件中的配置信息
 */
public class PropertiesUtil {
    /** 配置文件名 */
    private static final String PROPERTIES_FILE = "filepath.properties";
    /** Properties对象，用于存储配置信息 */
    private static final Properties PROPERTIES = new Properties();

    /**
     * 私有构造方法，防止实例化
     */
    private PropertiesUtil() {
    }

    /**
     * 静态初始化块，加载配置文件
     */
    static {
        try (InputStream is = PropertiesUtil.class.getClassLoader().getResourceAsStream(PROPERTIES_FILE)) {
            if (is != null) {
                PROPERTIES.load(is);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 根据键获取配置值
     * @param key 配置键
     * @return 配置值
     */
    public static String getProperty(String key) {
        return PROPERTIES.getProperty(key);
    }
}
```

#### 3.3 SerializeUtil（序列化工具类）

```java
/**
 * 序列化工具类
 * 提供对象序列化和反序列化功能，用于数据持久化
 */
public class SerializeUtil {
    /** 序列化/反序列化的目标文件路径 */
    public static String filename;

    /**
     * 私有构造方法，防止实例化
     */
    private SerializeUtil() {
    }

    /**
     * 将对象序列化为文件
     * @param o 待序列化的对象
     * @throws Exception 序列化异常
     */
    public static void serialize(Object o) throws Exception {
        if (o != null) {
            FileOutputStream fos = new FileOutputStream(filename);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(o);
            oos.flush();
            oos.close();
        }
    }

    /**
     * 从文件反序列化对象
     * 如果文件为空或损坏，返回null
     * @return 反序列化后的对象，文件为空返回null
     * @throws IOException 文件操作异常
     * @throws ClassNotFoundException 类加载异常
     */
    public static Object deserialize() throws IOException, ClassNotFoundException {
        File file = new File(filename);
        if (file.length() == 0) {
            return null;
        }

        FileInputStream fis = new FileInputStream(filename);
        try {
            ObjectInputStream ois = new ObjectInputStream(fis);
            Object obj = ois.readObject();
            ois.close();
            return obj;
        } catch (EOFException e) {
            return null;
        } catch (Exception e) {
            throw e;
        }
    }
}
```

