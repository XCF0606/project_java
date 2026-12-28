package com.xcf.test;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;

public class Test3 {
    public static void main(String[] args) throws IOException {
        //写法二-----------Stream流

        //需求：将这个1-9-4-7-6-2-5，以升序进行排列
        //变成：1-2-4-5-6-7-9

        //1.读取数据
        FileReader fr = new FileReader("D:\\Server\\project_java\\myio\\myio\\a.txt");
        StringBuilder sb = new StringBuilder();
        int len;
        while ((len = fr.read()) != -1) {
            //现在输出的是字符类型，我还需要将所有字符变成字符串，从而进行切割并进行排序
            sb.append((char) len);
        }
        fr.close();
        //这里代表我已经拿到所有字符数据，并且都转换成字符串类型的了
        System.out.println(sb);

        //2.排序
        Integer[] array = Arrays.stream(sb.toString()
                        .split("-"))
                        .map(Integer::parseInt)
                        .sorted()
                        .toArray(Integer[]::new);


        //3.写入
        FileWriter fw = new FileWriter("D:\\Server\\project_java\\myio\\myio\\a.txt");
        String replace = Arrays.toString(array).replace(",", "-");
        String substring = replace.substring(1, replace.length() - 1);
        fw.write(substring);
        fw.close();


    }
}
