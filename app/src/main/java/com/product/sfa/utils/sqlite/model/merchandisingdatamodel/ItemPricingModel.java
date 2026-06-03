package com.product.sfa.utils.sqlite.model.merchandisingdatamodel;

public class ItemPricingModel {
    private int id;
    private String prd_ID, prd_Name, transaction_ID, cusID, cat_ID, sct_ID, brandID,
            uom_ID, sellPrice, retailPrice, status,prd_code;
    private String prd_Name_Arabic;

    public ItemPricingModel() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPrd_ID() {
        return prd_ID;
    }

    public void setPrd_ID(String prd_ID) {
        this.prd_ID = prd_ID;
    }

    public String getPrd_Name() {
        return prd_Name;
    }

    public void setPrd_Name(String prd_Name) {
        this.prd_Name = prd_Name;
    }

    public String getTransaction_ID() {
        return transaction_ID;
    }

    public void setTransaction_ID(String transaction_ID) {
        this.transaction_ID = transaction_ID;
    }

    public String getCusID() {
        return cusID;
    }

    public void setCusID(String cusID) {
        this.cusID = cusID;
    }

    public String getCat_ID() {
        return cat_ID;
    }

    public void setCat_ID(String cat_ID) {
        this.cat_ID = cat_ID;
    }

    public String getSct_ID() {
        return sct_ID;
    }

    public void setSct_ID(String sct_ID) {
        this.sct_ID = sct_ID;
    }

    public String getBrandID() {
        return brandID;
    }

    public void setBrandID(String brandID) {
        this.brandID = brandID;
    }

    public String getUom_ID() {
        return uom_ID;
    }

    public void setUom_ID(String uom_ID) {
        this.uom_ID = uom_ID;
    }

    public String getSellPrice() {
        return sellPrice;
    }

    public void setSellPrice(String sellPrice) {
        this.sellPrice = sellPrice;
    }

    public String getRetailPrice() {
        return retailPrice;
    }

    public void setRetailPrice(String retailPrice) {
        this.retailPrice = retailPrice;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPrd_code() {
        return prd_code;
    }

    public void setPrd_code(String prd_code) {
        this.prd_code = prd_code;
    }

    public String getPrd_Name_Arabic() {
        return prd_Name_Arabic;
    }

    public void setPrd_Name_Arabic(String prd_Name_Arabic) {
        this.prd_Name_Arabic = prd_Name_Arabic;
    }
}
