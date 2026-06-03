package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice;

public class ReturnArrayList {
    String sal_id;
    String spa_prm_id;
    String prm_id;
    String spec;


    public String getInvoice_item() {
        return invoice_item;
    }

    public void setInvoice_item(String invoice_item) {
        this.invoice_item = invoice_item;
    }

    String invoice_item;

    public String getItemCode() {
        return itemCode;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    String itemCode;

    public String getPageName() {
        return pageName;
    }

    public void setPageName(String pageName) {
        this.pageName = pageName;
    }

    String pageName;
    private String ordId;
    private String rsn_id;
    private String ecaseqty;
    private String epieceqty;
    private String transactionType;
    private String retType,ret_Invoice_No,approvalReasonId,Weighing_item,elgHUom,elgLUom,Batch_Code,Batch_Date,batchQty,addNewBatchFlag,confirmFlag,confirmFlagN;
    String index;
    private String ecaseInvqty,elgInvHuom,elgInvLUom;
    private String epieceInvqty;

    public String getEcaseInvqty() {
        return ecaseInvqty;
    }

    public void setEcaseInvqty(String ecaseInvqty) {
        this.ecaseInvqty = ecaseInvqty;
    }

    public String getElgInvHuom() {
        return elgInvHuom;
    }

    public void setElgInvHuom(String elgInvHuom) {
        this.elgInvHuom = elgInvHuom;
    }

    public String getElgInvLUom() {
        return elgInvLUom;
    }

    public void setElgInvLUom(String elgInvLUom) {
        this.elgInvLUom = elgInvLUom;
    }

    public String getEpieceInvqty() {
        return epieceInvqty;
    }

    public void setEpieceInvqty(String epieceInvqty) {
        this.epieceInvqty = epieceInvqty;
    }

    public String getIndex() {
        return index;
    }

    public void setIndex(String index) {
        this.index = index;
    }

    public String getConfirmFlag() {
        return confirmFlag;
    }

    public void setConfirmFlag(String confirmFlag) {
        this.confirmFlag = confirmFlag;
    }

    public String getConfirmFlagN() {
        return confirmFlagN;
    }

    public void setConfirmFlagN(String confirmFlagN) {
        this.confirmFlagN = confirmFlagN;
    }

    public String getBatch_Code() {
        return Batch_Code;
    }

    public void setBatch_Code(String batch_Code) {
        Batch_Code = batch_Code;
    }

    public String getBatch_Date() {
        return Batch_Date;
    }

    public void setBatch_Date(String batch_Date) {
        Batch_Date = batch_Date;
    }

    public String getBatchQty() {
        return batchQty;
    }

    public void setBatchQty(String batchQty) {
        this.batchQty = batchQty;
    }

    public String getAddNewBatchFlag() {
        return addNewBatchFlag;
    }

    public void setAddNewBatchFlag(String addNewBatchFlag) {
        this.addNewBatchFlag = addNewBatchFlag;
    }

    public String getElgHUom() {
        return elgHUom;
    }

    public void setElgHUom(String elgHUom) {
        this.elgHUom = elgHUom;
    }

    public String getElgLUom() {
        return elgLUom;
    }

    public void setElgLUom(String elgLUom) {
        this.elgLUom = elgLUom;
    }

    public String getWeighing_item() {
        return Weighing_item;
    }

    public void setWeighing_item(String weighing_item) {
        Weighing_item = weighing_item;
    }

    public String getApprovalReasonId() {
        return approvalReasonId;
    }

    public void setApprovalReasonId(String approvalReasonId) {
        this.approvalReasonId = approvalReasonId;
    }
    public String getRet_Invoice_No() {
        return ret_Invoice_No;
    }

    public void setRet_Invoice_No(String ret_Invoice_No) {
        this.ret_Invoice_No = ret_Invoice_No;
    }
    public String getRetType() {
        return retType;
    }

    public void setRetType(String retType) {
        this.retType = retType;
    }
    public String getApprovalStatus() {
        return ApprovalStatus;
    }

    public void setApprovalStatus(String approvalStatus) {
        ApprovalStatus = approvalStatus;
    }

    private String ApprovalStatus;

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public String getEcaseqty() {
        return ecaseqty;
    }

    public void setEcaseqty(String ecaseqty) {
        this.ecaseqty = ecaseqty;
    }

    public String getEpieceqty() {
        return epieceqty;
    }

    public void setEpieceqty(String epieceqty) {
        this.epieceqty = epieceqty;
    }

    public String getRsn_id() {
        return rsn_id;
    }

    public void setRsn_id(String rsn_id) {
        this.rsn_id = rsn_id;
    }

    public String getOrdId() {
        return ordId;
    }

    public void setOrdId(String ordId) {
        this.ordId = ordId;
    }

    public byte[] getItem_img() {
        return item_img;
    }

    public void setItem_img(byte[] item_img) {
        this.item_img = item_img;
    }

    private byte[] item_img;

    public String getSpec() {
        return spec;
    }

    public void setSpec(String spec) {
        this.spec = spec;
    }

    public String getTransTypenew() {
        return transTypenew;
    }

    public void setTransTypenew(String transTypenew) {
        this.transTypenew = transTypenew;
    }

    String transTypenew,totalQty;
    private String prm_trn_id,Disc;

    public String getDisc() {
        return Disc;
    }

    public void setDisc(String disc) {
        Disc = disc;
    }

    public String getPrm_trn_id() {
        return prm_trn_id;
    }

    public void setPrm_trn_id(String prm_trn_id) {
        this.prm_trn_id = prm_trn_id;
    }

    public String getTotalQty() {
        return totalQty;
    }

    public void setTotalQty(String totalQty) {
        this.totalQty = totalQty;
    }

    public String getDiscount() {
        return discount;
    }

    public void setDiscount(String discount) {
        this.discount = discount;
    }

    String discount;

    public String getPrm_id() {
        return prm_id;
    }

    public void setPrm_id(String prm_id) {
        this.prm_id = prm_id;
    }

    public String getSal_id() {
        return sal_id;
    }

    public void setSal_id(String sal_id) {
        this.sal_id = sal_id;
    }

    public String getSpa_prm_id() {
        return spa_prm_id;
    }

    public void setSpa_prm_id(String spa_prm_id) {
        this.spa_prm_id = spa_prm_id;
    }

    String itemName,orderType,invoiceNo,reason,caseQty,pieceQty,amount,mode,dln_delivery_no,casePrice,piecePrice,
            vatPercentage,vat,isVatEnabled,transType,cldClrId,itemId,prn_trn_id,decimalCount,currency,arabicName
            ,h_uom_id,l_uom_id,h_uom_upc,l_uom_upc,h_uom_name,l_uom_name;

    public String getH_uom_name() {
        return h_uom_name;
    }

    public void setH_uom_name(String h_uom_name) {
        this.h_uom_name = h_uom_name;
    }

    public String getL_uom_name() {
        return l_uom_name;
    }

    public void setL_uom_name(String l_uom_name) {
        this.l_uom_name = l_uom_name;
    }

    public String getH_uom_id() {
        return h_uom_id;
    }

    public void setH_uom_id(String h_uom_id) {
        this.h_uom_id = h_uom_id;
    }

    public String getL_uom_id() {
        return l_uom_id;
    }

    public void setL_uom_id(String l_uom_id) {
        this.l_uom_id = l_uom_id;
    }

    public String getH_uom_upc() {
        return h_uom_upc;
    }

    public void setH_uom_upc(String h_uom_upc) {
        this.h_uom_upc = h_uom_upc;
    }

    public String getL_uom_upc() {
        return l_uom_upc;
    }

    public void setL_uom_upc(String l_uom_upc) {
        this.l_uom_upc = l_uom_upc;
    }

    public String getArabicName() {
        return arabicName;
    }

    public void setArabicName(String arabicName) {
        this.arabicName = arabicName;
    }

    public String getPrn_trn_id() {
        return prn_trn_id;
    }

    public void setPrn_trn_id(String prn_trn_id) {
        this.prn_trn_id = prn_trn_id;
    }

    public String getDecimalCount() {
        return decimalCount;
    }

    public void setDecimalCount(String decimalCount) {
        this.decimalCount = decimalCount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public String getCldClrId() {
        return cldClrId;
    }

    public void setCldClrId(String cldClrId) {
        this.cldClrId = cldClrId;
    }

    public String getTransType() {
        return transType;
    }

    public void setTransType(String transType) {
        this.transType = transType;
    }

    public String getIsVatEnabled() {
        return isVatEnabled;
    }

    public void setIsVatEnabled(String isVatEnabled) {
        this.isVatEnabled = isVatEnabled;
    }

    public String getVatPercentage() {
        return vatPercentage;
    }

    public void setVatPercentage(String vatPercentage) {
        this.vatPercentage = vatPercentage;
    }

    public String getCasePrice() {
        return casePrice;
    }

    public void setCasePrice(String casePrice) {
        this.casePrice = casePrice;
    }

    public String getPiecePrice() {
        return piecePrice;
    }

    public void setPiecePrice(String piecePrice) {
        this.piecePrice = piecePrice;
    }

    public String getVat() {
        return vat;
    }

    public void setVat(String vat) {
        this.vat = vat;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getOrderType() {
        return orderType;
    }

    public void setOrderType(String orderType) {
        this.orderType = orderType;
    }

    public String getInvoiceNo() {
        return invoiceNo;
    }

    public void setInvoiceNo(String invoiceNo) {
        this.invoiceNo = invoiceNo;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getCaseQty() {
        return caseQty;
    }

    public void setCaseQty(String caseQty) {
        this.caseQty = caseQty;
    }

    public String getPieceQty() {
        return pieceQty;
    }

    public void setPieceQty(String pieceQty) {
        this.pieceQty = pieceQty;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public String getDln_delivery_no() {
        return dln_delivery_no;
    }

    public void setDln_delivery_no(String dln_delivery_no) {
        this.dln_delivery_no = dln_delivery_no;
    }
    String Is_change;
    String Is_Approved;

    public String getIs_change() {
        return Is_change;
    }

    public void setIs_change(String is_change) {
        Is_change = is_change;
    }

    public String getIs_Approved() {
        return Is_Approved;
    }

    public void setIs_Approved(String is_Approved) {
        Is_Approved = is_Approved;
    }

    public String getUpdatedHuomPrice() {
        return UpdatedHuomPrice;
    }

    public void setUpdatedHuomPrice(String updatedHuomPrice) {
        UpdatedHuomPrice = updatedHuomPrice;
    }

    public String getUpdatedLuomPrice() {
        return UpdatedLuomPrice;
    }

    public void setUpdatedLuomPrice(String updatedLuomPrice) {
        UpdatedLuomPrice = updatedLuomPrice;
    }

    String UpdatedHuomPrice;
    String UpdatedLuomPrice;
    String HuomChange;

    public String getHuomChange() {
        return HuomChange;
    }

    public void setHuomChange(String huomChange) {
        HuomChange = huomChange;
    }

    public String getLuomChange() {
        return LuomChange;
    }

    public void setLuomChange(String luomChange) {
        LuomChange = luomChange;
    }

    String LuomChange;

    public String getTotAmt_NoPriceChange() {
        return TotAmt_NoPriceChange;
    }

    public void setTotAmt_NoPriceChange(String totAmt_NoPriceChange) {
        TotAmt_NoPriceChange = totAmt_NoPriceChange;
    }

    String TotAmt_NoPriceChange;
    String ActualHuomprice;

    public String getActualHuomprice() {
        return ActualHuomprice;
    }

    public void setActualHuomprice(String actualHuomprice) {
        ActualHuomprice = actualHuomprice;
    }

    public String getActualLuomprice() {
        return ActualLuomprice;
    }

    public void setActualLuomprice(String actualLuomprice) {
        ActualLuomprice = actualLuomprice;
    }

    String ActualLuomprice;
    private String higherSpclPriceId,lowerSpclPriceId;

    public String getHigherSpclPriceId() {
        return higherSpclPriceId;
    }

    public void setHigherSpclPriceId(String higherSpclPriceId) {
        this.higherSpclPriceId = higherSpclPriceId;
    }

    public String getLowerSpclPriceId() {
        return lowerSpclPriceId;
    }

    public void setLowerSpclPriceId(String lowerSpclPriceId) {
        this.lowerSpclPriceId = lowerSpclPriceId;
    }
}