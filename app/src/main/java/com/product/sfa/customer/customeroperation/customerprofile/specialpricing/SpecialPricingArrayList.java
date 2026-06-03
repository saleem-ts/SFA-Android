package com.product.sfa.customer.customeroperation.customerprofile.specialpricing;

public class SpecialPricingArrayList {
    String Product_Code;
    String Product_Name;
    String Cs_Std, Cs_Spcl;
    String Pc_Std, Pc_Spcl, StkData;
    String Product_name_arabic;
    String uomId,uomName;
    String catId,subCatId,StartDate,EndDate;

    public String getStartDate() {
        return StartDate;
    }

    public void setStartDate(String startDate) {
        StartDate = startDate;
    }

    public String getEndDate() {
        return EndDate;
    }

    public void setEndDate(String endDate) {
        EndDate = endDate;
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

    public String getStkData() {
        return StkData;
    }

    public void setStkData(String stkData) {
        StkData = stkData;
    }

    public String getProduct_Code() {
        return Product_Code;
    }

    public void setProduct_Code(String product_Code) {
        Product_Code = product_Code;
    }

    public String getProduct_Name() {
        return Product_Name;
    }

    public void setProduct_Name(String product_Name) {
        Product_Name = product_Name;
    }

    public String getCs_Std() {
        return Cs_Std;
    }

    public void setCs_Std(String cs_Std) {
        Cs_Std = cs_Std;
    }

    public String getCs_Spcl() {
        return Cs_Spcl;
    }

    public void setCs_Spcl(String cs_Spcl) {
        Cs_Spcl = cs_Spcl;
    }

    public String getPc_Std() {
        return Pc_Std;
    }

    public void setPc_Std(String pc_Std) {
        Pc_Std = pc_Std;
    }

    public String getPc_Spcl() {
        return Pc_Spcl;
    }

    public void setPc_Spcl(String pc_Spcl) {
        Pc_Spcl = pc_Spcl;
    }

    public String getProduct_name_arabic() {
        return Product_name_arabic;
    }

    public void setProduct_name_arabic(String product_name_arabic) {
        Product_name_arabic = product_name_arabic;
    }
}
