package com.product.sfa.utils.sqlite.model;

public class CouponCollectionHeaderModel {
    String cph_ID,cph_Number,cph_rot_ID,date,time,status;

    public String getCph_ID() {
        return cph_ID;
    }

    public void setCph_ID(String cph_ID) {
        this.cph_ID = cph_ID;
    }

    public String getCph_Number() {
        return cph_Number;
    }

    public void setCph_Number(String cph_Number) {
        this.cph_Number = cph_Number;
    }

    public String getCph_rot_ID() {
        return cph_rot_ID;
    }

    public void setCph_rot_ID(String cph_rot_ID) {
        this.cph_rot_ID = cph_rot_ID;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
