package com.example.designpattern.creational.prototype;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;

class CampaignPlanTest {
    @Test
    void shouldCopyCampaignPlanWithoutSharingChannels() {
        CampaignPlan template = new CampaignPlan(
                "Spring Sale",
                "all users",
                new BigDecimal("5000.00"),
                List.of("email", "app push")
        );

        CampaignPlan copy = template.copy();
        copy.retarget("vip users", new BigDecimal("1200.00"));
        copy.addChannel("sms");

        assertNotSame(template, copy);
        assertEquals("all users", template.audience());
        assertEquals(List.of("email", "app push"), template.channels());
        assertEquals("vip users", copy.audience());
        assertEquals(List.of("email", "app push", "sms"), copy.channels());
    }
}
