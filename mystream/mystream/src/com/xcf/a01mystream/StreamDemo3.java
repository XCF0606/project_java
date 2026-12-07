package com.xcf.a01mystream;

import java.util.HashMap;

public class StreamDemo3 {
    public static void main(String[] args) {
        //双列集合    无          无法直接使用stream流
        //双列集合如果要用stream流，需要先转换成单列集合，使用keySet 或者 entrySet对象

        HashMap<String, Integer> hm = new HashMap<>();
        hm.put("韩立", 111);
        hm.put("南宫婉", 222);
        hm.put("吕洛", 333);
        hm.put("宋玉", 444);

        /*
        韩立=111
        南宫婉=222
        宋玉=444
        吕洛=333
        打印出来顺序不一样，因为这是HashMap根据hash输出
         */

        //方式一：使用keyset
        hm.keySet().stream().forEach(name-> System.out.println(name));

        System.out.println("===========================");

        //方法二：使用entrySet
        hm.entrySet().stream().forEach(name-> System.out.println(name));
        //


    }
}
