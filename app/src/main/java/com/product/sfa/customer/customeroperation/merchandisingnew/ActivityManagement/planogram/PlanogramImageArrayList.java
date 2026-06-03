package com.product.sfa.customer.customeroperation.merchandisingnew.ActivityManagement.planogram;

import android.graphics.Bitmap;

public class PlanogramImageArrayList {
    public Bitmap getImage() {
        return image;
    }

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    int Id;

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    String transactionId;
    public void setImage(Bitmap image) {
        this.image = image;
    }

    private Bitmap image;

    public byte[] getImage2() {
        return image2;
    }

    public void setImage2(byte[] image2) {
        this.image2 = image2;
    }

    private byte[] image2;
    String cusId;
    String PlgId;
    String PlgCode;


    public String getIsFromWeb() {
        return isFromWeb;
    }

    public void setIsFromWeb(String isFromWeb) {
        this.isFromWeb = isFromWeb;
    }

    String isFromWeb;

    public String getCusId() {
        return cusId;
    }

    public void setCusId(String cusId) {
        this.cusId = cusId;
    }

    public String getPlgId() {
        return PlgId;
    }

    public void setPlgId(String plgId) {
        PlgId = plgId;
    }

    public String getPlgCode() {
        return PlgCode;
    }

    public void setPlgCode(String plgCode) {
        PlgCode = plgCode;
    }

    public String getPlgName() {
        return PlgName;
    }

    public void setPlgName(String plgName) {
        PlgName = plgName;
    }

    String PlgName;

    public String getRemarks() {
        return Remarks;
    }

    public void setRemarks(String remarks) {
        Remarks = remarks;
    }

    String Remarks;

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    private String imageUrl;


}
