package com.product.sfa.settlement.payment;

public class ArPayTypeList {
    String mode,expectedCash,collectedCash;

    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public String getExpectedCash() {
        return expectedCash;
    }

    public void setExpectedCash(String expectedCash) {
        this.expectedCash = expectedCash;
    }

    public String getCollectedCash() {
        return collectedCash;
    }

    public void setCollectedCash(String collectedCash) {
        this.collectedCash = collectedCash;
    }
}
