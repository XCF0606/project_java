package com.xcf.mybytestream2;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class ByteStreamDemo4 {
    public static void main(String[] args) throws IOException {

        //开始时间
        long start = System.currentTimeMillis();
        //文件拷贝
        //1.创建对象
        FileInputStream fis = new FileInputStream("C:\\Users\\13191\\OneDrive\\图片\\steam背景\\yzrl.png");
        FileOutputStream fos = new FileOutputStream("yzrl.png");

        //2.拷贝
        //核心思想：边读边写
        //因为byte是字节 所以1024 = 1b
        //                1024 * 1024 = 1kb
        //                1024 * 1024 * 5 = mb
        byte[] bytes = new byte[1024 * 1024 * 5];
        int len;
        while ((len = fis.read(bytes)) != -1) {
            fos.write(bytes, 0, len);
        }


        //3.释放资源
        //规则：先开的最后关闭
        fos.close();
        fis.close();

        long end = System.currentTimeMillis();
        System.out.println(end - start);

    }
}
