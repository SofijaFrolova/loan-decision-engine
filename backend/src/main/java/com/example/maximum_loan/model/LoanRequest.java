package com.example.maximum_loan.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.Objects;

public class LoanRequest {

    @NotBlank(message = "{all.fields.required}")
    private String personalCode;

    @NotNull(message = "{all.fields.required}")
    private BigDecimal loanAmount;

    @NotNull(message = "{all.fields.required}")
    private Integer loanPeriodMonths;

    public LoanRequest() {}

    public LoanRequest(String personalCode, BigDecimal loanAmount, int loanPeriodMonths) {
        this.personalCode = personalCode;
        this.loanAmount = loanAmount;
        this.loanPeriodMonths = loanPeriodMonths;
    }

    public String getPersonalCode() {
        return personalCode;
    }

    public void setPersonalCode(String personalCode) {
        this.personalCode = personalCode;
    }

    public BigDecimal getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(BigDecimal loanAmount) {
        this.loanAmount = loanAmount;
    }

    public Integer getLoanPeriodMonths() {
        return loanPeriodMonths;
    }

    public void setLoanPeriodMonths(Integer loanPeriodMonths) {
        this.loanPeriodMonths = loanPeriodMonths;
    }

    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        if (!super.equals(object)) return false;
        LoanRequest that = (LoanRequest) object;
        return loanAmount == that.loanAmount && loanPeriodMonths == that.loanPeriodMonths && java.util.Objects.equals(personalCode, that.personalCode);
    }

    public int hashCode() {
        return Objects.hash(super.hashCode(), personalCode, loanAmount, loanPeriodMonths);
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "LoanRequest{" +
                "personalCode='" + personalCode + '\'' +
                ", loanAmount=" + loanAmount +
                ", loanPeriodMonths=" + loanPeriodMonths +
                '}';
    }
}
