package com.xcf;

public class ExceptionDemo3 {
    public static void main(String[] args) {
        /*
        自己处理（捕获异常）灵魂四问：
            灵魂二问：如果try中可能会遇到多个问题，怎么执行？
                    会写多个catch与之对应
                    细节：
                        如果我们要捕获多个异常，这些异常中如果存在父子关系的话，那么父类一定要写在下面
                           （因为异常的父类是 Exception 所有子类异常都可以抛给这个父类异常，导致下面的子类异常都无法运行）
                    了解性：
                        在JDK7之后，我们可以在catch中同事捕获多个异常，中间用|进行隔开
                        表示如果出现了A异常或者B异常的话，采取同一处理方案
         */
        int[] arr = {1, 2, 3, 4, 5};

        try{
            System.out.println(arr[10]);
            String s = null;
            System.out.println(s.equals("abc"));
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("索引越界");
        }catch (NullPointerException e){
            System.out.println("空指针异常");
        }

        System.out.println("看看我执行了吗");

    }
}
