package com.product.sfa.actionhistory.FieldServiceActionHistory.AHServiceRequest;

public class ServiceRequestDataModel {
   String  ServiceReqID;
    String snr_Code;
    String ast_ID;
    String ast_Code;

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

    String ast_Name;
    String atm_ID;
    String atm_Code;
    String atm_Name;
    String CreatedDate;
    String Status;
}
