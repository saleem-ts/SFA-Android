package com.product.sfa.utils.sqlite.model.merchandisingdatamodel;

import com.product.sfa.merchandising.coolertracking.CaptureImageArrayList;
import com.product.sfa.merchandising.coolertracking.CheckBoxArrayList;
import com.product.sfa.merchandising.coolertracking.RadioButtonArrayList;
import com.product.sfa.merchandising.coolertracking.SpinnerArrayList;

import java.util.ArrayList;

public class CustomerCoolerSurveyDataModel {


    private String id;
    private String cus_ID;
    private String clt_ID;
    private String QID;
    private String Question;
    private String Comments;
    private String QOrder;
    private String QType;
    private String IsMandatory;
    private String Answer;
    private String AOrder;
    private String IsAnswer;
    private String aID;
    private String strText;
    private String strComment;
    private String QuestionArabic,AnswerArabic;

    public String getQuestionArabic() {
        return QuestionArabic;
    }

    public void setQuestionArabic(String questionArabic) {
        QuestionArabic = questionArabic;
    }

    public String getAnswerArabic() {
        return AnswerArabic;
    }

    public void setAnswerArabic(String answerArabic) {
        AnswerArabic = answerArabic;
    }

    ArrayList<CheckBoxArrayList> checkBoxArrayLists = new ArrayList<>();
    ArrayList<RadioButtonArrayList> radioButtonArrayLists = new ArrayList<>();
    ArrayList<CaptureImageArrayList> captureImageArrayLists = new ArrayList<>();
    ArrayList<SpinnerArrayList> spinnerArrayLists = new ArrayList<>();



    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCus_ID() {
        return cus_ID;
    }

    public void setCus_ID(String cus_ID) {
        this.cus_ID = cus_ID;
    }

    public String getClt_ID() {
        return clt_ID;
    }

    public void setClt_ID(String clt_ID) {
        this.clt_ID = clt_ID;
    }

    public String getQID() {
        return QID;
    }

    public void setQID(String QID) {
        this.QID = QID;
    }

    public String getQuestion() {
        return Question;
    }

    public void setQuestion(String question) {
        Question = question;
    }

    public String getComments() {
        return Comments;
    }

    public void setComments(String comments) {
        Comments = comments;
    }

    public String getQOrder() {
        return QOrder;
    }

    public void setQOrder(String QOrder) {
        this.QOrder = QOrder;
    }

    public String getQType() {
        return QType;
    }

    public void setQType(String QType) {
        this.QType = QType;
    }

    public String getIsMandatory() {
        return IsMandatory;
    }

    public void setIsMandatory(String isMandatory) {
        IsMandatory = isMandatory;
    }

    public String getAnswer() {
        return Answer;
    }

    public void setAnswer(String answer) {
        Answer = answer;
    }

    public String getAOrder() {
        return AOrder;
    }

    public void setAOrder(String AOrder) {
        this.AOrder = AOrder;
    }

    public String getIsAnswer() {
        return IsAnswer;
    }

    public void setIsAnswer(String isAnswer) {
        IsAnswer = isAnswer;
    }

    public String getaID() {
        return aID;
    }

    public void setaID(String aID) {
        this.aID = aID;
    }



    public ArrayList<CheckBoxArrayList> getCheckBoxArrayLists() {
        return checkBoxArrayLists;
    }

    public void setCheckBoxArrayLists(ArrayList<CheckBoxArrayList> checkBoxArrayLists) {
        this.checkBoxArrayLists = checkBoxArrayLists;
    }

    public ArrayList<RadioButtonArrayList> getRadioButtonArrayLists() {
        return radioButtonArrayLists;
    }

    public void setRadioButtonArrayLists(ArrayList<RadioButtonArrayList> radioButtonArrayLists) {
        this.radioButtonArrayLists = radioButtonArrayLists;
    }

    public ArrayList<CaptureImageArrayList> getCaptureImageArrayLists() {
        return captureImageArrayLists;
    }

    public void setCaptureImageArrayLists(ArrayList<CaptureImageArrayList> captureImageArrayLists) {
        this.captureImageArrayLists = captureImageArrayLists;
    }

    public ArrayList<SpinnerArrayList> getSpinnerArrayLists() {
        return spinnerArrayLists;
    }

    public void setSpinnerArrayLists(ArrayList<SpinnerArrayList> spinnerArrayLists) {
        this.spinnerArrayLists = spinnerArrayLists;
    }

    public String getStrText() {
        return strText;
    }

    public void setStrText(String strText) {
        this.strText = strText;
    }

    public String getStrComment() {
        return strComment;
    }

    public void setStrComment(String strComment) {
        this.strComment = strComment;
    }
}