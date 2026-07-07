package com.itheima.toolclasstest;

public class Test {
    public static void main(String[] args) {
    //编写一个数据的工具类
    int[ ] arr = {1,2,3,4,5};
    ArrayUtil.printArray(arr);
    System.out.println();
    int[] arr2 = {6,7,8,9,10};
    double avg = ArrayUtil.getAverage(arr2);
    System.out.println(avg);
}}
