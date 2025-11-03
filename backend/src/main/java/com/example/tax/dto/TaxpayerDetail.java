package com.example.tax.dto;

import java.math.BigDecimal;

public class TaxpayerDetail {
    private String taxpayerName;
    private String taxpayerStatus;
    private String taxItem;
    private BigDecimal taxAmount;

    public TaxpayerDetail() {
    }

    public TaxpayerDetail(String taxpayerName, String taxpayerStatus, String taxItem, BigDecimal taxAmount) {
        this.taxpayerName = taxpayerName;
        this.taxpayerStatus = taxpayerStatus;
        this.taxItem = taxItem;
        this.taxAmount = taxAmount;
    }

    public String getTaxpayerName() {
        return taxpayerName;
    }

    public void setTaxpayerName(String taxpayerName) {
        this.taxpayerName = taxpayerName;
    }

    public String getTaxpayerStatus() {
        return taxpayerStatus;
    }

    public void setTaxpayerStatus(String taxpayerStatus) {
        this.taxpayerStatus = taxpayerStatus;
    }

    public String getTaxItem() {
        return taxItem;
    }

    public void setTaxItem(String taxItem) {
        this.taxItem = taxItem;
    }

    public BigDecimal getTaxAmount() {
        return taxAmount;
    }

    public void setTaxAmount(BigDecimal taxAmount) {
        this.taxAmount = taxAmount;
    }
}
