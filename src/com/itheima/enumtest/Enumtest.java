package com.itheima.enumtest;

public class Enumtest {
    public static void main(String[] args) {
        //电商项目中订单的状态有6种
        OrderState o1 = OrderState.PAYMENT_PENDING;
        System.out.println(o1.getName());
        switch (o1) {
            case PAYMENT_PENDING -> System.out.println("待支付");
            case PAYMENT_SUCCESS -> System.out.println("支付成功");
            case SHIPPING_PENDING -> System.out.println("待发货");
            case SHIPPING_SUCCESS -> System.out.println("发货成功");
            case ORDER_SUCCESS -> System.out.println("订单成功");
            case ORDER_FAILURE -> System.out.println("订单失败");

        }
    }
}
