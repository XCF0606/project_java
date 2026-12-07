package com.xcf.a03collectiontest;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class A02_StudentRollCallTest2 {
    public static void main(String[] args) {
        //需求：
        //班级里有N个学生
        //要求
        //男生：70%概率随机到男生
        //女生：30%概率随机到女生

        //1.我首先要干什么？
        //我要获取到男生（70%）、女生的概率（30%）
        //可以用集合中的数字代表概率 一共10个数字，男生代表1共有7个1
        //                                 女生代表0共有3个0‘

        ArrayList<Integer> list = new ArrayList<>();
        Collections.addAll(list, 1,1,1,1,1,1,1,0,0,0);
        //使用Random随机集合中的数字
        Random r = new Random();
        int index = r.nextInt(list.size());
        //获取到男生与女生的概率结果
        Integer number = list.get(index);

        //2.我获取到结果之后，创建男生与女生的集合，男生代表1的集合，女生代表0的集合
        ArrayList<String> boyList = new ArrayList<>();
        ArrayList<String> girlList = new ArrayList<>();
        //2.1添加男生与女生信息
        Collections.addAll(boyList, "韩立", "龙含", "南陇侯", "吕洛", "程天坤", "齐云霄", "李化元", "魏无涯", "至阳上人");
        Collections.addAll(girlList, "南宫婉", "紫灵", "宋玉", "梅凝", "南宫阙");

        //3.遍历集合，根据随机的概率 1：男生 0：女生随机获取集合中人员名字
        if (number == 1){
            //boyList
            int i = r.nextInt(boyList.size());
            String boyListName = boyList.get(i);
            System.out.println(boyListName);
        }else {
            //girlList
            int i = r.nextInt(girlList.size());
            String girlListName = girlList.get(i);
            System.out.println(girlListName);
        }
    }
}
