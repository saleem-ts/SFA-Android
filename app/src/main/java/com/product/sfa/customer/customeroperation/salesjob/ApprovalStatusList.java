package com.product.sfa.customer.customeroperation.salesjob;

public class ApprovalStatusList {
    String dspId;
    String itemId;
    String status;
    String loseInTransit,reasonCode,lineNumber,reqId;
    String remark;
    String reasonId;
    String invoiceNo;
    String hQty;
    String lQty;

    public String getHeaderId() {
        return HeaderId;
    }

    public void setHeaderId(String headerId) {
        HeaderId = headerId;
    }

    String HeaderId;

    public String getPch_ID() {
        return pch_ID;
    }

    public void setPch_ID(String pch_ID) {
        this.pch_ID = pch_ID;
    }

    String pch_ID;

    public String getJobId() {
        return jobId;
    }

    public void setJobId(String jobId) {
        this.jobId = jobId;
    }

    String ReasonName;
    String ItemCode;
    String ItemName,jobId,Batch_Code,addNewBatchFlag,transType,spec;

    public String getSpec() {
        return spec;
    }

    public void setSpec(String spec) {
        this.spec = spec;
    }

    public String getBatch_Code() {
        return Batch_Code;
    }

    public void setBatch_Code(String batch_Code) {
        Batch_Code = batch_Code;
    }

    public String getAddNewBatchFlag() {
        return addNewBatchFlag;
    }

    public void setAddNewBatchFlag(String addNewBatchFlag) {
        this.addNewBatchFlag = addNewBatchFlag;
    }

    public String getTransType() {
        return transType;
    }

    public void setTransType(String transType) {
        this.transType = transType;
    }

    public String getApprovalStatus() {
        return approvalStatus;
    }

    public void setApprovalStatus(String approvalStatus) {
        this.approvalStatus = approvalStatus;
    }

    String approvalStatus;

    public String gethQty() {
        return hQty;
    }

    public String getReasonName() {
        return ReasonName;
    }

    public void setReasonName(String reasonName) {
        ReasonName = reasonName;
    }

    public String getItemCode() {
        return ItemCode;
    }

    public void setItemCode(String itemCode) {
        ItemCode = itemCode;
    }

    public String getItemName() {
        return ItemName;
    }

    public void setItemName(String itemName) {
        ItemName = itemName;
    }

    public void sethQty(String hQty) {
        this.hQty = hQty;
    }

    public String getlQty() {
        return lQty;
    }

    public void setlQty(String lQty) {
        this.lQty = lQty;
    }
    String approvedHPrice,approvedLPrice;

    public String getApprovedHPrice() {
        return approvedHPrice;
    }

    public void setApprovedHPrice(String approvedHPrice) {
        this.approvedHPrice = approvedHPrice;
    }

    public String getApprovedLPrice() {
        return approvedLPrice;
    }

    public void setApprovedLPrice(String approvedLPrice) {
        this.approvedLPrice = approvedLPrice;
    }

    public String getInvoiceNo() {
        return invoiceNo;
    }

    public void setInvoiceNo(String invoiceNo) {
        this.invoiceNo = invoiceNo;
    }

    public String getReqId() {
        return reqId;
    }

    public void setReqId(String reqId) {
        this.reqId = reqId;
    }

    public String getReasonId() {
        return reasonId;
    }

    public void setReasonId(String reasonId) {
        this.reasonId = reasonId;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getDspId() {
        return dspId;
    }

    public void setDspId(String dspId) {
        this.dspId = dspId;
    }

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getLoseInTransit() {
        return loseInTransit;
    }

    public void setLoseInTransit(String loseInTransit) {
        this.loseInTransit = loseInTransit;
    }

    public String getReasonCode() {
        return reasonCode;
    }

    public void setReasonCode(String reasonCode) {
        this.reasonCode = reasonCode;
    }

    public String getLineNumber() {
        return lineNumber;
    }

    public void setLineNumber(String lineNumber) {
        this.lineNumber = lineNumber;
    }
}
