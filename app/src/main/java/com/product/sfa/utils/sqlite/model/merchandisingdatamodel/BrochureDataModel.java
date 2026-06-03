package com.product.sfa.utils.sqlite.model.merchandisingdatamodel;

public class BrochureDataModel {
    private int id;
    private String cus_id;
    private String bro_name;


    private String bro_path;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCus_id() {
        return cus_id;
    }

    public void setCus_id(String cus_id) {
        this.cus_id = cus_id;
    }

    public String getBro_name() {
        return bro_name;
    }

    public void setBro_name(String bro_name) {
        this.bro_name = bro_name;
    }

    public String getBro_path() {
        return bro_path;
    }

    public void setBro_path(String bro_path) {
        this.bro_path = bro_path;
    }

    private String bro_name_arabic;

    public String getBro_name_arabic() {
        return bro_name_arabic;
    }

    public void setBro_name_arabic(String bro_name_arabic) {
        this.bro_name_arabic = bro_name_arabic;
    }
}
