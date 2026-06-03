package com.product.sfa.utils.sqlite.model.merchandisingdatamodel;

public class FilterDataModel {
    private int id;
    private String fltID, fltName, fltType, fltPage;

    public FilterDataModel() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFltID() {
        return fltID;
    }

    public void setFltID(String fltID) {
        this.fltID = fltID;
    }

    public String getFltName() {
        return fltName;
    }

    public void setFltName(String fltName) {
        this.fltName = fltName;
    }

    public String getFltType() {
        return fltType;
    }

    public void setFltType(String fltType) {
        this.fltType = fltType;
    }

    public String getFltPage() {
        return fltPage;
    }

    public void setFltPage(String fltPage) {
        this.fltPage = fltPage;
    }
}
