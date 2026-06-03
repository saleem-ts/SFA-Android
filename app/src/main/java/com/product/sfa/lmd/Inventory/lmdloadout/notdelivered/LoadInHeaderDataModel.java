package com.product.sfa.lmd.Inventory.lmdloadout.notdelivered;

public class LoadInHeaderDataModel {
    String orderId;
    String cusId,cusName,cusCode;
    String pkey;
    String delId;
    String loadType;
    String dspId,totalamount;
    String pickLocation;
    String IsPickupOrder;

    public String getIsHelper() {
        return isHelper;
    }

    public void setIsHelper(String isHelper) {
        this.isHelper = isHelper;
    }

    String IsCashPaid,isHelper;
    String Lponumber,VanToVanFlag,type;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getVanToVanFlag() {
        return VanToVanFlag;
    }

    public void setVanToVanFlag(String vanToVanFlag) {
        VanToVanFlag = vanToVanFlag;
    }

    public String getLponumber() {
        return Lponumber;
    }

    public void setLponumber(String lponumber) {
        Lponumber = lponumber;
    }

    public String getIsPickupOrder() {
        return IsPickupOrder;
    }

    public void setIsPickupOrder(String isPickupOrder) {
        IsPickupOrder = isPickupOrder;
    }

    public String getIsCashPaid() {
        return IsCashPaid;
    }

    public void setIsCashPaid(String isCashPaid) {
        IsCashPaid = isCashPaid;
    }

    public String getPickLocation() {
        return pickLocation;
    }

    public void setPickLocation(String pickLocation) {
        this.pickLocation = pickLocation;
    }

    public String getTotalamount() {
        return totalamount;
    }

    public void setTotalamount(String totalamount) {
        this.totalamount = totalamount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    String signature,comment,status;

    public String getSignature() {
        return signature;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public String getDspId() {
        return dspId;
    }

    public void setDspId(String dspId) {
        this.dspId = dspId;
    }

    public String getCusName() {
        return cusName;
    }

    public void setCusName(String cusName) {
        this.cusName = cusName;
    }

    public String getCusCode() {
        return cusCode;
    }

    public void setCusCode(String cusCode) {
        this.cusCode = cusCode;
    }

    public String getLoadType() {
        return loadType;
    }

    public void setLoadType(String loadType) {
        this.loadType = loadType;
    }

    public String getDelId() {
        return delId;
    }

    public void setDelId(String delId) {
        this.delId = delId;
    }

    String time,date;

    public String getPkey() {
        return pkey;
    }

    public void setPkey(String pkey) {
        this.pkey = pkey;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getCusId() {
        return cusId;
    }

    public void setCusId(String cusId) {
        this.cusId = cusId;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}
