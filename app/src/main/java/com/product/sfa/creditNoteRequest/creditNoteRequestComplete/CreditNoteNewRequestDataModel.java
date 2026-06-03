package com.product.sfa.creditNoteRequest.creditNoteRequestComplete;

public class CreditNoteNewRequestDataModel {
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    private int id;
    public String getItemId() {
        return ItemId;
    }

    public void setItemId(String itemId) {
        ItemId = itemId;
    }

    String ItemId;
    public String getItemCode() {
        return itemCode;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    public String getItemName() {
        return ItemName;
    }

    public void setItemName(String itemName) {
        ItemName = itemName;
    }

    public String getItemSpecification() {
        return ItemSpecification;
    }

    public void setItemSpecification(String itemSpecification) {
        ItemSpecification = itemSpecification;
    }

    public String getInvoiceNumber() {
        return InvoiceNumber;
    }

    public void setInvoiceNumber(String invoiceNumber) {
        InvoiceNumber = invoiceNumber;
    }

    public String getCsValue() {
        return csValue;
    }

    public void setCsValue(String csValue) {
        this.csValue = csValue;
    }

    public String getPcValue() {
        return pcValue;
    }

    public void setPcValue(String pcValue) {
        this.pcValue = pcValue;
    }

    public String getAmount() {
        return Amount;
    }

    public void setAmount(String amount) {
        Amount = amount;
    }

    String itemCode,ItemName,ItemSpecification,InvoiceNumber,csValue,pcValue,Amount;

    public String getInvId() {
        return InvId;
    }

    public void setInvId(String invId) {
        InvId = invId;
    }

    String InvId;
    String Huom;
    String Luom;
    String HQty;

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

    public String getGrandTotal() {
        return GrandTotal;
    }

    public void setGrandTotal(String grandTotal) {
        GrandTotal = grandTotal;
    }

    String LQty;
    String GrandTotal;

    public Double getCreditNoteValue() {
        return CreditNoteValue;
    }

    public void setCreditNoteValue(Double creditNoteValue) {
        CreditNoteValue = creditNoteValue;
    }

    Double CreditNoteValue;

    public String getReasonCode() {
        return reasonCode;
    }

    public void setReasonCode(String reasonCode) {
        this.reasonCode = reasonCode;
    }

    String reasonCode;

    public byte[] getItem_img() {
        return item_img;
    }

    public void setItem_img(byte[] item_img) {
        this.item_img = item_img;
    }

    byte[] item_img;

    public String getSoldValue() {
        return SoldValue;
    }

    public void setSoldValue(String soldValue) {
        SoldValue = soldValue;
    }

    String SoldValue;

    public String getGrandTot() {
        return GrandTot;
    }

    public void setGrandTot(String grandTot) {
        GrandTot = grandTot;
    }

    String GrandTot;

    public String getReason() {
        return Reason;
    }

    public void setReason(String reason) {
        Reason = reason;
    }

    String Reason;


}
