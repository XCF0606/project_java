package com.xcf.a01mystream;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.function.Function;

public class StreamDemo8 {
    public static void main(String[] args) {
            /*
        map                         转换流中的数据类型

        注意1：中间方法，返回新的Stream流，原来的Stream流只能使用一次，建议使用链式编程
        注意2：修改Stream流中的数据，不会影响原来集合或者数组中的数据

    */
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list, "张无忌-15", "周芷若-14", "赵敏-13", "张强-20", "张三丰-100", "张翠山-40", "张良-35", "王二麻子-37");

        //1.这里的String是你原始的数据，也就是上面list的类型---String
        //2.Object是你要转换的数据类型，填写你需要转换的数据类型，下面的apply方法也要返回你转换后的数据类型

        //这是完整样子
        list.stream().map(new Function<String, Integer>() {
            @Override
            public Integer apply(String s) {
                //要切割的分界线
                //分割完后，会以"-"为界限，并且返回数组，例如：张无忌为索引0，15为索引1
                String[] split = s.split("-");
                int age = Integer.parseInt(split[1]);
                return age;
            }
        }).forEach(age-> System.out.println(age));

        System.out.println("===============优化后===============");
        //接下来是lambda表达式优化后
        list.stream()
                .map(s->Integer.parseInt(s.split("-")[1]))
                .forEach(age-> System.out.println(age));

    }
}
