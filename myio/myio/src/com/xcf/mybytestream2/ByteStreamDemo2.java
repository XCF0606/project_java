package com.xcf.mybytestream2;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ByteStreamDemo2 {
    public static void main(String[] args) throws IOException {
        /*
        循环读取
         */

        FileInputStream fis = new FileInputStream("a.txt");
        int b;
        /**
         * 细节：这里的b不可以去掉，如果直接写 fis.read() != -1
         *                              System.out.println(fis.read());
         *      会执行两次，也就是第一次直接就到b了
         *      read：表示读取数据，而且是读取一个数据就移动一次指针
         */
        while ((b = fis.read()) != -1){
            System.out.println((char)b);
        }
        fis.close();
    }
}
