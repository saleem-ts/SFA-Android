package com.product.sfa.utils.sqlite.model.merchandisingdatamodel;

import androidx.annotation.NonNull;

public class CompetitorsDataModel {

    private static final String TAG = "logValue";

    private int id;
    private String comID;
    private String comName;

    public String getComName_arabic() {
        return comName_arabic;
    }

    public void setComName_arabic(String comName_arabic) {
        this.comName_arabic = comName_arabic;
    }

    private String comName_arabic;

    public CompetitorsDataModel() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getComID() {
        return comID;
    }

    public void setComID(String comID) {
        this.comID = comID;
    }

    public String getComName() {
        return comName;
    }

    public void setComName(String comName) {
        this.comName = comName;
    }

    @NonNull
    @Override
    public String toString() {
        return "CompetitorsDataModel{" +
                "id=" + id +
                ", comID='" + comID + '\'' +
                ", comName='" + comName + '\'' +
                '}';
    }
}
