package com.product.sfa.utils.sqlite.model;

public class AdvPaymentHeaderDataModel {
    private int pKey;
    private String advPaymentID;
    private String cusID;
    private String transactionID;
    private String bankID;
    private String bankName;
    private String totalCollectedAmount;
    private String totalBalanceAmount;
    private String paymentMode;
    private String chequeNo;
    private String chequeDate;
    private String status;
    private String image1Status;
    private String image1;
    private String image1URL;
    private String image2Status;
    private String image2;
    private String image2URL;
    private String paymentModeSub;

    public String getAttachment() {
        return attachment;
    }

    public void setAttachment(String attachment) {
        this.attachment = attachment;
    }

    private String attachment;

    public String getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(String paymentType) {
        this.paymentType = paymentType;
    }

    private String paymentType;

    public String getTransId() {
        return transId;
    }

    public void setTransId(String transId) {
        this.transId = transId;
    }

    private String transId;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    private String id;

    public String getPaymentModeSub() {
        return paymentModeSub;
    }

    public void setPaymentModeSub(String paymentModeSub) {
        this.paymentModeSub = paymentModeSub;
    }
    private String voidkey;
    private String voidpass;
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


    public String getCashReceiptImage() {
        return cashReceiptImage;
    }

    public void setCashReceiptImage(String cashReceiptImage) {
        this.cashReceiptImage = cashReceiptImage;
    }

    private String geoCodes;

    private String geoName;
    private String creationMode;
    private String createdDate;
    private String comment;
    private String customerName,voidDate;

    public String getVoidDate() {
        return voidDate;
    }

    public void setVoidDate(String voidDate) {
        this.voidDate = voidDate;
    }
    private String cashReceiptImage;

    public String getCashSubType() {
        return cashSubType;
    }

    public void setCashSubType(String cashSubType) {
        this.cashSubType = cashSubType;
    }

    private String date;
    private String time,voidFlag;
    private String signature,customerNameArabic,cashSubType;

    public String getCustomerNameArabic() {
        return customerNameArabic;
    }

    public void setCustomerNameArabic(String customerNameArabic) {
        this.customerNameArabic = customerNameArabic;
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


    public AdvPaymentHeaderDataModel() {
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

    public String getAdvPaymentID() {
        return advPaymentID;
    }

    public void setAdvPaymentID(String advPaymentID) {
        this.advPaymentID = advPaymentID;
    }
}
