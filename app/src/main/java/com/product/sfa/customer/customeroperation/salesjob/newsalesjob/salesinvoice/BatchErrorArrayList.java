package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice;

public class BatchErrorArrayList {
    String prd_Name,prd_Desc,PicHQty,PicHUom,prdCode,invoiceNumber;

    public String getInvoiceNumber() {
        return invoiceNumber;
    }

    public void setInvoiceNumber(String invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
    }

    public String getPrd_Name() {
        return prd_Name;
    }

    public void setPrd_Name(String prd_Name) {
        this.prd_Name = prd_Name;
    }

    public String getPrd_Desc() {
        return prd_Desc;
    }

    public String getPrdCode() {
        return prdCode;
    }

    public void setPrdCode(String prdCode) {
        this.prdCode = prdCode;
    }

    public void setPrd_Desc(String prd_Desc) {
        this.prd_Desc = prd_Desc;
    }

    public String getPicHQty() {
        return PicHQty;
    }

    public void setPicHQty(String picHQty) {
        PicHQty = picHQty;
    }

    public String getPicHUom() {
        return PicHUom;
    }

    public void setPicHUom(String picHUom) {
        PicHUom = picHUom;
    }
}
