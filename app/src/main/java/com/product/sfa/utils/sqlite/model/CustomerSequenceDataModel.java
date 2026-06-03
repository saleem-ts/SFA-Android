package com.product.sfa.utils.sqlite.model;

public class CustomerSequenceDataModel {
    private int pKey;
    private String cusID;
    private int seqno;

    public int getpKey() {
        return pKey;
    }

    public void setpKey(int pKey) {
        this.pKey = pKey;
    }

    public String getCusID() {
        return cusID;
    }

    public void setCusID(String cusID) {
        this.cusID = cusID;
    }

    public int getSeqno() {
        return seqno;
    }

    public void setSeqno(int seqno) {
        this.seqno = seqno;
    }

    public String getIsvisited() {
        return isvisited;
    }

    public void setIsvisited(String isvisited) {
        this.isvisited = isvisited;
    }

    private String isvisited;

}
