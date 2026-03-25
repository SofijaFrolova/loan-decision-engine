package com.example.maximum_loan.services;

import com.example.maximum_loan.model.LoanRequest;
import com.example.maximum_loan.model.LoanResponse;

public interface ILoanDecisionService {
    LoanResponse decide(LoanRequest request);
}
