package com.product.sfa.merchandisingothers.survey;

public class SurveyHeaderArrayList {

    private int id;
    private String srm_name,cusName,cusCode,SurveyNumber;

    public String getSurveyNumber() {
        return SurveyNumber;
    }

    public void setSurveyNumber(String surveyNumber) {
        SurveyNumber = surveyNumber;
    }

    public String getSrm_name_arabic() {
        return srm_name_arabic;
    }

    public void setSrm_name_arabic(String srm_name_arabic) {
        this.srm_name_arabic = srm_name_arabic;
    }

    public String getCusName() {
        return cusName;
    }

    public void setCusName(String cusName) {
        this.cusName = cusName;
    }

    public String getCusCode() {
        return cusCode;
    }

    public void setCusCode(String cusCode) {
        this.cusCode = cusCode;
    }

    private String srm_name_arabic;
    private String date;
    private String time;
    private String srmID;
    private String isDone;
    private String transaction_id;
    private String customer_id;
    private String crs_MandColumns;

    public String getCrs_MandColumns() {
        return crs_MandColumns;
    }

    public void setCrs_MandColumns(String crs_MandColumns) {
        this.crs_MandColumns = crs_MandColumns;
    }

    public String getTransaction_id() {
        return transaction_id;
    }

    public void setTransaction_id(String transaction_id) {
        this.transaction_id = transaction_id;
    }

    public String getCustomer_id() {
        return customer_id;
    }

    public void setCustomer_id(String customer_id) {
        this.customer_id = customer_id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSrm_name() {
        return srm_name;
    }

    public void setSrm_name(String srm_name) {
        this.srm_name = srm_name;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getSrmID() {
        return srmID;
    }

    public void setSrmID(String srmID) {
        this.srmID = srmID;
    }

    public String getIsDone() {
        return isDone;
    }

    public void setIsDone(String isDone) {
        this.isDone = isDone;
    }
}
