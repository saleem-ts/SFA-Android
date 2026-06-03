package com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests;

public class ReturnRequestHeaderDataModel {
String RetType;
    String HeaderId;
    String invoiceNumber;

    public String getReturnBatchSetting() {
        return ReturnBatchSetting;
    }

    public void setReturnBatchSetting(String returnBatchSetting) {
        ReturnBatchSetting = returnBatchSetting;
    }

    String ReturnBatchSetting;
    String req_id;
    String subtotal;
    String vat;

    public String getInvoiceType() {
        return InvoiceType;
    }

    public void setInvoiceType(String invoiceType) {
        InvoiceType = invoiceType;
    }

    String InvoiceType;
    String total;

    public String getDate() {
        return Date;
    }

    public void setDate(String date) {
        Date = date;
    }

    String Date;
    String rquest_id;

    public String getRquest_id() {
        return rquest_id;
    }

    public void setRquest_id(String rquest_id) {
        this.rquest_id = rquest_id;
    }


    public String getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(String subtotal) {
        this.subtotal = subtotal;
    }

    public String getVat() {
        return vat;
    }

    public void setVat(String vat) {
        this.vat = vat;
    }

    public String getTotal() {
        return total;
    }

    public void setTotal(String total) {
        this.total = total;
    }

    public String getReq_id() {
        return req_id;
    }

    public void setReq_id(String req_id) {
        this.req_id = req_id;
    }

    public String getInvoiceNumber() {
        return invoiceNumber;
    }

    public void setInvoiceNumber(String invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
    }

    public String getRetType() {
        return RetType;
    }

    public void setRetType(String retType) {
        RetType = retType;
    }

    public String getHeaderId() {
        return HeaderId;
    }

    public void setHeaderId(String headerId) {
        HeaderId = headerId;
    }

    public String getInvoiceId() {
        return InvoiceId;
    }

    public void setInvoiceId(String invoiceId) {
        InvoiceId = invoiceId;
    }

    String InvoiceId;
    String cus_Code,
            cus_Name,
            Signature,
            Attachment,
            Remark,
            Time;

    public String getCus_Code() {
        return cus_Code;
    }

    public void setCus_Code(String cus_Code) {
        this.cus_Code = cus_Code;
    }

    public String getCus_Name() {
        return cus_Name;
    }

    public void setCus_Name(String cus_Name) {
        this.cus_Name = cus_Name;
    }

    public String getSignature() {
        return Signature;
    }

    public void setSignature(String signature) {
        Signature = signature;
    }

    public String getAttachment() {
        return Attachment;
    }

    public void setAttachment(String attachment) {
        Attachment = attachment;
    }

    public String getRemark() {
        return Remark;
    }

    public void setRemark(String remark) {
        Remark = remark;
    }

    public String getTime() {
        return Time;
    }

    public void setTime(String time) {
        Time = time;
    }
}

