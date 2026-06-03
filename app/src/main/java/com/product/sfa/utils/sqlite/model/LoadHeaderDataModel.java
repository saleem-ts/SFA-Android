package com.product.sfa.utils.sqlite.model;

public class LoadHeaderDataModel {
    private int pKey;
    private String lih_TransID;
    private String Time;
    private String Date;
    private String Status;
    private String lih_ID;
    private String created_date_time,signature,comment,Dsp_ord_id;

    public String getSignature() {
        return signature;
    }

    public String getDsp_ord_id() {
        return Dsp_ord_id;
    }

    public void setDsp_ord_id(String dsp_ord_id) {
        Dsp_ord_id = dsp_ord_id;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public int getpKey() {
        return pKey;
    }

    public void setpKey(int pKey) {
        this.pKey = pKey;
    }

    public String getCreated_date_time() {
        return created_date_time;
    }

    public void setCreated_date_time(String created_date_time) {
        this.created_date_time = created_date_time;
    }

    public String getLih_TransID() {
        return lih_TransID;
    }

    public void setLih_TransID(String lih_TransID) {
        this.lih_TransID = lih_TransID;
    }

    public String getTime() {
        return Time;
    }

    public void setTime(String time) {
        Time = time;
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

    public String getLih_ID() {
        return lih_ID;
    }

    public void setLih_ID(String lih_ID) {
        this.lih_ID = lih_ID;
    }
}
