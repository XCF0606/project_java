package com.xcf.a01mystream;

import java.util.ArrayList;
import java.util.Collections;
import java.util.function.Consumer;

public class StreamDemo2 {
    public static void main(String[] args) {
        /*
    单列集合    default Stream<E> stream()                         Collection中的默认方法
    双列集合    无                                                 无法直接使用stream流
    数组        public static <T> Stream<T> stream(T[] array)     Arrays工具类中的静态方法
    一堆零散数据  public static<T> Stream<T> of(T... values)        Stream接口中的静态方法
        */


        //1.单列集合    default Stream<E> stream()        Collection中的默认方法
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list, "南宫婉", "韩立");
        list.stream().forEach(name-> System.out.println(name));

        System.out.println("==================================");

        //其实forEach本质上是@FunctionalInterface（ctrl+B查看）
        list.stream().forEach(new Consumer<String>() {
            @Override
            public void accept(String s) {
                //s代表每一个元素
                System.out.println(s);
            }
        });

    }
}
