package com.product.sfa.utils.sqlite.model.merchandisingdatamodel;

import androidx.annotation.NonNull;

public class CompetitorActivityDataModel {

    private static final String TAG = "logValue";

    private int id;
    private String catID;
    private String catName;

    public String getCatName_arabic() {
        return catName_arabic;
    }

    public void setCatName_arabic(String catName_arabic) {
        this.catName_arabic = catName_arabic;
    }

    private String catName_arabic;

    public CompetitorActivityDataModel() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCatID() {
        return catID;
    }

    public void setCatID(String catID) {
        this.catID = catID;
    }

    public String getCatName() {
        return catName;
    }

    public void setCatName(String catName) {
        this.catName = catName;
    }

    @NonNull
    @Override
    public String toString() {
        return "CompetitorActivityDataModel{" +
                "id=" + id +
                ", comID='" + catID + '\'' +
                ", comName='" + catName + '\'' +
                '}';
    }
}
