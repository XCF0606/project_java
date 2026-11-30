package com.xcf.a02mymaptest;

import java.util.TreeMap;
import java.util.function.BiConsumer;

public class A05_TreeMapTest1 {
    public static void main(String[] args) {
        /*
        需求：
        字符串“ "acvghkjhgfduytrew"
        请统计字符串中每一个字符出现的次数，并按照以下格式输出
        a(...)b(...)c(...)...   出现次数由高到低
         */

        //统计思想：
        //1.以前：计数器思想，有一个就加一个，太浪费运行效率
        //2.现在：利用map集合进行统计

        //HashMap
        //TreeMap
        //如果题目中没有要求对结果进行排序，默认使用HashMap（效率高）
        //如果指定了排序，就用TreeMap

        //1.创建字符串
        String s = "aaaaaaaaaccvvuyttreew";


        TreeMap<Character, Integer> tmp = new TreeMap<>();
        //1.1我拿到字符串后要干什么?
        //我需要获取到每一个字符
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            //1.2拿到之后我要干什么？
            //我使用新的统计思想，放到map集合中，题目明确要求还要进行排序，所以这里我选择TreeMap
            //将遍历出来的字符放到集合中，放之前，还需要判断是否已经存在，
            //如果存在：我值直接+1即可
            //如果不存在，我需要添加新的字符并且统计
            //这里的s代表的是键
            if (tmp.containsKey(c)) {
                //存在
                //获取到值，这里要记住:get方法最后获取出来的value值，而不知建值
                int i1 = tmp.get(c);
                i1++;
                //再次添加
                tmp.put(c, i1);
            } else {
                //不存在
                //直接添加
                tmp.put(c, 1);
            }
        }

//        tmp.forEach(new BiConsumer<Character, Integer>() {
//            @Override
//            public void accept(Character character, Integer integer) {
//                // 遍历出这样的格式 a(...)b(...)c(...)...   出现次数由高到低
//                sb.append(character).append("(").append(integer).append(")");
//            }
//        });

        StringBuffer sb = new StringBuffer();
        //改造Lambda表达式
        // 遍历出这样的格式 a(...)b(...)c(...)...   出现次数由高到低
        tmp.forEach((Character character, Integer integer) -> sb.append(character).append("(").append(integer).append(")"));
        System.out.println(sb);


    }
}
