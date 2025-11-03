package com.example.tax.service;

import com.example.tax.config.TaxArrearageColumnProperties;
import com.example.tax.dto.DimensionDetailResponse;
import com.example.tax.dto.ItemStatistic;
import com.example.tax.dto.OverviewResponse;
import com.example.tax.dto.StatusStatistic;
import com.example.tax.dto.TaxpayerDetail;
import com.example.tax.mapper.TaxArrearageMapper;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

@Service
public class TaxArrearageService {

    private static final BigDecimal ONE_MILLION = new BigDecimal("1000000");

    private final TaxArrearageMapper mapper;
    private final TaxArrearageColumnProperties columns;

    public TaxArrearageService(TaxArrearageMapper mapper, TaxArrearageColumnProperties columns) {
        this.mapper = mapper;
        this.columns = columns;
    }

    public OverviewResponse getOverview() {
        BigDecimal totalAmount = defaultBigDecimal(mapper.sumArrearageAmount());
        Long taxpayerCount = defaultLong(mapper.countDistinctTaxpayers(columns.getName()));
        Long overMillionCount = defaultLong(mapper.countTaxpayersOverAmount(ONE_MILLION));
        List<StatusStatistic> statusStats = mapper.groupByStatus(columns.getStatus(), columns.getName());
        List<ItemStatistic> itemStats = mapper.groupByItem(columns.getItem(), columns.getName());

        return new OverviewResponse(totalAmount, taxpayerCount, overMillionCount, statusStats, itemStats);
    }

    public List<TaxpayerDetail> getTaxpayersOverMillion() {
        return mapper.findTaxpayersOverAmount(ONE_MILLION, columns.getName(), columns.getStatus(), columns.getItem());
    }

    public List<StatusStatistic> getStatusStatistics() {
        return mapper.groupByStatus(columns.getStatus(), columns.getName());
    }

    public List<ItemStatistic> getItemStatistics() {
        return mapper.groupByItem(columns.getItem(), columns.getName());
    }

    public DimensionDetailResponse getStatusDetails(String statusValue) {
        List<TaxpayerDetail> taxpayers = mapper.findTaxpayersByStatus(statusValue, columns.getStatus(), columns.getName(), columns.getItem());
        return new DimensionDetailResponse(sanitizeColumn(columns.getStatus()), statusValue, taxpayers);
    }

    public DimensionDetailResponse getItemDetails(String itemValue) {
        List<TaxpayerDetail> taxpayers = mapper.findTaxpayersByItem(itemValue, columns.getItem(), columns.getName(), columns.getStatus());
        return new DimensionDetailResponse(sanitizeColumn(columns.getItem()), itemValue, taxpayers);
    }

    private BigDecimal defaultBigDecimal(BigDecimal value) {
        return Objects.requireNonNullElse(value, BigDecimal.ZERO);
    }

    private Long defaultLong(Long value) {
        return Objects.requireNonNullElse(value, 0L);
    }

    private String sanitizeColumn(String column) {
        if (column == null) {
            return "";
        }
        return column.replace("`", "").trim();
    }
}
