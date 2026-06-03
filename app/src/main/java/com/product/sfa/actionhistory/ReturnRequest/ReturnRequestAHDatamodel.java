package com.product.sfa.actionhistory.ReturnRequest;

public class ReturnRequestAHDatamodel {
    String InvoiceNumber;
    String RequestNumber;

    public String getReturnBatchSetting() {
        return ReturnBatchSetting;
    }

    public void setReturnBatchSetting(String returnBatchSetting) {
        ReturnBatchSetting = returnBatchSetting;
    }

    String ReturnBatchSetting;

    public String getInvoiceType() {
        return InvoiceType;
    }

    public void setInvoiceType(String invoiceType) {
        InvoiceType = invoiceType;
    }

    String InvoiceType;

    public String getReturnTypeAr() {
        return ReturnTypeAr;
    }

    public void setReturnTypeAr(String returnTypeAr) {
        ReturnTypeAr = returnTypeAr;
    }

    String ReturnTypeAr;
    String date;

    public String getInvoiceNumber() {
        return InvoiceNumber;
    }

    public void setInvoiceNumber(String invoiceNumber) {
        InvoiceNumber = invoiceNumber;
    }

    public String getRequestNumber() {
        return RequestNumber;
    }

    public void setRequestNumber(String requestNumber) {
        RequestNumber = requestNumber;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getCus_ID() {
        return cus_ID;
    }

    public void setCus_ID(String cus_ID) {
        this.cus_ID = cus_ID;
    }

    public String getRequest_ID() {
        return Request_ID;
    }

    public void setRequest_ID(String request_ID) {
        Request_ID = request_ID;
    }

    public String getInv_ID() {
        return inv_ID;
    }

    public void setInv_ID(String inv_ID) {
        this.inv_ID = inv_ID;
    }

    public String getReturnType() {
        return ReturnType;
    }

    public void setReturnType(String returnType) {
        ReturnType = returnType;
    }

    String cus_ID;
    String Request_ID;
    String inv_ID;
    String ReturnType;
    String cus_Code,
            cus_Name,
            SubTotal,
            Vat,
            Total,
            Signature,
            Attachment,
            Remark,time;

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

    public String getSubTotal() {
        return SubTotal;
    }

    public void setSubTotal(String subTotal) {
        SubTotal = subTotal;
    }

    public String getVat() {
        return Vat;
    }

    public void setVat(String vat) {
        Vat = vat;
    }

    public String getTotal() {
        return Total;
    }

    public void setTotal(String total) {
        Total = total;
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
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

}
