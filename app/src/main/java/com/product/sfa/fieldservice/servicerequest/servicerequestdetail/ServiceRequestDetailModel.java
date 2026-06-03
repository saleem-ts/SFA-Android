package com.product.sfa.fieldservice.servicerequest.servicerequestdetail;

public class ServiceRequestDetailModel {
    public int getImg() {
        return Img;
    }

    public void setImg(int img) {
        Img = img;
    }

    int Img;

    String asset_type, date, complaint, comments;

    public String getAsset_type() {
        return asset_type;
    }

    public void setAsset_type(String asset_type) {
        this.asset_type = asset_type;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getComplaint() {
        return complaint;
    }

    public void setComplaint(String complaint) {
        this.complaint = complaint;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }
}
