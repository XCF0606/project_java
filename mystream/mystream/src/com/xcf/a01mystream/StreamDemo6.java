package com.xcf.a01mystream;

import java.util.ArrayList;
import java.util.Collections;
import java.util.function.Consumer;

public class StreamDemo6 {
    public static void main(String[] args) {
        /*
        filter                      过滤
        limit                       获取前几个元素
        skip                        跳过前几个元素

        注意1：中间方法，返回新的Stream流，原来的Stream流只能使用一次，建议使用链式编程
        注意2：修改Stream流中的数据，不会影响原来集合或者数组中的数据
    */

        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list,"张无忌", "周芷若", "赵敏", "张强", "张三丰", "张翠山", "张良", "王二麻子", "谢广坤");

        //方式一：
        list.forEach(new Consumer<String>() {
            @Override
            public void accept(String s) {
                s.startsWith("张");
            }
        });
        System.out.println(list);
        System.out.println("======================");
        //方式二：改为lambda表达式
        list.stream().filter(name->name.startsWith("张")).forEach(name-> System.out.println(name));


        System.out.println("==========获取前几个元素============");
        // limit                       获取前几个元素
        //                  获取前3个元素，注意是3个，跟索引没有关系
        list.stream().limit(3).forEach(name-> System.out.println(name));

        System.out.println("==========跳过前几个元素============");
        //skip                        跳过前几个元素
        list.stream().skip(3).forEach(name-> System.out.println(name));

        System.out.println("==========获取中间指定的元素============");
        //张三丰
        //张翠山
        //张良
        //"张无忌", "周芷若", "赵敏", "张强", "张三丰", "张翠山", "张良", "王二麻子", "谢广坤"
        //标准写法
        list.stream()
                .limit(7)
                .skip(4)
                .forEach(name-> System.out.println(name));





    }
}
