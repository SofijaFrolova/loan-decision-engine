package com.example.maximum_loan.service;

import com.example.maximum_loan.config.LoanConfig;
import com.example.maximum_loan.model.LoanRequest;
import com.example.maximum_loan.model.LoanResponse;
import com.example.maximum_loan.services.impl.ApplicantRegisterService;
import com.example.maximum_loan.services.impl.LoanDecisionService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.context.support.ResourceBundleMessageSource;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class LoanDecisionServiceTest {

    private LoanDecisionService decisionService;

    @BeforeEach
    void setup() {
        ApplicantRegisterService registerService = new ApplicantRegisterService();
        LoanConfig loanConfig = new LoanConfig();
        loanConfig.setMinAmount(new BigDecimal(2000));
        loanConfig.setMaxAmount(new  BigDecimal(10000));
        loanConfig.setMinPeriodMonths(12);
        loanConfig.setMaxPeriodMonths(60);

        ResourceBundleMessageSource messageSource = new ResourceBundleMessageSource();
        messageSource.setBasename("message");
        messageSource.setDefaultEncoding("UTF-8");

        decisionService = new LoanDecisionService(registerService, loanConfig, messageSource);
    }

    @Test
    @DisplayName("Do not approve any loan amount when person has debt")
    void testNoAmountApprovedDebtApplicant() {
        LoanRequest request = new LoanRequest();
        request.setPersonalCode("49002010965");
        request.setLoanAmount(new BigDecimal(2000));
        request.setLoanPeriodMonths(24);

        LoanResponse loanResponse = decisionService.decide(request);

        assertFalse(loanResponse.isApproved());
        assertEquals(0, loanResponse.getMaximumApprovedAmount().compareTo(BigDecimal.ZERO),
                "Expected approved amount 0, but was: ");
    }

    @Test
    @DisplayName("Do not approve any loan period when person has debt")
    void testNoPeriodApprovedDebtApplicant() {
        LoanRequest request = new LoanRequest();
        request.setPersonalCode("49002010965");
        request.setLoanAmount(BigDecimal.valueOf(2000));
        request.setLoanPeriodMonths(24);

        LoanResponse loanResponse = decisionService.decide(request);

        assertFalse(loanResponse.isApproved());
        assertEquals(0, loanResponse.getApprovedPeriodMonths(),
                "Expected approved period 0, but was: ");
    }

    @Test
    @DisplayName("Return lower approved amount when requested amount is too high")
    void testLowerAmountReturned() {
        LoanRequest request = new LoanRequest();
        request.setPersonalCode("49002010976");
        request.setLoanAmount(new BigDecimal(8000));
        request.setLoanPeriodMonths(24);

        LoanResponse response = decisionService.decide(request);

        assertTrue(response.isApproved());
        assertTrue(response.getMaximumApprovedAmount().compareTo(BigDecimal.valueOf(8000)) < 0,
                "Expected approved amount 2000, but was: " + response.getMaximumApprovedAmount());
    }

    @Test
    @DisplayName("Return requested period when lower approved amount is approved")
    void testRequestedPeriodReturnedWhenLowerAmountApproved() {
        LoanRequest request = new LoanRequest();
        request.setPersonalCode("49002010976");
        request.setLoanAmount(new BigDecimal(8000));
        request.setLoanPeriodMonths(24);

        LoanResponse response = decisionService.decide(request);

        assertTrue(response.isApproved());
        assertEquals(24, response.getApprovedPeriodMonths(),
                "Expected approved period 24, but was: " + response.getApprovedPeriodMonths());
    }

    @Test
    @DisplayName("Return approved requested amount")
    void testRequestedAmountReturned() {
        LoanRequest request = new LoanRequest();
        request.setPersonalCode("49002010987");
        request.setLoanAmount(new BigDecimal(4200));
        request.setLoanPeriodMonths(14);

        LoanResponse response = decisionService.decide(request);

        assertTrue(response.isApproved());
        assertEquals(0, response.getMaximumApprovedAmount().compareTo(BigDecimal.valueOf(4200)),
                "Expected approved amount 4200, but was: " + response.getMaximumApprovedAmount());
    }

    @Test
    @DisplayName("Return approved requested period")
    void testRequestedPeriodReturned() {
        LoanRequest request = new LoanRequest();
        request.setPersonalCode("49002010987");
        request.setLoanAmount(new BigDecimal(4200));
        request.setLoanPeriodMonths(14);

        LoanResponse response = decisionService.decide(request);

        assertTrue(response.isApproved());
        assertEquals(14, response.getApprovedPeriodMonths(),
                "Expected approved period 14, but was: " + response.getApprovedPeriodMonths());
    }

    @Test
    @DisplayName("Return higher amount than requested")
    void testHigherAmountReturned() {
        LoanRequest request = new LoanRequest();
        request.setPersonalCode("49002010998");
        request.setLoanAmount(new BigDecimal(2000));
        request.setLoanPeriodMonths(12);

        LoanResponse loanResponse = decisionService.decide(request);

        assertTrue(loanResponse.isApproved());
        assertEquals(0, loanResponse.getMaximumApprovedAmount().compareTo(BigDecimal.valueOf(10000)),
                "Expected approved amount 10000, but was: " + loanResponse.getMaximumApprovedAmount());
    }

    @Test
    @DisplayName("Return requested period when higher amount is returned")
    void testRequestedPeriodReturnedWhenHigherAmountApproved() {
        LoanRequest request = new LoanRequest();
        request.setPersonalCode("49002010998");
        request.setLoanAmount(new BigDecimal(2000));
        request.setLoanPeriodMonths(12);

        LoanResponse loanResponse = decisionService.decide(request);

        assertTrue(loanResponse.isApproved());
        assertEquals(12, loanResponse.getApprovedPeriodMonths(),
                "Expected approved period 12 months, but was: "
                        + loanResponse.getApprovedPeriodMonths());
    }

    @Test
    @DisplayName("Adapt period when requested period is not sufficient")
    void shouldAdaptPeriodWhenRequestedPeriodIsTooShort() {
        LoanRequest request = new LoanRequest();
        request.setPersonalCode("49002010976");
        request.setLoanAmount(BigDecimal.valueOf(4000));
        request.setLoanPeriodMonths(12);

        LoanResponse response = decisionService.decide(request);

        assertTrue(response.isApproved());
        assertTrue(response.getApprovedPeriodMonths() > 12,
                "Expected adapted period to be greater than 12, but was: " + response.getApprovedPeriodMonths());
    }

    @Test
    @DisplayName("Throw exception when requested loan amount exceeds maximum limit")
    void shouldThrowWhenLoanAmountExceedsMaximumLimit() {
        LoanRequest request = new LoanRequest();
        request.setPersonalCode("49002010976");
        request.setLoanAmount(BigDecimal.valueOf(15000));
        request.setLoanPeriodMonths(24);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> decisionService.decide(request)
        );

        assertEquals("Loan amount must be between €2,000 and €10,000", exception.getMessage());
    }

    @Test
    @DisplayName("Throw exception when requested loan period exceeds maximum limit")
    void shouldThrowWhenLoanPeriodExceedsMaximumLimit() {
        LoanRequest request = new LoanRequest();
        request.setPersonalCode("49002010976");
        request.setLoanAmount(BigDecimal.valueOf(4000));
        request.setLoanPeriodMonths(72);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> decisionService.decide(request)
        );

        assertEquals("Loan period must be between 12 and 60 months", exception.getMessage());
    }

    @Test
    @DisplayName("Throw exception when requested loan amount is below minimum limit")
    void shouldThrowWhenLoanAmountIsBelowMinimumLimit() {
        LoanRequest request = new LoanRequest();
        request.setPersonalCode("49002010976");
        request.setLoanAmount(BigDecimal.valueOf(1000));
        request.setLoanPeriodMonths(24);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> decisionService.decide(request)
        );

        assertEquals("Loan amount must be between €2,000 and €10,000", exception.getMessage());
    }

    @Test
    @DisplayName("Throw exception when requested loan period is below minimum limit")
    void shouldThrowWhenLoanPeriodIsBelowMinimumLimit() {
        LoanRequest request = new LoanRequest();
        request.setPersonalCode("49002010976");
        request.setLoanAmount(BigDecimal.valueOf(4000));
        request.setLoanPeriodMonths(6);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> decisionService.decide(request)
        );

        assertEquals("Loan period must be between 12 and 60 months", exception.getMessage());
    }
}