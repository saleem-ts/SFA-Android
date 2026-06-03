package com.product.sfa.customer.newCustomerList;

public class PreviousServiceHistoryDataModel {
    String CreatedDate;
    String ComplaintTitle;
    String ComplaintType;

    public String getCreatedDate() {
        return CreatedDate;
    }

    public void setCreatedDate(String createdDate) {
        CreatedDate = createdDate;
    }

    public String getComplaintTitle() {
        return ComplaintTitle;
    }

    public void setComplaintTitle(String complaintTitle) {
        ComplaintTitle = complaintTitle;
    }

    public String getComplaintType() {
        return ComplaintType;
    }

    public void setComplaintType(String complaintType) {
        ComplaintType = complaintType;
    }

    public String getAssetName() {
        return AssetName;
    }

    public void setAssetName(String assetName) {
        AssetName = assetName;
    }

    public String getStatus() {
        return Status;
    }

    public void setStatus(String status) {
        Status = status;
    }

    public String getServiceJobNumber() {
        return ServiceJobNumber;
    }

    public void setServiceJobNumber(String serviceJobNumber) {
        ServiceJobNumber = serviceJobNumber;
    }

    String AssetName;
    String Status;
    String ServiceJobNumber;
}
