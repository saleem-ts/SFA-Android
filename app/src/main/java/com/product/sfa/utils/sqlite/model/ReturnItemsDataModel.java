package com.product.sfa.utils.sqlite.model;

public class ReturnItemsDataModel {
    private int pKey;
    private String sal_ID;
    private String inv_date,itemCode;
    private String inv_ID;
    private String total_qty;
    private String hUom, lUom;
    private String hUomPrice, lUomPrice,spec,invoiceNumber,slbSalId;

    public String getSlbSalId() {
        return slbSalId;
    }

    public void setSlbSalId(String slbSalId) {
        this.slbSalId = slbSalId;
    }

    public String getInvoiceNumber() {
        return invoiceNumber;
    }

    public void setInvoiceNumber(String invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
    }

    public String getSpec() {
        return spec;
    }

    public void setSpec(String spec) {
        this.spec = spec;
    }

    String catId;

    public String getCatId() {
        return catId;
    }

    public void setCatId(String catId) {
        this.catId = catId;
    }

    public String getSubCatId() {
        return subCatId;
    }

    public void setSubCatId(String subCatId) {
        this.subCatId = subCatId;
    }

    String subCatId;

    public String gethUomPrice() {
        return hUomPrice;
    }

    public void sethUomPrice(String hUomPrice) {
        this.hUomPrice = hUomPrice;
    }

    public String getlUomPrice() {
        return lUomPrice;
    }

    public void setlUomPrice(String lUomPrice) {
        this.lUomPrice = lUomPrice;
    }

    public String gethUom() {
        return hUom;
    }

    public void sethUom(String hUom) {
        this.hUom = hUom;
    }

    public String getlUom() {
        return lUom;
    }

    public void setlUom(String lUom) {
        this.lUom = lUom;
    }

    public String getTotal_qty() {
        return total_qty;
    }

    public void setTotal_qty(String total_qty) {
        this.total_qty = total_qty;
    }

    public String getInv_ID() {
        return inv_ID;
    }

    public void setInv_ID(String inv_ID) {
        this.inv_ID = inv_ID;
    }

    public String getInv_date() {
        return inv_date;
    }

    public void setInv_date(String inv_date) {
        this.inv_date = inv_date;
    }

    private String sal_Number;
    private String ord_ID;
    private String dld_itm_ID;
    private String dld_FInalCaseQty,Batch_Date,reqBatchQty,batchUomId,Batch_Uom;

    public String getReqBatchQty() {
        return reqBatchQty;
    }

    public void setReqBatchQty(String reqBatchQty) {
        this.reqBatchQty = reqBatchQty;
    }

    public String getBatchUomId() {
        return batchUomId;
    }

    public void setBatchUomId(String batchUomId) {
        this.batchUomId = batchUomId;
    }

    public String getBatch_Uom() {
        return Batch_Uom;
    }

    public void setBatch_Uom(String batch_Uom) {
        Batch_Uom = batch_Uom;
    }

    public String getBatch_Date() {
        return Batch_Date;
    }

    public void setBatch_Date(String batch_Date) {
        Batch_Date = batch_Date;
    }

    public String getSal_ID() {
        return sal_ID;
    }

    public void setSal_ID(String sal_ID) {
        this.sal_ID = sal_ID;
    }

    public String getItemCode() {
        return itemCode;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    public String getSal_Number() {
        return sal_Number;
    }

    public void setSal_Number(String sal_Number) {
        this.sal_Number = sal_Number;
    }

    public String getDld_FInalCaseQty() {
        return dld_FInalCaseQty;
    }

    public void setDld_FInalCaseQty(String dld_FInalCaseQty) {
        this.dld_FInalCaseQty = dld_FInalCaseQty;
    }

    public String getDld_FInalPieceQty() {
        return dld_FInalPieceQty;
    }

    public void setDld_FInalPieceQty(String dld_FInalPieceQty) {
        this.dld_FInalPieceQty = dld_FInalPieceQty;
    }

    public String getTotalCaseReturns() {
        return TotalCaseReturns;
    }

    public void setTotalCaseReturns(String totalCaseReturns) {
        TotalCaseReturns = totalCaseReturns;
    }

    public String getTotalPieceReturns() {
        return TotalPieceReturns;
    }

    public void setTotalPieceReturns(String totalPieceReturns) {
        TotalPieceReturns = totalPieceReturns;
    }

    public String getRtd_dln_ID() {
        return rtd_dln_ID;
    }

    public void setRtd_dln_ID(String rtd_dln_ID) {
        this.rtd_dln_ID = rtd_dln_ID;
    }

    public String getRtd_itm_ID() {
        return rtd_itm_ID;
    }

    public void setRtd_itm_ID(String rtd_itm_ID) {
        this.rtd_itm_ID = rtd_itm_ID;
    }

    private String dld_FInalPieceQty;
    private String TotalCaseReturns;
    private String TotalPieceReturns;
    private String rtd_dln_ID;
    private String rtd_itm_ID;
    private String cus_ID;
    private String itm_Name,arabicName;

    public String getArabicName() {
        return arabicName;
    }

    public void setArabicName(String arabicName) {
        this.arabicName = arabicName;
    }

    public ReturnItemsDataModel() {
    }

    public String getItm_Name() {
        return itm_Name;
    }

    public void setItm_Name(String itm_Name) {
        this.itm_Name = itm_Name;
    }

    public int getpKey() {
        return pKey;
    }

    public void setpKey(int pKey) {
        this.pKey = pKey;
    }


    public String getOrd_ID() {
        return ord_ID;
    }

    public void setOrd_ID(String ord_ID) {
        this.ord_ID = ord_ID;
    }

    public String getDld_itm_ID() {
        return dld_itm_ID;
    }

    public void setDld_itm_ID(String dld_itm_ID) {
        this.dld_itm_ID = dld_itm_ID;
    }


    public String getCus_ID() {
        return cus_ID;
    }

    public void setCus_ID(String cus_ID) {
        this.cus_ID = cus_ID;
    }




}
