package com.product.sfa.utils.sqlite.adapter.master;

public class CurrencyModel {
    String currencyCode,conversionValue,decimalPlaces,lowerDeno,upperDeno;

    public String getCurrencyCode() {
        return currencyCode;
    }

    public String getLowerDeno() {
        return lowerDeno;
    }

    public void setLowerDeno(String lowerDeno) {
        this.lowerDeno = lowerDeno;
    }

    public String getUpperDeno() {
        return upperDeno;
    }

    public void setUpperDeno(String upperDeno) {
        this.upperDeno = upperDeno;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

    public String getConversionValue() {
        return conversionValue;
    }

    public void setConversionValue(String conversionValue) {
        this.conversionValue = conversionValue;
    }

    public String getDecimalPlaces() {
        return decimalPlaces;
    }

    public void setDecimalPlaces(String decimalPlaces) {
        this.decimalPlaces = decimalPlaces;
    }
}
