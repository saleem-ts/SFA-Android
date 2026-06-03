package com.product.sfa.lmd.Inventory.lmdloadout.partiallydelivered;

public class FullyDeliveredHomeArrayList {
    String customer_name, deliveryNumber,delId,otyName;
    String cusShortName, cusID,ord_ID;
    String cusCode;
    String dln_ID,empId,dspId,rrh_ID;

    public String getRrh_ID() {
        return rrh_ID;
    }

    public void setRrh_ID(String rrh_ID) {
        this.rrh_ID = rrh_ID;
    }

    public int getRetID() {
        return retID;
    }

    public void setRetID(int retID) {
        this.retID = retID;
    }

    int retID;
    String reqID;

    public String getReqID() {
        return reqID;
    }

    public void setReqID(String reqID) {
        this.reqID = reqID;
    }

    public String getDspId() {
        return dspId;
    }

    public void setDspId(String dspId) {
        this.dspId = dspId;
    }

    public String getEmpId() {
        return empId;
    }

    public void setEmpId(String empId) {
        this.empId = empId;
    }

    public String getDln_ID() {
        return dln_ID;
    }

    public void setDln_ID(String dln_ID) {
        this.dln_ID = dln_ID;
    }

    public String getCusCode() {
        return cusCode;
    }

    public void setCusCode(String cusCode) {
        this.cusCode = cusCode;
    }

    public String getOrd_ID() {
        return ord_ID;
    }

    public void setOrd_ID(String ord_ID) {
        this.ord_ID = ord_ID;
    }

    String customer_phone, customer_time;
    String createdDate;
    String loadOutType, driverID,dsp_DeliveryType,deliveyType,ReadyToLoadOut;

    public String getReadyToLoadOut() {
        return ReadyToLoadOut;
    }

    public void setReadyToLoadOut(String readyToLoadOut) {
        ReadyToLoadOut = readyToLoadOut;
    }

    public String getCustomer_name() {
        return customer_name;
    }
    public void setCustomer_name(String customer_name) {
        this.customer_name = customer_name;
    }
    public String getCusShortName() {
        return cusShortName;
    }
    public void setCusShortName(String cusShortName) {
        this.cusShortName = cusShortName;
    }
    public String getCreatedDate() {
        return createdDate;
    }
    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }

    public String getDeliveryNumber() {
        return deliveryNumber;
    }

    public void setDeliveryNumber(String deliveryNumber) {
        this.deliveryNumber = deliveryNumber;
    }

    public String getDelId() {
        return delId;
    }

    public void setDelId(String delId) {
        this.delId = delId;
    }

    public String getOtyName() {
        return otyName;
    }

    public void setOtyName(String otyName) {
        this.otyName = otyName;
    }

    public String getCusID() {
        return cusID;
    }

    public void setCusID(String cusID) {
        this.cusID = cusID;
    }

    public String getCustomer_phone() {
        return customer_phone;
    }

    public void setCustomer_phone(String customer_phone) {
        this.customer_phone = customer_phone;
    }

    public String getCustomer_time() {
        return customer_time;
    }

    public void setCustomer_time(String customer_time) {
        this.customer_time = customer_time;
    }

    public String getLoadOutType() {
        return loadOutType;
    }

    public void setLoadOutType(String loadOutType) {
        this.loadOutType = loadOutType;
    }

    public String getDriverID() {
        return driverID;
    }

    public void setDriverID(String driverID) {
        this.driverID = driverID;
    }

    public String getDsp_DeliveryType() {
        return dsp_DeliveryType;
    }

    public void setDsp_DeliveryType(String dsp_DeliveryType) {
        this.dsp_DeliveryType = dsp_DeliveryType;
    }

    public String getDeliveyType() {
        return deliveyType;
    }

    public void setDeliveyType(String deliveyType) {
        this.deliveyType = deliveyType;
    }
}
