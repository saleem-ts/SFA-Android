package com.product.sfa.utils.sqlite.model;

public class PreviousReturnHeaderDataModel {
    private int pKey;
    private String transaction_id;
    private String return_number;
    private String cus_id;
    private String oty_id;
    private String clr_id;
    private String rot_id;
    private String type;
    private String geo_code;
    private String geo_name;
    private String mode;

    public String getReturnType() {
        return ReturnType;
    }

    public void setReturnType(String returnType) {
        ReturnType = returnType;
    }

    private String ReturnType;

    public String getReturnRequestNumber() {
        return returnRequestNumber;
    }

    public void setReturnRequestNumber(String returnRequestNumber) {
        this.returnRequestNumber = returnRequestNumber;
    }

    private String returnRequestNumber;
    Double SubTotalRtn;

    public Double getSubTotalRtn() {
        return SubTotalRtn;
    }

    public Double getVatRtn() {
        return VatRtn;
    }

    Double VatRtn;



    private String udp_ID;
    private String upload_status;
    private String remarks;
    private String create_date_time;
    private String cus_name;
    private String cus_code,retInvoiceType;

    public String getRetInvoiceType() {
        return retInvoiceType;
    }

    public void setRetInvoiceType(String retInvoiceType) {
        this.retInvoiceType = retInvoiceType;
    }

    public void setSubTotalRtn(Double subTotalRtn) {
        SubTotalRtn = subTotalRtn;
    }

    public void setVatRtn(Double vatRtn) {
        VatRtn = vatRtn;
    }

    private String invoiceId,SalID;

    public String getSalID() {
        return SalID;
    }

    public void setSalID(String salID) {
        SalID = salID;
    }

    String requestNumber,payment_type,rtnId;
    private byte[] signature;
            Double total_AmountRtn;





    public Double getTotal_AmountRtn() {
        return total_AmountRtn;
    }

    public void setTotal_AmountRtn(Double total_AmountRtn) {
        this.total_AmountRtn = total_AmountRtn;
    }

    public byte[] getSignature() {
        return signature;
    }

    public void setSignature(byte[] signature) {
        this.signature = signature;
    }

    public String getRequestNumber() {
        return requestNumber;
    }

    public void setRequestNumber(String requestNumber) {
        this.requestNumber = requestNumber;
    }

    public String getPayment_type() {
        return payment_type;
    }

    public void setPayment_type(String payment_type) {
        this.payment_type = payment_type;
    }

    public String getRtnId() {
        return rtnId;
    }

    public void setRtnId(String rtnId) {
        this.rtnId = rtnId;
    }

    public String getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(String invoiceId) {
        this.invoiceId = invoiceId;
    }

    public String getCus_name() {
        return cus_name;
    }

    public void setCus_name(String cus_name) {
        this.cus_name = cus_name;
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

    public String getOty_id() {
        return oty_id;
    }

    public void setOty_id(String oty_id) {
        this.oty_id = oty_id;
    }

    public String getClr_id() {
        return clr_id;
    }

    public void setClr_id(String clr_id) {
        this.clr_id = clr_id;
    }



    public String getCreate_date_time() {
        return create_date_time;
    }

    public void setCreate_date_time(String create_date_time) {
        this.create_date_time = create_date_time;
    }

    public String getRot_id() {
        return rot_id;
    }

    public void setRot_id(String rot_id) {
        this.rot_id = rot_id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getGeo_code() {
        return geo_code;
    }

    public void setGeo_code(String geo_code) {
        this.geo_code = geo_code;
    }

    public String getGeo_name() {
        return geo_name;
    }

    public void setGeo_name(String geo_name) {
        this.geo_name = geo_name;
    }

    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public String getUdp_ID() {
        return udp_ID;
    }

    public void setUdp_ID(String udp_ID) {
        this.udp_ID = udp_ID;
    }

    public String getUpload_status() {
        return upload_status;
    }

    public void setUpload_status(String upload_status) {
        this.upload_status = upload_status;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public String getReturn_number() {
        return return_number;
    }

    public void setReturn_number(String return_number) {
        this.return_number = return_number;
    }
}
