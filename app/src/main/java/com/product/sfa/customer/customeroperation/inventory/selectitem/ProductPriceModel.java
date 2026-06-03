package com.product.sfa.customer.customeroperation.inventory.selectitem;

public class ProductPriceModel {
    String productName, unitOfMeasure, sellPrice, retailPrice, category, subCategory, brand, prdID, code,
            catID, subCatId, brandID, uomID, id;
    String customerID, transactionID;

    public ProductPriceModel(String productName, String unitOfMeasure, String sellPrice,
                             String retailPrice, String category, String subCategory,
                             String brand, String id, String code, String subCatId, String brandID,
                             String catID, String uomID) {
        this.productName = productName;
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

    String date;
    String CustomerName;
    String CustomerCode;
    String time;

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getCustomerName() {
        return CustomerName;
    }

    public void setCustomerName(String customerName) {
        CustomerName = customerName;
    }

    public String getCustomerCode() {
        return CustomerCode;
    }

    public void setCustomerCode(String customerCode) {
        CustomerCode = customerCode;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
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
