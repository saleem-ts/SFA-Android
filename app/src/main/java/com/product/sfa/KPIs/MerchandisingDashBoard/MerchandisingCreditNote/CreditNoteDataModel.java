package com.product.sfa.KPIs.MerchandisingDashBoard.MerchandisingCreditNote;

public class CreditNoteDataModel {
    String TranscId;
    String Amount;
    String Status;

    public String getTransNumber() {
        return TransNumber;
    }

    public void setTransNumber(String transNumber) {
        TransNumber = transNumber;
    }

    public String TransNumber;

    public String getTranscId() {
        return TranscId;
    }

    public void setTranscId(String transcId) {
        TranscId = transcId;
    }

    public String getAmount() {
        return Amount;
    }

    public void setAmount(String amount) {
        Amount = amount;
    }

    public String getStatus() {
        return Status;
    }

    public void setStatus(String status) {
        Status = status;
    }

    public String getCreatedDate() {
        return CreatedDate;
    }

    public void setCreatedDate(String createdDate) {
        CreatedDate = createdDate;
    }

    String CreatedDate;
    String cusID;

    public String getCusID() {
        return cusID;
    }

    public void setCusID(String cusID) {
        this.cusID = cusID;
    }

    public String getSubTotal() {
        return subTotal;
    }

    public void setSubTotal(String subTotal) {
        this.subTotal = subTotal;
    }

    public String getVat() {
        return vat;
    }

    public void setVat(String vat) {
        this.vat = vat;
    }

    String subTotal;
    String vat;

}
