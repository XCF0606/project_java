package com.xcf.test;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

public class Test2 {
    public static void main(String[] args) throws IOException {
        //需求：将这个1-9-4-7-6-2-5，以升序进行排列
        //变成：1-2-4-5-6-7-9

        //1.读取数据
        FileReader fr = new FileReader("D:\\Server\\project_java\\myio\\myio\\a.txt");
        StringBuilder sb = new StringBuilder();
        int len;
        while ((len = fr.read()) != -1){
            //现在输出的是字符类型，我还需要将所有字符变成字符串，从而进行切割并进行排序
            sb.append((char)len);
        }
        fr.close();
        //这里代表我已经拿到所有字符数据，并且都转换成字符串类型的了
        System.out.println(sb);

        //2.排序
        //进行切割，拿出每一个数字
        String str = sb.toString();
        //切割完成后，会返回一个字符串类型的数组
        //我如果想要排序，还得转换成整数类型
        String[] split = str.split("-");
        //将切割后的字符放到集合中
        ArrayList<Integer> list = new ArrayList<>();
        for (String s : split) {
            list.add(Integer.parseInt(s));
        }

        Collections.sort(list);
        System.out.println(list);

        //3.写出
        FileWriter fw = new FileWriter("D:\\Server\\project_java\\myio\\myio\\a.txt");
        //[1, 2, 4, 5, 6, 7, 9]当前list集合中是这样的，我需要1-2-4-5-6-7-9样的
        for (int i = 0; i < list.size(); i++) {
            //也就是最大索引的话
            if (i == list.size() - 1){
                //write 可以通过 + ""从而变成字符串
                fw.write(list.get(i) + "");
            }else {
                fw.write(list.get(i) + "-");
            }
        }

        fw.close();






    }
}
