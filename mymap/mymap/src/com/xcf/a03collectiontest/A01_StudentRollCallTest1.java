package com.xcf.a03collectiontest;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class A01_StudentRollCallTest1 {
    public static void main(String[] args) {
        // 班级里有N个学生，实现随机点名器
        ArrayList<String> list = new ArrayList<>();
        // 添加学生元素
        Collections.addAll(list, "韩立", "王婵", "程天坤", "吕洛", "南宫婉", "宋玉", "紫灵", "风冰", "龙含");

        //我要干什么？
        //1.先创建随机对象
        Random r = new Random();
        //2.将集合长度传递给随机对象
        int i = r.nextInt(list.size());
        //3.打印对象
        String name = list.get(i);
        System.out.println(name);

        //方式2
        Collections.shuffle(list);
        String name2 = list.get(0);
        System.out.println(name2);


    }
}
