package com.product.sfa.KPIs.coupon.retBottle;

public class ReturnBottleDataModel {

    private String UdpID , CusCode , CusName, PrdCode , PrdName , PrdSpec , Qty;
    private String InvoiceID , cre_ID;

    public String getInvoiceID() {
        return InvoiceID;
    }

    public void setInvoiceID(String invoiceID) {
        InvoiceID = invoiceID;
    }

    public String getCre_ID() {
        return cre_ID;
    }

    public void setCre_ID(String cre_ID) {
        this.cre_ID = cre_ID;
    }

    public String getUdpID() {
        return UdpID;
    }

    public void setUdpID(String udpID) {
        UdpID = udpID;
    }

    public String getCusCode() {
        return CusCode;
    }

    public void setCusCode(String cusCode) {
        CusCode = cusCode;
    }

    public String getCusName() {
        return CusName;
    }

    public void setCusName(String cusName) {
        CusName = cusName;
    }

    public String getPrdCode() {
        return PrdCode;
    }

    public void setPrdCode(String prdCode) {
        PrdCode = prdCode;
    }

    public String getPrdName() {
        return PrdName;
    }

    public void setPrdName(String prdName) {
        PrdName = prdName;
    }

    public String getPrdSpec() {
        return PrdSpec;
    }

    public void setPrdSpec(String prdSpec) {
        PrdSpec = prdSpec;
    }

    public String getQty() {
        return Qty;
    }

    public void setQty(String qty) {
        Qty = qty;
    }
}
