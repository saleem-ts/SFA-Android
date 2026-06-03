package com.product.sfa.fieldservice.servicerequest.servicerequestdetail;

public class ServiceRequestHeaderModel {
    String date;
    String item;
    String asset_Name, asset_code,assetId;
    String complaint;
    String img,ActDuration,ExpDuration;

    public String getActDuration() {
        return ActDuration;
    }

    public void setActDuration(String actDuration) {
        ActDuration = actDuration;
    }

    public String getExpDuration() {
        return ExpDuration;
    }

    public void setExpDuration(String expDuration) {
        ExpDuration = expDuration;
    }

    public String getSeq_No() {
        return seq_No;
    }

    public void setSeq_No(String seq_No) {
        this.seq_No = seq_No;
    }

    String seq_No;
    String reqCode;
    String troubleshoot_id,asset_type,remark,compId,serviceReqId,serviceJobId;
    String serialNum,complaint_title;

    public String getComplaint_title() {
        return complaint_title;
    }

    public String getAssetId() {
        return assetId;
    }

    public void setAssetId(String assetId) {
        this.assetId = assetId;
    }

    public void setComplaint_title(String complaint_title) {
        this.complaint_title = complaint_title;
    }

    public String getSerialNum() {
        return serialNum;
    }

    public void setSerialNum(String serialNum) {
        this.serialNum = serialNum;
    }

    public String getComplaintType() {
        return ComplaintType;
    }

    public void setComplaintType(String complaintType) {
        ComplaintType = complaintType;
    }

    String ComplaintType;

    public String getServiceJobId() {
        return serviceJobId;
    }

    public void setServiceJobId(String serviceJobId) {
        this.serviceJobId = serviceJobId;
    }

    public String getServiceReqId() {
        return serviceReqId;
    }

    public void setServiceReqId(String serviceReqId) {
        this.serviceReqId = serviceReqId;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getCompId() {
        return compId;
    }

    public void setCompId(String compId) {
        this.compId = compId;
    }

    public String getAsset_type() {
        return asset_type;
    }

    public void setAsset_type(String asset_type) {
        this.asset_type = asset_type;
    }

    public String getAsset_Reference() {
        return Asset_Reference;
    }

    public void setAsset_Reference(String asset_Reference) {
        Asset_Reference = asset_Reference;
    }

    String Asset_Reference;

    public String getTroubleshoot_id() {
        return troubleshoot_id;
    }

    public void setTroubleshoot_id(String troubleshoot_id) {
        this.troubleshoot_id = troubleshoot_id;
    }

    public String getReqCode() {
        return reqCode;
    }

    public void setReqCode(String reqCode) {
        this.reqCode = reqCode;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public String getComplaint() {
        return complaint;
    }

    public void setComplaint(String complaint) {
        this.complaint = complaint;
    }

    public String getAsset_Name() {
        return asset_Name;
    }

    public void setAsset_Name(String asset_Name) {
        this.asset_Name = asset_Name;
    }

    public String getAsset_code() {
        return asset_code;
    }

    public void setAsset_code(String asset_code) {
        this.asset_code = asset_code;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    String status;
    public String Duration;

    public String getDuration() {
        return Duration;
    }

    public void setDuration(String duration) {
        Duration = duration;
    }

    public String getEstimateStartTime() {
        return EstimateStartTime;
    }

    public void setEstimateStartTime(String estimateStartTime) {
        EstimateStartTime = estimateStartTime;
    }

    public String getEstimateEndTime() {
        return EstimateEndTime;
    }

    public void setEstimateEndTime(String estimateEndTime) {
        EstimateEndTime = estimateEndTime;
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

    public String getScheduled_date() {
        return Scheduled_date;
    }

    public void setScheduled_date(String scheduled_date) {
        Scheduled_date = scheduled_date;
    }

    public String EstimateStartTime;
    public String EstimateEndTime;
    public String ActualStartTime;
    public String ActualEndTime;
    public String Scheduled_date,SerialNum,cusCode,cusName;

    public String getCusCode() {
        return cusCode;
    }

    public String getJobNumber() {
        return JobNumber;
    }

    public void setJobNumber(String jobNumber) {
        JobNumber = jobNumber;
    }

    public  String JobNumber;

    public String getAct_Duration() {
        return Act_Duration;
    }

    public void setAct_Duration(String act_Duration) {
        Act_Duration = act_Duration;
    }

    public  String Act_Duration;
    public void setCusCode(String cusCode) {
        this.cusCode = cusCode;
    }

    public String getCusName() {
        return cusName;
    }

    public void setCusName(String cusName) {
        this.cusName = cusName;
    }
}
