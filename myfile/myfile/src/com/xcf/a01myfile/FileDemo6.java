package com.xcf.a01myfile;

import java.io.File;

public class FileDemo6 {
    public static void main(String[] args) {
        /*
        public File[] listFiles()   获取当前路径下所有内容

         */

        File f1 = new File("C:\\Users\\13191\\Documents\\Demo");
        File[] files = f1.listFiles();
        for (File file : files) {
            System.out.println(file);
            /**
             * C:\Users\13191\Documents\Demo\aaa
             * C:\Users\13191\Documents\Demo\b.txt
             * C:\Users\13191\Documents\Demo\bbb
             * C:\Users\13191\Documents\Demo\c
             * 返回目录下所有文件与文件夹
             */
        }
    }
}
