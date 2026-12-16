package com.xcf.mybytestream2;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class ByteStreamDemo3 {
    public static void main(String[] args) throws IOException {
        //文件拷贝
        //1.创建对象
        FileInputStream fis = new FileInputStream("C:\\Users\\13191\\OneDrive\\图片\\steam背景\\yzrl.png");
        FileOutputStream fos = new FileOutputStream("yzrl.png");

        //2.拷贝
        //核心思想：边读边写
        int b;
        while ((b = fis.read()) != -1){
            fos.write(b);
        }

        //3.释放资源
        //规则：先开的最后关闭
        fos.close();
        fis.close();

    }
}
