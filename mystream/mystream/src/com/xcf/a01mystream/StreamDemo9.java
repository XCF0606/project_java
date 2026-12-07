package com.xcf.a01mystream;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.Supplier;

public class StreamDemo9 {
    public static void main(String[] args) {
            /*
        void forEach(Consumer action)               遍历
        long count()                                统计
        toArray()                                   收集流中的数据，放到数组中
    */

        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list, "张无忌", "周芷若", "赵敏", "张强", "张三丰", "张翠山", "张良", "王二麻子", "谢广坤");

        //oid forEach(Consumer action)               遍历
        //方式一：
        list.stream().forEach(new Consumer<String>() {
            @Override
            public void accept(String s) {
                System.out.println(s);
            }
        });
        System.out.println("===============方式二===============");
        //方式二：
        list.stream().forEach(name -> System.out.println(name));


        System.out.println("===============统计===============");
        //long count()                                统计
        long count = list.stream().count();
        System.out.println(count);

        System.out.println("===============放到数组中===============");
        //toArray()                                   收集流中的数据，放到数组中
        //方式一：
        Object[] array = list.stream().toArray();
        System.out.println(Arrays.toString(array));


        System.out.println("===============方式二===============");
        //方式二：带形参
        //这里的 ? extends Object[] 指的就是数据类型
        //IntFunction----->是函数式接口（FunctionalInterface）
        //apply的形参：流中数据的个数，要跟数组的长度保持一致
        //apply的返回值：具体类型的数组
        //方法体：就是创建数组
        String[] array1 = list.stream().toArray(new IntFunction<String[]>() {
            @Override
            public String[] apply(int value) {
                return new String[value];
            }
        });
        System.out.println(Arrays.toString(array1));
        System.out.println("===============Stream表达式===============");
        String[] arr2 = list.stream().toArray(value -> new String[value]);
        System.out.println(Arrays.toString(arr2));


    }
}
