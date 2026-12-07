package com.xcf.a01mystream;

import java.util.stream.Stream;

public class StreamDemo5 {
    public static void main(String[] args) {
        //一堆零散数据  public static<T> Stream<T> of(T... values)        Stream接口中的静态方法

        String[] arr = {"韩立", "南宫婉", "宋玉"};

        Stream.of(arr).forEach(name-> System.out.println(name));

        //Stream使用注意点：
        //使用引用数据类型输出是没有问题的，如果是基本数据类型的话，会直接视为一个整体，输出地址值
        int[] arr2 = {1, 2, 3, 4, 5};
        Stream.of(arr2).forEach(name-> System.out.println(name)); //[I@682a0b20
    }
}
