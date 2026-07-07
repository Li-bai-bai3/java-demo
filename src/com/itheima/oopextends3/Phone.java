package com.itheima.oopextends3;

public class Phone extends SmartDevice{
    @Override
    public double payment() {
        //先调用父类的payment方法
        double payment=super.payment();
        payment=payment*0.9;
        return payment;

    }
}
