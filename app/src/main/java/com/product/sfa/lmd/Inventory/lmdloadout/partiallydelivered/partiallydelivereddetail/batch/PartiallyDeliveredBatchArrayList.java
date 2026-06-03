package com.product.sfa.lmd.Inventory.lmdloadout.partiallydelivered.partiallydelivereddetail.batch;

public class PartiallyDeliveredBatchArrayList {
    String Batch_Code;
    String Batch_Date;
    String Batch_Uom;
    String Batch_UomVal;
    String BatchUomUpc;

    public String getTransType() {
        return transType;
    }

    public void setTransType(String transType) {
        this.transType = transType;
    }

    String transType;
    String delQty,spec,lineNumber,checked,orderedQty,requestNumber,itemId,sysQty,adjQty,cusID,liQty,dspId,batchUomId,dspDetailId,dspSerialId,batchQty;
    int index;

    public String getDelQty() {
        return delQty;
    }

    public void setDelQty(String delQty) {
        this.delQty = delQty;
    }

    public String getSpec() {
        return spec;
    }

    public String getBatchUomUpc() {
        return BatchUomUpc;
    }

    public void setBatchUomUpc(String batchUomUpc) {
        BatchUomUpc = batchUomUpc;
    }

    public void setSpec(String spec) {
        this.spec = spec;
    }

    public String getLineNumber() {
        return lineNumber;
    }

    public void setLineNumber(String lineNumber) {
        this.lineNumber = lineNumber;
    }

    public String getChecked() {
        return checked;
    }

    public void setChecked(String checked) {
        this.checked = checked;
    }

    public String getOrderedQty() {
        return orderedQty;
    }

    public void setOrderedQty(String orderedQty) {
        this.orderedQty = orderedQty;
    }

    public String getRequestNumber() {
        return requestNumber;
    }

    public void setRequestNumber(String requestNumber) {
        this.requestNumber = requestNumber;
    }

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public String getSysQty() {
        return sysQty;
    }

    public void setSysQty(String sysQty) {
        this.sysQty = sysQty;
    }

    public String getAdjQty() {
        return adjQty;
    }

    public void setAdjQty(String adjQty) {
        this.adjQty = adjQty;
    }

    public String getCusID() {
        return cusID;
    }

    public void setCusID(String cusID) {
        this.cusID = cusID;
    }

    public String getLiQty() {
        return liQty;
    }

    public void setLiQty(String liQty) {
        this.liQty = liQty;
    }

    public String getDspId() {
        return dspId;
    }

    public void setDspId(String dspId) {
        this.dspId = dspId;
    }

    public String getBatchUomId() {
        return batchUomId;
    }

    public void setBatchUomId(String batchUomId) {
        this.batchUomId = batchUomId;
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

    public String getBatchQty() {
        return batchQty;
    }

    public void setBatchQty(String batchQty) {
        this.batchQty = batchQty;
    }

    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public String getBatch_Code() {
        return Batch_Code;
    }

    public void setBatch_Code(String batch_Code) {
        Batch_Code = batch_Code;
    }

    public String getBatch_Date() {
        return Batch_Date;
    }

    public void setBatch_Date(String batch_Date) {
        Batch_Date = batch_Date;
    }

    public String getBatch_Uom() {
        return Batch_Uom;
    }

    public void setBatch_Uom(String batch_Uom) {
        Batch_Uom = batch_Uom;
    }

    public String getBatch_UomVal() {
        return Batch_UomVal;
    }

    public void setBatch_UomVal(String batch_UomVal) {
        Batch_UomVal = batch_UomVal;
    }
}
