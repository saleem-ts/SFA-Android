package com.product.sfa.KPIs.MerchandisingDashBoard.MerchSurvey.assignedSurvey;

import com.product.sfa.merchandising.coolertracking.CheckBoxArrayList;
import com.product.sfa.merchandising.coolertracking.RadioButtonArrayList;

import java.util.ArrayList;

public class AssignedSurveyDatamodel {
    String SurveyHeaderID;
    String SurveyDetailID;
    String Question;
    String Answer;
    String Type;
    String Remarks;

    public String getSurveyHeaderID() {
        return SurveyHeaderID;
    }

    public void setSurveyHeaderID(String surveyHeaderID) {
        SurveyHeaderID = surveyHeaderID;
    }

    public String getSurveyDetailID() {
        return SurveyDetailID;
    }

    public void setSurveyDetailID(String surveyDetailID) {
        SurveyDetailID = surveyDetailID;
    }

    public String getQuestion() {
        return Question;
    }

    public void setQuestion(String question) {
        Question = question;
    }

    public String getAnswer() {
        return Answer;
    }

    public void setAnswer(String answer) {
        Answer = answer;
    }

    public String getType() {
        return Type;
    }

    public void setType(String type) {
        Type = type;
    }

    public String getRemarks() {
        return Remarks;
    }

    public void setRemarks(String remarks) {
        Remarks = remarks;
    }

    public String getQst_Name() {
        return qst_Name;
    }

    public void setQst_Name(String qst_Name) {
        this.qst_Name = qst_Name;
    }

    public String getOptions() {
        return Options;
    }

    public void setOptions(String options) {
        Options = options;
    }

    String qst_Name;
    String Options;
    String  srm_Name;
    String cus_Code;
    String cus_Name;

    public String getSrm_ID() {
        return srm_ID;
    }

    public void setSrm_ID(String srm_ID) {
        this.srm_ID = srm_ID;
    }

    String srm_ID;

    public String getStatus() {
        return Status;
    }

    public void setStatus(String status) {
        Status = status;
    }

    String Status;

    public String getCus_Code() {
        return cus_Code;
    }

    public void setCus_Code(String cus_Code) {
        this.cus_Code = cus_Code;
    }

    public String getCus_Name() {
        return cus_Name;
    }

    public void setCus_Name(String cus_Name) {
        this.cus_Name = cus_Name;
    }

    public String getCreatedDate() {
        return CreatedDate;
    }

    public void setCreatedDate(String createdDate) {
        CreatedDate = createdDate;
    }

    public String getSrm_Number() {
        return srm_Number;
    }

    public void setSrm_Number(String srm_Number) {
        this.srm_Number = srm_Number;
    }

    String CreatedDate;
    String srm_Number;

    public String getSrm_Name() {
        return srm_Name;
    }

    public void setSrm_Name(String srm_Name) {
        this.srm_Name = srm_Name;
    }

    public String getTotalCustomers() {
        return TotalCustomers;
    }

    public void setTotalCustomers(String totalCustomers) {
        TotalCustomers = totalCustomers;
    }

    String TotalCustomers;
    public ArrayList<CheckBoxArrayList> getCheckList() {
        return checkList;
    }

    public void setCheckList(ArrayList<CheckBoxArrayList> checkList) {
        this.checkList = checkList;
    }

    ArrayList<CheckBoxArrayList> checkList = new ArrayList<>();
    ArrayList<RadioButtonArrayList> radioList = new ArrayList<>();

    public ArrayList<RadioButtonArrayList> getRadioList() {
        return radioList;
    }

    public void setRadioList(ArrayList<RadioButtonArrayList> radioList) {
        this.radioList = radioList;
    }
}
