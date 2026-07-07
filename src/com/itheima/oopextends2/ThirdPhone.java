package com.itheima.oopextends2;

public class ThirdPhone extends SecondPhone {

    public void game() {
        System.out.println("玩游戏");
    }
//方法重写
    @Override
    public void call() {
        System.out.println("开启视频");
        System.out.println("利用手机打电话");
    }
    public void play() {
        System.out.println("玩游戏");
    }
}
