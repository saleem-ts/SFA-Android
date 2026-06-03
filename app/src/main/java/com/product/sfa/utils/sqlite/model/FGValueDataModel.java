package com.product.sfa.utils.sqlite.model;

public class FGValueDataModel {

    private String prm_ID;
    private String cus_ID;
    private String sal_ID;
    private String total_value;

    public String getPrm_ID() {
        return prm_ID;
    }

    public void setPrm_ID(String prm_ID) {
        this.prm_ID = prm_ID;
    }

    public String getCus_ID() {
        return cus_ID;
    }

    public void setCus_ID(String cus_ID) {
        this.cus_ID = cus_ID;
    }

    public String getSal_ID() {
        return sal_ID;
    }

    public void setSal_ID(String sal_ID) {
        this.sal_ID = sal_ID;
    }

    public String getTotal_value() {
        return total_value;
    }

    public void setTotal_value(String total_value) {
        this.total_value = total_value;
    }

    public String getRemaining_value() {
        return remaining_value;
    }

    public void setRemaining_value(String remaining_value) {
        this.remaining_value = remaining_value;
    }

    private String remaining_value;

   }
