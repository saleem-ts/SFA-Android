package com.product.sfa.fieldservice.assettracking.assettrackingdetail;

import android.graphics.Bitmap;

public class CaptureImageAssetTrackingArrayList {
    private Bitmap image;
    String cusName, cusCode, date, transactionID;
    String cusID;
    String cooler_ID, Cooler_Name;
    String remark;
    private byte[] images;
    String assetMasterID;

    public String getAssetMasterID() {
        return assetMasterID;
    }

    public void setAssetMasterID(String assetMasterID) {
        this.assetMasterID = assetMasterID;
    }

    public byte[] getImages() {
        return images;
    }

    public void setImages(byte[] images) {
        this.images = images;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getCooler_ID() {
        return cooler_ID;
    }

    public void setCooler_ID(String cooler_ID) {
        this.cooler_ID = cooler_ID;
    }

    public String getCooler_Name() {
        return Cooler_Name;
    }

    public void setCooler_Name(String cooler_Name) {
        Cooler_Name = cooler_Name;
    }

    public Bitmap getImage() {
        return image;
    }

    public void setImage(Bitmap image) {
        this.image = image;
    }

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

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTransactionID() {
        return transactionID;
    }

    public void setTransactionID(String transactionID) {
        this.transactionID = transactionID;
    }

    public String getCusID() {
        return cusID;
    }

    public void setCusID(String cusID) {
        this.cusID = cusID;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    String time;
}
