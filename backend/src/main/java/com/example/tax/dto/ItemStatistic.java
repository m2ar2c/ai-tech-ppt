package com.example.tax.dto;

import java.math.BigDecimal;

public class ItemStatistic {
    private String item;
    private BigDecimal totalAmount;
    private Long taxpayerCount;

    public ItemStatistic() {
    }

    public ItemStatistic(String item, BigDecimal totalAmount, Long taxpayerCount) {
        this.item = item;
        this.totalAmount = totalAmount;
        this.taxpayerCount = taxpayerCount;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Long getTaxpayerCount() {
        return taxpayerCount;
    }

    public void setTaxpayerCount(Long taxpayerCount) {
        this.taxpayerCount = taxpayerCount;
    }
}
