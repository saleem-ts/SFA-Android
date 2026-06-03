package com.product.sfa.utils.sqlite.model;

public class ItemsHigherLowerUOMDataModel {

    String uomID,uomName,upc,usedtotqty,reminder;

    public String getReminder() {
        return reminder;
    }

    public void setReminder(String reminder) {
        this.reminder = reminder;
    }

    public String getUsedtotqty() {
        return usedtotqty;
    }

    public void setUsedtotqty(String usedtotqty) {
        this.usedtotqty = usedtotqty;
    }

    public String getUomID() {
        return uomID;
    }

    public void setUomID(String uomID) {
        this.uomID = uomID;
    }

    public String getUomName() {
        return uomName;
    }

    public void setUomName(String uomName) {
        this.uomName = uomName;
    }

    public String getUpc() {
        return upc;
    }

    public void setUpc(String upc) {
        this.upc = upc;
    }
}
