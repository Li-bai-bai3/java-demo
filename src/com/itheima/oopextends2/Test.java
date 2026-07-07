package com.itheima.oopextends2;

public class Test {
    public static void main(String[] args) {
       FirstPhone firstPhone = new FirstPhone();
       firstPhone.call();
       System.out.println("第一代手机");

       SecondPhone secondPhone = new SecondPhone();
       secondPhone.call();
       secondPhone.message();
       System.out.println("第二代手机");

       ThirdPhone thirdPhone = new ThirdPhone();
       thirdPhone.call();
       thirdPhone.message();
       thirdPhone.play();
       System.out.println("第三代手机");

    }
}
