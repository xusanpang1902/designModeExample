package com.example.designpattern.creational.prototype;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class CampaignPlan implements CampaignPrototype {
    private final String name;
    private String audience;
    private BigDecimal budget;
    private final List<String> channels;

    public CampaignPlan(String name, String audience, BigDecimal budget, List<String> channels) {
        this.name = Objects.requireNonNull(name, "name must not be null");
        this.audience = Objects.requireNonNull(audience, "audience must not be null");
        this.budget = Objects.requireNonNull(budget, "budget must not be null");
        this.channels = new ArrayList<>(Objects.requireNonNull(channels, "channels must not be null"));
    }

    private CampaignPlan(CampaignPlan source) {
        this(source.name, source.audience, source.budget, source.channels);
    }

    @Override
    public CampaignPlan copy() {
        return new CampaignPlan(this);
    }

    public String name() {
        return name;
    }

    public String audience() {
        return audience;
    }

    public BigDecimal budget() {
        return budget;
    }

    public List<String> channels() {
        return List.copyOf(channels);
    }

    public void retarget(String audience, BigDecimal budget) {
        this.audience = Objects.requireNonNull(audience, "audience must not be null");
        this.budget = Objects.requireNonNull(budget, "budget must not be null");
    }

    public void addChannel(String channel) {
        channels.add(Objects.requireNonNull(channel, "channel must not be null"));
    }
}
