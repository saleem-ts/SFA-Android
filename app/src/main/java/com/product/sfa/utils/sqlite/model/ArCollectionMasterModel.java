package com.product.sfa.utils.sqlite.model;

public class ArCollectionMasterModel {
    private int pKey;

    public String getInvIdNew() {
        return invIdNew;
    }

    public void setInvIdNew(String invIdNew) {
        this.invIdNew = invIdNew;
    }

    private String invId,customer_credit_days,customer_id,invIdNew;

    public String getCustomer_credit_days() {
        return customer_credit_days;
    }

    public void setCustomer_credit_days(String customer_credit_days) {
        this.customer_credit_days = customer_credit_days;
    }


    public String getCustomer_id() {
        return customer_id;
    }

    public void setCustomer_id(String customer_id) {
        this.customer_id = customer_id;
    }

    public String getPdcAmount() {
        return pdcAmount;
    }

    public void setPdcAmount(String pdcAmount) {
        this.pdcAmount = pdcAmount;
    }


    public String getSortdate() {
        return sortdate;
    }

    public void setSortdate(String sortdate) {
        this.sortdate = sortdate;
    }

    private String sortdate;

    private String pdcAmount;
    private String invNumber;
    private String date;
    private String invTotalAmt;
    private String invBalance;

    public String getOid_InvoiceDueDate() {
        return oid_InvoiceDueDate;
    }

    public void setOid_InvoiceDueDate(String oid_InvoiceDueDate) {
        this.oid_InvoiceDueDate = oid_InvoiceDueDate;
    }

    private String oid_InvoiceDueDate;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    private String cusID,mode_status,status;

    public int getpKey() {
        return pKey;
    }

    public void setpKey(int pKey) {
        this.pKey = pKey;
    }

    public String getInvId() {
        return invId;
    }

    public void setInvId(String invId) {
        this.invId = invId;
    }

    public String getInvNumber() {
        return invNumber;
    }

    public void setInvNumber(String invNumber) {
        this.invNumber = invNumber;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getInvTotalAmt() {
        return invTotalAmt;
    }

    public void setInvTotalAmt(String invTotalAmt) {
        this.invTotalAmt = invTotalAmt;
    }

    public String getInvBalance() {
        return invBalance;
    }

    public void setInvBalance(String invBalance) {
        this.invBalance = invBalance;
    }

    public String getCusID() {
        return cusID;
    }

    public void setCusID(String cusID) {
        this.cusID = cusID;
    }

    public String getMode_status() {
        return mode_status;
    }

    public void setMode_status(String mode_status) {
        this.mode_status = mode_status;
    }

    public String getCsh_DueDateSettings() {
        return Csh_DueDateSettings;
    }

    public void setCsh_DueDateSettings(String csh_DueDateSettings) {
        Csh_DueDateSettings = csh_DueDateSettings;
    }

    String Csh_DueDateSettings;

    public ArCollectionMasterModel() {
    }

}
