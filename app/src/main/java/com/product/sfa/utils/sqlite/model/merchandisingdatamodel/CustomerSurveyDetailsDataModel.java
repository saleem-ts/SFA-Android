package com.product.sfa.utils.sqlite.model.merchandisingdatamodel;

public class CustomerSurveyDetailsDataModel {
    private int id;
    private String transactionId;
    private String userID;
    private String cusId;
    private String question_ID;
    private String answer_ID;
    private String answervalue;
    private String remark;
    private String isUpload;
    private String dphId;
    private String question;
    private String qorder;
    private String aorder;
    private String srm_ID;
    private String answer,SurveyNumber;

    public String getSurveyNumber() {
        return SurveyNumber;
    }

    public void setSurveyNumber(String surveyNumber) {
        SurveyNumber = surveyNumber;
    }

    private String qtype;
    private int headerID;

    public int getHeaderID() {
        return headerID;
    }

    public void setHeaderID(int headerID) {
        this.headerID = headerID;
    }

    public String getSrm_ID() {
        return srm_ID;
    }

    public void setSrm_ID(String srm_ID) {
        this.srm_ID = srm_ID;
    }

    public String getQorder() {
        return qorder;
    }

    public void setQorder(String qorder) {
        this.qorder = qorder;
    }


    public String getAorder() {
        return aorder;
    }

    public void setAorder(String aorder) {
        this.aorder = aorder;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public String getQtype() {
        return qtype;
    }

    public void setQtype(String qtype) {
        this.qtype = qtype;
    }

    public String getDphId() {
        return dphId;
    }

    public void setDphId(String dphId) {
        this.dphId = dphId;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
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

    public String getQuestion_ID() {
        return question_ID;
    }

    public void setQuestion_ID(String question_ID) {
        this.question_ID = question_ID;
    }

    public String getAnswer_ID() {
        return answer_ID;
    }

    public void setAnswer_ID(String answer_ID) {
        this.answer_ID = answer_ID;
    }

    public String getAnswervalue() {
        return answervalue;
    }

    public void setAnswervalue(String answervalue) {
        this.answervalue = answervalue;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getIsUpload() {
        return isUpload;
    }

    public void setIsUpload(String isUpload) {
        this.isUpload = isUpload;
    }
}
