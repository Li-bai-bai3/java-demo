package com.itheima.staticvariabletest1;

public class Test {
    public static void main(String[] args) {
        Student.teacherName = "王老师";//类名调用
        Student stu1 = new Student();
        stu1.name = "张三";
        stu1.age = 18;



        Student stu2 = new Student();
        stu2.name = "李四";
        stu2.age = 20;
        stu2.teacherName = "pei老师";
        System.out.println(stu1.name + " " + stu1.age + " " + stu1.teacherName);//如果放在前面打印，那么stu1.teacherName的值是王老师
        System.out.println(stu2.name + " " + stu2.age + " " + stu2.teacherName);
    }

}
