package com.xcf.mybytestream;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class ByteStreamDemo2 {
    public static void main(String[] args) throws IOException {
        /*
        void write(int b)	一次写一个字节数据
        void write(byte[] b)	一次写一个字节数组数据
        void write(byte[] b, int off, int len)	一次写一个字节数组的部分数据
         */

        FileOutputStream fos = new FileOutputStream("a.txt");
        //2.写出数据
        //fos.write(97);
        //fos.close();

        byte[] bytes = {97, 98, 99, 100};
        //fos.write(bytes); //abcd
        fos.write(bytes,1,2); //bc

    }
}
