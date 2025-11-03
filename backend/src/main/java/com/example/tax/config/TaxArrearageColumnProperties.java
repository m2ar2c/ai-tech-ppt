package com.example.tax.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.util.StringUtils;

@ConfigurationProperties(prefix = "tax-arrearage.columns")
public class TaxArrearageColumnProperties {

    public static final String AMOUNT_COLUMN = "`应补(退)税额`";

    private String name = "`纳税人名称`";
    private String status = "`纳税人状态`";
    private String item = "`征收项目`";

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (StringUtils.hasText(name)) {
            this.name = wrapWithBackticks(name);
        }
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (StringUtils.hasText(status)) {
            this.status = wrapWithBackticks(status);
        }
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        if (StringUtils.hasText(item)) {
            this.item = wrapWithBackticks(item);
        }
    }

    private String wrapWithBackticks(String column) {
        String trimmed = column.trim();
        if (trimmed.startsWith("`") && trimmed.endsWith("`")) {
            return trimmed;
        }
        return "`" + trimmed + "`";
    }
}
