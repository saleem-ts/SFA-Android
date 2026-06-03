package com.product.sfa.utils.sqlite.model.merchandisingdatamodel;

public class CustomerSurveyHeaderDataModel {
    private int id;
    private String transactionId;
    private String userID;
    private String cusId;
    private String isUpload;
    private String dphId;
    private String srm_ID;
    private String created_date,SurveyNumber;

    public String getSurveyNumber() {
        return SurveyNumber;
    }

    public void setSurveyNumber(String surveyNumber) {
        SurveyNumber = surveyNumber;
    }

    public String getCreated_date() {
        return created_date;
    }

    public void setCreated_date(String created_date) {
        this.created_date = created_date;
    }

    public String getSrm_ID() {
        return srm_ID;
    }

    public void setSrm_ID(String srm_ID) {
        this.srm_ID = srm_ID;
    }



    public String getDphId() {
        return dphId;
    }

    public void setDphId(String dphId) {
        this.dphId = dphId;
    }



    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public String getCusId() {
        return cusId;
    }

    public void setCusId(String cusId) {
        this.cusId = cusId;
    }

    public String getIsUpload() {
        return isUpload;
    }

    public void setIsUpload(String isUpload) {
        this.isUpload = isUpload;
    }
}
