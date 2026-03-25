package com.example.maximum_loan.model;

import java.util.Objects;

public class Profile {

    private String personalCode;
    private boolean hasDebt;
    private Integer creditModifier;

    public Profile() {
    }

    public Profile(String personalCode, boolean hasDebt, Integer creditModifier) {
        this.personalCode = personalCode;
        this.hasDebt = hasDebt;
        this.creditModifier = creditModifier;
    }

    public String getPersonalCode() {
        return personalCode;
    }

    public void setPersonalCode(String personalCode) {
        this.personalCode = personalCode;
    }

    public boolean isHasDebt() {
        return hasDebt;
    }

    public void setHasDebt(boolean hasDebt) {
        this.hasDebt = hasDebt;
    }

    public Integer getCreditModifier() {
        return creditModifier;
    }

    public void setCreditModifier(Integer creditModifier) {
        this.creditModifier = creditModifier;
    }

    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        if (!super.equals(object)) return false;
        Profile profile = (Profile) object;
        return hasDebt == profile.hasDebt && java.util.Objects.equals(personalCode, profile.personalCode) && java.util.Objects.equals(creditModifier, profile.creditModifier);
    }

    public int hashCode() {
        return Objects.hash(super.hashCode(), personalCode, hasDebt, creditModifier);
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "Person{" +
                "personalCode='" + personalCode + '\'' +
                ", hasDebt=" + hasDebt +
                ", creditModifier=" + creditModifier +
                '}';
    }
}
