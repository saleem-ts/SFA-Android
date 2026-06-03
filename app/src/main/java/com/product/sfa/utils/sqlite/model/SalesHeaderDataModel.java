package com.product.sfa.utils.sqlite.model;

public class SalesHeaderDataModel {
    public String getGRScheduleReturnApprovalHeaderId() {
        return GRScheduleReturnApprovalHeaderId;
    }

    public void setGRScheduleReturnApprovalHeaderId(String GRScheduleReturnApprovalHeaderId) {
        this.GRScheduleReturnApprovalHeaderId = GRScheduleReturnApprovalHeaderId;
    }

    String GRScheduleReturnApprovalHeaderId;
    public String getPriceChangeReturnApprovalHeaderId() {
        return GRPriceChangeReturnApprovalHeaderId;
    }

    public void setPriceChangeReturnApprovalHeaderId(String priceChangeReturnHeaderId) {
        GRPriceChangeReturnApprovalHeaderId = priceChangeReturnHeaderId;
    }

    String GRPriceChangeReturnApprovalHeaderId;

    public String getBRPriceChangeReturnApprovalHeaderId() {
        return BRPriceChangeReturnApprovalHeaderId;
    }

    public void setBRPriceChangeReturnApprovalHeaderId(String BRPriceChangeReturnApprovalHeaderId) {
        this.BRPriceChangeReturnApprovalHeaderId = BRPriceChangeReturnApprovalHeaderId;
    }

    public String getGRPriceChangeReturnApprovalHeaderId() {
        return GRPriceChangeReturnApprovalHeaderId;
    }

    public void setGRPriceChangeReturnApprovalHeaderId(String GRPriceChangeReturnApprovalHeaderId) {
        this.GRPriceChangeReturnApprovalHeaderId = GRPriceChangeReturnApprovalHeaderId;
    }

    public String getBROp_Sc_ReturnApprovalHeaderId() {
        return BROp_Sc_ReturnApprovalHeaderId;
    }

    public void setBROp_Sc_ReturnApprovalHeaderId(String BROp_Sc_ReturnApprovalHeaderId) {
        this.BROp_Sc_ReturnApprovalHeaderId = BROp_Sc_ReturnApprovalHeaderId;
    }

    public String getBRScheduleReturnApprovalHeaderId() {
        return BRScheduleReturnApprovalHeaderId;
    }

    public void setBRScheduleReturnApprovalHeaderId(String BRScheduleReturnApprovalHeaderId) {
        this.BRScheduleReturnApprovalHeaderId = BRScheduleReturnApprovalHeaderId;
    }

    String BRPriceChangeReturnApprovalHeaderId, BROp_Sc_ReturnApprovalHeaderId,BRScheduleReturnApprovalHeaderId;

    public String getGROp_SC_ReturnApprovalHeaderId() {

        return GROp_SC_ReturnApprovalHeaderId;
    }

    public void setGROp_SC_ReturnApprovalHeaderId(String GROp_SC_ReturnApprovalHeaderId) {
        this.GROp_SC_ReturnApprovalHeaderId = GROp_SC_ReturnApprovalHeaderId;
    }

    String GROp_SC_ReturnApprovalHeaderId;
    String Gr_Res_Returnapproval_headerid,Br_Res_Returnapproval_headerid;
    int pKey;
    String CusName;
    String ItemName;
    String key;
    String pass,sal_PromoStatus,sal_DelStatus,sal_BalanceDelCount,approvalHeadId;

    public String getDocumentTypeChangeApprovalID() {
        return documentTypeChangeApprovalID;
    }

    public void setDocumentTypeChangeApprovalID(String documentTypeChangeApprovalID) {
        this.documentTypeChangeApprovalID = documentTypeChangeApprovalID;
    }

    String documentTypeChangeApprovalID;

    public String getPriceChangeApprovalID() {
        return priceChangeApprovalID;
    }

    public void setPriceChangeApprovalID(String priceChangeApprovalID) {
        this.priceChangeApprovalID = priceChangeApprovalID;
    }

    String priceChangeApprovalID;

    public String getPaymentTermsChangeApprovalID() {
        return paymentTermsChangeApprovalID;
    }

    public void setPaymentTermsChangeApprovalID(String paymentTermsChangeApprovalID) {
        this.paymentTermsChangeApprovalID = paymentTermsChangeApprovalID;
    }

    String paymentTermsChangeApprovalID;

    public String getPdApprovalID() {
        return pdApprovalID;
    }

    public void setPdApprovalID(String pdApprovalID) {
        this.pdApprovalID = pdApprovalID;
    }

    String pdApprovalID;


    public String getGr_Res_Returnapproval_headerid() {
        return Gr_Res_Returnapproval_headerid;
    }

    public void setGr_Res_Returnapproval_headerid(String gr_Res_Returnapproval_headerid) {
        Gr_Res_Returnapproval_headerid = gr_Res_Returnapproval_headerid;
    }

    public String getBr_Res_Returnapproval_headerid() {
        return Br_Res_Returnapproval_headerid;
    }

    public void setBr_Res_Returnapproval_headerid(String br_Res_Returnapproval_headerid) {
        Br_Res_Returnapproval_headerid = br_Res_Returnapproval_headerid;
    }

    public String getSal_PromoStatus() {
        return sal_PromoStatus;
    }

    public String getApprovalHeadId() {
        return approvalHeadId;
    }

    public void setApprovalHeadId(String approvalHeadId) {
        this.approvalHeadId = approvalHeadId;
    }

    public void setSal_PromoStatus(String sal_PromoStatus) {
        this.sal_PromoStatus = sal_PromoStatus;
    }

    public String getSal_DelStatus() {
        return sal_DelStatus;
    }

    public void setSal_DelStatus(String sal_DelStatus) {
        this.sal_DelStatus = sal_DelStatus;
    }

    public String getSal_BalanceDelCount() {
        return sal_BalanceDelCount;
    }

    public void setSal_BalanceDelCount(String sal_BalanceDelCount) {
        this.sal_BalanceDelCount = sal_BalanceDelCount;
    }

    public String getTransaction_type() {
        return transaction_type;
    }

    public void setTransaction_type(String transaction_type) {
        this.transaction_type = transaction_type;
    }

    String transaction_type;

    public String getReturnRequestNumber() {
        return returnRequestNumber;
    }

    public void setReturnRequestNumber(String returnRequestNumber) {
        this.returnRequestNumber = returnRequestNumber;
    }

    String returnRequestNumber;
    String overridetype,InvoiceType,RrhID,IsPartiallyDelivered,DeliveryStatus,DeliveyType,Dsp_DeliveryType,Delverynumber,
            DlnId,DeliveryNumberLoadIn,InvoiceId,Order_Id;

    public String getRrhID() {
        return RrhID;
    }

    public String getInvoiceId() {
        return InvoiceId;
    }

    public void setInvoiceId(String invoiceId) {
        InvoiceId = invoiceId;
    }

    public String getOrder_Id() {
        return Order_Id;
    }

    public void setOrder_Id(String order_Id) {
        Order_Id = order_Id;
    }

    public void setRrhID(String rrhID) {
        RrhID = rrhID;
    }

    public String getInvoiceType() {
        return InvoiceType;
    }

    public void setInvoiceType(String invoiceType) {
        InvoiceType = invoiceType;
    }

    public String getIsPartiallyDelivered() {
        return IsPartiallyDelivered;
    }

    public void setIsPartiallyDelivered(String isPartiallyDelivered) {
        IsPartiallyDelivered = isPartiallyDelivered;
    }

    public String getDeliveryStatus() {
        return DeliveryStatus;
    }

    public void setDeliveryStatus(String deliveryStatus) {
        DeliveryStatus = deliveryStatus;
    }

    public String getDeliveyType() {
        return DeliveyType;
    }

    public void setDeliveyType(String deliveyType) {
        DeliveyType = deliveyType;
    }

    public String getDsp_DeliveryType() {
        return Dsp_DeliveryType;
    }

    public void setDsp_DeliveryType(String dsp_DeliveryType) {
        Dsp_DeliveryType = dsp_DeliveryType;
    }

    public String getDelverynumber() {
        return Delverynumber;
    }

    public void setDelverynumber(String delverynumber) {
        Delverynumber = delverynumber;
    }

    public String getDlnId() {
        return DlnId;
    }

    public void setDlnId(String dlnId) {
        DlnId = dlnId;
    }

    public String getDeliveryNumberLoadIn() {
        return DeliveryNumberLoadIn;
    }

    public void setDeliveryNumberLoadIn(String deliveryNumberLoadIn) {
        DeliveryNumberLoadIn = deliveryNumberLoadIn;
    }

    public String getDsp_ord_id() {
        return Dsp_ord_id;
    }

    public void setDsp_ord_id(String dsp_ord_id) {
        Dsp_ord_id = dsp_ord_id;
    }

    String creditlimitkey;
    String altinvnumber;
    String jobId,LPO_NUMBER;
    String retType,transactionCurrency,transactionAmt,conversionFactor;

    public String getConversionFactor() {
        return conversionFactor;
    }

    public void setConversionFactor(String conversionFactor) {
        this.conversionFactor = conversionFactor;
    }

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

    public String getTypeoverride() {
        return typeoverride;
    }

    public void setTypeoverride(String typeoverride) {
        this.typeoverride = typeoverride;
    }

    String typeoverride;
    String Dsp_ord_id;

    public String getRetType() {
        return retType;
    }

    public void setRetType(String retType) {
        this.retType = retType;
    }

    public String getTransType() {
        return transType;
    }

    public void setTransType(String transType) {
        this.transType = transType;
    }

    String transType;

    public String getBalance() {
        return balance;
    }

    public void setBalance(String balance) {
        this.balance = balance;
    }

    String balance;

    public String getInv_Amount() {
        return inv_Amount;
    }

    public void setInv_Amount(String inv_Amount) {
        this.inv_Amount = inv_Amount;
    }

    String inv_Amount;

    public String getPaid_Amount() {
        return paid_Amount;
    }

    public void setPaid_Amount(String paid_Amount) {
        this.paid_Amount = paid_Amount;
    }

    String paid_Amount;

    public String getAttachment() {
        return attachment;
    }

    public void setAttachment(String attachment) {
        this.attachment = attachment;
    }

    String attachment;

    public String getLPO_NUMBER() {
        return LPO_NUMBER;
    }

    public void setLPO_NUMBER(String LPO_NUMBER) {
        this.LPO_NUMBER = LPO_NUMBER;
    }

    public String getDelivery_status() {
        return delivery_status;
    }

    public void setDelivery_status(String delivery_status) {
        this.delivery_status = delivery_status;
    }

    String delivery_status;

    String newDuplicateStatus,oldDuplicateStatus;
    String printerName;
    String orgDupStatus,invoice_discount;

    public String getJobId() {
        return jobId;
    }

    public void setJobId(String jobId) {
        this.jobId = jobId;
    }

    public String getInvoice_discount() {
        return invoice_discount;
    }


    public void setInvoice_discount(String invoice_discount) {
        this.invoice_discount = invoice_discount;
    }

    public String getIsApproval() {
        return isApproval;
    }

    public void setIsApproval(String isApproval) {
        this.isApproval = isApproval;
    }

    String fgseperate,isApproval;

    public String getFgseperate() {
        return fgseperate;
    }

    public void setFgseperate(String fgseperate) {
        this.fgseperate = fgseperate;
    }

    public String getNewDuplicateStatus() {
        return newDuplicateStatus;
    }

    public void setNewDuplicateStatus(String newDuplicateStatus) {
        this.newDuplicateStatus = newDuplicateStatus;
    }

    public String getOldDuplicateStatus() {
        return oldDuplicateStatus;
    }

    public void setOldDuplicateStatus(String oldDuplicateStatus) {
        this.oldDuplicateStatus = oldDuplicateStatus;
    }

    public String getPrinterName() {
        return printerName;
    }

    public void setPrinterName(String printerName) {
        this.printerName = printerName;
    }

    public String getOrgDupStatus() {
        return orgDupStatus;
    }

    public void setOrgDupStatus(String orgDupStatus) {
        this.orgDupStatus = orgDupStatus;
    }

    public String getAltinvnumber() {
        return altinvnumber;
    }

    public void setAltinvnumber(String altinvnumber) {
        this.altinvnumber = altinvnumber;
    }

    public String getCreditlimitkey() {
        return creditlimitkey;
    }

    public void setCreditlimitkey(String creditlimitkey) {
        this.creditlimitkey = creditlimitkey;
    }

    public String getCreditlimitpass() {
        return creditlimitpass;
    }

    public void setCreditlimitpass(String creditlimitpass) {
        this.creditlimitpass = creditlimitpass;
    }

    public String getVoidkey() {
        return voidkey;
    }

    public void setVoidkey(String voidkey) {
        this.voidkey = voidkey;
    }

    public String getVoidpass() {
        return voidpass;
    }

    public void setVoidpass(String voidpass) {
        this.voidpass = voidpass;
    }

    String creditlimitpass;
    String voidkey;
    String voidpass;;

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getPass() {
        return pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }

    public String getOverridetype() {
        return overridetype;
    }

    public void setOverridetype(String overridetype) {
        this.overridetype = overridetype;
    }

    public String getItemName() {
        return ItemName;
    }

    public void setItemName(String itemName) {
        ItemName = itemName;
    }

    String cusCode;
    String Ord_ID;
    String imgCashReceipt;

    public String getImgCashReceipt2() {
        return imgCashReceipt2;
    }

    public void setImgCashReceipt2(String imgCashReceipt2) {
        this.imgCashReceipt2 = imgCashReceipt2;
    }

    String imgCashReceipt2;

    public String getOrd_ID() {
        return Ord_ID;
    }

    public String getImgCashReceipt() {
        return imgCashReceipt;
    }

    public void setImgCashReceipt(String imgCashReceipt) {
        this.imgCashReceipt = imgCashReceipt;
    }

    public void setOrd_ID(String ord_ID) {
        Ord_ID = ord_ID;
    }

    String gdAmount,bdAmount,fcAmount,salesAmount;
    String salId;
    String createdDate;
    String createdTime;
    String totInvAmnt;
    String CusNameArabic;
    String payment_type;
    String InvType;
    String delNoteInvoiceType;

    public String getPch_ID() {
        return pch_ID;
    }

    public void setPch_ID(String pch_ID) {
        this.pch_ID = pch_ID;
    }

    String pch_ID;

    public String getMsa_id() {
        return msa_id;
    }

    public void setMsa_id(String msa_id) {
        this.msa_id = msa_id;
    }

    String msa_id;

    public String getOoa_ID() {
        return ooa_ID;
    }

    public void setOoa_ID(String ooa_ID) {
        this.ooa_ID = ooa_ID;
    }

    String ooa_ID;

    public String getDelNoteInvoiceType() {
        return delNoteInvoiceType;
    }

    public void setDelNoteInvoiceType(String delNoteInvoiceType) {
        this.delNoteInvoiceType = delNoteInvoiceType;
    }

    public String getInvType() {
        return InvType;
    }

    public void setInvType(String invType) {
        InvType = invType;
    }

    public String getPayment_typeSub() {
        return payment_typeSub;
    }

    public void setPayment_typeSub(String payment_typeSub) {
        this.payment_typeSub = payment_typeSub;
    }

    String payment_typeSub;

    public String getPayment_type() {
        return payment_type;
    }

    public void setPayment_type(String payment_type) {
        this.payment_type = payment_type;
    }

    public String getCusNameArabic() {
        return CusNameArabic;
    }

    public void setCusNameArabic(String cusNameArabic) {
        CusNameArabic = cusNameArabic;
    }

    public String getTotInvAmnt() {
        return totInvAmnt;
    }

    public void setTotInvAmnt(String totInvAmnt) {
        this.totInvAmnt = totInvAmnt;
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
    Double subTotal, subTotalWithoutDisc;
    String scheduledRequestNumber;
    String must_sell_transId;

    public String getMust_sell_transId() {
        return must_sell_transId;
    }

    public void setMust_sell_transId(String must_sell_transId) {
        this.must_sell_transId = must_sell_transId;
    }

    public String getScheduledRequestNumber() {
        return scheduledRequestNumber;
    }

    public void setScheduledRequestNumber(String scheduledRequestNumber) {
        this.scheduledRequestNumber = scheduledRequestNumber;
    }

    public Double getSubTotalWithoutDisc() {
        return subTotalWithoutDisc;
    }

    public void setSubTotalWithoutDisc(Double subTotalWithoutDisc) {
        this.subTotalWithoutDisc = subTotalWithoutDisc;
    }

    Double vat;
    String transactionID,cusId,dspId,usrId,transactiobDate,transactionTime,uploadStatus,CreatedDateTime;
    String remarks,geoCode,geoName,saleNumber;
    private String mode;
    private String type,voidFlag,voidDate;

    public String getVoidDate() {
        return voidDate;
    }

    public void setVoidDate(String voidDate) {
        this.voidDate = voidDate;
    }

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

    public String getTransaction_CurrencyAmt() {
        return Transaction_CurrencyAmt;
    }

    public void setTransaction_CurrencyAmt(String transaction_CurrencyAmt) {
        Transaction_CurrencyAmt = transaction_CurrencyAmt;
    }

    String Transaction_CurrencyAmt;
}
