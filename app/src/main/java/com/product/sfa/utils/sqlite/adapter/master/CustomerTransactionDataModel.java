package com.product.sfa.utils.sqlite.adapter.master;

public class CustomerTransactionDataModel {
String trn_ID;
    String trn_Name;
    String trn_OrderSeq;

    public String getTrn_ID() {
        return trn_ID;
    }

    public void setTrn_ID(String trn_ID) {
        this.trn_ID = trn_ID;
    }

    public String getTrn_Name() {
        return trn_Name;
    }

    public void setTrn_Name(String trn_Name) {
        this.trn_Name = trn_Name;
    }

    public String getTrn_OrderSeq() {
        return trn_OrderSeq;
    }

    public void setTrn_OrderSeq(String trn_OrderSeq) {
        this.trn_OrderSeq = trn_OrderSeq;
    }

    public String getTrn_Enable() {
        return trn_Enable;
    }

    public void setTrn_Enable(String trn_Enable) {
        this.trn_Enable = trn_Enable;
    }

    public String getTrn_AppIndex() {
        return trn_AppIndex;
    }

    public void setTrn_AppIndex(String trn_AppIndex) {
        this.trn_AppIndex = trn_AppIndex;
    }

    String trn_Enable;
    String trn_AppIndex;
}
