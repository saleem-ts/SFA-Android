package com.product.sfa.KPIs.SpecialPricing;

public class KPISpecialPricingDataModel {
    public String getSpCode() {
        return SpCode;
    }

    public void setSpCode(String spCode) {
        SpCode = spCode;
    }

    public String getSpName() {
        return SpName;
    }

    public void setSpName(String spName) {
        SpName = spName;
    }

    String SpCode;
    String SpName;

    public String getPrh_id() {
        return prh_id;
    }

    public void setPrh_id(String prh_id) {
        this.prh_id = prh_id;
    }

    String prh_id;
}
