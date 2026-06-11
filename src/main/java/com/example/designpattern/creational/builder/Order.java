package com.example.designpattern.creational.builder;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class Order {
    private final String orderNo;
    private final String buyer;
    private final List<String> items;
    private final BigDecimal totalAmount;
    private final String remark;

    private Order(Builder builder) {
        this.orderNo = Objects.requireNonNull(builder.orderNo, "orderNo must not be null");
        this.buyer = Objects.requireNonNull(builder.buyer, "buyer must not be null");
        this.items = List.copyOf(builder.items);
        this.totalAmount = Objects.requireNonNull(builder.totalAmount, "totalAmount must not be null");
        this.remark = builder.remark;
    }

    public String orderNo() {
        return orderNo;
    }

    public String buyer() {
        return buyer;
    }

    public List<String> items() {
        return items;
    }

    public BigDecimal totalAmount() {
        return totalAmount;
    }

    public String remark() {
        return remark;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private String orderNo;
        private String buyer;
        private final List<String> items = new ArrayList<>();
        private BigDecimal totalAmount;
        private String remark = "";

        public Builder orderNo(String orderNo) {
            this.orderNo = orderNo;
            return this;
        }

        public Builder buyer(String buyer) {
            this.buyer = buyer;
            return this;
        }

        public Builder addItem(String item) {
            this.items.add(item);
            return this;
        }

        public Builder totalAmount(BigDecimal totalAmount) {
            this.totalAmount = totalAmount;
            return this;
        }

        public Builder remark(String remark) {
            this.remark = remark;
            return this;
        }

        public Order build() {
            if (items.isEmpty()) {
                throw new IllegalStateException("order must contain at least one item");
            }
            return new Order(this);
        }
    }
}
