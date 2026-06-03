package com.product.sfa.fieldservice.servicerequest.closedrequest;

public class ClosedRequestModel {
    String item_Code, item_Name;
    String asset_typeId, asset_typeCode, asset_typeName;
    String asset_SerialId, asset_SerialCode, asset_SerialName;
    String date, assetCode, assetName,reqCode,requestId;
    String status;
    String ast_id;
    String SerialNum,CreatedDate,ClosedDate,CreatedTime,CloseTime;

    public String getCreatedTime() {
        return CreatedTime;
    }

    public void setCreatedTime(String createdTime) {
        CreatedTime = createdTime;
    }

    public String getCloseTime() {
        return CloseTime;
    }

    public void setCloseTime(String closeTime) {
        CloseTime = closeTime;
    }

    public String getCreatedDate() {
        return CreatedDate;
    }

    public void setCreatedDate(String createdDate) {
        CreatedDate = createdDate;
    }

    public String getClosedDate() {
        return ClosedDate;
    }

    public void setClosedDate(String closedDate) {
        ClosedDate = closedDate;
    }

    public String getSerialNum() {
        return SerialNum;
    }

    public void setSerialNum(String serialNum) {
        SerialNum = serialNum;
    }

    public String getComplaintType() {
        return complaintType;
    }

    public void setComplaintType(String complaintType) {
        this.complaintType = complaintType;
    }

    String complaintType;

    public String getAst_id() {
        return ast_id;
    }

    public void setAst_id(String ast_id) {
        this.ast_id = ast_id;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getAssetCode() {
        return assetCode;
    }

    public void setAssetCode(String assetCode) {
        this.assetCode = assetCode;
    }

    public String getAssetName() {
        return assetName;
    }

    public void setAssetName(String assetName) {
        this.assetName = assetName;
    }

    public String getReqCode() {
        return reqCode;
    }

    public void setReqCode(String reqCode) {
        this.reqCode = reqCode;
    }

    public String getAsset_SerialId() {
        return asset_SerialId;
    }

    public void setAsset_SerialId(String asset_SerialId) {
        this.asset_SerialId = asset_SerialId;
    }

    public String getAsset_SerialCode() {
        return asset_SerialCode;
    }

    public void setAsset_SerialCode(String asset_SerialCode) {
        this.asset_SerialCode = asset_SerialCode;
    }

    public String getAsset_SerialName() {
        return asset_SerialName;
    }

    public void setAsset_SerialName(String asset_SerialName) {
        this.asset_SerialName = asset_SerialName;
    }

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

    public String getItem_Code() {
        return item_Code;
    }

    public void setItem_Code(String item_Code) {
        this.item_Code = item_Code;
    }

    public String getItem_Name() {
        return item_Name;
    }

    public void setItem_Name(String item_Name) {
        this.item_Name = item_Name;
    }
}
