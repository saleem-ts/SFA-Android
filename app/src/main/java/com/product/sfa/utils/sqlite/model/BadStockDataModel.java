package com.product.sfa.utils.sqlite.model;

public class BadStockDataModel {
    private int pKey;
    private String item_id,itemName,item_code;

    public String getItem_code() {
        return item_code;
    }

    public void setItem_code(String item_code) {
        this.item_code = item_code;
    }

    private String case_qty;

    public String getSpec() {
        return Spec;
    }

    public void setSpec(String spec) {
        Spec = spec;
    }

    private String Spec;
    private String piece_qty;
    private String quantity;
    private String upc,catId,subCatId,brandId;


    String csLiQty,csGrQty,csSaleQty,csOffload,csAdjQty,csBalance;
    String pcLiQty,pcGrQty,pcSaleQty,pcOffload,pcAdjQty,pcBalance;
    private String enableorderhold,enablesaleshold,enablereturnhold,weighingItem;

    public String getWeighingItem() {
        return weighingItem;
    }

    public void setWeighingItem(String weighingItem) {
        this.weighingItem = weighingItem;
    }

    public String getEnableorderhold() {
        return enableorderhold;
    }

    public void setEnableorderhold(String enableorderhold) {
        this.enableorderhold = enableorderhold;
    }

    public String getEnablesaleshold() {
        return enablesaleshold;
    }

    public void setEnablesaleshold(String enablesaleshold) {
        this.enablesaleshold = enablesaleshold;
    }

    public String getEnablereturnhold() {
        return enablereturnhold;
    }

    public void setEnablereturnhold(String enablereturnhold) {
        this.enablereturnhold = enablereturnhold;
    }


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

    public String getBrandId() {
        return brandId;
    }

    public void setBrandId(String brandId) {
        this.brandId = brandId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getItem_id() {
        return item_id;
    }

    public void setItem_id(String item_id) {
        this.item_id = item_id;
    }

    public String getCase_qty() {
        return case_qty;
    }

    public void setCase_qty(String case_qty) {
        this.case_qty = case_qty;
    }

    public String getPiece_qty() {
        return piece_qty;
    }

    public void setPiece_qty(String piece_qty) {
        this.piece_qty = piece_qty;
    }

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public String getUpc() {
        return upc;
    }

    public void setUpc(String upc) {
        this.upc = upc;
    }

    private String offloadqty,adjqty,brqty;


    public String getBrqty() {
        return brqty;
    }

    public void setBrqty(String brqty) {
        this.brqty = brqty;
    }

    public String getOffloadqty() {
        return offloadqty;
    }

    public void setOffloadqty(String offloadqty) {
        this.offloadqty = offloadqty;
    }

    public String getAdjqty() {
        return adjqty;
    }

    public void setAdjqty(String adjqty) {
        this.adjqty = adjqty;
    }



    public String getCsLiQty() {
        return csLiQty;
    }

    public void setCsLiQty(String csLiQty) {
        this.csLiQty = csLiQty;
    }

    public String getCsGrQty() {
        return csGrQty;
    }

    public void setCsGrQty(String csGrQty) {
        this.csGrQty = csGrQty;
    }

    public String getCsSaleQty() {
        return csSaleQty;
    }

    public void setCsSaleQty(String csSaleQty) {
        this.csSaleQty = csSaleQty;
    }

    public String getCsOffload() {
        return csOffload;
    }

    public void setCsOffload(String csOffload) {
        this.csOffload = csOffload;
    }

    public String getCsAdjQty() {
        return csAdjQty;
    }

    public void setCsAdjQty(String csAdjQty) {
        this.csAdjQty = csAdjQty;
    }

    public String getCsBalance() {
        return csBalance;
    }

    public void setCsBalance(String csBalance) {
        this.csBalance = csBalance;
    }

    public String getPcLiQty() {
        return pcLiQty;
    }

    public void setPcLiQty(String pcLiQty) {
        this.pcLiQty = pcLiQty;
    }

    public String getPcGrQty() {
        return pcGrQty;
    }

    public void setPcGrQty(String pcGrQty) {
        this.pcGrQty = pcGrQty;
    }

    public String getPcSaleQty() {
        return pcSaleQty;
    }

    public void setPcSaleQty(String pcSaleQty) {
        this.pcSaleQty = pcSaleQty;
    }

    public String getPcOffload() {
        return pcOffload;
    }

    public void setPcOffload(String pcOffload) {
        this.pcOffload = pcOffload;
    }

    public String getPcAdjQty() {
        return pcAdjQty;
    }

    public void setPcAdjQty(String pcAdjQty) {
        this.pcAdjQty = pcAdjQty;
    }

    public String getPcBalance() {
        return pcBalance;
    }

    public void setPcBalance(String pcBalance) {
        this.pcBalance = pcBalance;
    }

}
