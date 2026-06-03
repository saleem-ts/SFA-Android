package com.product.sfa.utils.sqlite.model;

public class ARCollectionDetailDataModel {
    private int pKey;
    private String invId, allocatedAmt, status, headerID, transactionID, cusID,invAmt,invNumber,invDate,masterInvAmt,balanceAmt;
    private String image1Status;
    private String image1;

    public String getAmount_paid() {
        return amount_paid;
    }

    public void setAmount_paid(String amount_paid) {
        this.amount_paid = amount_paid;
    }

    private String amount_paid;

    public String getArd_Amount() {
        return ard_Amount;
    }

    public void setArd_Amount(String ard_Amount) {
        this.ard_Amount = ard_Amount;
    }

    private String ard_Amount;

    public String getArd_Pdc_amount() {
        return ard_Pdc_amount;
    }

    public void setArd_Pdc_amount(String ard_Pdc_amount) {
        this.ard_Pdc_amount = ard_Pdc_amount;
    }

    private String ard_Pdc_amount;

    public String getArd_Id() {
        return ard_Id;
    }

    public void setArd_Id(String ard_Id) {
        this.ard_Id = ard_Id;
    }

    private String ard_Id;

    public String getArhId() {
        return ArhId;
    }

    public void setArhId(String arhId) {
        ArhId = arhId;
    }

    private String ArhId;
    private String image1URL;

    public String getMode_status() {
        return mode_status;
    }

    public void setMode_status(String mode_status) {
        this.mode_status = mode_status;
    }

    private String mode_status;

    public String getBalanceAmt() {
        return balanceAmt;
    }

    public void setBalanceAmt(String balanceAmt) {
        this.balanceAmt = balanceAmt;
    }

    public String getImage1Status() {
        return image1Status;
    }

    public void setImage1Status(String image1Status) {
        this.image1Status = image1Status;
    }

    public String getImage1() {
        return image1;
    }

    public void setImage1(String image1) {
        this.image1 = image1;
    }

    public String getImage1URL() {
        return image1URL;
    }

    public void setImage1URL(String image1URL) {
        this.image1URL = image1URL;
    }

    public String getInvAmt() {
        return invAmt;
    }

    public void setInvAmt(String invAmt) {
        this.invAmt = invAmt;
    }

    public String getInvNumber() {
        return invNumber;
    }

    public void setInvNumber(String invNumber) {
        this.invNumber = invNumber;
    }

    public String getInvDate() {
        return invDate;
    }

    public void setInvDate(String invDate) {
        this.invDate = invDate;
    }

    public ARCollectionDetailDataModel() {
    }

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

    public String getAllocatedAmt() {
        return allocatedAmt;
    }

    public void setAllocatedAmt(String allocatedAmt) {
        this.allocatedAmt = allocatedAmt;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getHeaderID() {
        return headerID;
    }

    public void setHeaderID(String headerID) {
        this.headerID = headerID;
    }

    public String getTransactionID() {
        return transactionID;
    }

    public void setTransactionID(String transactionID) {
        this.transactionID = transactionID;
    }

    public String getCusID() {
        return cusID;
    }

    public void setCusID(String cusID) {
        this.cusID = cusID;
    }
}
