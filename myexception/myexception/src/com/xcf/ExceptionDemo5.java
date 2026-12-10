package com.xcf;

public class ExceptionDemo5 {
    public static void main(String[] args) {
        /*
        throws：写在方法定义处，表示声明一个异常。告诉调用者，使用本方法可能会有哪些异常。
        throw ：写在方法内，结束方法。手动抛出异常对象，交给调用者。方法中下面的代码不再执行了。
         */

        //需求：
            //定义一个方法求数组的最大值

        int[] arr = null;

        int max = getMax(arr);
        System.out.println(max);

    }

                                        //因为是运行时异常也可以不写，这两个也可以写为RuntimeException因为他们都继承于RuntimeException
    public static int getMax(int[] arr) throws NullPointerException, ArrayIndexOutOfBoundsException{

        if (arr == null){
            throw new NullPointerException();
        }

        if (arr.length == 0){
            throw new ArrayIndexOutOfBoundsException();
        }

        //最大数
        int max = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max){
                max = arr[i];
            }
        }
        return max;
    }
}
