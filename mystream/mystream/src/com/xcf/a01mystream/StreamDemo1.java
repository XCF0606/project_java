package com.xcf.a01mystream;

import java.util.ArrayList;

public class StreamDemo1 {
    public static void main(String[] args) {
        /*
        创建集合添加元素，完成以下需求：
        1.把所有以“张”开头的元素存储到新集合中
        2.把“张”开头的。长度为3的元素再存储到新集合中
        3.遍历打印最终结果
         */


        ArrayList<String> list = new ArrayList<>();
        list.add("韩立");
        list.add("南宫婉");
        list.add("宋玉");
        list.add("紫灵");
        list.add("南宫阙");

        //使用Stream流
        list.stream().filter(name->name.startsWith("南")).filter(name->name.length() == 3).forEach(name-> System.out.println(name));


        //传统写法，繁琐，麻烦
        //1.把所有以“张”开头的元素存储到新集合中
        ArrayList<String> list1 = new ArrayList<>();
        for (String name : list) {
            if (name.startsWith("南")){
                list1.add(name);
            }
        }

        //2.把“张”开头的。长度为3的元素再存储到新集合中
        ArrayList<String> list2 = new ArrayList<>();
        for (String name : list1) {
            if (name.length() == 3){
                list2.add(name);
            }
        }

        //3.遍历打印最终结果
        System.out.println(list2);



    }
}
