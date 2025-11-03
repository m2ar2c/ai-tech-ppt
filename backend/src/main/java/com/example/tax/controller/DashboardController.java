package com.example.tax.controller;

import com.example.tax.dto.DimensionDetailResponse;
import com.example.tax.dto.ItemStatistic;
import com.example.tax.dto.OverviewResponse;
import com.example.tax.dto.StatusStatistic;
import com.example.tax.dto.TaxpayerDetail;
import com.example.tax.service.TaxArrearageService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin
public class DashboardController {

    private final TaxArrearageService taxArrearageService;

    public DashboardController(TaxArrearageService taxArrearageService) {
        this.taxArrearageService = taxArrearageService;
    }

    @GetMapping("/overview")
    public OverviewResponse getOverview() {
        return taxArrearageService.getOverview();
    }

    @GetMapping("/over-million")
    public List<TaxpayerDetail> getTaxpayersOverMillion() {
        return taxArrearageService.getTaxpayersOverMillion();
    }

    @GetMapping("/status")
    public List<StatusStatistic> getStatusStatistics() {
        return taxArrearageService.getStatusStatistics();
    }

    @GetMapping("/items")
    public List<ItemStatistic> getItemStatistics() {
        return taxArrearageService.getItemStatistics();
    }

    @GetMapping("/status/{statusValue}")
    public DimensionDetailResponse getStatusDetail(@PathVariable("statusValue") String statusValue) {
        return taxArrearageService.getStatusDetails(statusValue);
    }

    @GetMapping("/items/{itemValue}")
    public DimensionDetailResponse getItemDetail(@PathVariable("itemValue") String itemValue) {
        return taxArrearageService.getItemDetails(itemValue);
    }
}
