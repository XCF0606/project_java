package com.xcf.mybytestream;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class ByteStreamDemo3 {
    public static void main(String[] args) throws IOException {
        /*
        换行写：
            再次写出一个换行符就可以了
            windows：    \r\n
            linux：      \n
            Mac：        \r
         细节：
            在windows操作系统当中，Java对回车换行进行了优化
            虽然完整的是\r\n，但是我们写其中一个\r或者\n
            Java也可以实现换行，因为Java在底层会补全
          建议：
            不要省略，还是写全了

          续写：
            如果想要续写，打开续写开关即可
            开关位置：创建对象的第二个参数
            默认false：表示关闭续写，此时创建对象会清空文件
            手动传递true：表示打开续写，此时创建对象不会清空文件
         */

        //1.创建对象
        FileOutputStream fos = new FileOutputStream("a.txt", true);
        /**
         * 打开续写开关后，不会清空文件内容
         * lixinzuishuai
         * shizhendelixinzuishuai
         * shizhende
         */
        String str = "lixinzuishuai";
        byte[] arr = str.getBytes();
        fos.write(arr);

        //换行
        String str3 = "\r\n";
        byte[] arr3 = str3.getBytes();
        fos.write(arr3);

        String str2 = "shizhende";
        byte[] arr2 = str2.getBytes();
        fos.write(arr2);

        fos.close();

    }
}
