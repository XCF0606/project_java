package com.xcf.mycharstream1;

import java.io.*;

public class CharStreamDemo3 {
    public static void main(String[] args) throws IOException {
        /*
        第二步：读取数据
        void write(int c)                          写出一个字符
        void write(String str)                     写出一个字符串
        void write(String str, int off, int len)   写出一个字符串的一部分
        void write(char[] cbuf)                    写出一个字符数组
        void write(char[] cbuf, int off, int len)  写出字符数组的一部分


    */
        //1.创建对象
        FileWriter fr = new FileWriter("D:\\Server\\project_java\\myio\\myio\\a.txt");
        //FileOutputStream fio = new FileOutputStream("D:\\Server\\project_java\\myio\\myio\\a.txt");

        // FileWriter 二者区别  FileOutputStream
        //FileOutputStream：一次只能写入一个字节，如果是多个的话，会出现乱码25105->
        //FileWriter：可以写入多个
        //2.写入资源

        //2.1字符形式
        //fr.write(25105);

        //2.2字符串形式
        //fr.write("李鑫真的好帅");

        //2.3 字符数组形式
        char[] chars = {'a', 'b', 'c', '我'};
        fr.write(chars);


        //3.释放资源
        fr.close();


    }

}
