package com.itheima.toolclasstest;

import java.util.stream.StreamSupport;

public class ArrayUtil {
    private ArrayUtil() {
    }
    public static void printArray(int[] array) {
        System.out.print("[");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i == array.length - 1) {
                System.out.print(array[i]+"]");
            }else{
                System.out.print(array[i]+",");

            }
        }

    }
    public static  double getAverage(int[] array) {
        int sum=0;
        for (int i = 0; i < array.length; i++) {
            sum+=array[i];
        }
        return sum*1.0 / array.length;}
}
