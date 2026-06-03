package com.product.sfa.utils.sqlite.model;

public class CustomerItemDataModel {
    private int pKey;
    private String prd_id;
    private String uom_id;
    private String uomName;
    private String StartDate;
    private String EndDate;
    private String prd_name;
    private String prd_name_ar;

    public String getWeighingItem() {
        return weighingItem;
    }

    public void setWeighingItem(String weighingItem) {
        this.weighingItem = weighingItem;
    }

    private String weighingItem;

    public String getPrd_name_ar() {
        return prd_name_ar;
    }

    public void setPrd_name_ar(String prd_name_ar) {
        this.prd_name_ar = prd_name_ar;
    }

    public String getPrd_desc_ar() {
        return prd_desc_ar;
    }

    public void setPrd_desc_ar(String prd_desc_ar) {
        this.prd_desc_ar = prd_desc_ar;
    }

    private String prd_desc_ar;

    public String getAvailableStock() {
        return AvailableStock;
    }

    public void setAvailableStock(String availableStock) {
        AvailableStock = availableStock;
    }

    private String AvailableStock;

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    private String reason;

    public String getPrd_name() {
        return prd_name;
    }

    public void setPrd_name(String prd_name) {
        this.prd_name = prd_name;
    }

    public String getPrd_desc() {
        return prd_desc;
    }

    public void setPrd_desc(String prd_desc) {
        this.prd_desc = prd_desc;
    }

    private String prd_desc;

    public String getStock() {
        return stock;
    }

    public void setStock(String stock) {
        this.stock = stock;
    }

    private String stock;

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

    public String getUomName() {
        return uomName;
    }

    public void setUomName(String uomName) {
        this.uomName = uomName;
    }

    private String pld_price;

    private String stkdata;
    private String prd_code;
    private String itm_name;
    private String itm_upc;
    private String isVat;
    private String focqty,catID,subCatID,itm_name_arabic;
    private String rcs_cus_ID;
    private String casePrice;
    private String piecePrice;
    private String returnPrice;
    private String paymode;

    public String getPaymode() {
        return paymode;
    }

    public void setPaymode(String paymode) {
        this.paymode = paymode;
    }

    public String getReturnPrice() {
        return returnPrice;
    }

    public void setReturnPrice(String returnPrice) {
        this.returnPrice = returnPrice;
    }

    private String splcasePrice;
    private String splpiecePrice;

    private String vatPerc,is_available,remark,rsn_id;

    public String getIs_available() {
        return is_available;
    }

    public void setIs_available(String is_available) {
        this.is_available = is_available;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getRsn_id() {
        return rsn_id;
    }

    public void setRsn_id(String rsn_id) {
        this.rsn_id = rsn_id;
    }

    private String stockquantity;

    private String catName;
    private String subCatName;
    private String brdName;

    private String catNameArabic;
    private String subCatNameArabic;
    private String brdNameArabic;
    private String sct_ID,cat_ID,brd_ID;


    public String getCatNameArabic() {
        return catNameArabic;
    }

    public void setCatNameArabic(String catNameArabic) {
        this.catNameArabic = catNameArabic;
    }

    public String getSubCatNameArabic() {
        return subCatNameArabic;
    }

    public void setSubCatNameArabic(String subCatNameArabic) {
        this.subCatNameArabic = subCatNameArabic;
    }

    public String getBrdNameArabic() {
        return brdNameArabic;
    }

    public void setBrdNameArabic(String brdNameArabic) {
        this.brdNameArabic = brdNameArabic;
    }

    public String getBrdId() {
        return brdId;
    }

    public void setBrdId(String brdId) {
        this.brdId = brdId;
    }

    private String brdId;

    public String getCatName() {
        return catName;
    }

    public void setCatName(String catName) {
        this.catName = catName;
    }

    public String getSubCatName() {
        return subCatName;
    }

    public void setSubCatName(String subCatName) {
        this.subCatName = subCatName;
    }

    public String getBrdName() {
        return brdName;
    }

    public void setBrdName(String brdName) {
        this.brdName = brdName;
    }

    public String getUom_id() {
        return uom_id;
    }

    public void setUom_id(String uom_id) {
        this.uom_id = uom_id;
    }

    public String getPld_price() {
        return pld_price;
    }

    public void setPld_price(String pld_price) {
        this.pld_price = pld_price;
    }



    public String getStkdata() {
        return stkdata;
    }

    public void setStkdata(String stkdata) {
        this.stkdata = stkdata;
    }


    public String getPrd_code() {
        return prd_code;
    }

    public void setPrd_code(String prd_code) {
        this.prd_code = prd_code;
    }


    public String getItm_name_arabic() {
        return itm_name_arabic;
    }

    public void setItm_name_arabic(String itm_name_arabic) {
        this.itm_name_arabic = itm_name_arabic;
    }

    public String getCatID() {
        return catID;
    }

    public void setCatID(String catID) {
        this.catID = catID;
    }

    public String getSubCatID() {
        return subCatID;
    }

    public void setSubCatID(String subCatID) {
        this.subCatID = subCatID;
    }

    public String getFocqty() {
        return focqty;
    }

    public void setFocqty(String focqty) {
        this.focqty = focqty;
    }

    public String getIsVat() {
        return isVat;
    }

    public void setIsVat(String isVat) {
        this.isVat = isVat;
    }

    public String getItm_upc() {
        return itm_upc;
    }

    public void setItm_upc(String itm_upc) {
        this.itm_upc = itm_upc;
    }

    public String getItm_name() {
        return itm_name;
    }

    public void setItm_name(String itm_name) {
        this.itm_name = itm_name;
    }


    public String getSplcasePrice() {
        return splcasePrice;
    }

    public void setSplcasePrice(String splcasePrice) {
        this.splcasePrice = splcasePrice;
    }

    public String getSplpiecePrice() {
        return splpiecePrice;
    }

    public void setSplpiecePrice(String splpiecePrice) {
        this.splpiecePrice = splpiecePrice;
    }


    public String getStockquantity() {
        return stockquantity;
    }

    public void setStockquantity(String stockquantity) {
        this.stockquantity = stockquantity;
    }

    public String getPrd_id() {
        return prd_id;
    }

    public void setPrd_id(String prd_id) {
        this.prd_id = prd_id;
    }

    public String getRcs_cus_ID() {
        return rcs_cus_ID;
    }

    public void setRcs_cus_ID(String rcs_cus_ID) {
        this.rcs_cus_ID = rcs_cus_ID;
    }

    public String getCasePrice() {
        return casePrice;
    }

    public void setCasePrice(String casePrice) {
        this.casePrice = casePrice;
    }

    public String getPiecePrice() {
        return piecePrice;
    }

    public void setPiecePrice(String piecePrice) {
        this.piecePrice = piecePrice;
    }

    public String getVatPerc() {
        return vatPerc;
    }

    public void setVatPerc(String vatPerc) {
        this.vatPerc = vatPerc;
    }

    public int getpKey() {
        return pKey;
    }

    public void setpKey(int pKey) {
        this.pKey = pKey;
    }


    public String getSct_ID() {
        return sct_ID;
    }

    public void setSct_ID(String sct_ID) {
        this.sct_ID = sct_ID;
    }

    public String getCat_ID() {
        return cat_ID;
    }

    public void setCat_ID(String cat_ID) {
        this.cat_ID = cat_ID;
    }

    public String getBrd_ID() {
        return brd_ID;
    }

    public void setBrd_ID(String brd_ID) {
        this.brd_ID = brd_ID;
    }
}