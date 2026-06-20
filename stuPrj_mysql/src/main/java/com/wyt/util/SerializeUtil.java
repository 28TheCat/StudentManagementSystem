package com.wyt.util;

import java.io.*;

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