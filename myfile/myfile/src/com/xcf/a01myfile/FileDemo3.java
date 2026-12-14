package com.xcf.a01myfile;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class FileDemo3 {
    public static void main(String[] args) {
        /*
        public long length()                      返回文件的大小（字节数量）
        public String getAbsolutePath()           返回文件的绝对路径
        public String getPath()                   返回定义文件时使用的路径
        public String getName()                   返回文件的名称，带后缀
        public long lastModified()                返回文件的最后修改时间（时间毫秒值）
        */

        //1.length      返回文件的大小（字节数量）
        //细节1：这个方法只能获取文件的发小，单位是字节
        //如果单位我们想要M,G，可以不断的除以1024
        //细节2：这个方法无法获取文件夹的大小
        //如果我们要获取一个文件夹的大小，需要把这个文件夹里面所有的文件大小都累加起来
        File f1 = new File("C:\\Users\\13191\\Documents\\Demo\\b.txt");
        long length = f1.length();
        System.out.println(length); //12

        File f2 = new File("C:\\Users\\13191\\Documents\\Demo\\bbb");
        long length1 = f2.length();
        System.out.println(length1); //0

        System.out.println("=======================================");
        //2.getAbsolutePath     返回文件的绝对路径
        File f3 = new File("myfile//a.txt");
        System.out.println(f3.getAbsoluteFile()); //D:\Server\project_java\myfile\myfile\myfile\a.txt

        System.out.println("=======================================");

        //3.getPath     返回定义文件时使用的路径
        File f4 = new File("C:\\Users\\13191\\Documents\\Demo\\a.txt");
        System.out.println(f4.getPath()); //C:\Users\13191\Documents\Demo\a.txt

        System.out.println("=======================================");

        //4.getName     返回定义文件时使用的路径
        //a.txt
        // 文件的话：会返回文件名 + 后缀
        // 文件夹的话：会返回文件夹名字
        File f5 = new File("C:\\Users\\13191\\Documents\\Demo\\a.txt");
        System.out.println(f5.getName()); //a.txt

        File f6 = new File("C:\\Users\\13191\\Documents\\Demo\\bbb");
        System.out.println(f6.getName()); //bbb

        System.out.println("=======================================");
        //5.lastModified    返回文件的最后修改时间（时间毫秒值）
        File f7 = new File("C:\\Users\\13191\\Documents\\Demo\\bbb");
        System.out.println(f7.lastModified());  //1797257096184--可以用时间类进行转换

        // 1. 获取最后修改时间的毫秒值
        long time = f7.lastModified();
        // 2. 创建日期格式化对象（注意月份是大写MM，日期是dd）
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日");
        // 3. 将毫秒值转换为 Date 对象，再格式化为字符串
        String result = sdf.format(new Date(time));
        // 4. 打印输出
        System.out.println(result);


    }
}
