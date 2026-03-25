package com.example.maximum_loan.controller;

import com.example.maximum_loan.model.LoanRequest;
import com.example.maximum_loan.model.LoanResponse;
import com.example.maximum_loan.services.impl.LoanDecisionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/loan")
@CrossOrigin(origins = "${frontend.url}")
@Tag(name = "Loan API")
public class LoanDecisionController {
    private final LoanDecisionService loanDecisionService;

    public LoanDecisionController(LoanDecisionService loanDecisionService) {
        this.loanDecisionService = loanDecisionService;
    }

    @Operation(summary = "Get loan decision")
    @PostMapping("/decision")
    public ResponseEntity<LoanResponse> decide(@Valid @RequestBody LoanRequest request) {
        LoanResponse response = loanDecisionService.decide(request);
        return ResponseEntity.ok(response);
    }
}
