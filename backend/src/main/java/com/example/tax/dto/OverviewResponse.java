package com.example.tax.dto;

import java.math.BigDecimal;
import java.util.List;

public class OverviewResponse {
    private BigDecimal totalArrearageAmount;
    private Long taxpayerCount;
    private Long overMillionCount;
    private List<StatusStatistic> statusStatistics;
    private List<ItemStatistic> itemStatistics;

    public OverviewResponse() {
    }

    public OverviewResponse(BigDecimal totalArrearageAmount,
                            Long taxpayerCount,
                            Long overMillionCount,
                            List<StatusStatistic> statusStatistics,
                            List<ItemStatistic> itemStatistics) {
        this.totalArrearageAmount = totalArrearageAmount;
        this.taxpayerCount = taxpayerCount;
        this.overMillionCount = overMillionCount;
        this.statusStatistics = statusStatistics;
        this.itemStatistics = itemStatistics;
    }

    public BigDecimal getTotalArrearageAmount() {
        return totalArrearageAmount;
    }

    public void setTotalArrearageAmount(BigDecimal totalArrearageAmount) {
        this.totalArrearageAmount = totalArrearageAmount;
    }

    public Long getTaxpayerCount() {
        return taxpayerCount;
    }

    public void setTaxpayerCount(Long taxpayerCount) {
        this.taxpayerCount = taxpayerCount;
    }

    public Long getOverMillionCount() {
        return overMillionCount;
    }

    public void setOverMillionCount(Long overMillionCount) {
        this.overMillionCount = overMillionCount;
    }

    public List<StatusStatistic> getStatusStatistics() {
        return statusStatistics;
    }

    public void setStatusStatistics(List<StatusStatistic> statusStatistics) {
        this.statusStatistics = statusStatistics;
    }

    public List<ItemStatistic> getItemStatistics() {
        return itemStatistics;
    }

    public void setItemStatistics(List<ItemStatistic> itemStatistics) {
        this.itemStatistics = itemStatistics;
    }
}
