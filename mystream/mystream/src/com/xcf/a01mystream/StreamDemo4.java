package com.xcf.a01mystream;

import java.util.Arrays;

public class StreamDemo4 {
    public static void main(String[] args) {
        //数组        public static <T> Stream<T> stream(T[] array)     Arrays工具类中的静态方法

        int[] arr = {1, 2, 3, 4, 5};

        //使用Arrays使用Stream流
        Arrays.stream(arr).forEach(name-> System.out.println(name));

        //
    }
}
