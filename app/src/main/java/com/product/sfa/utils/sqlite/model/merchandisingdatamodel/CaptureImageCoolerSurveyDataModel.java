package com.product.sfa.utils.sqlite.model.merchandisingdatamodel;

public class CaptureImageCoolerSurveyDataModel {

    private int id;
    private String userId;
    private String clmID;
    private String dphId;
    private String transactionId;
    private String custId;
    private byte[] image;
    private String imgUrl;
    private String isUpload;
    private String qid;

    public String getQid() {
        return qid;
    }

    public void setQid(String qid) {
        this.qid = qid;
    }



    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }



    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }


    public String getCustId() {
        return custId;
    }

    public void setCustId(String custId) {
        this.custId = custId;
    }

    public byte[] getImage() {
        return image;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }

    public String getImgUrl() {
        return imgUrl;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }

    public String getIsUpload() {
        return isUpload;
    }

    public void setIsUpload(String isUpload) {
        this.isUpload = isUpload;
    }

    public String getClmID() {
        return clmID;
    }

    public void setClmID(String clmID) {
        this.clmID = clmID;
    }

    public String getDphId() {
        return dphId;
    }

    public void setDphId(String dphId) {
        this.dphId = dphId;
    }

//    public String getQid() {
//        return qid;
//    }
//
//    public void setQid(String qid) {
//        this.qid = qid;
//    }
}
