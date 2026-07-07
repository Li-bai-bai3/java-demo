package com.itheima.enumtest;

public enum OrderState {
    PAYMENT_PENDING("待支付"),
    PAYMENT_SUCCESS("支付成功"),
    SHIPPING_PENDING("待发货"),
    SHIPPING_SUCCESS("发货成功"),
    ORDER_SUCCESS("订单成功"),
    ORDER_FAILURE("订单失败");
    private String name;

    private OrderState(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }

}
