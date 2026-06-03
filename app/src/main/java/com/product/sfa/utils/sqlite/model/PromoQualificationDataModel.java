package com.product.sfa.utils.sqlite.model;

public class PromoQualificationDataModel {
    private String qlh_ID;
    private String qld_prd_ID;
    private String prd_code;
    private String qlh_Name,qlh_Name_Arabic;

    public String getQlh_Name_Arabic() {
        return qlh_Name_Arabic;
    }

    public void setQlh_Name_Arabic(String qlh_Name_Arabic) {
        this.qlh_Name_Arabic = qlh_Name_Arabic;
    }

    public String getQlh_Name() {
        return qlh_Name;
    }

    public void setQlh_Name(String qlh_Name) {
        this.qlh_Name = qlh_Name;
    }

    public String getPrd_code() {
        return prd_code;
    }

    public void setPrd_code(String prd_code) {
        this.prd_code = prd_code;
    }

    private String itemname,category,subcategory,brand;
    private String itemNameArabic,categoryArabicName,subcategoryNameArabic,brandNameArabic;

    public String getItemNameArabic() {
        return itemNameArabic;
    }

    public void setItemNameArabic(String itemNameArabic) {
        this.itemNameArabic = itemNameArabic;
    }

    public String getCategoryArabicName() {
        return categoryArabicName;
    }

    public void setCategoryArabicName(String categoryArabicName) {
        this.categoryArabicName = categoryArabicName;
    }

    public String getSubcategoryNameArabic() {
        return subcategoryNameArabic;
    }

    public void setSubcategoryNameArabic(String subcategoryNameArabic) {
        this.subcategoryNameArabic = subcategoryNameArabic;
    }

    public String getBrandNameArabic() {
        return brandNameArabic;
    }

    public void setBrandNameArabic(String brandNameArabic) {
        this.brandNameArabic = brandNameArabic;
    }

    public String getItemname() {
        return itemname;
    }

    public void setItemname(String itemname) {
        this.itemname = itemname;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getSubcategory() {
        return subcategory;
    }

    public void setSubcategory(String subcategory) {
        this.subcategory = subcategory;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getQlh_ID() {
        return qlh_ID;
    }

    public void setQlh_ID(String qlh_ID) {
        this.qlh_ID = qlh_ID;
    }

    public String getQld_prd_ID() {
        return qld_prd_ID;
    }

    public void setQld_prd_ID(String qld_prd_ID) {
        this.qld_prd_ID = qld_prd_ID;
    }
}
