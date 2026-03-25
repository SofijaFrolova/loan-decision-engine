package com.example.maximum_loan.services.impl;

import com.example.maximum_loan.model.Profile;
import com.example.maximum_loan.services.IApplicantRegisterService;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ApplicantRegisterService implements IApplicantRegisterService {

    private final Map<String, Profile> registry = Map.of(
            "49002010965", new Profile("49002010965", true, null),
            "49002010976", new Profile("49002010976", false, 100),
            "49002010987", new Profile("49002010987", false, 300),
            "49002010998", new Profile("49002010998", false, 1000)
    );

    @Override
    public Profile getProfile(String personalCode) {
        Profile profile = registry.get(personalCode);
        if (profile == null) {
            throw new IllegalArgumentException("Invalid personal code: " + personalCode);
        }
        return profile;
    }
}
