package com.example.tax.dto;

import java.math.BigDecimal;

public class StatusStatistic {
    private String status;
    private BigDecimal totalAmount;
    private Long taxpayerCount;

    public StatusStatistic() {
    }

    public StatusStatistic(String status, BigDecimal totalAmount, Long taxpayerCount) {
        this.status = status;
        this.totalAmount = totalAmount;
        this.taxpayerCount = taxpayerCount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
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
