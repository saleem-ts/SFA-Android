package com.product.sfa.lmd.Inventory.lmdloadout.partiallydelivered.partiallydelivereddetail.serial;

public class PartiallyDeliveredSerialDataModel {
    String batchCode,dspSerialId;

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
