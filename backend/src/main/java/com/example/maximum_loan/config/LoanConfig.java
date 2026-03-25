package com.example.maximum_loan.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
@ConfigurationProperties(prefix = "loan")
public class LoanConfig {

    private BigDecimal minAmount;
    private BigDecimal maxAmount;
    private int minPeriodMonths;
    private int maxPeriodMonths;

    public BigDecimal getMinAmount() {
        return minAmount;
    }

    public void setMinAmount(BigDecimal minAmount) {
        this.minAmount = minAmount;
    }

    public BigDecimal getMaxAmount() {
        return maxAmount;
    }

    public void setMaxAmount(BigDecimal maxAmount) {
        this.maxAmount = maxAmount;
    }

    public int getMinPeriodMonths() {
        return minPeriodMonths;
    }

    public void setMinPeriodMonths(int minPeriodMonths) {
        this.minPeriodMonths = minPeriodMonths;
    }

    public int getMaxPeriodMonths() {
        return maxPeriodMonths;
    }

    public void setMaxPeriodMonths(int maxPeriodMonths) {
        this.maxPeriodMonths = maxPeriodMonths;
    }
}