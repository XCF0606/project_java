package com.xcf.a01myfile;

import java.io.File;
import java.io.IOException;

public class FileDemo4 {
    public static void main(String[] args) throws IOException {
        /*
        public boolean createNewFile()      创建一个新的空的文件
        public boolean mkdir()              创建单级文件夹
        public boolean mkdirs()             创建多级文件夹
        public boolean delete()             删除文件、空文件夹
        */

        //1.createNewFile   创建一个新的空的文件
        //细节1：如果当前路径表示的文件是不存在的，则创建成功，方法返回true
        //      如果当前路径表示的文件是存在的，则创建失败，方法返回false
        //细节2：如果父级路径是不存在的，那么方法会有异常IOException
        //细节3：createNewFile方法创建的一定是文件，如果路径中不包含后缀名，则创建一个没有后缀的文件
        File f1 = new File("C:\\Users\\13191\\Documents\\Demo\\c");
        System.out.println(f1.createNewFile()); //true

        System.out.println("**************************");

        //2.mkdir   创建单级文件夹
        File f2 = new File("C:\\Users\\13191\\Documents\\Demo\\c");
        System.out.println(f2.mkdir()); //false 因为windows底层原理问题，上面已经创建了一个没有后缀的文件c

        System.out.println("**************************");
        //3.mkdirs   创建多级文件夹
        File f3 = new File("C:\\Users\\13191\\Documents\\Demo\\aaa\\ccc\\ddd");
        System.out.println(f3.mkdirs()); //true

    }
}
