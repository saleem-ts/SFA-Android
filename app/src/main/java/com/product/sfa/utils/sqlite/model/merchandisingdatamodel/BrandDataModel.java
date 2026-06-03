package com.product.sfa.utils.sqlite.model.merchandisingdatamodel;

public class BrandDataModel {
    private int id;
    private String brd_id;
    private String brd_name;
    private String brd_img;


    public String getBrd_code() {
        return brd_code;
    }

    public void setBrd_code(String brd_code) {
        this.brd_code = brd_code;
    }

    String brd_code;

    public String getHeaderId() {
        return headerId;
    }

    public void setHeaderId(String headerId) {
        this.headerId = headerId;
    }

    String headerId;


    public String getBrd_img() {
        return brd_img;
    }

    public void setBrd_img(String brd_img) {
        this.brd_img = brd_img;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getBrd_id() {
        return brd_id;
    }

    public void setBrd_id(String brd_id) {
        this.brd_id = brd_id;
    }

    public String getBrd_name() {
        return brd_name;
    }

    public void setBrd_name(String brd_name) {
        this.brd_name = brd_name;
    }

    public String getBrd_name_arabic() {
        return brd_name_arabic;
    }

    public void setBrd_name_arabic(String brd_name_arabic) {
        this.brd_name_arabic = brd_name_arabic;
    }

    private String brd_name_arabic;
}
