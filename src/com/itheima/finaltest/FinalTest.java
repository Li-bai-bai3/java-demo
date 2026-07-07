package com.itheima.finaltest;

import com.itheima.finaltest.Student;


public class FinalTest {
    public static void main(String[] args) {
        final int NUMBER=10;
        //System.out.println(NUMBER);
        final Student  stu=new Student("zhangsan", 18);
        stu.setName("lisi");
        System.out.println(stu.getName());
        System.out.println(stu.getAge());


    }

}
