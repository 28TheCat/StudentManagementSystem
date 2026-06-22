# 学生管理系统

> 基于 Java + MySQL 的教学管理程序，支持学生、教师、管理员三种角色的完整教学业务管理。

## 📋 目录

- [项目简介](#项目简介)
- [技术栈](#技术栈)
- [功能模块](#功能模块)
  - [学生功能](#学生功能)
  - [教师功能](#教师功能)
  - [管理员功能](#管理员功能)
- [数据库设计](#数据库设计)
  - [数据表结构](#数据表结构)
- [项目架构](#项目架构)
- [快速开始](#快速开始)
- [核心业务流程](#核心业务流程)
- [建表SQL](#建表sql)
- [界面设计](#界面设计)
- [业务逻辑层设计](#业务逻辑层设计)
- [数据访问层设计](#数据访问层设计)
- [实体层设计](#实体层设计)
- [异常类设计](#异常类设计)
- [工具类设计](#工具类设计)

---

## 📖 项目简介

本系统是一个基于 Java + MySQL 的教学管理程序，采用经典的分层架构设计，实现了学生选课、教师开课、成绩管理等核心教学业务。系统支持三种角色登录：

- **学生**：选课、退选、查询成绩、个人资料管理
- **教师**：开课、录入成绩、查询学生和课程
- **管理员**：学生/教师/课程的注册与注销管理

---

## 🛠️ 技术栈

| 分类 | 技术 | 版本 |
| :--- | :--- | :--- |
| **语言** | Java | 8+ |
| **数据库** | MySQL | 8.x |
| **连接池** | Apache DBCP2 | 2.x |
| **日志** | Apache Commons Logging | 1.x |

---

## ✨ 功能模块

### 学生功能

| 功能 | 描述 |
| :--- | :--- |
| 登录 | 学号密码校验登录 |
| 选课 | 选择教师开设的课程 |
| 退选 | 取消已选课程 |
| 查询课程 | 查询所有开课课程/单门课程 |
| 查询成绩 | 查询本人单科/全部成绩 |
| 查询教师 | 查询开课教师信息 |
| 个人资料 | 查看/修改个人信息 |
| 修改密码 | 更新登录密码 |

### 教师功能

| 功能 | 描述 |
| :--- | :--- |
| 登录 | 工号密码校验登录 |
| 开课 | 开设新课程 |
| 成绩管理 | 录入/修改学生成绩 |
| 查询学生 | 查询选课学生信息 |
| 查询课程 | 查询所有课程/开课情况 |
| 查询成绩 | 查询单科成绩/全部成绩 |
| 个人资料 | 查看/修改个人信息 |
| 修改密码 | 更新登录密码 |

### 管理员功能

| 功能 | 描述 |
| :--- | :--- |
| 登录 | 管理员账号密码校验 |
| 学生管理 | 学生注册/注销 |
| 教师管理 | 教师注册/注销 |
| 课程管理 | 课程注册/注销/修改 |
| 查询功能 | 查询学生、教师、课程、成绩 |

---

## 🗄️ 数据库设计

### 数据表结构

#### 1. administrator（管理员表）

| 字段 | 类型 | 约束 | 说明 |
| :--- | :--- | :--- | :--- |
| `id` | varchar(50) | PRIMARY KEY | 管理员账号 |
| `password` | varchar(50) | NOT NULL | 密码，默认 `000000` |

#### 2. student（学生表）

| 字段 | 类型 | 约束 | 说明 |
| :--- | :--- | :--- | :--- |
| `s_no` | varchar(50) | PRIMARY KEY | 学号 |
| `s_name` | varchar(50) | NOT NULL | 姓名 |
| `s_sex` | varchar(10) | | 性别 |
| `s_password` | varchar(50) | NOT NULL | 密码，默认 `000000` |

#### 3. teacher（教师表）

| 字段 | 类型 | 约束 | 说明 |
| :--- | :--- | :--- | :--- |
| `t_no` | varchar(50) | PRIMARY KEY | 工号 |
| `t_name` | varchar(50) | NOT NULL | 姓名 |
| `t_age` | int | | 年龄 |
| `t_password` | varchar(50) | NOT NULL | 密码，默认 `000000` |

#### 4. course（课程表）

| 字段 | 类型 | 约束 | 说明 |
| :--- | :--- | :--- | :--- |
| `c_no` | varchar(50) | PRIMARY KEY | 课程号 |
| `c_name` | varchar(100) | NOT NULL | 课程名 |
| `c_credit` | int | | 学分 |

#### 5. open（开课表）

| 字段 | 类型 | 约束 | 说明 |
| :--- | :--- | :--- | :--- |
| `open_id` | int | PRIMARY KEY, AUTO_INCREMENT | 开课主键 |
| `t_no` | varchar(50) | FOREIGN KEY, NOT NULL | 教师工号 |
| `c_no` | varchar(50) | FOREIGN KEY, NOT NULL | 课程号 |
| `maxNumber` | int | DEFAULT 60 | 限选人数 |

#### 6. grade（成绩选课表）

| 字段 | 类型 | 约束 | 说明 |
| :--- | :--- | :--- | :--- |
| `grade_id` | int | PRIMARY KEY, AUTO_INCREMENT | 成绩主键 |
| `s_no` | varchar(50) | FOREIGN KEY, NOT NULL | 学号 |
| `open_id` | int | FOREIGN KEY, NOT NULL | 开课ID |
| `score` | int | DEFAULT 0 | 分数 |

**级联配置**：
- `student`、`teacher` 表：级联删除
- `course` 表：级联更新 + 级联删除

---

## 🏗️ 项目架构

```
stuPrj_REmysql
├── src/main/java/com/wyt
│   ├── biz           # 业务层 (业务逻辑处理)
│   │   ├── StudentBiz.java
│   │   ├── TeacherBiz.java
│   │   ├── CourseBiz.java
│   │   ├── OpenBiz.java
│   │   └── GradeBiz.java
│   ├── dao           # 数据访问层 (数据库CRUD)
│   │   ├── StudentDao.java
│   │   ├── TeacherDao.java
│   │   ├── CourseDao.java
│   │   ├── OpenDao.java
│   │   ├── GradeDao.java
│   │   └── AdministratorDao.java
│   ├── domain        # 实体层 (数据封装)
│   │   ├── Student.java
│   │   ├── Teacher.java
│   │   ├── Course.java
│   │   └── Grade.java
│   ├── exception     # 异常层 (自定义异常)
│   │   └── OperationFailureException.java
│   ├── util          # 工具层 (通用工具)
│   │   ├── ConnectionUtil.java
│   │   ├── DisPlayUtil.java
│   │   └── OperationUtil.java
│   └── view          # 视图层 (控制台交互)
│       ├── EntranceView.java
│       ├── StudentView.java
│       ├── TeacherView.java
│       └── AdministratorView.java
└── src/main/resources
    └── mysql_dbcp.properties
```

**分层职责**：

| 层级 | 职责 |
| :--- | :--- |
| **View** | 人机交互、菜单展示、输入输出 |
| **Biz** | 业务规则、参数校验、异常控制 |
| **DAO** | 纯SQL操作、数据库CRUD、单例模式 |
| **Domain** | 数据封装载体、表结构映射 |
| **Util** | 配置读取、输入校验、通用工具 |
| **Exception** | 统一业务异常处理 |

---

## 🚀 快速开始

### 环境要求

1. **JDK 8+** - Java开发环境
2. **MySQL 8.x** - 数据库服务

### 步骤

1. **创建数据库**
   ```sql
   CREATE DATABASE studentdb CHARACTER SET utf8mb4;
   ```

2. **导入建表SQL**
   - 执行下方 [建表SQL](#建表sql) 中的脚本
   - 初始化管理员账号：`admin` / `admin123`

3. **配置数据库连接**
   - 修改 `src/main/resources/mysql_dbcp.properties`
   - 设置数据库地址、端口、用户名、密码

4. **运行程序**
   - 执行 `EntranceView.main()`
   - 根据菜单提示选择角色登录

---

## 🔄 核心业务流程

```
程序启动 → 选择角色 → 登录校验 → 主菜单 → 功能操作 → 返回/退出
     ↓
  [学生/教师/管理员]
     ↓
  账号密码验证
     ↓
  进入对应角色主菜单
     ↓
  执行增删改查操作
     ↓
  级联操作前确认提示
     ↓
  执行数据库操作并返回结果
```

---

## 📝 建表SQL

```sql
SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- 管理员表
DROP TABLE IF EXISTS `administrator`;
CREATE TABLE `administrator` (
  `id` varchar(50) NOT NULL COMMENT '管理员账号',
  `password` varchar(50) NOT NULL DEFAULT '000000' COMMENT '密码',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 学生表
DROP TABLE IF EXISTS `student`;
CREATE TABLE `student` (
  `s_no` varchar(50) NOT NULL COMMENT '学号',
  `s_name` varchar(50) NOT NULL COMMENT '姓名',
  `s_sex` varchar(10) DEFAULT NULL COMMENT '性别',
  `s_password` varchar(50) NOT NULL DEFAULT '000000' COMMENT '密码',
  PRIMARY KEY (`s_no`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 教师表
DROP TABLE IF EXISTS `teacher`;
CREATE TABLE `teacher` (
  `t_no` varchar(50) NOT NULL COMMENT '工号',
  `t_name` varchar(50) NOT NULL COMMENT '姓名',
  `t_age` int DEFAULT NULL COMMENT '年龄',
  `t_password` varchar(50) NOT NULL DEFAULT '000000' COMMENT '密码',
  PRIMARY KEY (`t_no`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 课程表
DROP TABLE IF EXISTS `course`;
CREATE TABLE `course` (
  `c_no` varchar(50) NOT NULL COMMENT '课程号',
  `c_name` varchar(100) NOT NULL COMMENT '课程名',
  `c_credit` int DEFAULT NULL COMMENT '学分',
  PRIMARY KEY (`c_no`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 开课表(教师-课程多对多)
DROP TABLE IF EXISTS `open`;
CREATE TABLE `open` (
  `open_id` int AUTO_INCREMENT NOT NULL COMMENT '开课主键',
  `t_no` varchar(50) NOT NULL COMMENT '教师工号',
  `c_no` varchar(50) NOT NULL COMMENT '课程号',
  `maxNumber` int DEFAULT 60 COMMENT '限选人数',
  PRIMARY KEY (`open_id`),
  UNIQUE KEY `uk_t_c` (`t_no`,`c_no`),
  CONSTRAINT `fk_open_tno` FOREIGN KEY (`t_no`) REFERENCES `teacher`(`t_no`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_open_cno` FOREIGN KEY (`c_no`) REFERENCES `course`(`c_no`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 成绩选课表
DROP TABLE IF EXISTS `grade`;
CREATE TABLE `grade` (
  `grade_id` int AUTO_INCREMENT NOT NULL COMMENT '成绩主键',
  `s_no` varchar(50) NOT NULL COMMENT '学号',
  `open_id` int NOT NULL COMMENT '开课ID',
  `score` int DEFAULT 0 COMMENT '分数',
  PRIMARY KEY (`grade_id`),
  UNIQUE KEY `uk_s_open` (`s_no`,`open_id`),
  CONSTRAINT `fk_grade_sno` FOREIGN KEY (`s_no`) REFERENCES `student`(`s_no`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_grade_openid` FOREIGN KEY (`open_id`) REFERENCES `open`(`open_id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

SET FOREIGN_KEY_CHECKS = 1;

-- 初始化管理员账号
INSERT INTO `administrator`(`id`,`password`) VALUES ('admin','admin123');
```

---

## 🖥️ 界面设计

登录成功后，每个界面都显示：**账号名（角色名）**

### 初始界面

```
1. 学生登录
2. 教师登录
3. 管理员登录
4. 关闭
```

### 学生登录

```
请输入学号：
验证：用户输入的学号不能为空，验证通过后，请输入密码：
验证：用户输入的密码不能为空，验证通过后，调用下一层（biz层）的方法验证是否登录成功
```

### 教师登录

```
请输入工号：
验证：用户输入的工号不能为空，验证通过后，请输入密码：
验证：用户输入的密码不能为空，验证通过后，调用下一层（biz层）的方法验证是否登录成功
```

### 管理员登录

```
请输入管理员id：
验证：用户输入的管理员id不能为空，验证通过后，请输入密码：
验证：用户输入的密码不能为空，验证通过后，调用下一层（biz层）的方法验证是否登录成功
```

### 学生主界面

```
学生菜单（有子菜单的请选择子菜单）：
1. 选课
2. 退选
3. 显示个人资料
4. 修改个人资料
5. 查询课程：51-所有开课课程；52-开课课程；53-所有课程；54-课程
6. 查询成绩：61-本人单科成绩；62-本人所有科成绩
7. 查询教师：71-所有开课教师；72-开课教师；73-所有教师；74-教师
8. 修改密码
9. 登出
10. 关闭
```

### 教师主界面

```
教师菜单（有子菜单的请选择子菜单）：
1. 开课
2. 录入(修改)成绩
3. 修改密码
4. 查询学生
5. 查询课程
6. 查询成绩：61-单科单人成绩；62-单科所有人成绩
7. 查询教师
8. 显示个人资料
9. 修改个人资料
10. 登出
11. 关闭
```

### 管理员主界面

```
管理员菜单（有子菜单的请选择子菜单）：
1. 注册课程
2. 注销课程
3. 修改课程
4. 查询学生：41-所有学生；42-学生
5. 查询课程：51-所有开课课程；52-查询开课课程；53-查询所有课程；54-查询课程
6. 查询成绩：61-单人单科成绩；62-单人所有成绩；63-单科所有人成绩
7. 查询教师：71-所有开课教师；72-开课教师；73-所有教师；74-教师
8. 学生注册
9. 学生注销
10. 教师注册
11. 教师注销
12. 登出
13. 关闭
```

---

## 📊 业务逻辑层设计

业务按照**业务客体**（操作对象）进行分类，分为：学生业务、教师业务、课程业务、开课业务和选课（成绩）业务。

### 学生业务

| 方法 | 功能描述 | 业务规则 |
| :--- | :--- | :--- |
| `register(Student student)` | 注册学生 | 检查学号不存在 → 添加记录 |
| `login(String sno, String password)` | 登录验证 | 学号密码验证通过 → 登录成功 |
| `display(String sno)` | 显示个人资料 | 查询学生信息 → 显示详情 |
| `updateInfo(String sno, String sname, String ssex)` | 修改个人资料 | 学生存在 → 更新姓名和性别（不修改学号和密码） |
| `updatePassword(String sno, String newPassword)` | 修改密码 | 学生存在且新旧密码不同 → 更新密码 |
| `queryAllStudents()` | 查询所有学生 | 查询所有学生记录 |
| `queryStudentBySno(String sno)` | 查询学生 | 根据学号查询单个学生 |
| `unregister(String sno)` | 注销学生 | 删除学生记录（级联删除关联成绩） |

### 教师业务

| 方法 | 功能描述 | 业务规则 |
| :--- | :--- | :--- |
| `register(Teacher teacher)` | 注册教师 | 检查工号不存在 → 添加记录 |
| `login(String tno, String password)` | 登录验证 | 工号密码验证通过 → 登录成功 |
| `display(String tno)` | 显示个人资料 | 查询教师信息 → 显示详情 |
| `update(String tno, String tname, int tage)` | 修改个人资料 | 教师存在 → 更新姓名和年龄（不修改工号和密码） |
| `updatePassword(String tno, String newPassword)` | 修改密码 | 教师存在且新旧密码不同 → 更新密码 |
| `queryAll()` | 查询所有教师 | 查询所有教师记录 |
| `queryByTno(String tno)` | 查询教师 | 根据工号查询单个教师 |
| `delete(String tno)` | 注销教师 | 删除教师记录（级联删除关联开课） |

### 课程业务

| 方法 | 功能描述 | 业务规则 |
| :--- | :--- | :--- |
| `add(Course course)` | 注册课程 | 检查课程号不存在 → 添加记录 |
| `delete(String cno)` | 注销课程 | 删除课程记录（级联删除关联开课和成绩） |
| `update(String cno, String cname, int ccredit)` | 修改课程 | 课程存在 → 更新课程名和学分 |
| `queryByCno(String cno)` | 查询课程 | 根据课程号查询单个课程 |
| `queryAll()` | 查询所有课程 | 查询所有课程记录 |

### 开课业务

| 方法 | 功能描述 | 业务规则 |
| :--- | :--- | :--- |
| `open(String tno, String cno)` | 开设课程 | 教师未开设该课程 → 添加开课记录 |

### 选课（成绩）业务

| 方法 | 功能描述 | 业务规则 |
| :--- | :--- | :--- |
| `add(Grade grade)` | 选课 | 学生未选该课程 → 添加选课记录 |
| `delete(String sno, String cno)` | 退选 | 学生已选该课程 → 删除选课记录 |
| `update(String sno, String cno, int score)` | 录入/修改成绩 | 选课记录存在 → 更新成绩（0-100之间） |
| `queryBySnoAndCno(String sno, String cno)` | 查询单人单科成绩 | 根据学号和课程号查询成绩 |
| `queryBySno(String sno)` | 查询单人所有成绩 | 根据学号查询所有成绩 |
| `queryByCno(String cno)` | 查询单科所有人成绩 | 根据课程号查询所有学生成绩 |

---

## 🗂️ 数据访问层设计

DAO 层按照业务客体分为多个数据访问对象，每个方法保证**原子性**（职责单一）。

### StudentDao

| 方法 | 功能 | 参数 | 返回值 |
| :--- | :--- | :--- | :--- |
| `exist(String sno)` | 检查学生是否存在 | 学号 | boolean |
| `validate(String sno, String password)` | 验证学号密码 | 学号, 密码 | boolean |
| `add(Student student)` | 添加学生 | 学生对象 | int（影响行数） |
| `updateInfo(String sno, String sname, String ssex)` | 更新学生信息 | 学号, 姓名, 性别 | int（影响行数） |
| `updatePassword(String sno, String newPassword)` | 更新密码 | 学号, 新密码 | int（影响行数） |
| `queryAll()` | 查询所有学生 | 无 | List\<Student\> |
| `queryBySno(String sno)` | 根据学号查询 | 学号 | Student |
| `delete(String sno)` | 删除学生 | 学号 | int（影响行数） |

### TeacherDao

| 方法 | 功能 | 参数 | 返回值 |
| :--- | :--- | :--- | :--- |
| `exist(String tno)` | 检查教师是否存在 | 工号 | boolean |
| `validate(String tno, String password)` | 验证工号密码 | 工号, 密码 | boolean |
| `add(Teacher teacher)` | 添加教师 | 教师对象 | int（影响行数） |
| `update(String tno, String tname, int tage)` | 更新教师信息 | 工号, 姓名, 年龄 | int（影响行数） |
| `updatePassword(String tno, String newPassword)` | 更新密码 | 工号, 新密码 | int（影响行数） |
| `queryAll()` | 查询所有教师 | 无 | List\<Teacher\> |
| `queryByTno(String tno)` | 根据工号查询 | 工号 | Teacher |
| `delete(String tno)` | 删除教师 | 工号 | int（影响行数） |

### CourseDao

| 方法 | 功能 | 参数 | 返回值 |
| :--- | :--- | :--- | :--- |
| `exist(String cno)` | 检查课程是否存在 | 课程号 | boolean |
| `add(Course course)` | 添加课程 | 课程对象 | int（影响行数） |
| `update(String cno, String cname, int ccredit)` | 更新课程信息 | 课程号, 名称, 学分 | int（影响行数） |
| `queryAll()` | 查询所有课程 | 无 | List\<Course\> |
| `queryByCno(String cno)` | 根据课程号查询 | 课程号 | Course |
| `delete(String cno)` | 删除课程 | 课程号 | int（影响行数） |

### AdministratorDao

| 方法 | 功能 | 参数 | 返回值 |
| :--- | :--- | :--- | :--- |
| `validate(String id, String password)` | 验证管理员账号密码 | 账号, 密码 | boolean |
| `exist(String id)` | 检查管理员是否存在 | 账号 | boolean |

### OpenDao

| 方法 | 功能 | 参数 | 返回值 |
| :--- | :--- | :--- | :--- |
| `add(String tno, String cno)` | 添加开课记录 | 工号, 课程号 | int（影响行数） |
| `exist(String tno, String cno)` | 检查是否已开课 | 工号, 课程号 | boolean |
| `getOpenedCnos()` | 获取所有开课课程号 | 无 | List\<String\> |
| `getOpenedTnos()` | 获取所有开课教师工号 | 无 | List\<String\> |
| `getCnosByTno(String tno)` | 获取教师开设的课程号 | 工号 | List\<String\> |

### GradeDao

| 方法 | 功能 | 参数 | 返回值 |
| :--- | :--- | :--- | :--- |
| `exist(String sno, String cno)` | 检查是否已选课 | 学号, 课程号 | boolean |
| `add(Grade grade)` | 添加选课记录 | 成绩对象 | int（影响行数） |
| `delete(String sno, String cno)` | 删除选课记录 | 学号, 课程号 | int（影响行数） |
| `deleteAll(String sno)` | 删除学生所有成绩 | 学号 | int（影响行数） |
| `deleteByCno(String cno)` | 删除课程所有成绩 | 课程号 | int（影响行数） |
| `update(String sno, String cno, int score)` | 更新成绩 | 学号, 课程号, 分数 | int（影响行数） |
| `queryBySnoAndCno(String sno, String cno)` | 查询单人单科成绩 | 学号, 课程号 | Grade |
| `queryBySno(String sno)` | 查询学生所有成绩 | 学号 | List\<Grade\> |
| `queryByCno(String cno)` | 查询课程所有成绩 | 课程号 | List\<Grade\> |
| `queryAll()` | 查询所有成绩 | 无 | List\<Grade\> |

---

## 📦 实体层设计

### Student

| 字段 | 类型 | 说明 |
| :--- | :--- | :--- |
| `sno` | String | 学号 |
| `name` | String | 姓名 |
| `ssex` | String | 性别 |
| `spassword` | String | 密码 |

### Teacher

| 字段 | 类型 | 说明 |
| :--- | :--- | :--- |
| `tno` | String | 工号 |
| `tname` | String | 姓名 |
| `tage` | int | 年龄 |
| `tpassword` | String | 密码 |

### Course

| 字段 | 类型 | 说明 |
| :--- | :--- | :--- |
| `cno` | String | 课程号 |
| `cname` | String | 课程名 |
| `ccredit` | int | 学分 |

### Grade

| 字段 | 类型 | 说明 |
| :--- | :--- | :--- |
| `sno` | String | 学号 |
| `cno` | String | 课程号 |
| `score` | int | 分数 |

---

## ⚠️ 异常类设计

### OperationFailureException

自定义业务异常类，用于封装业务逻辑中的异常情况。

**设计要点**：
- 继承 `Exception` 类
- 提供带错误信息的构造方法
- 用于抛出业务规则校验失败的异常（如"学号已存在"、"登录失败"等）

---

## 🛠️ 工具类设计

### ConnectionUtil

**功能**：数据库连接管理

- 使用 DBCP2 连接池创建 DataSource
- 提供获取数据库连接的方法

### DisPlayUtil

**功能**：控制台显示工具

- 格式化输出实体对象信息
- 统一显示格式

### OperationUtil

**功能**：用户操作工具

- 获取用户输入（字符串、整数）
- 显示菜单
- 输入验证
- 按回车继续提示

---

本项目仅供学习参考使用。
