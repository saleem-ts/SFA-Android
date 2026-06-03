package com.product.sfa.utils.sqlite.model;

public class LoadOutHeaderDataModel {
    private int pKey;
    private String Id;
    private String Time;
    private String Date;
    String OffloadHQty;
    String OffloadLQty;

    public String getOffloadLQty() {
        return OffloadLQty;
    }

    public void setOffloadLQty(String offloadLQty) {
        OffloadLQty = offloadLQty;
    }

    public String getOffloadHQty() {
        return OffloadHQty;
    }

    public void setOffloadHQty(String offloadHQty) {
        OffloadHQty = offloadHQty;
    }

    private  String create_date_time,headerId;

    public String getHeaderId() {
        return headerId;
    }

    public void setHeaderId(String headerId) {
        this.headerId = headerId;
    }

    public String getId() {
        return Id;
    }

    public void setId(String id) {
        Id = id;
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

    public int getpKey() {
        return pKey;
    }

    public void setpKey(int pKey) {
        this.pKey = pKey;
    }

    public String getCreate_date_time() {
        return create_date_time;
    }

    public void setCreate_date_time(String create_date_time) {
        this.create_date_time = create_date_time;
    }
}
