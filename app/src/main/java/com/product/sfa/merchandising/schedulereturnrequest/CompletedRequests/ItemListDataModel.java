package com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests;

public class ItemListDataModel {
    String PrdId,spec;

    public String getSpec() {
        return spec;
    }

    public void setSpec(String spec) {
        this.spec = spec;
    }

    public String getPrdId() {
        return PrdId;
    }

    public void setPrdId(String prdId) {
        PrdId = prdId;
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

    String PrdCode;
    String PrdName;
    String InvID,InvNumber,Huom,Luom,HQty,LQty,Amount;

    public String getInvID() {
        return InvID;
    }

    public void setInvID(String invID) {
        InvID = invID;
    }

    public String getInvNumber() {
        return InvNumber;
    }

    public void setInvNumber(String invNumber) {
        InvNumber = invNumber;
    }

    public String getHuom() {
        return Huom;
    }

    public void setHuom(String huom) {
        Huom = huom;
    }

    public String getLuom() {
        return Luom;
    }

    public void setLuom(String luom) {
        Luom = luom;
    }

    public String getHQty() {
        return HQty;
    }

    public void setHQty(String HQty) {
        this.HQty = HQty;
    }

    public String getLQty() {
        return LQty;
    }

    public void setLQty(String LQty) {
        this.LQty = LQty;
    }

    public String getAmount() {
        return Amount;
    }

    public void setAmount(String amount) {
        Amount = amount;
    }

    public String getReturn_Type() {
        return Return_Type;
    }

    public void setReturn_Type(String return_Type) {
        Return_Type = return_Type;
    }

    String Return_Type;

    public String getValue() {
        return Value;
    }

    public void setValue(String value) {
        Value = value;
    }

    String Value;

    public String getReasonCode() {
        return ReasonCode;
    }

    public void setReasonCode(String reasonCode) {
        ReasonCode = reasonCode;
    }

    public byte[] getItem_img() {
        return item_img;
    }

    public void setItem_img(byte[] item_img) {
        this.item_img = item_img;
    }

    byte[] item_img;

    String ReasonCode;
    String rrd_HUOM;

    public String getRrd_HUOM() {
        return rrd_HUOM;
    }

    public void setRrd_HUOM(String rrd_HUOM) {
        this.rrd_HUOM = rrd_HUOM;
    }

    public String getRrd_HQty() {
        return rrd_HQty;
    }

    public void setRrd_HQty(String rrd_HQty) {
        this.rrd_HQty = rrd_HQty;
    }

    public String getRrd_LUOM() {
        return rrd_LUOM;
    }

    public void setRrd_LUOM(String rrd_LUOM) {
        this.rrd_LUOM = rrd_LUOM;
    }

    public String getRrd_LQty() {
        return rrd_LQty;
    }

    public void setRrd_LQty(String rrd_LQty) {
        this.rrd_LQty = rrd_LQty;
    }

    public String getRrd_HigherPrice() {
        return rrd_HigherPrice;
    }

    public void setRrd_HigherPrice(String rrd_HigherPrice) {
        this.rrd_HigherPrice = rrd_HigherPrice;
    }

    public String getRrd_LowerPrice() {
        return rrd_LowerPrice;
    }

    public void setRrd_LowerPrice(String rrd_LowerPrice) {
        this.rrd_LowerPrice = rrd_LowerPrice;
    }

    public String getRrd_LineTotal() {
        return rrd_LineTotal;
    }

    public void setRrd_LineTotal(String rrd_LineTotal) {
        this.rrd_LineTotal = rrd_LineTotal;
    }

    public String getRrd_Vat() {
        return rrd_Vat;
    }

    public void setRrd_Vat(String rrd_Vat) {
        this.rrd_Vat = rrd_Vat;
    }

    public String getRrd_GrandTotal() {
        return rrd_GrandTotal;
    }

    public void setRrd_GrandTotal(String rrd_GrandTotal) {
        this.rrd_GrandTotal = rrd_GrandTotal;
    }

    String rrd_HQty;
    String rrd_LUOM;
    String rrd_LQty;
    String rrd_HigherPrice;
    String rrd_LowerPrice;
    String rrd_LineTotal;
    String rrd_Vat;
    String rrd_GrandTotal;
}
