package com.product.sfa.merchandisingothers.outofstock;

public class OutOfStockItemsListDataModel {
    String PCode;
    String Item_Brand;
    String Company_Name;
    String PCategory;
    String PSubCategory;
    String Prd_id;

    public String getPrd_id() {
        return Prd_id;
    }

    public void setPrd_id(String prd_id) {
        Prd_id = prd_id;
    }

    public String getPCategory() {
        return PCategory;
    }

    public void setPCategory(String PCategory) {
        this.PCategory = PCategory;
    }

    public String getPSubCategory() {
        return PSubCategory;
    }

    public void setPSubCategory(String PSubCategory) {
        this.PSubCategory = PSubCategory;
    }

    public String getPCode() {
        return PCode;
    }

    public void setPCode(String PCode) {
        this.PCode = PCode;
    }

    public String getItem_Brand() {
        return Item_Brand;
    }

    public void setItem_Brand(String item_Brand) {
        Item_Brand = item_Brand;
    }

    public String getCompany_Name() {
        return Company_Name;
    }

    public void setCompany_Name(String company_Name) {
        Company_Name = company_Name;
    }


}
