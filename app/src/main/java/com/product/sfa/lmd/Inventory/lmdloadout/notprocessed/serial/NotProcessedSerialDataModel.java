package com.product.sfa.lmd.Inventory.lmdloadout.notprocessed.serial;

public class NotProcessedSerialDataModel {
    String batchCode,dspSerialId,liQty,itemId,adjQty;

    public String getAdjQty() {
        return adjQty;
    }

    public void setAdjQty(String adjQty) {
        this.adjQty = adjQty;
    }

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public String getLiQty() {
        return liQty;
    }

    public void setLiQty(String liQty) {
        this.liQty = liQty;
    }

    public String getBatchDate() {
        return batchDate;
    }

    public void setBatchDate(String batchDate) {
        this.batchDate = batchDate;
    }

    String batchDate,checked;

    public String getChecked() {
        return checked;
    }

    public String getDspSerialId() {
        return dspSerialId;
    }

    public void setDspSerialId(String dspSerialId) {
        this.dspSerialId = dspSerialId;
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
