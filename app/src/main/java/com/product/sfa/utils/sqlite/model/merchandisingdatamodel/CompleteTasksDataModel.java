package com.product.sfa.utils.sqlite.model.merchandisingdatamodel;

public class CompleteTasksDataModel {
    private int id;
    private String transaction_id;
    private String cst_ID;
    private String cst_cus_ID;
    private byte[] image;
    private String captureTime;
    private String remark;
    private String is_upload;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTransaction_id() {
        return transaction_id;
    }

    public void setTransaction_id(String transaction_id) {
        this.transaction_id = transaction_id;
    }

    public String getCst_ID() {
        return cst_ID;
    }

    public void setCst_ID(String cst_ID) {
        this.cst_ID = cst_ID;
    }

    public String getCst_cus_ID() {
        return cst_cus_ID;
    }

    public void setCst_cus_ID(String cst_cus_ID) {
        this.cst_cus_ID = cst_cus_ID;
    }

    public byte[] getImage() {
        return image;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }

    public String getCaptureTime() {
        return captureTime;
    }

    public void setCaptureTime(String captureTime) {
        this.captureTime = captureTime;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getIs_upload() {
        return is_upload;
    }

    public void setIs_upload(String is_upload) {
        this.is_upload = is_upload;
    }
}
