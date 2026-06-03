package com.product.sfa.utils.sqlite.model.merchandisingdatamodel;

import androidx.annotation.NonNull;

public class CustomerCoolersDataModel {

    private static final String TAG = "logValue";

    private int id;
    private String clmID;
    private String clmName;
    private String clmCode;
    private String cltName;

    public String getCltNameAr() {
        return cltNameAr;
    }

    public void setCltNameAr(String cltNameAr) {
        this.cltNameAr = cltNameAr;
    }

    private String cltNameAr;
    private String cltPlanogram;
    private String custID;
    private String clt_Capacity;
    private String cltID;
    private String clm_MandColumns;
    private String clmNameArabic;
    private String date;

    public String getTransid() {
        return transid;
    }

    public void setTransid(String transid) {
        this.transid = transid;
    }

    private String transid;

    public static String getTAG() {
        return TAG;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getClmNameArabic() {
        return clmNameArabic;
    }

    public void setClmNameArabic(String clmNameArabic) {
        this.clmNameArabic = clmNameArabic;
    }

    public CustomerCoolersDataModel() {
    }

    public String getClm_MandColumns() {
        return clm_MandColumns;
    }

    public void setClm_MandColumns(String clm_MandColumns) {
        this.clm_MandColumns = clm_MandColumns;
    }

    public String getClt_Capacity() {
        return clt_Capacity;
    }

    public void setClt_Capacity(String clt_Capacity) {
        this.clt_Capacity = clt_Capacity;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getClmID() {
        return clmID;
    }

    public void setClmID(String clmID) {
        this.clmID = clmID;
    }

    public String getClmName() {
        return clmName;
    }

    public void setClmName(String clmName) {
        this.clmName = clmName;
    }

    public String getClmCode() {
        return clmCode;
    }

    public void setClmCode(String clmCode) {
        this.clmCode = clmCode;
    }

    public String getCltName() {
        return cltName;
    }

    public void setCltName(String cltName) {
        this.cltName = cltName;
    }

    public String getCltPlanogram() {
        return cltPlanogram;
    }

    public void setCltPlanogram(String cltPlanogram) {
        this.cltPlanogram = cltPlanogram;
    }

    public String getCustID() {
        return custID;
    }

    public void setCustID(String custID) {
        this.custID = custID;
    }

    public String getCltID() {
        return cltID;
    }

    public void setCltID(String cltID) {
        this.cltID = cltID;
    }

    @NonNull
    @Override
    public String toString() {
        return "CustomerCoolersDataModel{" +
                "id=" + id +
                ", clmID='" + clmID + '\'' +
                ", clmName='" + clmName + '\'' +
                ", clmCode='" + clmCode + '\'' +
                ", cltName='" + cltName + '\'' +
                ", cltPlanogram='" + cltPlanogram + '\'' +
                ", custID='" + custID + '\'' +
                '}';
    }
}
