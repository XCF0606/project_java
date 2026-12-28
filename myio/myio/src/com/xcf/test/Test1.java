package com.xcf.test;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Test1 {
    public static void main(String[] args) throws IOException {

        //需求：拷贝一个文件夹，考虑子文件夹

        //1.创建对象表示数据源
        File src = new File("D:\\Server\\project_java\\myio\\myio\\Hello");
        //2.创建对象表示目的地
        File dest = new File("D:\\Server\\project_java\\myio\\myio\\dest");

        //3.调用方法开始拷贝
        copydir(src, dest);

    }

    /**
     *
     * 作用：拷贝文件夹
     * @param src 数据源
     * @param dest 目的地
     */
    private static void copydir(File src, File dest) throws IOException {
        dest.mkdirs(); //如果没有就正常创建，如果存在，也不会报错
        //1.进入数据源--返回该目录下所有文件与文件夹
        File[] files = src.listFiles();
        //2.遍历数组
        for (File file : files) {
            if (file.isFile()){
                //3.判断文件，拷贝
                FileInputStream fis = new FileInputStream(file);
                FileOutputStream fos = new FileOutputStream(new File(dest, file.getName()));
                //3.1 拷贝方法，使用数组拷贝
                byte[] bytes = new byte[1024];
                int len;
                while ((len = fis.read(bytes)) != -1){
                    fos.write(bytes,0, len);
                }

                fos.close();
                fis.close();;

            }else {
                //判断文件夹，递归
                copydir(file, new File(dest, file.getName()));
            }
        }
    }
}
