package com.product.sfa.utils.sqlite.model;

public class SubCategoryDataModel {
    String name;
    String id;
    Boolean isSelect;

    public String getSubcatArabicName() {
        return SubcatArabicName;
    }

    public void setSubcatArabicName(String subcatArabicName) {
        SubcatArabicName = subcatArabicName;
    }

    String catID;
    String sctCode;
    String subArabicName,SubcatArabicName;

    public String getSubArabicName() {
        return subArabicName;
    }

    public void setSubArabicName(String subArabicName) {
        this.subArabicName = subArabicName;
    }

    public String getSctCode() {
        return sctCode;
    }

    public void setSctCode(String sctCode) {
        this.sctCode = sctCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Boolean getSelect() {
        return isSelect;
    }

    public void setSelect(Boolean select) {
        isSelect = select;
    }

    public String getCatID() {
        return catID;
    }

    public void setCatID(String catID) {
        this.catID = catID;
    }
}
