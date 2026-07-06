package com.itheima.ooptest1;

public class Test1 {
    public static void main(String[] args) {
        Dog d1 = new Dog();
        d1.name="旺财";
        d1.age=3;
        d1.color="yellow";
        d1.weight=10.5;
        System.out.println(d1.name);
        System.out.println(d1.age);
        System.out.println(d1.color);
        System.out.println(d1.weight);


        Dog d2 = new Dog();
        d2.name="发财";
        d2.age=4;
        d2.color="white";
        d2.weight=12.5;
        System.out.println(d2.name);
        System.out.println(d2.age);
        System.out.println(d2.color);
        System.out.println(d2.weight);
    }

}
