package com.itheima.ooptest7;

public class Test {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.setName("张三");
        s1.setAge(18);
        System.out.println(s1.getName() + " " + s1.getAge() );

        s1.study();
        s1.eat();
        s1.sleep();

        Student s2 = new Student("李四", 20);
        System.out.println(s2.getName() + " " + s2.getAge() );
        s2.study();
        s2.eat();
        s2.sleep();
}}
