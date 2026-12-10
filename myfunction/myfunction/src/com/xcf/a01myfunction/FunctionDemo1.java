package com.xcf.a01myfunction;

import java.util.ArrayList;
import java.util.Collections;
import java.util.function.Function;

public class FunctionDemo1 {
    public static void main(String[] args) {
        /*
        方法引用（引用静态方法）
        格式
            类::方法名
        需求“
            集合中有以下数字，要求把他们都变成int类型
            "1","2","3","4","5"
         */
        //1.创建集合
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list, "1","2","3","4","5");

        ArrayList<Integer> list2 = new ArrayList<>();

        //2.传统方法
        for (String s : list) {
            int i = Integer.parseInt(s);
            list2.add(i);
        }
        System.out.println(list2);

        System.out.println("============使用lambda表达式============");

        //3.使用lambda表达式
        list.stream().map(new Function<String, Integer>() {
            @Override
            public Integer apply(String s) {
                int i = Integer.parseInt(s);
                return i;
            }
        }).forEach(s -> System.out.println(s));

        System.out.println("============使用方法引用============");
        list.stream().map(Integer::parseInt).forEach(s-> System.out.println(s));



    }
}
