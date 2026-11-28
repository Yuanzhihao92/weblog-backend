package com.zhyuan.weblog.web.controller;

import java.time.LocalDate;
import java.util.Calendar;
import java.util.Date;

/**
 * @author: yzh
 * @url: www.zhyuan.com
 * @date: 2026/9/2 10:09
 * @description:
 **/
public class test {
    public static void main(String args[]){
//        Date today = new Date();
//        System.out.println("current time:"+today);
//        Calendar calendar = Calendar.getInstance();
//        calendar.setTime(today);
//        calendar.add(calendar.DATE,7);
//        Date sevenDaysLater = calendar.getTime();
//        System.out.println("later time:"+sevenDaysLater);

        LocalDate today = LocalDate.now();
        System.out.println("today : "+today);
        LocalDate sevenDaysLater = today.plusDays(7);
        System.out.println("later : "+ sevenDaysLater);


    }
}
