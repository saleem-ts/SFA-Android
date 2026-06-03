package com.product.sfa.KPIs.coupon.SecurityDeposit;

public class SecurityDepositDataModel {
    String couponCode;
    String cusCode;
    String cusName;
    String cusNameArb;
    String dateTime;

    public String getCouponCode() {
        return couponCode;
    }

    public void setCouponCode(String couponCode) {
        this.couponCode = couponCode;
    }

    public String getCusCode() {
        return cusCode;
    }

    public void setCusCode(String cusCode) {
        this.cusCode = cusCode;
    }

    public String getCusName() {
        return cusName;
    }

    public void setCusName(String cusName) {
        this.cusName = cusName;
    }

    public String getCusNameArb() {
        return cusNameArb;
    }

    public void setCusNameArb(String cusNameArb) {
        this.cusNameArb = cusNameArb;
    }

    public String getDateTime() {
        return dateTime;
    }

    public void setDateTime(String dateTime) {
        this.dateTime = dateTime;
    }

    public String getDepositAmount() {
        return depositAmount;
    }

    public void setDepositAmount(String depositAmount) {
        this.depositAmount = depositAmount;
    }

    public String getTotalDepositAmount() {
        return totalDepositAmount;
    }

    public void setTotalDepositAmount(String totalDepositAmount) {
        this.totalDepositAmount = totalDepositAmount;
    }

    String depositAmount;
    String totalDepositAmount;
}
