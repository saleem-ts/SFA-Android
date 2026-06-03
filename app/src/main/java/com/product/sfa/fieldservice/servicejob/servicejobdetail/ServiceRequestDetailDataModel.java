package com.product.sfa.fieldservice.servicejob.servicejobdetail;

import android.graphics.Bitmap;

import com.product.sfa.merchandising.coolertracking.CaptureImageArrayList;
import com.product.sfa.merchandising.coolertracking.CheckBoxArrayList;
import com.product.sfa.merchandising.coolertracking.RadioButtonArrayList;
import com.product.sfa.merchandising.coolertracking.SpinnerArrayList;

import java.util.ArrayList;

public class ServiceRequestDetailDataModel {

    String img;

    public String getSchedule_flag() {
        return Schedule_flag;
    }

    public void setSchedule_flag(String schedule_flag) {
        Schedule_flag = schedule_flag;
    }

    String Schedule_flag;
    String req_ID;
  private String id;
    private String cus_ID;
    private String srm_ID;
    private String qsm_ID,signature;
    public ArrayList<CheckBoxArrayList> getCheckBoxArrayLists() {
        return checkBoxArrayLists;
    }
    String transaction_id;
    String Complaint_title;
    String CheckListName;
    String CheckListNameAr;

    public String getChecked() {
        return Checked;
    }

    public void setChecked(String checked) {
        Checked = checked;
    }

    String Checked;

    public String getCheckListName() {
        return CheckListName;
    }

    public void setCheckListName(String checkListName) {
        CheckListName = checkListName;
    }

    public String getCheckListNameAr() {
        return CheckListNameAr;
    }

    public void setCheckListNameAr(String checkListNameAr) {
        CheckListNameAr = checkListNameAr;
    }

    public String getChecklistid() {
        return Checklistid;
    }

    public void setChecklistid(String checklistid) {
        Checklistid = checklistid;
    }

    String Checklistid;
    String Remark;
    private byte[] images;
    private byte[] Sign;
    private Bitmap image;
    String status;
    String resolve_status;
    String requestNumber;
    String ActualStartTime;

    public byte[] getSign() {
        return Sign;
    }

    public void setSign(byte[] Sign) {
        this.Sign = Sign;
    }

    public String getSignature() {
        return signature;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }
    public String getActualStartTime() {
        return ActualStartTime;
    }

    public void setActualStartTime(String actualStartTime) {
        ActualStartTime = actualStartTime;
    }

    public String getActualEndTime() {
        return ActualEndTime;
    }

    public void setActualEndTime(String actualEndTime) {
        ActualEndTime = actualEndTime;
    }

    String ActualEndTime;

    public String getJobId() {
        return jobId;
    }

    public void setJobId(String jobId) {
        this.jobId = jobId;
    }

    String selectedValue,jobId;

    public String getRemarkAt() {
        return remarkAt;
    }

    public void setRemarkAt(String remarkAt) {
        this.remarkAt = remarkAt;
    }

    public String getActionType() {
        return actionType;
    }

    public void setActionType(String actionType) {
        this.actionType = actionType;
    }

    String selectedWarranty;
    String workingStatus,remarkAt,actionType;

    public String getWorkingStatus() {
        return workingStatus;
    }

    public void setWorkingStatus(String workingStatus) {
        this.workingStatus = workingStatus;
    }

    public String getSelectedWarranty() {
        return selectedWarranty;
    }

    public void setSelectedWarranty(String selectedWarranty) {
        this.selectedWarranty = selectedWarranty;
    }

    public String getSelectedValue() {
        return selectedValue;
    }

    public void setSelectedValue(String selectedValue) {
        this.selectedValue = selectedValue;
    }

    public int getPkey() {
        return pkey;
    }

    public void setPkey(int pkey) {
        this.pkey = pkey;
    }

    int pkey;

    public String getRequestNumber() {
        return requestNumber;
    }

    public void setRequestNumber(String requestNumber) {
        this.requestNumber = requestNumber;
    }

    public String getResolve_status() {
        return resolve_status;
    }

    public void setResolve_status(String resolve_status) {
        this.resolve_status = resolve_status;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Bitmap getImage() {
        return image;
    }

    public void setImage(Bitmap image) {
        this.image = image;
    }

    public byte[] getImages() {
        return images;
    }

    public void setImages(byte[] images) {
        this.images = images;
    }

    public String getRemark() {
        return Remark;
    }

    public void setRemark(String remark) {
        Remark = remark;
    }

    public String getComplaint_title() {
        return Complaint_title;
    }

    public void setComplaint_title(String complaint_title) {
        Complaint_title = complaint_title;
    }

    public String getAsset_Name() {
        return asset_Name;
    }

    public void setAsset_Name(String asset_Name) {
        this.asset_Name = asset_Name;
    }

    String asset_Name;

    public String getTransaction_id() {
        return transaction_id;
    }

    public void setTransaction_id(String transaction_id) {
        this.transaction_id = transaction_id;
    }

    ArrayList<CheckBoxArrayList> checkBoxArrayLists = new ArrayList<>();
    ArrayList<RadioButtonArrayList> radioButtonArrayLists = new ArrayList<>();
    ArrayList<CaptureImageArrayList> captureImageArrayLists = new ArrayList<>();
    ArrayList<SpinnerArrayList> spinnerArrayLists = new ArrayList<>();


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

    public String getQuestion_Arabic() {
        return Question_Arabic;
    }

    public void setQuestion_Arabic(String question_Arabic) {
        Question_Arabic = question_Arabic;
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

    public String getAnswer_Arabic() {
        return Answer_Arabic;
    }

    public void setAnswer_Arabic(String answer_Arabic) {
        Answer_Arabic = answer_Arabic;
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

    public String getSrm_Name() {
        return srm_Name;
    }

    public void setSrm_Name(String srm_Name) {
        this.srm_Name = srm_Name;
    }

    private String Question;
    private String Question_Arabic;
    private String Comments;
    private String Answer;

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

    public String getReq_ID() {
        return req_ID;
    }

    public void setReq_ID(String req_ID) {
        this.req_ID = req_ID;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }
    public  String Toolname;

    public String getToolname() {
        return Toolname;
    }

    public void setToolname(String toolname) {
        Toolname = toolname;
    }

    public String getToolcode() {
        return Toolcode;
    }

    public void setToolcode(String toolcode) {
        Toolcode = toolcode;
    }

    public String Toolcode;
    public  String Inv_PrdName;

    public String getInv_PrdName() {
        return Inv_PrdName;
    }

    public void setInv_PrdName(String inv_PrdName) {
        Inv_PrdName = inv_PrdName;
    }

    public String getInv_prdCode() {
        return Inv_prdCode;
    }

    public void setInv_prdCode(String inv_prdCode) {
        Inv_prdCode = inv_prdCode;
    }

    public String getInv_Uom() {
        return Inv_Uom;
    }

    public void setInv_Uom(String inv_Uom) {
        Inv_Uom = inv_Uom;
    }

    public String getInv_qty() {
        return Inv_qty;
    }

    public void setInv_qty(String inv_qty) {
        Inv_qty = inv_qty;
    }

    public String Inv_prdCode;
    public String Inv_Uom;
    public String Inv_qty;

    public String getTool_qty() {
        return tool_qty;
    }

    public void setTool_qty(String tool_qty) {
        this.tool_qty = tool_qty;
    }

    public String tool_qty;

    public String getInv_Id() {
        return Inv_Id;
    }

    public void setInv_Id(String inv_Id) {
        Inv_Id = inv_Id;
    }

    public String getToolId() {
        return ToolId;
    }

    public void setToolId(String toolId) {
        ToolId = toolId;
    }

    public String Inv_Id,ToolId;
}
