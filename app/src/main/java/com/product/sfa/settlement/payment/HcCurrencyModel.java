package com.product.sfa.settlement.payment;

public class HcCurrencyModel {
    String hcCurrency,hcAmt,hcEnteredAmt,hcVariance,Index,baseCurrencyValue,conversionFactor,decimalCount;

    public String getHcCurrency() {
        return hcCurrency;
    }

    public void setHcCurrency(String hcCurrency) {
        this.hcCurrency = hcCurrency;
    }

    public String getHcAmt() {
        return hcAmt;
    }

    public String getIndex() {
        return Index;
    }

    public String getConversionFactor() {
        return conversionFactor;
    }

    public String getDecimalCount() {
        return decimalCount;
    }

    public void setDecimalCount(String decimalCount) {
        this.decimalCount = decimalCount;
    }

    public void setConversionFactor(String conversionFactor) {
        this.conversionFactor = conversionFactor;
    }

    public String getBaseCurrencyValue() {
        return baseCurrencyValue;
    }

    public void setBaseCurrencyValue(String baseCurrencyValue) {
        this.baseCurrencyValue = baseCurrencyValue;
    }

    public void setIndex(String index) {
        Index = index;
    }

    public void setHcAmt(String hcAmt) {
        this.hcAmt = hcAmt;
    }

    public String getHcEnteredAmt() {
        return hcEnteredAmt;
    }

    public void setHcEnteredAmt(String hcEnteredAmt) {
        this.hcEnteredAmt = hcEnteredAmt;
    }

    public String getHcVariance() {
        return hcVariance;
    }

    public void setHcVariance(String hcVariance) {
        this.hcVariance = hcVariance;
    }
}
