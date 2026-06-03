package com.product.sfa.utils.sqlite.model.merchandisingdatamodel;

import com.product.sfa.merchandising.coolertracking.CaptureAudioArrayList;
import com.product.sfa.merchandising.coolertracking.CaptureImageArrayList;
import com.product.sfa.merchandising.coolertracking.CaptureVideoArrayList;
import com.product.sfa.merchandising.coolertracking.CheckBoxArrayList;
import com.product.sfa.merchandising.coolertracking.RadioButtonArrayList;
import com.product.sfa.merchandising.coolertracking.SpinnerArrayList;

import java.util.ArrayList;

public class CustomerSurveyDataModel {
    public String getDate() {
        return Date;
    }

    public void setDate(String date) {
        Date = date;
    }

    String Date;
    String Status;

    public String getStatus() {
        return Status;
    }

    public void setStatus(String status) {
        Status = status;
    }

    public String getTime() {
        return Time;
    }

    public void setTime(String time) {
        Time = time;
    }

    String Time;
    public String getSurveynumber() {
        return Surveynumber;
    }

    public void setSurveynumber(String surveynumber) {
        Surveynumber = surveynumber;
    }

    String Surveynumber;

    private String id;
    private String cus_ID;
    private String srm_ID;
    private String qsm_ID;
    private String Question;

    public String getQuestion_Arabic() {
        return Question_Arabic;
    }

    public void setQuestion_Arabic(String question_Arabic) {
        Question_Arabic = question_Arabic;
    }

    private String Question_Arabic;
    private String Comments;
    private String Answer;

    public String getAnswer_Arabic() {
        return Answer_Arabic;
    }

    public void setAnswer_Arabic(String answer_Arabic) {
        Answer_Arabic = answer_Arabic;
    }

    private String Answer_Arabic;
    private String AnswerOrder;
    private String TypeID;
    private String MandQuestion;
    private String QuestionOrder;
    private String IsAnswer;
    private String aID;
    private String strText;
    private String strComment;
    private String strDate;
    private String srm_Name;

    public String getSrm_Name_arabic() {
        return srm_Name_arabic;
    }

    public void setSrm_Name_arabic(String srm_Name_arabic) {
        this.srm_Name_arabic = srm_Name_arabic;
    }

    private String srm_Name_arabic;
    private String createDate;
    private String crs_MandColumns;
    private String transactionId;

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getCrs_MandColumns() {
        return crs_MandColumns;
    }

    public void setCrs_MandColumns(String crs_MandColumns) {
        this.crs_MandColumns = crs_MandColumns;
    }

    public String getCreateDate() {
        return createDate;
    }

    public void setCreateDate(String createDate) {
        this.createDate = createDate;
    }

    public String getSrm_Name() {
        return srm_Name;
    }

    public void setSrm_Name(String srm_Name) {
        this.srm_Name = srm_Name;
    }

    ArrayList<CheckBoxArrayList> checkBoxArrayLists = new ArrayList<>();
    ArrayList<RadioButtonArrayList> radioButtonArrayLists = new ArrayList<>();
    ArrayList<CaptureImageArrayList> captureImageArrayLists = new ArrayList<>();
    ArrayList<CaptureVideoArrayList> captureVideoArrayLists = new ArrayList<>();
    ArrayList<CaptureAudioArrayList> captureAudioArrayLists = new ArrayList<>();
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

    public String getSrm_ID() {
        return srm_ID;
    }

    public void setSrm_ID(String srm_ID) {
        this.srm_ID = srm_ID;
    }

    public String getQsm_ID() {
        return qsm_ID;
    }

    public void setQsm_ID(String qsm_ID) {
        this.qsm_ID = qsm_ID;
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

    public String getAnswer() {
        return Answer;
    }

    public void setAnswer(String answer) {
        Answer = answer;
    }

    public String getAnswerOrder() {
        return AnswerOrder;
    }

    public void setAnswerOrder(String answerOrder) {
        AnswerOrder = answerOrder;
    }

    public String getTypeID() {
        return TypeID;
    }

    public void setTypeID(String typeID) {
        TypeID = typeID;
    }

    public String getMandQuestion() {
        return MandQuestion;
    }

    public void setMandQuestion(String mandQuestion) {
        MandQuestion = mandQuestion;
    }

    public String getQuestionOrder() {
        return QuestionOrder;
    }

    public void setQuestionOrder(String questionOrder) {
        QuestionOrder = questionOrder;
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

    public String getStrDate() {
        return strDate;
    }

    public void setStrDate(String strDate) {
        this.strDate = strDate;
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
    public ArrayList<CaptureVideoArrayList> getCaptureVideoArrayLists() {
        return captureVideoArrayLists;
    }

    public void setCaptureVideoArrayLists(ArrayList<CaptureVideoArrayList> captureVideoArrayLists) {
        this.captureVideoArrayLists = captureVideoArrayLists;
    }
    public ArrayList<CaptureAudioArrayList> getCaptureAudioArrayLists() {
        return captureAudioArrayLists;
    }

    public void setCaptureAudioArrayLists(ArrayList<CaptureAudioArrayList> captureAudioArrayLists) {
        this.captureAudioArrayLists = captureAudioArrayLists;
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

    public String getCmdQstn() {
        return cmdQstn;
    }

    public void setCmdQstn(String cmdQstn) {
        this.cmdQstn = cmdQstn;
    }

    public String cmdQstn;
}