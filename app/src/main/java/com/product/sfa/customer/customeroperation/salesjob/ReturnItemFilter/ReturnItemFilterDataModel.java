package com.product.sfa.customer.customeroperation.salesjob.ReturnItemFilter;

public class ReturnItemFilterDataModel {
    public String getSal_number() {
        return sal_number;
    }

    public void setSal_number(String sal_number) {
        this.sal_number = sal_number;
    }

    String sal_number;
          String   sal_ID;
    String sld_itm_ID;
    String sld_HQty;
    String sld_PieceQty;
    String sal_cus_ID;

    String  inv_InvoiceID;
    String TotalQty;
    String sld_HigherUOM;
    String sld_LowerUOM;
    String sld_HigherPrice;
    String sld_LowerPrice;
    String ind_Discount;

    public String getSal_ID() {
        return sal_ID;
    }

    public void setSal_ID(String sal_ID) {
        this.sal_ID = sal_ID;
    }

    public String getSld_itm_ID() {
        return sld_itm_ID;
    }

    public void setSld_itm_ID(String sld_itm_ID) {
        this.sld_itm_ID = sld_itm_ID;
    }

    public String getSld_HQty() {
        return sld_HQty;
    }

    public void setSld_HQty(String sld_HQty) {
        this.sld_HQty = sld_HQty;
    }

    public String getSld_PieceQty() {
        return sld_PieceQty;
    }

    public void setSld_PieceQty(String sld_PieceQty) {
        this.sld_PieceQty = sld_PieceQty;
    }

    public String getSal_cus_ID() {
        return sal_cus_ID;
    }

    public void setSal_cus_ID(String sal_cus_ID) {
        this.sal_cus_ID = sal_cus_ID;
    }

    public String getInv_InvoiceID() {
        return inv_InvoiceID;
    }

    public void setInv_InvoiceID(String inv_InvoiceID) {
        this.inv_InvoiceID = inv_InvoiceID;
    }

    public String getTotalQty() {
        return TotalQty;
    }

    public void setTotalQty(String totalQty) {
        TotalQty = totalQty;
    }

    public String getSld_HigherUOM() {
        return sld_HigherUOM;
    }

    public void setSld_HigherUOM(String sld_HigherUOM) {
        this.sld_HigherUOM = sld_HigherUOM;
    }

    public String getSld_LowerUOM() {
        return sld_LowerUOM;
    }

    public void setSld_LowerUOM(String sld_LowerUOM) {
        this.sld_LowerUOM = sld_LowerUOM;
    }

    public String getSld_HigherPrice() {
        return sld_HigherPrice;
    }

    public void setSld_HigherPrice(String sld_HigherPrice) {
        this.sld_HigherPrice = sld_HigherPrice;
    }

    public String getSld_LowerPrice() {
        return sld_LowerPrice;
    }

    public void setSld_LowerPrice(String sld_LowerPrice) {
        this.sld_LowerPrice = sld_LowerPrice;
    }

    public String getInd_Discount() {
        return ind_Discount;
    }

    public void setInd_Discount(String ind_Discount) {
        this.ind_Discount = ind_Discount;
    }

    String itemcode;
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
    public String getInd_PieceDiscount() {
        return ind_PieceDiscount;
    }

    public void setInd_PieceDiscount(String ind_PieceDiscount) {
        this.ind_PieceDiscount = ind_PieceDiscount;
    }

    public String getBalanceAmount() {
        return BalanceAmount;
    }

    public void setBalanceAmount(String balanceAmount) {
        BalanceAmount = balanceAmount;
    }

    public String getSlq_prm_ID() {
        return slq_prm_ID;
    }

    public void setSlq_prm_ID(String slq_prm_ID) {
        this.slq_prm_ID = slq_prm_ID;
    }

    public String getPrt_Value() {
        return prt_Value;
    }

    public void setPrt_Value(String prt_Value) {
        this.prt_Value = prt_Value;
    }

    public String getSld_TransType() {
        return sld_TransType;
    }

    public void setSld_TransType(String sld_TransType) {
        this.sld_TransType = sld_TransType;
    }

    public String getCreatedDate() {
        return CreatedDate;
    }

    public void setCreatedDate(String createdDate) {
        CreatedDate = createdDate;
    }

    String ind_PieceDiscount;
    String BalanceAmount;
    String slq_prm_ID;
    String prt_Value;
    String sld_TransType;
    String CreatedDate;
}
