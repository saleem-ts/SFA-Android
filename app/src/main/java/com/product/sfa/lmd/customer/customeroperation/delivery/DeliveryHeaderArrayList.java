package com.product.sfa.lmd.customer.customeroperation.delivery;

public class DeliveryHeaderArrayList {
    String orderNo;
    String InvNo,total_amount;
    String Date,dispatch_id,invoiceStatus,dspOrdId,salId,Nd_status,Delivery_status,invoiceId,dlnId,ApprovalStatus,delNoteInvoiceType,HeadId,cusId;

    public String getCusId() {
        return cusId;
    }

    public String getTotal_amount() {
        return total_amount;
    }

    public void setTotal_amount(String total_amount) {
        this.total_amount = total_amount;
    }

    public void setCusId(String cusId) {
        this.cusId = cusId;
    }

    public String getHeadId() {
        return HeadId;
    }

    public void setHeadId(String headId) {
        HeadId = headId;
    }

    public String getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(String paymentType) {
        this.paymentType = paymentType;
    }

    String paymentType;

    public String getDelNoteInvoiceType() {
        return delNoteInvoiceType;
    }

    public void setDelNoteInvoiceType(String delNoteInvoiceType) {
        this.delNoteInvoiceType = delNoteInvoiceType;
    }

    public String getDspId() {
        return dspId;
    }

    public String getNd_status() {
        return Nd_status;
    }

    public String getDlnId() {
        return dlnId;
    }

    public String getApprovalStatus() {
        return ApprovalStatus;
    }

    public void setApprovalStatus(String approvalStatus) {
        ApprovalStatus = approvalStatus;
    }

    public void setDlnId(String dlnId) {
        this.dlnId = dlnId;
    }

    public String getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(String invoiceId) {
        this.invoiceId = invoiceId;
    }

    public String getDelivery_status() {
        return Delivery_status;
    }

    public void setDelivery_status(String delivery_status) {
        Delivery_status = delivery_status;
    }

    public void setNd_status(String nd_status) {
        Nd_status = nd_status;
    }

    public String getSalId() {
        return salId;
    }

    public void setSalId(String salId) {
        this.salId = salId;
    }

    public String getDspOrdId() {
        return dspOrdId;
    }

    public void setDspOrdId(String dspOrdId) {
        this.dspOrdId = dspOrdId;
    }

    public String getDispatch_id() {
        return dispatch_id;
    }

    public void setDispatch_id(String dispatch_id) {
        this.dispatch_id = dispatch_id;
    }

    public void setDspId(String dspId) {
        this.dspId = dspId;
    }

    String Time,dspId;

    public String getOrderNo() {
        return orderNo;
    }

    public String getInvoiceStatus() {
        return invoiceStatus;
    }

    public void setInvoiceStatus(String invoiceStatus) {
        this.invoiceStatus = invoiceStatus;
    }

    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo;
    }

    public String getInvNo() {
        return InvNo;
    }

    public void setInvNo(String invNo) {
        InvNo = invNo;
    }

    public String getDate() {
        return Date;
    }

    public void setDate(String date) {
        Date = date;
    }

    public String getTime() {
        return Time;
    }

    public void setTime(String time) {
        Time = time;
    }



    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getOrderType() {
        return OrderType;
    }

    public void setOrderType(String orderType) {
        OrderType = orderType;
    }


    String status;
    String OrderType;
}
