package com.xcf.mybytestream;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class ByteStreamDemo1 {
    public static void main(String[] args) throws IOException {
        /**
         * 演示：字节输出流FileOutputStream
         * 实现需求：写出一段文字到本地文件中。（暂时不写中文）
         *
         * 实现步骤：
         *  创建对象
         *  写出数据
         *  释放资源
         *
         *  字节输出流的细节：
         *  1.创建字节输出流
         *      细节1：参数是字符串表示的路径或者是File对象都是可以的（因为底层是调用new file()）
         *      细节2：如果文件不存在会创建一个新的文件，但是要保证父级路径是存在的
         *      细节3：如果文件已经存在，则会清空文件
         *  2.写数据
         *      细节：write方法的参数是整数，但是实际上写到本地文件中的整数是在ASCII上对应的字符
         *  3.释放资源
         *      每次使用完流之后都要释放资源（如果不是放，则会一直占用进程）
         */

        //1.创建对象
        //写出 输出流 OutputStream
        //本地文件  File
        FileOutputStream fos = new FileOutputStream("D:\\Server\\project_java\\myioDemo\\myioDemo\\a.txt");
        //2.写出数据
        fos.write(97);
        //3.释放资源
        fos.close();
    }
}
