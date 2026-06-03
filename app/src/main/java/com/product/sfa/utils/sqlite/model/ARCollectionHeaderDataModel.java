package com.product.sfa.utils.sqlite.model;

public class ARCollectionHeaderDataModel {
    private int pKey;
    private String arCollectionID;
    private String cusID;
    private String transactionID;
    private String bankID;
    private String bankName;
    private String totalCollectedAmount;
    private String totalBalanceAmount;
    private String PaymentCurrency;
    private String TotalPaidAmount;
    private String TotalExpectedAmount;
    private String TotalVariance;

    public String getOrderNo() {
        return orderNo;
    }

    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo;
    }

    private String orderNo;

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    private String orderId;

    public String getOrderType() {
        return orderType;
    }

    public void setOrderType(String orderType) {
        this.orderType = orderType;
    }

    private String orderType;

    public String getPaymentCurrency() {
        return PaymentCurrency;
    }

    public void setPaymentCurrency(String paymentCurrency) {
        PaymentCurrency = paymentCurrency;
    }

    public String getTotalPaidAmount() {
        return TotalPaidAmount;
    }

    public void setTotalPaidAmount(String totalPaidAmount) {
        TotalPaidAmount = totalPaidAmount;
    }

    public String getTotalExpectedAmount() {
        return TotalExpectedAmount;
    }

    public void setTotalExpectedAmount(String totalExpectedAmount) {
        TotalExpectedAmount = totalExpectedAmount;
    }

    public String getTotalVariance() {
        return TotalVariance;
    }

    public void setTotalVariance(String totalVariance) {
        TotalVariance = totalVariance;
    }

    public String getSelectedCurrency() {
        return selectedCurrency;
    }

    public void setSelectedCurrency(String selectedCurrency) {
        this.selectedCurrency = selectedCurrency;
    }

    public String getBaseAmt() {
        return baseAmt;
    }

    public void setBaseAmt(String baseAmt) {
        this.baseAmt = baseAmt;
    }

    public String getConversionFactor() {
        return conversionFactor;
    }

    public void setConversionFactor(String conversionFactor) {
        this.conversionFactor = conversionFactor;
    }

    private String paymentMode;
    private String chequeNo;
    private String chequeDate;
    private String status,selectedCurrency,baseAmt,conversionFactor;

    public String getAttachment() {
        return attachment;
    }

    public void setAttachment(String attachment) {
        this.attachment = attachment;
    }

    private String attachment;
    private String image1Status;
    private String image1;
    private String image1URL;
    private String image2Status;
    private String image2;
    private String image2URL;
    private String geoCodes;
    private String geoName;
    private String voidkey;
    private String voidpass,voidMode;
    String newDuplicateStatus,oldDuplicateStatus;
    String printerName;
    String orgDupStatus;
    String CreatedDateTime;

    public String getARNumber() {
        return ARNumber;
    }

    public void setARNumber(String ARNumber) {
        this.ARNumber = ARNumber;
    }

    String ARNumber;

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

    public String getCreatedDateTime() {
        return CreatedDateTime;
    }

    public void setCreatedDateTime(String createdDateTime) {
        CreatedDateTime = createdDateTime;
    }

    public String getVoidMode() {
        return voidMode;
    }

    public void setVoidMode(String voidMode) {
        this.voidMode = voidMode;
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




    private String creationMode;
    private String createdDate;
    private String comment;
    private String customerName;
    private String date;
    private String time,voidFlag;
    private String paymentModeSubType;

    public String getPaymentModeSubType() {
        return paymentModeSubType;
    }

    public void setPaymentModeSubType(String paymentModeSubType) {
        this.paymentModeSubType = paymentModeSubType;
    }

    public String getCashReceiptImage() {
        return cashReceiptImage;
    }

    public void setCashReceiptImage(String cashReceiptImage) {
        this.cashReceiptImage = cashReceiptImage;
    }

    private String signature;
    private String decimalCount;

    public String getCashReceiptImage2() {
        return CashReceiptImage2;
    }

    public void setCashReceiptImage2(String cashReceiptImage2) {
        CashReceiptImage2 = cashReceiptImage2;
    }

    private String CashReceiptImage2;
    private String voidDate,voidUser,voidPlatform;

    public String getVoidUser() {
        return voidUser;
    }

    public void setVoidUser(String voidUser) {
        this.voidUser = voidUser;
    }

    public String getVoidPlatform() {
        return voidPlatform;
    }

    public void setVoidPlatform(String voidPlatform) {
        this.voidPlatform = voidPlatform;
    }

    public String getVoidDate() {
        return voidDate;
    }

    public void setVoidDate(String voidDate) {
        this.voidDate = voidDate;
    }
    private String arh_ID,customerNameArabic,cashSubType,cashReceiptImage;

    public String getCustomerNameArabic() {
        return customerNameArabic;
    }

    public String getCashSubType() {
        return cashSubType;
    }

    public void setCashSubType(String cashSubType) {
        this.cashSubType = cashSubType;
    }

    public void setCustomerNameArabic(String customerNameArabic) {
        this.customerNameArabic = customerNameArabic;
    }

    public String getArh_ID() {
        return arh_ID;
    }

    public void setArh_ID(String arh_ID) {
        this.arh_ID = arh_ID;
    }

    public String getDecimalCount() {
        return decimalCount;
    }

    public void setDecimalCount(String decimalCount) {
        this.decimalCount = decimalCount;
    }

    public String getSignature() {
        return signature;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }

    public String getVoidFlag() {
        return voidFlag;
    }

    public void setVoidFlag(String voidFlag) {
        this.voidFlag = voidFlag;
    }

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

    private String customerCode;


    public ARCollectionHeaderDataModel() {
    }

    public int getpKey() {
        return pKey;
    }

    public void setpKey(int pKey) {
        this.pKey = pKey;
    }

    public String getCusID() {
        return cusID;
    }

    public void setCusID(String cusID) {
        this.cusID = cusID;
    }

    public String getTransactionID() {
        return transactionID;
    }

    public void setTransactionID(String transactionID) {
        this.transactionID = transactionID;
    }

    public String getBankID() {
        return bankID;
    }

    public void setBankID(String bankID) {
        this.bankID = bankID;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getTotalCollectedAmount() {
        return totalCollectedAmount;
    }

    public void setTotalCollectedAmount(String totalCollectedAmount) {
        this.totalCollectedAmount = totalCollectedAmount;
    }

    public String getTotalBalanceAmount() {
        return totalBalanceAmount;
    }

    public void setTotalBalanceAmount(String totalBalanceAmount) {
        this.totalBalanceAmount = totalBalanceAmount;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public String getChequeNo() {
        return chequeNo;
    }

    public void setChequeNo(String chequeNo) {
        this.chequeNo = chequeNo;
    }

    public String getChequeDate() {
        return chequeDate;
    }

    public void setChequeDate(String chequeDate) {
        this.chequeDate = chequeDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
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

    public String getImage2Status() {
        return image2Status;
    }

    public void setImage2Status(String image2Status) {
        this.image2Status = image2Status;
    }

    public String getImage2() {
        return image2;
    }

    public void setImage2(String image2) {
        this.image2 = image2;
    }

    public String getImage2URL() {
        return image2URL;
    }

    public void setImage2URL(String image2URL) {
        this.image2URL = image2URL;
    }

    public String getGeoCodes() {
        return geoCodes;
    }

    public void setGeoCodes(String geoCodes) {
        this.geoCodes = geoCodes;
    }

    public String getGeoName() {
        return geoName;
    }

    public void setGeoName(String geoName) {
        this.geoName = geoName;
    }

    public String getCreationMode() {
        return creationMode;
    }

    public void setCreationMode(String creationMode) {
        this.creationMode = creationMode;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public String getArCollectionID() {
        return arCollectionID;
    }

    public void setArCollectionID(String arCollectionID) {
        this.arCollectionID = arCollectionID;
    }
    private String itemID,itemCode,itemName,grandTotal,totalInvoice,totalQty;

    public String getItemID() {
        return itemID;
    }

    public void setItemID(String itemID) {
        this.itemID = itemID;
    }

    public String getItemCode() {
        return itemCode;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getGrandTotal() {
        return grandTotal;
    }

    public void setGrandTotal(String grandTotal) {
        this.grandTotal = grandTotal;
    }

    public String getTotalInvoice() {
        return totalInvoice;
    }

    public void setTotalInvoice(String totalInvoice) {
        this.totalInvoice = totalInvoice;
    }

    public String getTotalQty() {
        return totalQty;
    }

    public void setTotalQty(String totalQty) {
        this.totalQty = totalQty;
    }
    private String invID;
    private String area_Name;
    private String invoiceType;

    public String getReturnType() {
        return returnType;
    }

    public void setReturnType(String returnType) {
        this.returnType = returnType;
    }

    private String returnType;

    public String getInvID() {
        return invID;
    }

    public void setInvID(String invID) {
        this.invID = invID;
    }

    public String getArea_Name() {
        return area_Name;
    }

    public void setArea_Name(String area_Name) {
        this.area_Name = area_Name;
    }

    public String getInvoiceType() {
        return invoiceType;
    }

    public void setInvoiceType(String invoiceType) {
        this.invoiceType = invoiceType;
    }
    private String HUOM,LUOM,hqty,lqty;

    public String getHUOM() {
        return HUOM;
    }

    public void setHUOM(String HUOM) {
        this.HUOM = HUOM;
    }

    public String getLUOM() {
        return LUOM;
    }

    public void setLUOM(String LUOM) {
        this.LUOM = LUOM;
    }

    public String getHqty() {
        return hqty;
    }

    public void setHqty(String hqty) {
        this.hqty = hqty;
    }

    public String getLqty() {
        return lqty;
    }

    public void setLqty(String lqty) {
        this.lqty = lqty;
    }

}
