package com.product.sfa.actionhistory.ahCouponRedeem;

public class CouponRedeemDataModel {
    String InvoiceID;
    String salNumber;
    String CurrentSecurityDeposit;
    String CreatedDate;
    String ItemID;
    String ItemCode;
    String ItemName;
    String Qty;
    String UOM;
    String LeafCount;
    String BookID;
    String BookNumber;
    String LeafID;
    String BottleID;
    String voidFlag;
    String cusId;

    public String getCusId() {
        return cusId;
    }

    public void setCusId(String cusId) {
        this.cusId = cusId;
    }

    public String getVoidFlag() {
        return voidFlag;
    }

    public void setVoidFlag(String voidFlag) {
        this.voidFlag = voidFlag;
    }

    public String getCpmName() {
        return CpmName;
    }

    public void setCpmName(String cpmName) {
        CpmName = cpmName;
    }

    String CpmName;

    public String getBottleID() {
        return BottleID;
    }

    public void setBottleID(String bottleID) {
        BottleID = bottleID;
    }

    public String getBottleName() {
        return BottleName;
    }

    public void setBottleName(String bottleName) {
        BottleName = bottleName;
    }

    public String getBottleQty() {
        return BottleQty;
    }

    public void setBottleQty(String bottleQty) {
        BottleQty = bottleQty;
    }

    String BottleName;
    String BottleQty;

    public String getInvoiceID() {
        return InvoiceID;
    }

    public void setInvoiceID(String invoiceID) {
        InvoiceID = invoiceID;
    }

    public String getSalNumber() {
        return salNumber;
    }

    public void setSalNumber(String salNumber) {
        this.salNumber = salNumber;
    }

    public String getCurrentSecurityDeposit() {
        return CurrentSecurityDeposit;
    }

    public void setCurrentSecurityDeposit(String currentSecurityDeposit) {
        CurrentSecurityDeposit = currentSecurityDeposit;
    }

    public String getCreatedDate() {
        return CreatedDate;
    }

    public void setCreatedDate(String createdDate) {
        CreatedDate = createdDate;
    }

    public String getItemID() {
        return ItemID;
    }

    public void setItemID(String itemID) {
        ItemID = itemID;
    }

    public String getItemCode() {
        return ItemCode;
    }

    public void setItemCode(String itemCode) {
        ItemCode = itemCode;
    }

    public String getItemName() {
        return ItemName;
    }

    public void setItemName(String itemName) {
        ItemName = itemName;
    }

    public String getQty() {
        return Qty;
    }

    public void setQty(String qty) {
        Qty = qty;
    }

    public String getUOM() {
        return UOM;
    }

    public void setUOM(String UOM) {
        this.UOM = UOM;
    }

    public String getLeafCount() {
        return LeafCount;
    }

    public void setLeafCount(String leafCount) {
        LeafCount = leafCount;
    }

    public String getBookID() {
        return BookID;
    }

    public void setBookID(String bookID) {
        BookID = bookID;
    }

    public String getBookNumber() {
        return BookNumber;
    }

    public void setBookNumber(String bookNumber) {
        BookNumber = bookNumber;
    }

    public String getLeafID() {
        return LeafID;
    }

    public void setLeafID(String leafID) {
        LeafID = leafID;
    }

    public String getLeafNumber() {
        return LeafNumber;
    }

    public void setLeafNumber(String leafNumber) {
        LeafNumber = leafNumber;
    }

    String LeafNumber;
}
