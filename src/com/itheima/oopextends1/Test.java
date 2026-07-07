package com.itheima.oopextends1;

public class Test {
    public static void main(String[] args) {
        Android a=new Android();
        a.brand="HUAWEI";
        a.price=5000;
        System.out.println(a.brand+" "+a.price);
        a.call();
        a.sendMessage();
        a.nfc();

        IOS i=new IOS();
        i.brand="APPLE";
        i.price=6000;
        System.out.println(i.brand+" "+i.price);
        i.call();
        i.sendMessage();

        Laptop l=new Laptop();
        l.brand="DELL";
        l.price=7000;
        System.out.println(l.brand+" "+l.price);
        l.programming();

    }
}
