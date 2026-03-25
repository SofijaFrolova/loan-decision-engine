package com.example.maximum_loan.services;

import com.example.maximum_loan.model.Profile;

public interface IApplicantRegisterService {
    Profile getProfile(String personalCode);
}
