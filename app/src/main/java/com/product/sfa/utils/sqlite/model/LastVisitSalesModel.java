package com.product.sfa.utils.sqlite.model;

public class LastVisitSalesModel {
    private String salNumber;
    private String salID;
    private String date;
    private String prd_id;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    private String id;

    public String getSalNumber() {
        return salNumber;
    }

    public void setSalNumber(String salNumber) {
        this.salNumber = salNumber;
    }

    public String getSalID() {
        return salID;
    }

    public void setSalID(String salID) {
        this.salID = salID;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getPrd_id() {
        return prd_id;
    }

    public void setPrd_id(String prd_id) {
        this.prd_id = prd_id;
    }

    public String getHuom() {
        return huom;
    }

    public void setHuom(String huom) {
        this.huom = huom;
    }

    public String getHuom_id() {
        return huom_id;
    }

    public void setHuom_id(String huom_id) {
        this.huom_id = huom_id;
    }

    public String getHqty() {
        return hqty;
    }

    public void setHqty(String hqty) {
        this.hqty = hqty;
    }

    public String getLuom() {
        return luom;
    }

    public void setLuom(String luom) {
        this.luom = luom;
    }

    public String getLuom_id() {
        return luom_id;
    }

    public void setLuom_id(String luom_id) {
        this.luom_id = luom_id;
    }

    public String getLqty() {
        return lqty;
    }

    public void setLqty(String lqty) {
        this.lqty = lqty;
    }

    public String getTotal_qty() {
        return total_qty;
    }

    public void setTotal_qty(String total_qty) {
        this.total_qty = total_qty;
    }

    private String huom;
    private String huom_id;
    private String hqty;
    private String luom;
    private String luom_id;
    private String lqty;
    private String total_qty;
}
