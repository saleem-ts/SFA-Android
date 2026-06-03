package com.product.sfa.merchandising.DisputeRequest.DisputeRequestForm.DisputeRequestFormDetail;

public class DisputeRequestFormDetailModel {
    String tvInvoiceNumber,checked;
    Boolean checklist;
    String oid_ID,cus_ID,inv_ID,InvoiceNumber,InvoicedDate,InvoiceAmount,InvoiceBalance;

    public String getOid_ID() {
        return oid_ID;
    }

    public void setOid_ID(String oid_ID) {
        this.oid_ID = oid_ID;
    }

    public String getCus_ID() {
        return cus_ID;
    }

    public void setCus_ID(String cus_ID) {
        this.cus_ID = cus_ID;
    }

    public String getInv_ID() {
        return inv_ID;
    }

    public void setInv_ID(String inv_ID) {
        this.inv_ID = inv_ID;
    }

    public String getInvoiceNumber() {
        return InvoiceNumber;
    }

    public void setInvoiceNumber(String invoiceNumber) {
        InvoiceNumber = invoiceNumber;
    }

    public String getInvoicedDate() {
        return InvoicedDate;
    }

    public void setInvoicedDate(String invoicedDate) {
        InvoicedDate = invoicedDate;
    }

    public String getInvoiceAmount() {
        return InvoiceAmount;
    }

    public void setInvoiceAmount(String invoiceAmount) {
        InvoiceAmount = invoiceAmount;
    }

    public String getInvoiceBalance() {
        return InvoiceBalance;
    }

    public void setInvoiceBalance(String invoiceBalance) {
        InvoiceBalance = invoiceBalance;
    }

    public Boolean getChecklist() {
        return checklist;
    }

    public void setChecklist(Boolean checklist) {
        this.checklist = checklist;
    }

    public String getChecked() {
        return checked;
    }

    public void setChecked(String checked) {
        this.checked = checked;
    }

    public String getTvInvoiceNumber() {
        return tvInvoiceNumber;
    }

    public void setTvInvoiceNumber(String tvInvoiceNumber) {
        this.tvInvoiceNumber = tvInvoiceNumber;
    }
}
