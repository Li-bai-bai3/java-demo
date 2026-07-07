package com.itheima.oopextends;

public class Teacher extends Person {
    String subject;

    public void teach() {
        System.out.println("教" + subject);
    }
}
