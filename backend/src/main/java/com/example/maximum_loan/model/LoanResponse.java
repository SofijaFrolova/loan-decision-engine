package com.example.maximum_loan.model;

import java.math.BigDecimal;
import java.util.Objects;

public class LoanResponse {
    private boolean isApproved;
    private BigDecimal maximumApprovedAmount;
    private Integer approvedPeriodMonths;

    public LoanResponse() {
    }

    public LoanResponse(boolean isApproved, BigDecimal maximumApprovedAmount, int approvedPeriodMonths) {
        this.isApproved = isApproved;
        this.maximumApprovedAmount = maximumApprovedAmount;
        this.approvedPeriodMonths = approvedPeriodMonths;
    }

    public boolean isApproved() {
        return isApproved;
    }

    public void setApproved(boolean approved) {
        isApproved = approved;
    }

    public BigDecimal getMaximumApprovedAmount() {
        return maximumApprovedAmount;
    }

    public void setMaximumApprovedAmount(BigDecimal maximumApprovedAmount) {
        this.maximumApprovedAmount = maximumApprovedAmount;
    }

    public Integer getApprovedPeriodMonths() {
        return approvedPeriodMonths;
    }

    public void setApprovedPeriodMonths(int approvedPeriodMonths) {
        this.approvedPeriodMonths = approvedPeriodMonths;
    }

    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        if (!super.equals(object)) return false;
        LoanResponse that = (LoanResponse) object;
        return isApproved == that.isApproved && maximumApprovedAmount == that.maximumApprovedAmount && approvedPeriodMonths == that.approvedPeriodMonths;
    }

    public int hashCode() {
        return Objects.hash(super.hashCode(), isApproved, maximumApprovedAmount, approvedPeriodMonths);
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "LoanResponse{" +
                "isApproved=" + isApproved +
                ", maximumApprovedAmount=" + maximumApprovedAmount +
                ", approvedPeriodMonths=" + approvedPeriodMonths +
                '}';
    }
}