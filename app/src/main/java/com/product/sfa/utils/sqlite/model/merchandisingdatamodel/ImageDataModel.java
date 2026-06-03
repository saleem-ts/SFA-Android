package com.product.sfa.utils.sqlite.model.merchandisingdatamodel;

public class ImageDataModel {

    private int id;
    private String transactionId;
    private byte[] image;
    private String flag;
    private String imgUrl;
    private String isUpload;
    private String cusId;
    private String PheadID;
    private String CheadID,inlId,brandId,remark,brdHeaderId,initialImage,finalImage,initialRemark,finalRemark;
    private String tskDetailId,jobId,assetName;
    private String imagePdf;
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
    public String getReqTransID() {
        return reqTransID;
    }

    public void setReqTransID(String reqTransID) {
        this.reqTransID = reqTransID;
    }

    private String reqTransID;

    public String getImagePdf() {
        return imagePdf;
    }

    public void setImagePdf(String imagePdf) {
        this.imagePdf = imagePdf;
    }

    public String getAssetName() {
        return assetName;
    }

    public void setAssetName(String assetName) {
        this.assetName = assetName;
    }

    public String getReasonid() {
        return reasonid;
    }

    public String getJobId() {
        return jobId;
    }

    public void setJobId(String jobId) {
        this.jobId = jobId;
    }

    public void setReasonid(String reasonid) {
        this.reasonid = reasonid;
    }

    private String reasonid;

    public String getComplaint_title() {
        return complaint_title;
    }

    public void setComplaint_title(String complaint_title) {
        this.complaint_title = complaint_title;
    }

    private String inv_Id,PROCESS_ID,complaint_type,complaint_title;

    public String getComplaint_type() {
        return complaint_type;
    }

    public void setComplaint_type(String complaint_type) {
        this.complaint_type = complaint_type;
    }

    String ast_id;
    String ast_type_id,date;

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getAst_unique_id() {
        return ast_unique_id;
    }

    public void setAst_unique_id(String ast_unique_id) {
        this.ast_unique_id = ast_unique_id;
    }

    String ast_unique_id;

    public String getSeq_no() {
        return seq_no;
    }

    public void setSeq_no(String seq_no) {
        this.seq_no = seq_no;
    }

    String seq_no;

    public String getAst_id() {
        return ast_id;
    }

    public void setAst_id(String ast_id) {
        this.ast_id = ast_id;
    }

    public String getAst_type_id() {
        return ast_type_id;
    }

    public void setAst_type_id(String ast_type_id) {
        this.ast_type_id = ast_type_id;
    }

    public String getPROCESS_ID() {
        return PROCESS_ID;
    }

    public void setPROCESS_ID(String PROCESS_ID) {
        this.PROCESS_ID = PROCESS_ID;
    }

    public String getInv_Id() {
        return inv_Id;
    }

    public void setInv_Id(String inv_Id) {
        this.inv_Id = inv_Id;
    }

    public String getReq_ID() {
        return req_ID;
    }

    public void setReq_ID(String req_ID) {
        this.req_ID = req_ID;
    }

    private String req_ID;

    public String getTskDetailId() {
        return tskDetailId;
    }

    public void setTskDetailId(String tskDetailId) {
        this.tskDetailId = tskDetailId;
    }

    public String getBrdHeaderId() {
        return brdHeaderId;
    }

    public void setBrdHeaderId(String brdHeaderId) {
        this.brdHeaderId = brdHeaderId;
    }

    public String getRemark() {
        return remark;
    }

    public String getInitialImage() {
        return initialImage;
    }

    public void setInitialImage(String initialImage) {
        this.initialImage = initialImage;
    }

    public String getFinalImage() {
        return finalImage;
    }

    public void setFinalImage(String finalImage) {
        this.finalImage = finalImage;
    }

    public String getInitialRemark() {
        return initialRemark;
    }

    public void setInitialRemark(String initialRemark) {
        this.initialRemark = initialRemark;
    }

    public String getFinalRemark() {
        return finalRemark;
    }

    public void setFinalRemark(String finalRemark) {
        this.finalRemark = finalRemark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getBrandId() {
        return brandId;
    }

    public void setBrandId(String brandId) {
        this.brandId = brandId;
    }

    public String getInlId() {
        return inlId;
    }

    public void setInlId(String inlId) {
        this.inlId = inlId;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    private String brandName,location;

    public String getBrandName() {
        return brandName;
    }

    public void setBrandName(String brandName) {
        this.brandName = brandName;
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

    public byte[] getImage() {
        return image;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }

    public String getFlag() {
        return flag;
    }

    public void setFlag(String flag) {
        this.flag = flag;
    }

    public String getImgUrl() {
        return imgUrl;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }

    public String getIsUpload() {
        return isUpload;
    }

    public void setIsUpload(String isUpload) {
        this.isUpload = isUpload;
    }

    public String getCusId() {
        return cusId;
    }

    public void setCusId(String cusId) {
        this.cusId = cusId;
    }

    public String getPheadID() {
        return PheadID;
    }

    public void setPheadID(String pheadID) {
        this.PheadID = pheadID;
    }



    public String getCheadID() {
        return CheadID;
    }

    public void setCheadID(String cheadID) {
        CheadID = cheadID;
    }


}
