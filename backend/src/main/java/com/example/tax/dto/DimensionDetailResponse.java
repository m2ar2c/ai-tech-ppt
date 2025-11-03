package com.example.tax.dto;

import java.util.List;

public class DimensionDetailResponse {
    private String dimension;
    private String label;
    private List<TaxpayerDetail> taxpayers;

    public DimensionDetailResponse() {
    }

    public DimensionDetailResponse(String dimension, String label, List<TaxpayerDetail> taxpayers) {
        this.dimension = dimension;
        this.label = label;
        this.taxpayers = taxpayers;
    }

    public String getDimension() {
        return dimension;
    }

    public void setDimension(String dimension) {
        this.dimension = dimension;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public List<TaxpayerDetail> getTaxpayers() {
        return taxpayers;
    }

    public void setTaxpayers(List<TaxpayerDetail> taxpayers) {
        this.taxpayers = taxpayers;
    }
}
