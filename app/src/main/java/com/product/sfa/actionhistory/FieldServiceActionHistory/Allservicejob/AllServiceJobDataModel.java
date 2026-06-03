package com.product.sfa.actionhistory.FieldServiceActionHistory.Allservicejob;

public class AllServiceJobDataModel {
    String ServiceJobID;
    String sjh_Number;
    String ServiceReqID;
    String snr_Code;
    String ast_ID;
    String ast_Code;
    String ast_Name;
   String CusName;

    public String getCusName() {
        return CusName;
    }

    public void setCusName(String cusName) {
        CusName = cusName;
    }

    public String getCusCode() {
        return CusCode;
    }

    public void setCusCode(String cusCode) {
        CusCode = cusCode;
    }

    String CusCode;

    public String getServiceJobID() {
        return ServiceJobID;
    }

    public void setServiceJobID(String serviceJobID) {
        ServiceJobID = serviceJobID;
    }

    public String getSjh_Number() {
        return sjh_Number;
    }

    public void setSjh_Number(String sjh_Number) {
        this.sjh_Number = sjh_Number;
    }

    public String getServiceReqID() {
        return ServiceReqID;
    }

    public void setServiceReqID(String serviceReqID) {
        ServiceReqID = serviceReqID;
    }

    public String getSnr_Code() {
        return snr_Code;
    }

    public void setSnr_Code(String snr_Code) {
        this.snr_Code = snr_Code;
    }

    public String getAst_ID() {
        return ast_ID;
    }

    public void setAst_ID(String ast_ID) {
        this.ast_ID = ast_ID;
    }

    public String getAst_Code() {
        return ast_Code;
    }

    public void setAst_Code(String ast_Code) {
        this.ast_Code = ast_Code;
    }

    public String getAst_Name() {
        return ast_Name;
    }

    public void setAst_Name(String ast_Name) {
        this.ast_Name = ast_Name;
    }

    public String getAtm_ID() {
        return atm_ID;
    }

    public void setAtm_ID(String atm_ID) {
        this.atm_ID = atm_ID;
    }

    public String getAtm_Code() {
        return atm_Code;
    }

    public void setAtm_Code(String atm_Code) {
        this.atm_Code = atm_Code;
    }

    public String getAtm_Name() {
        return atm_Name;
    }

    public void setAtm_Name(String atm_Name) {
        this.atm_Name = atm_Name;
    }

    public String getCreatedDate() {
        return CreatedDate;
    }

    public void setCreatedDate(String createdDate) {
        CreatedDate = createdDate;
    }

    public String getStatus() {
        return Status;
    }

    public void setStatus(String status) {
        Status = status;
    }

    String atm_ID;
    String atm_Code;
    String atm_Name;
    String CreatedDate;
    String Status;
    String ComplaintTitle;
    String ComplaintType;
    String ComplaintTypeID;
    String ReqComments;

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

    public String getComplaintTypeID() {
        return ComplaintTypeID;
    }

    public void setComplaintTypeID(String complaintTypeID) {
        ComplaintTypeID = complaintTypeID;
    }

    public String getReqComments() {
        return ReqComments;
    }

    public void setReqComments(String reqComments) {
        ReqComments = reqComments;
    }

    public String getReqImages() {
        return ReqImages;
    }

    public void setReqImages(String reqImages) {
        ReqImages = reqImages;
    }

    String ReqImages;
}

