package com.product.sfa.utils.sqlite.model.merchandisingdatamodel;

import androidx.annotation.NonNull;

public class ComplaintsDataModel {

    private static final String TAG = "logValue";

    private int id;
    private String cmnID;
    private String cmnName;
    private String cmnType;

    public ComplaintsDataModel() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCmnID() {
        return cmnID;
    }

    public void setCmnID(String cmnID) {
        this.cmnID = cmnID;
    }

    public String getCmnName() {
        return cmnName;
    }

    public void setCmnName(String cmnName) {
        this.cmnName = cmnName;
    }

    public String getCmnType() {
        return cmnType;
    }

    public void setCmnType(String cmnType) {
        this.cmnType = cmnType;
    }


    private String cmnNameArabic;

    public String getCmnNameArabic() {
        return cmnNameArabic;
    }

    public void setCmnNameArabic(String cmnNameArabic) {
        this.cmnNameArabic = cmnNameArabic;
    }

    @NonNull
    @Override
    public String toString() {
        return "ComplaintsDataModel{" +
                "id=" + id +
                ", cmnID='" + cmnID + '\'' +
                ", cmnName='" + cmnName + '\'' +
                ", cmnType='" + cmnType + '\'' +
                '}';
    }
}
