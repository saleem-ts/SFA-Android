package com.product.sfa.utils.sqlite.model.merchandisingdatamodel;

public class ProductLocationDataModel {
    private int id;
    private String cil_ID;
    private String cil_Name;
    private String cil_Code;
    private String cil_Mand;
    private String isDone;
    private String date, time, transactionId, customerId, customerName;
    private String  customerCode;

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerCode() {
        return customerCode;
    }

    public void setCustomerCode(String customerCode) {
        this.customerCode = customerCode;
    }

    public String getCil_name_arabic() {
        return cil_name_arabic;
    }

    public void setCil_name_arabic(String cil_name_arabic) {
        this.cil_name_arabic = cil_name_arabic;
    }

    private String cil_name_arabic;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCil_ID() {
        return cil_ID;
    }

    public void setCil_ID(String cil_ID) {
        this.cil_ID = cil_ID;
    }

    public String getCil_Name() {
        return cil_Name;
    }

    public void setCil_Name(String cil_Name) {
        this.cil_Name = cil_Name;
    }

    public String getCil_Code() {
        return cil_Code;
    }

    public void setCil_Code(String cil_Code) {
        this.cil_Code = cil_Code;
    }

    public String getCil_Mand() {
        return cil_Mand;
    }

    public void setCil_Mand(String cil_Mand) {
        this.cil_Mand = cil_Mand;
    }

    public String getIsDone() {
        return isDone;
    }

    public void setIsDone(String isDone) {
        this.isDone = isDone;
    }
}
