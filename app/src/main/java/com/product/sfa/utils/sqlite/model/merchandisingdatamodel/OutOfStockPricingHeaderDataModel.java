package com.product.sfa.utils.sqlite.model.merchandisingdatamodel;

public class OutOfStockPricingHeaderDataModel {
    int pKey;
    String CusName;
    String cusCode,locationName,brandName,successFlag,brandId,rotId,ucpId,dphId,createdDate,completedDate,brdHeaderId,id,inlId,prdId,stockType;

    public String getBrandId() {
        return brandId;
    }

    public void setBrandId(String brandId) {
        this.brandId = brandId;
    }

    public String getInlId() {
        return inlId;
    }

    public String getPrdId() {
        return prdId;
    }

    public void setPrdId(String prdId) {
        this.prdId = prdId;
    }

    public String getStockType() {
        return stockType;
    }

    public void setStockType(String stockType) {
        this.stockType = stockType;
    }

    public void setInlId(String inlId) {
        this.inlId = inlId;
    }

    public String getBrdHeaderId() {
        return brdHeaderId;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setBrdHeaderId(String brdHeaderId) {
        this.brdHeaderId = brdHeaderId;
    }

    public String getSuccessFlag() {
        return successFlag;
    }

    public String getRotId() {
        return rotId;
    }

    public void setRotId(String rotId) {
        this.rotId = rotId;
    }

    public String getUcpId() {
        return ucpId;
    }

    public void setUcpId(String ucpId) {
        this.ucpId = ucpId;
    }

    public String getDphId() {
        return dphId;
    }

    public void setDphId(String dphId) {
        this.dphId = dphId;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }

    public String getCompletedDate() {
        return completedDate;
    }

    public void setCompletedDate(String completedDate) {
        this.completedDate = completedDate;
    }

    public void setSuccessFlag(String successFlag) {
        this.successFlag = successFlag;
    }

    public String getLocationName() {
        return locationName;
    }

    public void setLocationName(String locationName) {
        this.locationName = locationName;
    }

    public String getBrandName() {
        return brandName;
    }

    public void setBrandName(String brandName) {
        this.brandName = brandName;
    }

    public String getCusCode() {
        return cusCode;
    }

    public void setCusCode(String cusCode) {
        this.cusCode = cusCode;
    }


    public String getCusName() {
        return CusName;
    }

    public void setCusName(String cusName) {
        CusName = cusName;
    }

    public int getpKey() {
        return pKey;
    }

    public void setpKey(int pKey) {
        this.pKey = pKey;
    }

    public String getTransactiobDate() {
        return transactiobDate;
    }

    public String getInventoryNumber() {
        return inventoryNumber;
    }

    public void setInventoryNumber(String inventoryNumber) {
        this.inventoryNumber = inventoryNumber;
    }

    public void setTransactiobDate(String transactiobDate) {
        this.transactiobDate = transactiobDate;
    }

    public String getTransactionTime() {
        return transactionTime;
    }

    public void setTransactionTime(String transactionTime) {
        this.transactionTime = transactionTime;
    }

    public String getUploadStatus() {
        return uploadStatus;
    }

    public void setUploadStatus(String uploadStatus) {
        this.uploadStatus = uploadStatus;
    }

    public String getCreatedDateTime() {
        return CreatedDateTime;
    }

    public void setCreatedDateTime(String createdDateTime) {
        CreatedDateTime = createdDateTime;
    }




    String transactionID,cusId,dspId,usrId,transactiobDate,transactionTime,uploadStatus,CreatedDateTime;
    String remarks,inventoryNumber;
    private String mode;
    private String type,voidFlag;

    public String getVoidFlag() {
        return voidFlag;
    }

    public void setVoidFlag(String voidFlag) {
        this.voidFlag = voidFlag;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }



    public String getSaleNumber() {
        return inventoryNumber;
    }

    public void setSaleNumber(String saleNumber) {
        this.inventoryNumber = saleNumber;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }


    public String getTransactionID() {
        return transactionID;
    }

    public void setTransactionID(String transactionID) {
        this.transactionID = transactionID;
    }

    public String getCusId() {
        return cusId;
    }

    public void setCusId(String cusId) {
        this.cusId = cusId;
    }

    public String getDspId() {
        return dspId;
    }

    public void setDspId(String dspId) {
        this.dspId = dspId;
    }

    public String getUsrId() {
        return usrId;
    }

    public void setUsrId(String usrId) {
        this.usrId = usrId;
    }
}
