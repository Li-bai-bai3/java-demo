package com.itheima.ooptest4;

public class Dog {
    private String name;
    private int age;
    public void setName(String value) {
        this.name = value;
    }
    public String getName() {
        return this.name;
    }
    public void setAge(int num) {
        if(num>=0&&num<=15){
            this.age = num;
        }else {
            System.out.println("年龄设置错误");
        }

    }
    public int getAge() {
        return this.age;
    }
    public void eat() {
        System.out.println("吃");
    }
}
