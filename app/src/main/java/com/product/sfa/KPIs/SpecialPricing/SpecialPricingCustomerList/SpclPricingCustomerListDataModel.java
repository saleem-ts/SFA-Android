package com.product.sfa.KPIs.SpecialPricing.SpecialPricingCustomerList;

public class SpclPricingCustomerListDataModel {
    String CusCode;
    String CusName;
    String ClassName;
    String Route;
    String FromDate;

    public String getCusNameArabic() {
        return CusNameArabic;
    }

    public void setCusNameArabic(String cusNameArabic) {
        CusNameArabic = cusNameArabic;
    }

    String CusNameArabic;

    public String getCusCode() {
        return CusCode;
    }

    public void setCusCode(String cusCode) {
        CusCode = cusCode;
    }

    public String getCusName() {
        return CusName;
    }

    public void setCusName(String cusName) {
        CusName = cusName;
    }

    public String getClassName() {
        return ClassName;
    }

    public void setClassName(String className) {
        ClassName = className;
    }

    public String getRoute() {
        return Route;
    }

    public void setRoute(String route) {
        Route = route;
    }

    public String getFromDate() {
        return FromDate;
    }

    public void setFromDate(String fromDate) {
        FromDate = fromDate;
    }

    public String getToDate() {
        return ToDate;
    }

    public void setToDate(String toDate) {
        ToDate = toDate;
    }

    String ToDate;
}

