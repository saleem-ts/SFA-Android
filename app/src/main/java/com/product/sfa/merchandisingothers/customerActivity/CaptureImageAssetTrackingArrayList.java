package com.product.sfa.merchandisingothers.customerActivity;

import android.graphics.Bitmap;

public class CaptureImageAssetTrackingArrayList {
    String task;
    private String startDay;

    public String getStartDay() {
        return startDay;
    }

    public void setStartDay(String startDay) {
        this.startDay = startDay;
    }

    public String getEndDay() {
        return endDay;
    }

    public void setEndDay(String endDay) {
        this.endDay = endDay;
    }

    private String endDay;

    String ID;
    private Bitmap image;
    String imageUrl,headId,transactioId,cusID,reqId;
    String reqTypeArabic;
    String cooler_ID, Cooler_Name;
    String remark;
    private byte[] images;
    String transaction_id, cus_id,jobId;
    private String imgUrl;
    String assetMasterId;
    String asset_typeId;
    String asset_typeCode;
    String asset_typeName;

    public String getSerial_No() {
        return Serial_No;
    }

    public void setSerial_No(String serial_No) {
        Serial_No = serial_No;
    }

    String Serial_No;

    public String getAsset_typeId() {
        return asset_typeId;
    }

    public void setAsset_typeId(String asset_typeId) {
        this.asset_typeId = asset_typeId;
    }

    public String getAsset_typeCode() {
        return asset_typeCode;
    }

    public void setAsset_typeCode(String asset_typeCode) {
        this.asset_typeCode = asset_typeCode;
    }

    public String getAsset_typeName() {
        return asset_typeName;
    }

    public void setAsset_typeName(String asset_typeName) {
        this.asset_typeName = asset_typeName;
    }

    public String getAssetMasterId() {
        return assetMasterId;
    }

    public void setAssetMasterId(String assetMasterId) {
        this.assetMasterId = assetMasterId;
    }

    public String getImgUrl() {
        return imgUrl;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }

    public String getJobId() {
        return jobId;
    }

    public void setJobId(String jobId) {
        this.jobId = jobId;
    }
    String asset_type, date, complaint, comments;
    //String transaction_id, cus_id;
    String respondedDate,assignedDate,assignedRouteCode,assignedRouteName,assignedToDate;

    public String getAssignedDate() {
        return assignedDate;
    }

    public void setAssignedDate(String assignedDate) {
        this.assignedDate = assignedDate;
    }

    public String getAssignedRouteCode() {
        return assignedRouteCode;
    }

    public void setAssignedRouteCode(String assignedRouteCode) {
        this.assignedRouteCode = assignedRouteCode;
    }

    public String getAssignedRouteName() {
        return assignedRouteName;
    }

    public void setAssignedRouteName(String assignedRouteName) {
        this.assignedRouteName = assignedRouteName;
    }

    public String getAssignedToDate() {
        return assignedToDate;
    }

    public void setAssignedToDate(String assignedToDate) {
        this.assignedToDate = assignedToDate;
    }

    public String getRespondedDate() {
        return respondedDate;
    }

    public void setRespondedDate(String respondedDate) {
        this.respondedDate = respondedDate;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getComplaint() {
        return complaint;
    }

    public void setComplaint(String complaint) {
        this.complaint = complaint;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public String getHeadId() {
        return headId;
    }

    public void setHeadId(String headId) {
        this.headId = headId;
    }

    public String getTransactioId() {
        return transactioId;
    }

    public void setTransactioId(String transactioId) {
        this.transactioId = transactioId;
    }

    public String getCusID() {
        return cusID;
    }

    public void setCusID(String cusID) {
        this.cusID = cusID;
    }

    public String getReqId() {
        return reqId;
    }

    public void setReqId(String reqId) {
        this.reqId = reqId;
    }

    String asc_id;
    int pkey;
    String reason;
    String asstName;
    String complaint_id;
    String  troubleshoot_id,troubleshootName;

    public String getTroubleshootName() {
        return troubleshootName;
    }

    public void setTroubleshootName(String troubleshootName) {
        this.troubleshootName = troubleshootName;
    }

    public String getTroubleshoot_id() {
        return troubleshoot_id;
    }

    public void setTroubleshoot_id(String troubleshoot_id) {
        this.troubleshoot_id = troubleshoot_id;
    }

    public String getComplaint_id() {
        return complaint_id;
    }

    public void setComplaint_id(String complaint_id) {
        this.complaint_id = complaint_id;
    }

    public String getAsstName() {
        return asstName;
    }

    public void setAsstName(String asstName) {
        this.asstName = asstName;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    String asset_Code,complaint_type,complaint_title,ast_id;
    String seq_no;

    public String getSeq_no() {
        return seq_no;
    }

    public void setSeq_no(String seq_no) {
        this.seq_no = seq_no;
    }

    public String getAsset_type() {
        return asset_type;
    }

    public void setAsset_type(String asset_type) {
        this.asset_type = asset_type;
    }

    public String getAsset_Code() {
        return asset_Code;
    }

    public void setAsset_Code(String asset_Code) {
        this.asset_Code = asset_Code;
    }

    public String getComplaint_type() {
        return complaint_type;
    }

    public void setComplaint_type(String complaint_type) {
        this.complaint_type = complaint_type;
    }
    public String getAst_unique_id() {
        return ast_unique_id;
    }

    public void setAst_unique_id(String ast_unique_id) {
        this.ast_unique_id = ast_unique_id;
    }

    String ast_unique_id;
    public String getComplaint_title() {
        return complaint_title;
    }

    public void setComplaint_title(String complaint_title) {
        this.complaint_title = complaint_title;
    }

    public String getAst_id() {
        return ast_id;
    }

    public void setAst_id(String ast_id) {
        this.ast_id = ast_id;
    }

    public int getPkey() {
        return pkey;
    }

    public void setPkey(int pkey) {
        this.pkey = pkey;
    }

    public String getAsc_id() {
        return asc_id;
    }

    public void setAsc_id(String asc_id) {
        this.asc_id = asc_id;
    }

    public String getTransaction_id() {
        return transaction_id;
    }

    public void setTransaction_id(String transaction_id) {
        this.transaction_id = transaction_id;
    }

    public String getCus_id() {
        return cus_id;
    }

    public void setCus_id(String cus_id) {
        this.cus_id = cus_id;
    }

    public String getCooler_ID() {
        return cooler_ID;
    }

    public void setCooler_ID(String cooler_ID) {
        this.cooler_ID = cooler_ID;
    }

    public String getCooler_Name() {
        return Cooler_Name;
    }

    public void setCooler_Name(String cooler_Name) {
        Cooler_Name = cooler_Name;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public byte[] getImages() {
        return images;
    }

    public void setImages(byte[] images) {
        this.images = images;
    }

    public String getReqTypeArabic() {
        return reqTypeArabic;
    }

    public void setReqTypeArabic(String reqTypeArabic) {
        this.reqTypeArabic = reqTypeArabic;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    private String referenceImage;

    public String getReferenceImage() {
        return referenceImage;
    }

    public void setReferenceImage(String referenceImage) {
        this.referenceImage = referenceImage;
    }

    public Bitmap getImage() {
        return image;
    }

    public void setImage(Bitmap image) {
        this.image = image;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    String name;

    public String getTask() {
        return task;
    }

    public void setTask(String task) {
        this.task = task;
    }
}
