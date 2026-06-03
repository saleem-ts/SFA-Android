package com.product.sfa.merchandising.coolertracking;

import android.media.Image;

public class CoolersArrayList {

    private String clmID;
    private String clmName;
    private String clmCode;
    private String cltName;
    private String cltPlanogram;
    private String custID;
    private String cltID;
    private String alreadyDone;
    private String clm_MandColumns;
    private Image coolerNewImage;
    private Image coolerOldImage;
    private long pKey;
    String cusName, cusCode, time, date;

    public String getCusName() {
        return cusName;
    }

    public void setCusName(String cusName) {
        this.cusName = cusName;
    }

    public String getCusCode() {
        return cusCode;
    }

    public void setCusCode(String cusCode) {
        this.cusCode = cusCode;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public CoolersArrayList() {
        this.clmID = clmID;
        this.clmName = clmName;
        this.custID = custID;
    }


    public CoolersArrayList(String clmID, String clmName, String clmCode, String cltName, String cltPlanogram, String custID) {
        this.clmID = clmID;
        this.clmName = clmName;
        this.clmCode = clmCode;
        this.cltName = cltName;
        this.cltPlanogram = cltPlanogram;
        this.custID = custID;
    }


    public String getClm_MandColumns() {
        return clm_MandColumns;
    }

    public void setClm_MandColumns(String clm_MandColumns) {
        this.clm_MandColumns = clm_MandColumns;
    }

    public long getpKey() {
        return pKey;
    }

    public void setpKey(long pKey) {
        this.pKey = pKey;
    }

    public Image getCoolerNewImage() {
        return coolerNewImage;
    }

    public void setCoolerNewImage(Image coolerNewImage) {
        this.coolerNewImage = coolerNewImage;
    }

    public Image getCoolerOldImage() {
        return coolerOldImage;
    }

    public void setCoolerOldImage(Image coolerOldImage) {
        this.coolerOldImage = coolerOldImage;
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

    public String getAlreadyDone() {
        return alreadyDone;
    }

    public void setAlreadyDone(String alreadyDone) {
        this.alreadyDone = alreadyDone;
    }

    public String getCltID() {
        return cltID;
    }

    public void setCltID(String cltID) {
        this.cltID = cltID;
    }
}
