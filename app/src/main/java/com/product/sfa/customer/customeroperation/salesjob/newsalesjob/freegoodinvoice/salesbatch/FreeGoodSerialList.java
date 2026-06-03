package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.freegoodinvoice.salesbatch;


public class FreeGoodSerialList {
    String batchCode,reqNumber;
    String itemId;
    String liQty,type,isChecked;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getReqNumber() {
        return reqNumber;
    }

    public String getIsChecked() {
        return isChecked;
    }

    public void setIsChecked(String isChecked) {
        this.isChecked = isChecked;
    }

    public void setReqNumber(String reqNumber) {
        this.reqNumber = reqNumber;
    }

    String adjQty;
    String dspDetailId;
    String dspSerialId,retUom,retQty,cusId;

    public String getCusId() {
        return cusId;
    }

    public void setCusId(String cusId) {
        this.cusId = cusId;
    }

    public String getRetUom() {
        return retUom;
    }

    public void setRetUom(String retUom) {
        this.retUom = retUom;
    }

    public String getRetQty() {
        return retQty;
    }

    public void setRetQty(String retQty) {
        this.retQty = retQty;
    }

    public String getDsp_id() {
        return dsp_id;
    }

    public void setDsp_id(String dsp_id) {
        this.dsp_id = dsp_id;
    }

    String dsp_id;

    public String getBatchDate() {
        return batchDate;
    }

    public void setBatchDate(String batchDate) {
        this.batchDate = batchDate;
    }

    String batchDate,checked;

    public String getLiQty() {
        return liQty;
    }

    public String getDspDetailId() {
        return dspDetailId;
    }

    public void setDspDetailId(String dspDetailId) {
        this.dspDetailId = dspDetailId;
    }

    public String getDspSerialId() {
        return dspSerialId;
    }

    public void setDspSerialId(String dspSerialId) {
        this.dspSerialId = dspSerialId;
    }

    public String getAdjQty() {
        return adjQty;
    }

    public void setAdjQty(String adjQty) {
        this.adjQty = adjQty;
    }

    public void setLiQty(String liQty) {
        this.liQty = liQty;
    }

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public String getChecked() {
        return checked;
    }

    public void setChecked(String checked) {
        this.checked = checked;
    }

    public String getBatchCode() {
        return batchCode;
    }

    public void setBatchCode(String batchCode) {
        this.batchCode = batchCode;
    }
}
