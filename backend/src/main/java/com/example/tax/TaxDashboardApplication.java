package com.example.tax;

import com.example.tax.config.TaxArrearageColumnProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(TaxArrearageColumnProperties.class)
public class TaxDashboardApplication {

    public static void main(String[] args) {
        SpringApplication.run(TaxDashboardApplication.class, args);
    }
}
