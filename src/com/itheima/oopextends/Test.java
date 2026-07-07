package com.itheima.oopextends;

public class Test {
    public static void main(String[] args) {
    Student s=new Student();
    s.name="lele";
        s.age=18;
        s.grade="高三";
        System.out.println(s.name+" "+s.age+" "+s.grade);
        s.eat();
        s.study();


        Teacher t=new Teacher();
        t.name="hehe";
        t.age=42;
        t.subject="数学";
        System.out.println(t.name+" "+t.subject);
        t.eat();
        t.teach();
}}
