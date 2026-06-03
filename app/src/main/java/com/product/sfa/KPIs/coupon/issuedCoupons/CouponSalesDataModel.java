package com.product.sfa.KPIs.coupon.issuedCoupons;

public class CouponSalesDataModel {
    String CouponName;

    public String getCpmID() {
        return cpmID;
    }

    public void setCpmID(String cpmID) {
        this.cpmID = cpmID;
    }

    String cpmID;
    String TotalCollected;
    String TransID;
    String Date;

    public String getTransID() {
        return TransID;
    }

    public void setTransID(String transID) {
        TransID = transID;
    }

    public String getDate() {
        return Date;
    }

    public void setDate(String date) {
        Date = date;
    }

    public String getStatus() {
        return Status;
    }

    public void setStatus(String status) {
        Status = status;
    }

    String Status;

    public String getCouponName() {
        return CouponName;
    }

    public void setCouponName(String couponName) {
        CouponName = couponName;
    }

    public String getTotalCollected() {
        return TotalCollected;
    }

    public void setTotalCollected(String totalCollected) {
        TotalCollected = totalCollected;
    }

    public String getSold() {
        return Sold;
    }

    public void setSold(String sold) {
        Sold = sold;
    }

    public String getNotSold() {
        return NotSold;
    }

    public void setNotSold(String notSold) {
        NotSold = notSold;
    }

    public String getReturned() {
        return Returned;
    }

    public void setReturned(String returned) {
        Returned = returned;
    }

    String Sold;
    String NotSold;
    String Returned;
}
