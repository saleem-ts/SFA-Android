package com.product.sfa.newHome;

public class OrderDetailsDataModel {

    public String getQuotationAmount() {
        return QuotationAmount;
    }

    public void setQuotationAmount(String quotationAmount) {
        QuotationAmount = quotationAmount;
    }

    public String getQuotationCount() {
        return QuotationCount;
    }

    public void setQuotationCount(String quotationCount) {
        QuotationCount = quotationCount;
    }

    String QuotationAmount,QuotationCount;
    public String getDispatchOrderCount() {
        return DispatchOrderCount;
    }

    public void setDispatchOrderCount(String dispatchOrderCount) {
        DispatchOrderCount = dispatchOrderCount;
    }

    public String getDelPendingORCount() {
        return DelPendingORCount;
    }

    public void setDelPendingORCount(String delPendingORCount) {
        DelPendingORCount = delPendingORCount;
    }

    String DispatchOrderCount,DelPendingORCount;
}
