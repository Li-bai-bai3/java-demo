package com.itheima.ooptest5;

public class Student {
    private String name;
    private int age;

    private int height;
    private int weight;
    //get and set
    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return this.name;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public int getAge() {
        return this.age;
    }
    public void setHeight(int height) {
        this.height = height;
    }
    public int getHeight() {
        return this.height;
    }
    public void setWeight(int weight) {
        this.weight = weight;
    }
    public int getWeight() {
        return this.weight;
    }
    public void study() {
        System.out.println(this.name+"正在学习");
    }
}
