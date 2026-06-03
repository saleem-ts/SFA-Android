package com.product.sfa.Models;

public class ProductPriceModel {
    String productName, unitOfMeasure, sellPrice, retailPrice, category, subCategory, brand, prdID, code,
            catID, subCatId, brandID, uomID, reasonId,desc,id;
    String customerID, transactionID;
    String productNameArabic;
    String sct_code;
    String sct_name;
    String cat_name_arabic;
    String brd_name_arabic,itemAddedFlag,notify;

    public String getStock() {
        return stock;
    }

    public void setStock(String stock) {
        this.stock = stock;
    }

    String stock;

    public String getNotify() {
        return notify;
    }

    public void setNotify(String notify) {
        this.notify = notify;
    }

    public String getItemAddedFlag() {
        return itemAddedFlag;
    }

    public void setItemAddedFlag(String itemAddedFlag) {
        this.itemAddedFlag = itemAddedFlag;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    String productCode;
  //  Boolean isAvailable;
    String isAvailable;
    int index;

    public ProductPriceModel(String productName, String productNameArabic, String unitOfMeasure, String sellPrice,
                             String retailPrice, String category, String subCategory,
                             String brand, String id, String code, String subCatId, String brandID,
                             String catID, String uomID) {
        this.productName = productName;
        this.productNameArabic = productNameArabic;
        this.unitOfMeasure = unitOfMeasure;
        this.sellPrice = sellPrice;
        this.retailPrice = retailPrice;
        this.category = category;
        this.subCategory = subCategory;
        this.brand = brand;
        this.prdID = id;
        this.code = code;
        this.subCatId = subCatId;
        this.brandID = brandID;
        this.catID = catID;
        this.uomID = uomID;
    }

    public ProductPriceModel() {

    }

    public ProductPriceModel(String productName, String unitOfMeasure, String sellPrice,
                             String retailPrice, String category, String subCategory,
                             String brand, String id, String code) {
        this.productName = productName;
        this.unitOfMeasure = unitOfMeasure;
        this.sellPrice = sellPrice;
        this.retailPrice = retailPrice;
        this.category = category;
        this.subCategory = subCategory;
        this.brand = brand;
        this.prdID = id;
        this.code = code;
    }


    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getUnitOfMeasure() {
        return unitOfMeasure;
    }

    public void setUnitOfMeasure(String unitOfMeasure) {
        this.unitOfMeasure = unitOfMeasure;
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

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getSubCategory() {
        return subCategory;
    }

    public void setSubCategory(String subCategory) {
        this.subCategory = subCategory;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getPrdID() {
        return prdID;
    }

    public void setPrdID(String prdID) {
        this.prdID = prdID;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getCatID() {
        return catID;
    }

    public void setCatID(String catID) {
        this.catID = catID;
    }

    public String getSubCatId() {
        return subCatId;
    }

    public void setSubCatId(String subCatId) {
        this.subCatId = subCatId;
    }

    public String getBrandID() {
        return brandID;
    }

    public void setBrandID(String brandID) {
        this.brandID = brandID;
    }

    public String getUomID() {
        return uomID;
    }

    public void setUomID(String uomID) {
        this.uomID = uomID;
    }

    public String getCustomerID() {
        return customerID;
    }

    public void setCustomerID(String customerID) {
        this.customerID = customerID;
    }

    public String getTransactionID() {
        return transactionID;
    }

    public void setTransactionID(String transactionID) {
        this.transactionID = transactionID;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getIsAvailable() {
        return isAvailable;
    }

    public void setIsAvailable(String isAvailable) {
        this.isAvailable = isAvailable;
    }

    public String getReasonId() {
        return reasonId;
    }

    public void setReasonId(String reasonId) {
        this.reasonId = reasonId;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    //    public Boolean getAvailable() {
//        return isAvailable;
//    }
//
//    public void setAvailable(Boolean available) {
//        isAvailable = available;
//    }


    public String getProductNameArabic() {
        return productNameArabic;
    }

    public void setProductNameArabic(String productNameArabic) {
        this.productNameArabic = productNameArabic;
    }

    public String getSct_code() {
        return sct_code;
    }

    public void setSct_code(String sct_code) {
        this.sct_code = sct_code;
    }

    public String getSct_name() {
        return sct_name;
    }

    public void setSct_name(String sct_name) {
        this.sct_name = sct_name;
    }

    public String getCat_name_arabic() {
        return cat_name_arabic;
    }

    public void setCat_name_arabic(String cat_name_arabic) {
        this.cat_name_arabic = cat_name_arabic;
    }

    public String getBrd_name_arabic() {
        return brd_name_arabic;
    }

    public void setBrd_name_arabic(String brd_name_arabic) {
        this.brd_name_arabic = brd_name_arabic;
    }

    @Override
    public String toString() {
        return "ProductPriceModel{" +
                "productName='" + productName + '\'' +
                ", unitOfMeasure='" + unitOfMeasure + '\'' +
                ", sellPrice='" + sellPrice + '\'' +
                ", retailPrice='" + retailPrice + '\'' +
                ", category='" + category + '\'' +
                ", subCategory='" + subCategory + '\'' +
                ", brand='" + brand + '\'' +
                ", id='" + prdID + '\'' +
                ", code='" + code + '\'' +
                ", catID='" + catID + '\'' +
                ", subCatId='" + subCatId + '\'' +
                ", brandID='" + brandID + '\'' +
                '}';
    }
}
