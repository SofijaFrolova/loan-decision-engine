package com.example.maximum_loan.services.impl;

import com.example.maximum_loan.config.LoanConfig;
import com.example.maximum_loan.model.LoanRequest;
import com.example.maximum_loan.model.LoanResponse;
import com.example.maximum_loan.model.Profile;
import com.example.maximum_loan.services.IApplicantRegisterService;
import com.example.maximum_loan.services.ILoanDecisionService;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;


@Service
public class LoanDecisionService implements ILoanDecisionService {

    private final IApplicantRegisterService applicantRegisterService;
    private final LoanConfig loanConfig;
    private final MessageSource messageSource;

    public LoanDecisionService(IApplicantRegisterService applicantRegisterService,
                               LoanConfig loanConfig, MessageSource messageSource) {
        this.applicantRegisterService = applicantRegisterService;
        this.loanConfig = loanConfig;
        this.messageSource = messageSource;
    }

    @Override
    public LoanResponse decide(LoanRequest request) {
        validateRequest(request);
        Profile profile = applicantRegisterService.getProfile(request.getPersonalCode());

        if (profile.isHasDebt()) {
            return new LoanResponse(false, BigDecimal.ZERO, 0);
        }

        BigDecimal maximumCalculatedAmount = calculateMaximumAmount(profile.getCreditModifier(), request.getLoanPeriodMonths());

        if (maximumCalculatedAmount.compareTo(loanConfig.getMinAmount()) >= 0
                && maximumCalculatedAmount.compareTo(loanConfig.getMaxAmount()) <= 0) {

            return new LoanResponse(true, maximumCalculatedAmount, request.getLoanPeriodMonths());
        }

//        If the calculated maximum amount is greater than the maximum allowed amount, return the maximum allowed amount.
        if (maximumCalculatedAmount.compareTo(loanConfig.getMaxAmount()) >= 0) {
            return new LoanResponse(true, loanConfig.getMaxAmount(), request.getLoanPeriodMonths());
        }

//        If the maximum calculated amount is less than the minimum amount, try to adapt the loan period for the requested amount.
        if (maximumCalculatedAmount.compareTo(loanConfig.getMinAmount()) < 0) {
            int calculatedPeriodWithRequestedAmount = calculateMinimumRequiredPeriod(request.getLoanAmount(), profile.getCreditModifier());

            if (calculatedPeriodWithRequestedAmount >= loanConfig.getMinPeriodMonths()
                && calculatedPeriodWithRequestedAmount <= loanConfig.getMaxPeriodMonths()) {

                return new LoanResponse(true, request.getLoanAmount(), calculatedPeriodWithRequestedAmount);
            }
        }

        return new LoanResponse(false, BigDecimal.ZERO, 0);
    }

    private BigDecimal calculateMaximumAmount(int creditModifier, int period) {
        return BigDecimal.valueOf(creditModifier)
                .multiply(BigDecimal.valueOf(period));
    }

    private int calculateMinimumRequiredPeriod(BigDecimal amount, int creditModifier) {
        return amount.divide(BigDecimal
                .valueOf(creditModifier), 0, RoundingMode.CEILING).intValue();
    }

    private void validateRequest(LoanRequest request) {
        if (request.getLoanAmount().compareTo(loanConfig.getMinAmount()) < 0
                || request.getLoanAmount().compareTo(loanConfig.getMaxAmount()) > 0) {

            throw new IllegalArgumentException(
                    messageSource.getMessage("loan.amount.min.max",
                            new Object[]{loanConfig.getMinAmount(), loanConfig.getMaxAmount()},
                            Locale.getDefault()));
        }

        if (request.getLoanPeriodMonths() < loanConfig.getMinPeriodMonths()
                || request.getLoanPeriodMonths() > loanConfig.getMaxPeriodMonths()) {

            throw new IllegalArgumentException(
                    messageSource.getMessage("loan.period.min.max",
                            new Object[]{loanConfig.getMinPeriodMonths(), loanConfig.getMaxPeriodMonths()},
                            Locale.getDefault()));
        }
    }
}