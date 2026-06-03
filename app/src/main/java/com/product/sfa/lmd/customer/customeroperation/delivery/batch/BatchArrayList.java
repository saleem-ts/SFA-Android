package com.product.sfa.lmd.customer.customeroperation.delivery.batch;

public class BatchArrayList {
    String batchCode;
    String ExpDate;

    public String getBatchCode() {
        return batchCode;
    }

    public void setBatchCode(String batchCode) {
        this.batchCode = batchCode;
    }

    public String getExpDate() {
        return ExpDate;
    }

    public void setExpDate(String expDate) {
        ExpDate = expDate;
    }

    public String getSysQty() {
        return SysQty;
    }

    public void setSysQty(String sysQty) {
        SysQty = sysQty;
    }

    public String getAdjQty() {
        return AdjQty;
    }

    public void setAdjQty(String adjQty) {
        AdjQty = adjQty;
    }

    public String getDelQty() {
        return DelQty;
    }

    public void setDelQty(String delQty) {
        DelQty = delQty;
    }

    public String getSysUom() {
        return SysUom;
    }

    public void setSysUom(String sysUom) {
        SysUom = sysUom;
    }

    String SysQty;
    String AdjQty;
    String DelQty;
    String SysUom;
}
