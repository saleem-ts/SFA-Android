package com.product.sfa.lmd.customer.customeroperation.delivery;

public class SalesHeaderDataModel {
    int pKey;
    int ID;

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    String CusName;
    String deliveyType; String dsp_DeliveryType,dlnId,delverynumber,deliveryNumberLoadIn,deliveryStatus,reasonId,lpoNumber,departmentId,isPickupOrders;

    public String getDeliveryNumberLoadIn() {
        return deliveryNumberLoadIn;
    }

    public void setDeliveryNumberLoadIn(String deliveryNumberLoadIn) {
        this.deliveryNumberLoadIn = deliveryNumberLoadIn;
    }

    public String getDlnId() {
        return dlnId;
    }

    public void setDlnId(String dlnId) {
        this.dlnId = dlnId;
    }

    public String getReasonId() {
        return reasonId;
    }

    public String getIsPickupOrders() {
        return isPickupOrders;
    }

    public void setIsPickupOrders(String isPickupOrders) {
        this.isPickupOrders = isPickupOrders;
    }

    public void setReasonId(String reasonId) {
        this.reasonId = reasonId;
    }

    public String getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(String departmentId) {
        this.departmentId = departmentId;
    }

    public String getLpoNumber() {
        return lpoNumber;
    }

    public void setLpoNumber(String lpoNumber) {
        this.lpoNumber = lpoNumber;
    }

    public String getDeliveryStatus() {
        return deliveryStatus;
    }

    public void setDeliveryStatus(String deliveryStatus) {
        this.deliveryStatus = deliveryStatus;
    }

    public String getDelverynumber() {
        return delverynumber;
    }

    public void setDelverynumber(String delverynumber) {
        this.delverynumber = delverynumber;
    }

    String cusCode;
    String gdAmount,bdAmount,fcAmount,salesAmount;
    String salId,createdDate,createdTime;

    String order_Id,invoiceId;
    private String arabicName,salesDate,salesTime,salTxnId,OrdDelstatus,orderpaymode;

    public String getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(String invoiceId) {
        this.invoiceId = invoiceId;
    }


    public String getOrderpaymode() {
        return orderpaymode;
    }

    public void setOrderpaymode(String orderpaymode) {
        this.orderpaymode = orderpaymode;
    }

    public String getOrdDelstatus() {
        return OrdDelstatus;
    }

    public void setOrdDelstatus(String ordDelstatus) {
        OrdDelstatus = ordDelstatus;
    }

    public String getSalTxnId() {
        return salTxnId;
    }

    public void setSalTxnId(String salTxnId) {
        this.salTxnId = salTxnId;
    }

    public String getSalesDate() {
        return salesDate;
    }

    public void setSalesDate(String salesDate) {
        this.salesDate = salesDate;
    }

    public String getSalesTime() {
        return salesTime;
    }

    public void setSalesTime(String salesTime) {
        this.salesTime = salesTime;
    }

    public String getArabicName() {
        return arabicName;
    }

    public void setArabicName(String arabicName) {
        this.arabicName = arabicName;
    }

    public String getOrder_Id() {
        return order_Id;
    }

    public void setOrder_Id(String order_Id) {
        this.order_Id = order_Id;
    }



    public String getDeliveyType() {
        return deliveyType;
    }

    public void setDeliveyType(String deliveyType) {
        this.deliveyType = deliveyType;
    }

    public String getDsp_DeliveryType() {
        return dsp_DeliveryType;
    }

    public void setDsp_DeliveryType(String dsp_DeliveryType) {
        this.dsp_DeliveryType = dsp_DeliveryType;
    }

    public String getSalId() {
        return salId;
    }

    public void setSalId(String salId) {
        this.salId = salId;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }

    public String getCreatedTime() {
        return createdTime;
    }

    public void setCreatedTime(String createdTime) {
        this.createdTime = createdTime;
    }

    public String getGdAmount() {
        return gdAmount;
    }

    public void setGdAmount(String gdAmount) {
        this.gdAmount = gdAmount;
    }

    public String getBdAmount() {
        return bdAmount;
    }

    public void setBdAmount(String bdAmount) {
        this.bdAmount = bdAmount;
    }

    public String getFcAmount() {
        return fcAmount;
    }

    public void setFcAmount(String fcAmount) {
        this.fcAmount = fcAmount;
    }

    public String getSalesAmount() {
        return salesAmount;
    }

    public void setSalesAmount(String salesAmount) {
        this.salesAmount = salesAmount;
    }

    public String getCusCode() {
        return cusCode;
    }

    public void setCusCode(String cusCode) {
        this.cusCode = cusCode;
    }
    private String signature;

    public String getSignature() {
        return signature;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }

    public String getCusName() {
        return CusName;
    }

    public void setCusName(String cusName) {
        CusName = cusName;
    }

    public int getpKey() {
        return pKey;
    }

    public void setpKey(int pKey) {
        this.pKey = pKey;
    }

    public String getTransactiobDate() {
        return transactiobDate;
    }

    public void setTransactiobDate(String transactiobDate) {
        this.transactiobDate = transactiobDate;
    }

    public String getTransactionTime() {
        return transactionTime;
    }

    public void setTransactionTime(String transactionTime) {
        this.transactionTime = transactionTime;
    }

    public String getUploadStatus() {
        return uploadStatus;
    }

    public void setUploadStatus(String uploadStatus) {
        this.uploadStatus = uploadStatus;
    }

    public String getCreatedDateTime() {
        return CreatedDateTime;
    }

    public void setCreatedDateTime(String createdDateTime) {
        CreatedDateTime = createdDateTime;
    }

    Double totalGoodReturnVatAmt;
    Double totalBadReturnVatAmt;
    Double totalSalesVatAmt,totalPaidAmt;

    public Double getTotalPaidAmt() {
        return totalPaidAmt;
    }

    public void setTotalPaidAmt(Double totalPaidAmt) {
        this.totalPaidAmt = totalPaidAmt;
    }

    public Double getTotalGoodReturnVatAmt() {
        return totalGoodReturnVatAmt;
    }

    public void setTotalGoodReturnVatAmt(Double totalGoodReturnVatAmt) {
        this.totalGoodReturnVatAmt = totalGoodReturnVatAmt;
    }

    public Double getTotalBadReturnVatAmt() {
        return totalBadReturnVatAmt;
    }

    public void setTotalBadReturnVatAmt(Double totalBadReturnVatAmt) {
        this.totalBadReturnVatAmt = totalBadReturnVatAmt;
    }

    public Double getTotalSalesVatAmt() {
        return totalSalesVatAmt;
    }

    public void setTotalSalesVatAmt(Double totalSalesVatAmt) {
        this.totalSalesVatAmt = totalSalesVatAmt;
    }

    Double totalReturnAmt;
    Double totalGoodReturnAmt;
    Double totalBadReturnAmt;
    Double totalInvoiceAmt;
    Double totalSalesAmt;
    Double totalFreeSampleAmt;
    Double totalInvoiceBalance;
    Double totalAmoutPaid;
    Double totalDiscountAmt;
    Double subTotal;
    Double vat;
    String isPartiallyDelivered;

    public String getIsPartiallyDelivered() {
        return isPartiallyDelivered;
    }

    public void setIsPartiallyDelivered(String isPartiallyDelivered) {
        this.isPartiallyDelivered = isPartiallyDelivered;
    }

    String transactionID,cusId,dspId,usrId,transactiobDate,transactionTime,uploadStatus,CreatedDateTime;
    String remarks,geoCode,geoName,saleNumber;
    private String mode;
    private String type,voidFlag;

    public String getVoidFlag() {
        return voidFlag;
    }

    public void setVoidFlag(String voidFlag) {
        this.voidFlag = voidFlag;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public Double getSubTotal() {
        return subTotal;
    }

    public void setSubTotal(Double subTotal) {
        this.subTotal = subTotal;
    }

    public Double getVat() {
        return vat;
    }

    public void setVat(Double vat) {
        this.vat = vat;
    }

    public String getSaleNumber() {
        return saleNumber;
    }

    public void setSaleNumber(String saleNumber) {
        this.saleNumber = saleNumber;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public String getGeoCode() {
        return geoCode;
    }

    public void setGeoCode(String geoCode) {
        this.geoCode = geoCode;
    }

    public String getGeoName() {
        return geoName;
    }

    public void setGeoName(String geoName) {
        this.geoName = geoName;
    }

    public String getTransactionID() {
        return transactionID;
    }

    public void setTransactionID(String transactionID) {
        this.transactionID = transactionID;
    }

    public String getCusId() {
        return cusId;
    }

    public void setCusId(String cusId) {
        this.cusId = cusId;
    }

    public String getDspId() {
        return dspId;
    }

    public void setDspId(String dspId) {
        this.dspId = dspId;
    }

    public String getUsrId() {
        return usrId;
    }

    public void setUsrId(String usrId) {
        this.usrId = usrId;
    }

    public Double getTotalInvoiceAmt() {
        return totalInvoiceAmt;
    }

    public void setTotalInvoiceAmt(Double totalInvoiceAmt) {
        this.totalInvoiceAmt = totalInvoiceAmt;
    }

    public Double getTotalSalesAmt() {
        return totalSalesAmt;
    }

    public void setTotalSalesAmt(Double totalSalesAmt) {
        this.totalSalesAmt = totalSalesAmt;
    }

    public Double getTotalReturnAmt() {
        return totalReturnAmt;
    }

    public void setTotalReturnAmt(Double totalReturnAmt) {
        this.totalReturnAmt = totalReturnAmt;
    }

    public Double getTotalGoodReturnAmt() {
        return totalGoodReturnAmt;
    }

    public void setTotalGoodReturnAmt(Double totalGoodReturnAmt) {
        this.totalGoodReturnAmt = totalGoodReturnAmt;
    }

    public Double getTotalBadReturnAmt() {
        return totalBadReturnAmt;
    }

    public void setTotalBadReturnAmt(Double totalBadReturnAmt) {
        this.totalBadReturnAmt = totalBadReturnAmt;
    }

    public Double getTotalFreeSampleAmt() {
        return totalFreeSampleAmt;
    }

    public void setTotalFreeSampleAmt(Double totalFreeSampleAmt) {
        this.totalFreeSampleAmt = totalFreeSampleAmt;
    }

    public Double getTotalInvoiceBalance() {
        return totalInvoiceBalance;
    }

    public void setTotalInvoiceBalance(Double totalInvoiceBalance) {
        this.totalInvoiceBalance = totalInvoiceBalance;
    }

    public Double getTotalAmoutPaid() {
        return totalAmoutPaid;
    }

    public void setTotalAmoutPaid(Double totalAmoutPaid) {
        this.totalAmoutPaid = totalAmoutPaid;
    }

    public Double getTotalDiscountAmt() {
        return totalDiscountAmt;
    }

    public void setTotalDiscountAmt(Double totalDiscountAmt) {
        this.totalDiscountAmt = totalDiscountAmt;
    }
}
