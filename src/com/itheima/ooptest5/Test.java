package com.itheima.ooptest5;

public class Test {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.setName("张三");
        s1.setAge(18);
        s1.setHeight(183);
        s1.setWeight(60);
        s1.study();

       System.out.println(s1.getName() + " " + s1.getAge() + " " + s1.getHeight() + " " + s1.getWeight());
//大二期间，张三的体重增加了10kg
        //年龄每年增加1岁
        s1.setAge(s1.getAge() + 1);
        int newWeight1 = s1.getWeight() + 10;
        s1.setWeight(newWeight1);
        System.out.println(s1.getName() + " " + s1.getAge() + " " + s1.getHeight() + " " + s1.getWeight());

        //大三期间张三减肥成功，身高增加2cm，体重减少3kg
        s1.setAge(s1.getAge() + 1);
        s1.setHeight(s1.getHeight() + 2);
        s1.setWeight(s1.getWeight() - 3);
        System.out.println(s1.getName() + " " + s1.getAge() + " " + s1.getHeight() + " " + s1.getWeight());
    }
}
