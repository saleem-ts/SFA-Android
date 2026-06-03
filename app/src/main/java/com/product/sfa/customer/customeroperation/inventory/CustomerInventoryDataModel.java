package com.product.sfa.customer.customeroperation.inventory;

public class CustomerInventoryDataModel {
    String prdCode,prdDescription,prdCategory,prdSubCategory,inventoryLocation,bathCode,expDate,csQty,pcQty;
    String prdId,prdBrandId,prdBrandName,prdBrandNameArabic,uomId,uomName;
    private int index;

    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public String getUomId() {
        return uomId;
    }

    public void setUomId(String uomId) {
        this.uomId = uomId;
    }

    public String getUomName() {
        return uomName;
    }

    public void setUomName(String uomName) {
        this.uomName = uomName;
    }

    public String getPrdBrandId() {
        return prdBrandId;
    }

    public void setPrdBrandId(String prdBrandId) {
        this.prdBrandId = prdBrandId;
    }

    public String getPrdBrandName() {
        return prdBrandName;
    }

    public void setPrdBrandName(String prdBrandName) {
        this.prdBrandName = prdBrandName;
    }

    public String getPrdBrandNameArabic() {
        return prdBrandNameArabic;
    }

    public void setPrdBrandNameArabic(String prdBrandNameArabic) {
        this.prdBrandNameArabic = prdBrandNameArabic;
    }

    public String getPrdId() {
        return prdId;
    }

    public void setPrdId(String prdId) {
        this.prdId = prdId;
    }

    public String getCsQty() {
        return csQty;
    }

    public void setCsQty(String csQty) {
        this.csQty = csQty;
    }

    public String getPcQty() {
        return pcQty;
    }

    public void setPcQty(String pcQty) {
        this.pcQty = pcQty;
    }

    public String getPrdCode() {
        return prdCode;
    }

    public void setPrdCode(String prdCode) {
        this.prdCode = prdCode;
    }

    public String getPrdDescription() {
        return prdDescription;
    }

    public void setPrdDescription(String prdDescription) {
        this.prdDescription = prdDescription;
    }

    public String getPrdCategory() {
        return prdCategory;
    }

    public void setPrdCategory(String prdCategory) {
        this.prdCategory = prdCategory;
    }

    public String getPrdSubCategory() {
        return prdSubCategory;
    }

    public void setPrdSubCategory(String prdSubCategory) {
        this.prdSubCategory = prdSubCategory;
    }

    public String getInventoryLocation() {
        return inventoryLocation;
    }

    public void setInventoryLocation(String inventoryLocation) {
        this.inventoryLocation = inventoryLocation;
    }

    public String getBathCode() {
        return bathCode;
    }

    public void setBathCode(String bathCode) {
        this.bathCode = bathCode;
    }

    public String getExpDate() {
        return expDate;
    }

    public void setExpDate(String expDate) {
        this.expDate = expDate;
    }
}
