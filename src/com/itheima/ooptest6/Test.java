package com.itheima.ooptest6;

public class Test {


    public static void main(String[] args) {
        //无参
        Student s1 = new Student();
        s1.setName("张三");
        s1.setAge(18);
        s1.setGender("男");
        s1.setWeight(60.5);
        //构造的
        Student s2 = new Student("张三", 18, "男", 60.5);
        System.out.println(s2.getName() + " " + s2.getAge() + " " + s2.getGender() + " " + s2.getWeight());
    }
}
