package com.product.sfa.utils.sqlite.model.merchandisingdatamodel;

import java.util.Arrays;

public class CustomCoolerUpdateDataModel {

    private static final String TAG = "logValue";
    private int id;
    private byte[] image;
    private String userId;
    private String transId;
    private String dphId;
    private String custId;
    private String clmID;

    public String getAssetMasterId() {
        return assetMasterId;
    }

    public void setAssetMasterId(String assetMasterId) {
        this.assetMasterId = assetMasterId;
    }

    private String isUpdate,assetMasterId;



    public String getIsUpdate() {
        return isUpdate;
    }

    public void setIsUpdate(String isUpdate) {
        this.isUpdate = isUpdate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public byte[] getImage() {
        return image;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getDphId() {
        return dphId;
    }

    public void setDphId(String dphId) {
        this.dphId = dphId;
    }

    public String getCustId() {
        return custId;
    }

    public void setCustId(String custId) {
        this.custId = custId;
    }

    public String getClmID() {
        return clmID;
    }

    public void setClmID(String clmID) {
        this.clmID = clmID;
    }


    public String getTransId() {
        return transId;
    }

    public void setTransId(String transId) {
        this.transId = transId;
    }

    @Override
    public String toString() {
        return "CustomCoolerUpdateDataModel{" +
                "id=" + id +
                ", image=" + Arrays.toString(image) +
                ", userId='" + userId + '\'' +
                ", dphId='" + dphId + '\'' +
                ", custId='" + custId + '\'' +
                ", clmID='" + clmID + '\'' +
                ", isUpdate='" + isUpdate + '\'' +
                '}';
    }
}
