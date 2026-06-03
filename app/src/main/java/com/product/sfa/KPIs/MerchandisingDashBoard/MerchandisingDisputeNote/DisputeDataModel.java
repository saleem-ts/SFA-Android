package com.product.sfa.KPIs.MerchandisingDashBoard.MerchandisingDisputeNote;

public class DisputeDataModel {
    String TranscId;
    String Amount;

    public String getDrh_ID() {
        return drh_ID;
    }

    public void setDrh_ID(String drh_ID) {
        this.drh_ID = drh_ID;
    }

    String drh_ID;

    public String getTranscId() {
        return TranscId;
    }

    public void setTranscId(String transcId) {
        TranscId = transcId;
    }

    public String getAmount() {
        return Amount;
    }

    public void setAmount(String amount) {
        Amount = amount;
    }



    public String getStatus() {
        return Status;
    }

    public void setStatus(String status) {
        Status = status;
    }

    public String getCreatedDate() {
        return CreatedDate;
    }

    public void setCreatedDate(String createdDate) {
        CreatedDate = createdDate;
    }

    String CreatedDate;
    String Status;
    String otherInfo;
    String Remarks;

    public String getOtherInfo() {
        return otherInfo;
    }

    public void setOtherInfo(String otherInfo) {
        this.otherInfo = otherInfo;
    }

    public String getRemarks() {
        return Remarks;
    }

    public void setRemarks(String remarks) {
        Remarks = remarks;
    }

    public String getImage() {
        return Image;
    }

    public void setImage(String image) {
        Image = image;
    }

    public String getDisputeTye() {
        return disputeTye;
    }

    public void setDisputeTye(String disputeTye) {
        this.disputeTye = disputeTye;
    }

    public String getCusId() {
        return cusId;
    }

    public void setCusId(String cusId) {
        this.cusId = cusId;
    }

    String Image;
    String disputeTye;
    String cusId;
}
