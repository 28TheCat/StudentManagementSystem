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
            properties.load(DBConnectionTest.class.getClassLoader().getResourceAsStream("sql.properties"));
            
            String driverClassName = properties.getProperty("driverClassName");
            String url = properties.getProperty("url");
            String username = properties.getProperty("username");
            String password = properties.getProperty("password");
            
            System.out.println("配置信息:");
            System.out.println("  driverClassName: " + driverClassName);
            System.out.println("  url: " + url);
            System.out.println("  username: " + username);
            System.out.println("  password: " + (password != null && !password.isEmpty() ? "******" : "空"));
            System.out.println();
            
            Class.forName(driverClassName);
            System.out.println("✅ 驱动加载成功: " + driverClassName);
            
            Connection connection = DriverManager.getConnection(url, username, password);
            System.out.println("✅ 数据库连接成功!");
            System.out.println("  Connection对象: " + connection);
            System.out.println("  数据库名称: " + connection.getCatalog());
            System.out.println("  数据库版本: " + connection.getMetaData().getDatabaseProductVersion());
            
            connection.close();
            System.out.println("✅ 连接已关闭");
            System.out.println();
            System.out.println("===== 测试通过 =====");
            
        } catch (java.io.IOException e) {
            System.err.println("❌ 配置文件加载失败: " + e.getMessage());
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            System.err.println("❌ 驱动加载失败: " + e.getMessage());
            System.err.println("请检查pom.xml中是否添加了MySQL驱动依赖");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("❌ 数据库连接失败: " + e.getMessage());
            System.err.println();
            System.err.println("可能的原因:");
            System.err.println("  1. 用户名或密码错误");
            System.err.println("  2. 数据库不存在 (studentdb)");
            System.err.println("  3. MySQL服务未启动");
            System.err.println("  4. 防火墙阻止了3306端口");
            System.err.println("  5. root用户没有远程访问权限");
            System.err.println();
            System.err.println("解决方法:");
            System.err.println("  1. 修改 sql.properties 中的 username 和 password");
            System.err.println("  2. 确保数据库 studentdb 已创建");
            System.err.println("  3. 在MySQL中执行: GRANT ALL ON studentdb.* TO 'root'@'%' IDENTIFIED BY '你的密码';");
            System.err.println("  4. 执行: FLUSH PRIVILEGES;");
            e.printStackTrace();
        }
    }
}
