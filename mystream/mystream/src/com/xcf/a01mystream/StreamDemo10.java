package com.xcf.a01mystream;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamDemo10 {
    public static void main(String[] args) {
        /*
           collect(Collector collector)                  收集流中的数据，放到集合中 (List Set Map)

           */

        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list, "张无忌-男-15", "周芷若-女-14", "赵敏-女-13", "张强-男-20",
                "张三丰-男-100", "张翠山-男-40", "张良-男-35", "王二麻子-男-37", "谢广坤-男-41");

        //收集到List集合中
        //需求：
        //我要把所有男性收集起来
        List<String> collect = list.stream().filter(s -> "男".equals(s.split("-")[1])).collect(Collectors.toList());
        System.out.println(collect);

        //收集到Set集合中
        //需求：
        //我要把所有男性收集起来
        Set<String> collect1 = list.stream().filter(s -> "男".equals(s.split("-")[1])).collect(Collectors.toSet());
        System.out.println(collect1);
        //List和Set区别：list不管元素是否重复都会添加到新集合中，Set会删掉重复元素

        Map<String, Integer> collect2 = list.stream().filter(s -> "男".equals(s.split("-")[1]))
                //参数一：String-流里面的数据类型"张三丰-男-100" 参数二：我提取后的数据类型"张三丰"
                .collect(Collectors.toMap(new Function<String, String>() {
                    @Override
                    // 参数一：我提取后的数据类型"张三丰"   参数二：流里面的数据类型，因为我还要分割出来键
                    public String apply(String s) {
                        return s.split("-")[0];
                    }
                    //参数一：流里面的数据类型"张三丰-男-100"  参数二：我提取后的数据类型"100"
                }, new Function<String, Integer>() {
                    @Override
                    // 参数一：我提取后的数据类型"张三丰"   参数二：流里面的数据类型，因为我还要分割出来值
                    public Integer apply(String s) {
                        return Integer.parseInt(s.split("-")[2]);
                    }
                }));

        System.out.println(collect2);

        //改为lambda表达式
        Map<String, String> collect3 = list.stream()
                .filter(s -> "男".equals(s.split("-")[1]))
                .collect(Collectors.toMap(s -> s.split("-")[0], s -> s.split("-")[2]));
        System.out.println(collect3);
    }
}
