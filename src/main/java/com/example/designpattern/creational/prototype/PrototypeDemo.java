package com.example.designpattern.creational.prototype;

import java.math.BigDecimal;
import java.util.List;

public class PrototypeDemo {
    public static void main(String[] args) {
        CampaignPlan springTemplate = new CampaignPlan(
                "Spring Sale",
                "all users",
                new BigDecimal("5000.00"),
                List.of("email", "app push")
        );

        CampaignPlan vipPlan = springTemplate.copy();
        vipPlan.retarget("vip users", new BigDecimal("1200.00"));
        vipPlan.addChannel("sms");

        System.out.println(springTemplate.audience() + " -> " + springTemplate.channels());
        System.out.println(vipPlan.audience() + " -> " + vipPlan.channels());
    }
}
