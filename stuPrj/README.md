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

#### 3.4 OperationUtil（操作工具类）

封装了用户操作相关方法，包括菜单显示、用户输入处理、数据验证等：

```java
/**
 * 操作工具类
 * 提供用户输入处理、菜单显示、数据验证等通用操作方法
 */
public class OperationUtil {
    /** 全局Scanner对象，用于接收用户输入 */
    private static final Scanner SCANNER = new Scanner(System.in);

    /**
     * 私有构造方法，防止实例化
     */
    private OperationUtil() {
    }

    /**
     * 显示主菜单
     */
    public static void showMainMenu() {
        System.out.println("========== 学生成绩管理系统 ==========");
        System.out.println("1. 学生管理");
        System.out.println("2. 课程管理");
        System.out.println("3. 成绩管理");
        System.out.println("4. 退出系统");
        System.out.println("=====================================");
        System.out.print("请输入操作编号：");
    }

    /**
     * 显示学生管理子菜单
     */
    public static void showStudentMenu() {
        System.out.println("========== 学生管理 ==========");
        System.out.println("1. 添加学生");
        System.out.println("2. 删除学生");
        System.out.println("3. 修改学生");
        System.out.println("4. 查询学生");
        System.out.println("5. 返回主菜单");
        System.out.println("==============================");
        System.out.print("请输入操作编号：");
    }

    /**
     * 获取用户输入的整数
     * @param prompt 提示信息
     * @return 用户输入的整数
     */
    public static int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!SCANNER.hasNextInt()) {
            System.out.println("输入无效，请输入整数！");
            SCANNER.next();
            System.out.print(prompt);
        }
        int result = SCANNER.nextInt();
        SCANNER.nextLine();
        return result;
    }

    /**
     * 获取用户输入的字符串
     * @param prompt 提示信息
     * @return 用户输入的字符串
     */
    public static String getStringInput(String prompt) {
        System.out.print(prompt);
        return SCANNER.nextLine().trim();
    }

    /**
     * 验证学号格式（6-10位数字）
     * @param sno 学号
     * @return 是否有效
     */
    public static boolean isValidSno(String sno) {
        return sno != null && sno.matches("\\d{6,10}");
    }

    /**
     * 验证课程号格式（以C开头，后跟3位数字）
     * @param cno 课程号
     * @return 是否有效
     */
    public static boolean isValidCno(String cno) {
        return cno != null && cno.matches("^C\\d{3}$");
    }

    /**
     * 验证姓名格式（2-10个汉字）
     * @param name 姓名
     * @return 是否有效
     */
    public static boolean isValidName(String name) {
        return name != null && name.matches("^[\\u4e00-\\u9fa5]{2,10}$");
    }

    /**
     * 验证年龄范围（15-50岁）
     * @param age 年龄
     * @return 是否有效
     */
    public static boolean isValidAge(int age) {
        return age >= 15 && age <= 50;
    }

    /**
     * 验证学分范围（1-10学分）
     * @param credit 学分
     * @return 是否有效
     */
    public static boolean isValidCredit(int credit) {
        return credit >= 1 && credit <= 10;
    }

    /**
     * 询问用户确认操作
     * @param message 确认信息
     * @return 用户是否确认（true表示确认）
     */
    public static boolean confirm(String message) {
        System.out.print(message + " (y/n)：");
        String input = SCANNER.nextLine().trim().toLowerCase();
        return input.equals("y") || input.equals("yes");
    }

    /**
     * 等待用户按回车键继续
     */
    public static void pressEnterToContinue() {
        System.out.println("按回车键继续...");
        try {
            System.in.read();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
```

---

### 第四步：创建分层代码

以 **Student（学生）** 为例，展示完整的三层架构代码结构。Course 和 Grade 的实现方式类似，请参照此教程自行完成。

#### 4.1 Domain 层（实体类）

创建 `Student.java` 实体类：

```java
/**
 * 学生实体类
 * 用于表示学生信息
 */
public class Student implements Serializable {
    private static final long serialVersionUID = 1L;

    /** 学生姓名 */
    private String name;
    /** 学号 */
    private String Sno;
    /** 学生年龄 */
    private int Sage;

    public Student(String name, String Sno, int Sage) {
        this.name = name;
        this.Sno = Sno;
        this.Sage = Sage;
    }

    // Getter 和 Setter 方法
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSno() { return Sno; }
    public void setSno(String sno) { Sno = sno; }
    public int getSage() { return Sage; }
    public void setSage(int Sage) { this.Sage = Sage; }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", Sno='" + Sno + '\'' +
                ", Sage=" + Sage +
                '}';
    }
}
```

#### 4.2 DAO 层（数据访问层）

创建 `StudentDao.java`，负责学生数据的持久化操作：

```java
/**
 * 学生数据访问对象
 * 负责学生数据的持久化操作
 */
public class StudentDao {
    private static List<Student> students;
    private static final String FILENAME = PropertiesUtil.getProperty("student_filepath");

    public StudentDao() throws IOException, ClassNotFoundException {
        if (students == null) {
            students = new ArrayList<>();
        }
        SerializeUtil.filename = FILENAME;
        loadStudents();
    }

    private void loadStudents() throws IOException, ClassNotFoundException {
        File file = new File(FILENAME);
        if (!file.exists()) {
            file.createNewFile();
            return;
        }
        Object obj = SerializeUtil.deserialize();
        if (obj != null && obj instanceof List) {
            students = (List<Student>) obj;
        }
    }

    public int add(Student student) throws IOException {
        if (student == null || queryBySno(student.getSno()) != null) {
            return 0;
        }
        students.add(student);
        return save() ? 1 : 0;
    }

    public int delete(String sno) throws IOException {
        Student student = queryBySno(sno);
        if (student == null) {
            return 0;
        }
        students.remove(student);
        return save() ? 1 : 0;
    }

    public int update(String sno, int sage, String name) throws IOException {
        Student studentOld = queryBySno(sno);
        if (studentOld == null) {
            return 0;
        }
        studentOld.setName(name);
        studentOld.setSage(sage);
        return save() ? 1 : 0;
    }

    public Student queryBySno(String sno) {
        if (sno == null || sno.isEmpty()) {
            return null;
        }
        for (Student student : students) {
            if (student.getSno().equals(sno)) {
                return student;
            }
        }
        return null;
    }

    public List<Student> queryAll() {
        return new ArrayList<>(students);
    }

    private boolean save() throws IOException {
        try {
            SerializeUtil.filename = FILENAME;
            SerializeUtil.serialize(students);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
```

#### 4.3 Biz 层（业务逻辑层）

创建 `StudentBiz.java`，负责业务逻辑处理和数据验证：

```java
/**
 * 学生业务逻辑类
 * 负责学生相关的业务处理，包括数据验证和事务管理
 */
public class StudentBiz {
    private StudentDao studentDao;
    private GradeDao gradeDao;

    public StudentBiz() throws ClassNotFoundException, IOException {
        studentDao = new StudentDao();
        gradeDao = new GradeDao();
    }

    public int add(Student student) throws MyException, IOException {
        if (studentDao.queryBySno(student.getSno()) != null) {
            throw new MyException("该生已经在学生列表中");
        }
        return studentDao.add(student);
    }

    public int delete(String sno) throws IOException, MyException {
        if (studentDao.queryBySno(sno) == null) {
            throw new MyException("该生不在学生列表中");
        }
        gradeDao.deleteAll(sno);
        studentDao.delete(sno);
        return 1;
    }

    public Student queryBySno(String sno) throws MyException {
        Student student = studentDao.queryBySno(sno);
        if (student == null) {
            throw new MyException("该生不在学生列表中");
        }
        return student;
    }

    public List<Student> queryAll() throws IOException, MyException {
        return studentDao.queryAll();
    }

    public int update(String sno, int sage, String name) throws MyException, IOException {
        if (studentDao.queryBySno(sno) == null) {
            throw new MyException("该生不在学生列表中");
        }
        return studentDao.update(sno, sage, name);
    }
}
```

#### 4.4 View 层（视图层）

创建 `StudentView.java`，负责界面展示和用户交互：

```java
/**
 * 学生视图类
 * 负责学生相关的界面展示和用户交互
 */
public class StudentView {
    private static StudentBiz studentBiz;

    static {
        try {
            studentBiz = new StudentBiz();
        } catch (Exception e) {
            throw new RuntimeException("初始化 StudentBiz 失败: " + e.getMessage(), e);
        }
    }

    public static void enterStudentView() throws MyException, IOException {
        while (true) {
            OperationUtil.showStudentMenu();
            int choice = OperationUtil.getIntInput("");
            switch (choice) {
                case 1: addStudentView(); break;
                case 2: deleteStudentView(); break;
                case 3: updateStudentView(); break;
                case 4: queryStudentView(); break;
                case 5: return;
                default: System.out.println("❌ 输入错误，请输入数字 1-5！");
            }
        }
    }

    private static void addStudentView() {
        String sno = getValidSno();
        String sname = getValidName();
        int sage = getValidAge();
        try {
            Student student = new Student(sname, sno, sage);
            int result = studentBiz.add(student);
            System.out.println("添加成功，影响了" + result + "条记录");
        } catch (MyException | IOException e) {
            System.out.println("❌ " + e.getMessage());
        }
        OperationUtil.pressEnterToContinue();
    }

    private static void deleteStudentView() {
        String sno = getValidSno();
        try {
            Student existingStudent = studentBiz.queryBySno(sno);
            System.out.println("确认删除以下学生？");
            DisPlayUtil.display(existingStudent);
            if (!OperationUtil.confirm("确定删除")) {
                System.out.println("已取消删除");
                OperationUtil.pressEnterToContinue();
                return;
            }
            int result = studentBiz.delete(sno);
            System.out.println("删除成功，影响了" + result + "条记录");
        } catch (MyException | IOException e) {
            System.out.println("❌ " + e.getMessage());
        }
        OperationUtil.pressEnterToContinue();
    }

    private static void queryStudentView() {
        System.out.println("请选择查询方式：");
        System.out.println("1. 按学号查询");
        System.out.println("2. 查询所有学生");
        int queryChoice = OperationUtil.getIntInput("请输入选择：");
        if (queryChoice == 1) {
            String sno = getValidSno();
            try {
                Student student = studentBiz.queryBySno(sno);
                DisPlayUtil.display(student);
            } catch (MyException e) {
                System.out.println("❌ " + e.getMessage());
            }
        } else if (queryChoice == 2) {
            try {
                DisPlayUtil.display(studentBiz.queryAll());
            } catch (MyException | IOException e) {
                System.out.println("❌ " + e.getMessage());
            }
        }
        OperationUtil.pressEnterToContinue();
    }

    private static String getValidSno() {
        String sno;
        do {
            sno = OperationUtil.getStringInput("请输入学生学号：");
            if (!OperationUtil.isValidSno(sno)) {
                System.out.println("❌ 学号格式错误，请输入6-10位数字！");
            }
        } while (!OperationUtil.isValidSno(sno));
        return sno;
    }

    private static String getValidName() {
        String name;
        do {
            name = OperationUtil.getStringInput("请输入学生姓名：");
            if (!OperationUtil.isValidName(name)) {
                System.out.println("❌ 姓名格式错误，请输入2-10个汉字！");
            }
        } while (!OperationUtil.isValidName(name));
        return name;
    }

    private static int getValidAge() {
        int age;
        do {
            age = OperationUtil.getIntInput("请输入学生年龄：");
            if (!OperationUtil.isValidAge(age)) {
                System.out.println("❌ 年龄范围错误，请输入15-50之间的整数！");
            }
        } while (!OperationUtil.isValidAge(age));
        return age;
    }
}
```

#### 4.5 MainView（主视图入口）

创建 `MainView.java`，作为系统主入口：

```java
/**
 * 主视图类
 * 作为学生成绩管理系统的主入口，提供系统主菜单和功能导航
 */
public class MainView {
    public static void main(String[] args) {
        while (true) {
            OperationUtil.showMainMenu();
            int choice = OperationUtil.getIntInput("");
            try {
                switch (choice) {
                    case 1: StudentView.enterStudentView(); break;
                    case 2: CourseView.enterCourseView(); break;
                    case 3: GradeView.enterGradeView(); break;
                    case 4: System.exit(0); break;
                    default: System.out.println("❌ 输入错误，请输入数字 1-4！");
                }
            } catch (MyException | IOException e) {
                System.out.println("❌ 系统异常：" + e.getMessage());
                OperationUtil.pressEnterToContinue();
            }
        }
    }
}
```

---

### ⚠️ 注意事项

#### 1. 级联操作

`Grade（成绩）` 表涉及级联操作，当删除学生或课程时，需要同时删除关联的成绩记录：

| 操作 | 级联行为 |
| :--- | :--- |
| 删除学生 | 删除该学生的所有成绩记录 |
| 删除课程 | 删除该课程的所有成绩记录 |

在 `StudentBiz` 和 `CourseBiz` 中，删除方法需要调用 `GradeDao.deleteAll()` 来实现级联删除。**注意操作顺序：先删关联数据，再删主数据**：

```java
// StudentBiz.delete() 中的级联删除
gradeDao.deleteAll(sno);  // 删除该学生的所有成绩
studentDao.delete(sno);   // 删除学生
```

#### 2. 数据一致性

- 成绩记录中的 `sno` 和 `cno` 需要与学生表、课程表对应
- 添加成绩前应验证学生和课程是否存在，确保数据完整性

#### 3. 数据验证

- `OperationUtil` 中定义了各种验证规则：
  - 学号：6-10位数字
  - 姓名：2-10个汉字
  - 年龄：15-50岁
  - 课程号：以 C 开头，后跟 3 位数字
  - 学分：1-10学分
- View 层调用验证方法确保输入数据合规
- Biz 层再次验证业务规则（如学号重复）

#### 4. 序列化操作

- 实体类必须实现 `Serializable` 接口
- `serialVersionUID` 保持一致，避免反序列化失败
- 空文件或损坏文件需要特殊处理（当前 `SerializeUtil` 已处理）

#### 5. 文件路径配置

- `filepath.properties` 中的路径使用相对路径，运行时需确保工作目录正确
- 首次运行时 `data` 目录可能不存在，需要手动创建或在代码中处理

#### 6. 项目运行

- 运行项目应执行 `MainView` 类作为入口
- 使用 Maven 编译：`mvn compile`
- 运行主类：`mvn exec:java -Dexec.mainClass="com.wyt.view.MainView"`

---

*💡 Course 和 Grade 的实现与 Student 类似，请参照以上教程自行完成*


