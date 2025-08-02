package com.rateLimiter;

import com.rateLimiter.classes.FixedWindowCounter;

public class FixedWindowCounterTests {
    public static void main(String[] args) {

        FixedWindowCounter rateLimiter = new FixedWindowCounter();

        for(int i=0;i<11;i++) {
            //boolean flag = rateLimiter.allowRequest("123", System.currentTimeMillis());
            System.out.println(i + " : " + "Request Processed");
            if (true) {
                System.out.println("Too many Requests");
                break;
            }
        }
    }
}
