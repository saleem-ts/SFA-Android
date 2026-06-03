package com.product.sfa.merchandising.DisputeRequest;

public class DisputeRequestHomeModel {
    String tvDrAmount,tvRequestNum,tvInvoice;
//    String RequestID,oid_ID,balance,InvoicedDate,InvoiceID,InvoiceAmount;

    String RequestID,RequestNumber,rot_ID,cus_ID,OtherInfo,Remark,Image,Amount,Type,CreatedDate,Status;

    public String getStatus() {
        return Status;
    }

    public void setStatus(String status) {
        Status = status;
    }

    public String getRequestNumber() {
        return RequestNumber;
    }

    public void setRequestNumber(String requestNumber) {
        RequestNumber = requestNumber;
    }

    public String getRot_ID() {
        return rot_ID;
    }

    public void setRot_ID(String rot_ID) {
        this.rot_ID = rot_ID;
    }

    public String getCus_ID() {
        return cus_ID;
    }

    public void setCus_ID(String cus_ID) {
        this.cus_ID = cus_ID;
    }

    public String getOtherInfo() {
        return OtherInfo;
    }

    public void setOtherInfo(String otherInfo) {
        OtherInfo = otherInfo;
    }

    public String getRemark() {
        return Remark;
    }

    public void setRemark(String remark) {
        Remark = remark;
    }

    public String getImage() {
        return Image;
    }

    public void setImage(String image) {
        Image = image;
    }

    public String getAmount() {
        return Amount;
    }

    public void setAmount(String amount) {
        Amount = amount;
    }

    public String getType() {
        return Type;
    }

    public void setType(String type) {
        Type = type;
    }

    public String getCreatedDate() {
        return CreatedDate;
    }

    public void setCreatedDate(String createdDate) {
        CreatedDate = createdDate;
    }

    public String getRequestID() {
        return RequestID;
    }

    public void setRequestID(String requestID) {
        RequestID = requestID;
    }


    public String getTvDrAmount() {
        return tvDrAmount;
    }

    public void setTvDrAmount(String tvDrAmount) {
        this.tvDrAmount = tvDrAmount;
    }

    public String getTvRequestNum() {
        return tvRequestNum;
    }

    public void setTvRequestNum(String tvRequestNum) {
        this.tvRequestNum = tvRequestNum;
    }

    public String getTvInvoice() {
        return tvInvoice;
    }

    public void setTvInvoice(String tvInvoice) {
        this.tvInvoice = tvInvoice;
    }
}
