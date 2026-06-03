package com.product.sfa.lmd.action_history.AHReturn;

public class GoodReturnSerialDataModel {
    String batchCode;

    public String getBatchCode() {
        return batchCode;
    }

    public void setBatchCode(String batchCode) {
        this.batchCode = batchCode;
    }

    public String getDspSerialId() {
        return dspSerialId;
    }

    public void setDspSerialId(String dspSerialId) {
        this.dspSerialId = dspSerialId;
    }

    public String getBatchDate() {
        return batchDate;
    }

    public void setBatchDate(String batchDate) {
        this.batchDate = batchDate;
    }

    public String getChecked() {
        return checked;
    }

    public void setChecked(String checked) {
        this.checked = checked;
    }

    String dspSerialId;
    String batchDate,checked;
}
