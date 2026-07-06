package com.itheima.ooptest4;

public class Test {
    public static void main(String[] args) {
        Dog d1 = new Dog();
        d1.setName("旺财");
        d1.setAge(3);
        d1.eat();
        System.out.println(d1.getName());
        System.out.println(d1.getAge());
    }

}
