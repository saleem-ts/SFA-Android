package com.product.sfa.merchandising.DisputeRequest.DisputeRequestCompleted.DisputeRequestCompletedDetailInvoice;

public class DisReqCompletedDetailInvoiceModel {
    String RequestID,oid_ID,balance,InvoicedDate,InvoiceID,InvoiceAmount;

    public String getRequestID() {
        return RequestID;
    }

    public void setRequestID(String requestID) {
        RequestID = requestID;
    }

    public String getOid_ID() {
        return oid_ID;
    }

    public void setOid_ID(String oid_ID) {
        this.oid_ID = oid_ID;
    }

    public String getBalance() {
        return balance;
    }

    public void setBalance(String balance) {
        this.balance = balance;
    }

    public String getInvoicedDate() {
        return InvoicedDate;
    }

    public void setInvoicedDate(String invoicedDate) {
        InvoicedDate = invoicedDate;
    }

    public String getInvoiceID() {
        return InvoiceID;
    }

    public void setInvoiceID(String invoiceID) {
        InvoiceID = invoiceID;
    }

    public String getInvoiceAmount() {
        return InvoiceAmount;
    }

    public void setInvoiceAmount(String invoiceAmount) {
        InvoiceAmount = invoiceAmount;
    }
}
