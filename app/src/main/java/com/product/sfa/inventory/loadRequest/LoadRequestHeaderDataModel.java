package com.product.sfa.inventory.loadRequest;

public class LoadRequestHeaderDataModel {
    private int pKey;
    private String Headerid,lrhId;
    private String date;
    private String time;
    private String cusCode,flag;

    public String getFlag() {
        return flag;
    }

    public void setFlag(String flag) {
        this.flag = flag;
    }

    public String getLrhId() {
        return lrhId;
    }

    public void setLrhId(String lrhId) {
        this.lrhId = lrhId;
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

    private String cusName;
    private String status;
    private String Id;

    public String getId() {
        return Id;
    }

    public void setId(String id) {
        Id = id;
    }

    public int getpKey() {
        return pKey;
    }

    public void setpKey(int pKey) {
        this.pKey = pKey;
    }

    public String getHeaderid() {
        return Headerid;
    }

    public void setHeaderid(String headerid) {
        Headerid = headerid;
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
