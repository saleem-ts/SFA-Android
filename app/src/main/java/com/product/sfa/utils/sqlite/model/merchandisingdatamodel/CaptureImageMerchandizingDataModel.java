package com.product.sfa.utils.sqlite.model.merchandisingdatamodel;

import androidx.annotation.NonNull;

import java.util.ArrayList;

public class CaptureImageMerchandizingDataModel {
    private static final String TAG = "logValue";

    private int id;
    private String userId;
    private String transactionId;
    private String dphId;
    private String custId;
    private byte[] image;

    private String req_code;
    private String req_response;
    private String response_Remark,request_Response,PROCESS_ID,captureType,date ;

    private ArrayList<String> imgUrls; // Store multiple image URLs

    public void setImgUrls(ArrayList<String> imgUrls) {
        this.imgUrls = imgUrls;
    }

    public ArrayList<String> getImgUrls() {
        return imgUrls;
    }



    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getCaptureType() {
        return captureType;
    }

    public void setCaptureType(String captureType) {
        this.captureType = captureType;
    }

    public String getPROCESS_ID() {
        return PROCESS_ID;
    }

    public void setPROCESS_ID(String PROCESS_ID) {
        this.PROCESS_ID = PROCESS_ID;
    }

    public static String getTAG() {
        return TAG;
    }

    public String getReq_code() {
        return req_code;
    }

    public void setReq_code(String req_code) {
        this.req_code = req_code;
    }

    public String getReq_response() {
        return req_response;
    }

    public void setReq_response(String req_response) {
        this.req_response = req_response;
    }

    public String getResponse_Remark() {
        return response_Remark;
    }

    public void setResponse_Remark(String response_Remark) {
        this.response_Remark = response_Remark;
    }

    public String getRequest_Response() {
        return request_Response;
    }

    public void setRequest_Response(String request_Response) {
        this.request_Response = request_Response;
    }

    public String getBrdHeaderId() {
        return brdHeaderId;
    }

    public void setBrdHeaderId(String brdHeaderId) {
        this.brdHeaderId = brdHeaderId;
    }

    private String flag,brdHeaderId;

    public String getBrandID() {
        return brandID;
    }

    public void setBrandID(String brandID) {
        this.brandID = brandID;
    }

    private String imgUrl,brandID;

    public String getInlId() {
        return inlId;
    }

    public void setInlId(String inlId) {
        this.inlId = inlId;
    }

    private String isUpload,inlId;

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    private String remark;
    private String brandName,location;

    public String getBrandName() {
        return brandName;
    }

    public void setBrandName(String brandName) {
        this.brandName = brandName;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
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

    public byte[] getImage() {
        return image;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }

    public String getFlag() {
        return flag;
    }

    public void setFlag(String flag) {
        this.flag = flag;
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

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    @NonNull
    @Override
    public String toString() {
        return "CaptureImageMerchandizingDataModel{" +
                "flag=" + flag +
                ", url='" + imgUrl + '\'' +
                ", isuploadStatus='" + isUpload + '\'' +
                '}';
    }
}
