package com.product.sfa.utils.sqlite.model;

public class DeliveryHeaderDataModel {
    private int pKey;
    private String transaction_id;
    private String dsp_dispatch_id;
    private String cus_name;
    private String order_id;
    private String cus_short_name;
    private String dsp_id;
    private String cus_id;
    private String oty_id;
    private String date;
    private String time;
    private String create_date_time;
    private String geoCode;
    private String geoCodeName;
    private String remark;
    private String sub_Total;
    private String vat;
    private String total_amount;
    private String receive_amount;
    private String cse_id;
    private String creation_mode;
    private String cus_code;
    private String signature_url;
    private String upload_status;
    private byte[] signature;
    private String isInvoiceEnabled;
    private String dsp_DeliveryType;
    private String DeliveyType;
    private String isPartiallyDelivered;

    public String getTransactionCurrency() {
        return transactionCurrency;
    }

    public void setTransactionCurrency(String transactionCurrency) {
        this.transactionCurrency = transactionCurrency;
    }

    public String getTransactionAmt() {
        return transactionAmt;
    }

    public void setTransactionAmt(String transactionAmt) {
        this.transactionAmt = transactionAmt;
    }

    public String getConversionFactor() {
        return conversionFactor;
    }

    public void setConversionFactor(String conversionFactor) {
        this.conversionFactor = conversionFactor;
    }

    private String transactionCurrency;
    private String transactionAmt;
    private String conversionFactor,delNoteInvoiceType;

    public String getDelNoteInvoiceType() {
        return delNoteInvoiceType;
    }

    public void setDelNoteInvoiceType(String delNoteInvoiceType) {
        this.delNoteInvoiceType = delNoteInvoiceType;
    }

    public String getIsPartiallyDelivered() {
        return isPartiallyDelivered;
    }

    public void setIsPartiallyDelivered(String isPartiallyDelivered) {
        this.isPartiallyDelivered = isPartiallyDelivered;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }
    public String getCus_code() {
        return cus_code;
    }

    public void setCus_code(String cus_code) {
        this.cus_code = cus_code;
    }

    public int getpKey() {
        return pKey;
    }

    public void setpKey(int pKey) {
        this.pKey = pKey;
    }

    public String getTransaction_id() {
        return transaction_id;
    }

    public void setTransaction_id(String transaction_id) {
        this.transaction_id = transaction_id;
    }

    public String getCus_id() {
        return cus_id;
    }

    public void setCus_id(String cus_id) {
        this.cus_id = cus_id;
    }

    /*
    public String getOty_id() {
        return oty_id;
    }

    public void setOty_id(String oty_id) {
        this.oty_id = oty_id;
    }

     */

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getDsp_dispatch_id() {
        return dsp_dispatch_id;
    }

    public void setDsp_dispatch_id(String dsp_dispatch_id) {
        this.dsp_dispatch_id = dsp_dispatch_id;
    }


    public String getCreate_date_time() {
        return create_date_time;
    }

    public void setCreate_date_time(String create_date_time) {
        this.create_date_time = create_date_time;
    }

    public String getGeoCode() {
        return geoCode;
    }

    public void setGeoCode(String geoCode) {
        this.geoCode = geoCode;
    }

    public String getGeoCodeName() {
        return geoCodeName;
    }

    public void setGeoCodeName(String geoCodeName) {
        this.geoCodeName = geoCodeName;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getCus_name() {
        return cus_name;
    }

    public void setCus_name(String cus_name) {
        this.cus_name = cus_name;
    }

    public String getOrder_id() {
        return order_id;
    }

    public void setOrder_id(String order_id) {
        this.order_id = order_id;
    }

    public String getCus_short_name() {
        return cus_short_name;
    }

    public void setCus_short_name(String cus_short_name) {
        this.cus_short_name = cus_short_name;
    }

    public String getDsp_id() {
        return dsp_id;
    }

    public void setDsp_id(String dsp_id) {
        this.dsp_id = dsp_id;
    }

    public String getSub_Total() {
        return sub_Total;
    }

    public void setSub_Total(String sub_Total) {
        this.sub_Total = sub_Total;
    }

    public String getVat() {
        return vat;
    }

    public void setVat(String vat) {
        this.vat = vat;
    }

    public String getTotal_amount() {
        return total_amount;
    }

    public void setTotal_amount(String total_amount) {
        this.total_amount = total_amount;
    }

    public String getReceive_amount() {
        return receive_amount;
    }

    public void setReceive_amount(String receive_amount) {
        this.receive_amount = receive_amount;
    }

    public String getCse_id() {
        return cse_id;
    }

    public void setCse_id(String cse_id) {
        this.cse_id = cse_id;
    }

    public String getCreation_mode() {
        return creation_mode;
    }

    public void setCreation_mode(String creation_mode) {
        this.creation_mode = creation_mode;
    }

    public String getSignature_url() {
        return signature_url;
    }

    public void setSignature_url(String signature_url) {
        this.signature_url = signature_url;
    }

    public byte[] getSignature() {
        return signature;
    }

    public void setSignature(byte[] signature) {
        this.signature = signature;
    }

    public String getUpload_status() {
        return upload_status;
    }

    public void setUpload_status(String upload_status) {
        this.upload_status = upload_status;
    }

    public String getIsInvoiceEnabled() {
        return isInvoiceEnabled;
    }

    public void setIsInvoiceEnabled(String isInvoiceEnabled) {
        this.isInvoiceEnabled = isInvoiceEnabled;
    }

    public String getDsp_DeliveryType() {
        return dsp_DeliveryType;
    }

    public void setDsp_DeliveryType(String dsp_DeliveryType) {
        this.dsp_DeliveryType = dsp_DeliveryType;
    }

    public String getDeliveyType() {
        return DeliveyType;
    }

    public void setDeliveyType(String deliveyType) {
        DeliveyType = deliveyType;
    }
    //lmd

    private String salesId,invoice_type;
    private String CreatedDate;
    private String IsChecked;
    private String DeliveryNumber;
    private String VoidFlag;
    private String VoidDate;
    private String Upload_cseid_status;
    private String Cseid;
    private String dsp_ord_id;
    private String Nd_status;
    private String ndReason;
    private String rot_ID;
    private String modifiedDate;

    public String getModifiedDate() {
        return modifiedDate;
    }

    public void setModifiedDate(String modifiedDate) {
        this.modifiedDate = modifiedDate;
    }

    public String getDispatchID() {
        return dispatchID;
    }

    public void setDispatchID(String dispatchID) {
        this.dispatchID = dispatchID;
    }

    public String getDispatchNo() {
        return dispatchNo;
    }

    public void setDispatchNo(String dispatchNo) {
        this.dispatchNo = dispatchNo;
    }

    private String dispatchID;
    private String dispatchNo;

    public String getRot_ID() {
        return rot_ID;
    }

    public void setRot_ID(String rot_ID) {
        this.rot_ID = rot_ID;
    }

    public String getRot_Code() {
        return rot_Code;
    }

    public void setRot_Code(String rot_Code) {
        this.rot_Code = rot_Code;
    }

    public String getRot_Name() {
        return rot_Name;
    }

    public void setRot_Name(String rot_Name) {
        this.rot_Name = rot_Name;
    }

    private String rot_Code;
    private String rot_Name;

    public String getInvoiceId() {
        return InvoiceId;
    }

    public String getDeliveryNumber() {
        return DeliveryNumber;
    }

    public String getNdReason() {
        return ndReason;
    }

    public void setNdReason(String ndReason) {
        this.ndReason = ndReason;
    }

    public String getSalesId() {
        return salesId;
    }

    public String getInvoice_type() {
        return invoice_type;
    }

    public String getNd_status() {
        return Nd_status;
    }

    public void setNd_status(String nd_status) {
        Nd_status = nd_status;
    }

    public void setInvoice_type(String invoice_type) {
        this.invoice_type = invoice_type;
    }

    public void setSalesId(String salesId) {
        this.salesId = salesId;
    }

    public String getDsp_ord_id() {
        return dsp_ord_id;
    }

    public void setDsp_ord_id(String dsp_ord_id) {
        this.dsp_ord_id = dsp_ord_id;
    }

    public String getUpload_cseid_status() {
        return Upload_cseid_status;
    }

    public void setUpload_cseid_status(String upload_cseid_status) {
        Upload_cseid_status = upload_cseid_status;
    }

    public String getCseid() {
        return Cseid;
    }

    public void setCseid(String cseid) {
        Cseid = cseid;
    }

    public String getVoidDate() {
        return VoidDate;
    }

    public void setVoidDate(String voidDate) {
        VoidDate = voidDate;
    }

    public String getVoidFlag() {
        return VoidFlag;
    }

    public void setVoidFlag(String voidFlag) {
        VoidFlag = voidFlag;
    }

    public void setDeliveryNumber(String deliveryNumber) {
        DeliveryNumber = deliveryNumber;
    }

    public void setInvoiceId(String invoiceId) {
        InvoiceId = invoiceId;
    }

    public String getCreatedDate() {
        return CreatedDate;
    }

    public void setCreatedDate(String createdDate) {
        CreatedDate = createdDate;
    }

    public String getIsChecked() {
        return IsChecked;
    }

    public void setIsChecked(String isChecked) {
        IsChecked = isChecked;
    }

    public String getOty_id() {
        return Oty_id;
    }

    public void setOty_id(String oty_id) {
        Oty_id = oty_id;
    }

    public String getPaymentType() {
        return PaymentType;
    }

    public void setPaymentType(String paymentType) {
        PaymentType = paymentType;
    }

    public String getImgCashReceipt() {
        return ImgCashReceipt;
    }

    public void setImgCashReceipt(String imgCashReceipt) {
        ImgCashReceipt = imgCashReceipt;
    }

    public String getPriceChangeFlag() {
        return PriceChangeFlag;
    }

    public void setPriceChangeFlag(String priceChangeFlag) {
        PriceChangeFlag = priceChangeFlag;
    }

    public String getCashRemark() {
        return CashRemark;
    }

    public void setCashRemark(String cashRemark) {
        CashRemark = cashRemark;
    }

    public String getType() {
        return Type;
    }

    public void setType(String type) {
        Type = type;
    }


    private String InvoiceId,Oty_id,PaymentType,ImgCashReceipt,PriceChangeFlag,CashRemark,Type;

    public String getDlnID() {
        return DlnID;
    }

    public void setDlnID(String dlnID) {
        DlnID = dlnID;
    }

    public String getDeliveryStatus() {
        return DeliveryStatus;
    }

    public void setDeliveryStatus(String deliveryStatus) {
        DeliveryStatus = deliveryStatus;
    }


    private String DlnID,DeliveryStatus;

    public String getInvoiceNo() {
        return invoiceNo;
    }

    public void setInvoiceNo(String invoiceNo) {
        this.invoiceNo = invoiceNo;
    }


    private String invoiceNo;

    public String getDeliveryNumberLoadIn() {
        return DeliveryNumberLoadIn;
    }

    public void setDeliveryNumberLoadIn(String deliveryNumberLoadIn) {
        DeliveryNumberLoadIn = deliveryNumberLoadIn;
    }


    private String DeliveryNumberLoadIn;


}
