package com.product.sfa.lmd.Inventory.loadin.loadinDetail;

public class ItemDataList {

    private int pKey;
    private String prd_ID;
    private String IsVat;
    private String h_uom_Qty;
    private String l_uom_Qty;
    private String h_uom_upc;
    private String l_uom_upc;
    private String Prd_BaseUOM;
    private String HigherPrice;

    public void setLowerPrice(String lowerPrice) {
        LowerPrice = lowerPrice;
    }

    private String LowerPrice;

    public String getHigherPrice() {
        return HigherPrice;
    }

    public void setHigherPrice(String higherPrice) {
        HigherPrice = higherPrice;
    }

    public String getLowerPrice() {
        return LowerPrice;
    }

    public String getPrd_BaseUOM() {
        return Prd_BaseUOM;
    }

    public void setPrd_BaseUOM(String prd_BaseUOM) {
        Prd_BaseUOM = prd_BaseUOM;
    }

    public String getBaseUom() {
        return baseUom;
    }

    public void setBaseUom(String baseUom) {
        this.baseUom = baseUom;
    }

    private String h_uom_id;
    private String l_uom_id,baseUom;

    public String getVat_percentage() {
        return vat_percentage;
    }

    public void setVat_percentage(String vat_percentage) {
        this.vat_percentage = vat_percentage;
    }

    private String vat_percentage;
    int sortOrder;



    private String itmImage,itm_DescArabic;

    public int getSortOrder() {
        return sortOrder;
    }

    public void setSortOrder(int sortOrder) {
        this.sortOrder = sortOrder;
    }

    public String getItmImage() {
        return itmImage;
    }

    public void setItmImage(String itmImage) {
        this.itmImage = itmImage;
    }


    public String getItm_DescArabic() {
        return itm_DescArabic;
    }

    public void setItm_DescArabic(String itm_DescArabic) {
        this.itm_DescArabic = itm_DescArabic;
    }

    public String getIsVat() {
        return IsVat;
    }

    public void setIsVat(String isVat) {
        IsVat = isVat;
    }

    private String VatPerc;

    public String getH_uom_id() {
        return h_uom_id;
    }

    public void setH_uom_id(String h_uom_id) {
        this.h_uom_id = h_uom_id;
    }

    public String getL_uom_id() {
        return l_uom_id;
    }

    public void setL_uom_id(String l_uom_id) {
        this.l_uom_id = l_uom_id;
    }

    public String getVatPerc() {
        return VatPerc;
    }

    public void setVatPerc(String vatPerc) {
        VatPerc = vatPerc;
    }

    private String prd_Name;

    public String getH_uom_Qty() {
        return h_uom_Qty;
    }

    public void setH_uom_Qty(String h_uom_Qty) {
        this.h_uom_Qty = h_uom_Qty;
    }

    public String getL_uom_Qty() {
        return l_uom_Qty;
    }

    public void setL_uom_Qty(String l_uom_Qty) {
        this.l_uom_Qty = l_uom_Qty;
    }

    public String getH_uom_upc() {
        return h_uom_upc;
    }

    public void setH_uom_upc(String h_uom_upc) {
        this.h_uom_upc = h_uom_upc;
    }

    public String getL_uom_upc() {
        return l_uom_upc;
    }

    public void setL_uom_upc(String l_uom_upc) {
        this.l_uom_upc = l_uom_upc;
    }

    private String prd_Desc;
    private String prd_upc;
    private String prd_cat_id;
    private String prd_sct_id;
    private String prd_brd_id;
    private String CasePrice,PiecePrice,prd_long_Desc;
    private String prdNameArabic;
    private String itmCode;
    private String Rcs_cus_ID,prd_code,enableOrderHold;
    public String EnableReturnHold;
    public String EnableDeliveryHold;

    public String getEnableDeliveryHold() {
        return EnableDeliveryHold;
    }

    public void setEnableDeliveryHold(String enableDeliveryHold) {
        EnableDeliveryHold = enableDeliveryHold;
    }

    public String getEnableReturnHold() {
        return EnableReturnHold;
    }

    public void setEnableReturnHold(String enableReturnHold) {
        EnableReturnHold = enableReturnHold;
    }


    public String getEnableOrderHold() {
        return enableOrderHold;
    }

    public void setEnableOrderHold(String enableOrderHold) {
        this.enableOrderHold = enableOrderHold;
    }

    public String getPrd_code() {
        return prd_code;
    }

    public void setPrd_code(String prd_code) {
        this.prd_code = prd_code;
    }

    public String getRcs_cus_ID() {
        return Rcs_cus_ID;
    }

    public void setRcs_cus_ID(String rcs_cus_ID) {
        Rcs_cus_ID = rcs_cus_ID;
    }

    public String getItmCode() {
        return itmCode;
    }

    public void setItmCode(String itmCode) {
        this.itmCode = itmCode;
    }

    public String getPrdNameArabic() {
        return prdNameArabic;
    }

    public void setPrdNameArabic(String prdNameArabic) {
        this.prdNameArabic = prdNameArabic;
    }

    public int getpKey() {
        return pKey;
    }

    public void setpKey(int pKey) {
        this.pKey = pKey;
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

    public String getPrd_Desc() {
        return prd_Desc;
    }

    public void setPrd_Desc(String prd_Desc) {
        this.prd_Desc = prd_Desc;
    }

    public String getPrd_upc() {
        return prd_upc;
    }

    public void setPrd_upc(String prd_upc) {
        this.prd_upc = prd_upc;
    }

    public String getPrd_cat_id() {
        return prd_cat_id;
    }

    public void setPrd_cat_id(String prd_cat_id) {
        this.prd_cat_id = prd_cat_id;
    }

    public String getPrd_sct_id() {
        return prd_sct_id;
    }

    public void setPrd_sct_id(String prd_sct_id) {
        this.prd_sct_id = prd_sct_id;
    }

    public String getPrd_brd_id() {
        return prd_brd_id;
    }

    public void setPrd_brd_id(String prd_brd_id) {
        this.prd_brd_id = prd_brd_id;
    }

    public String getCasePrice() {
        return CasePrice;
    }

    public void setCasePrice(String casePrice) {
        CasePrice = casePrice;
    }

    public String getPiecePrice() {
        return PiecePrice;
    }

    public void setPiecePrice(String piecePrice) {
        PiecePrice = piecePrice;
    }

    public String getPrd_long_Desc() {
        return prd_long_Desc;
    }

    public void setPrd_long_Desc(String prd_long_Desc) {
        this.prd_long_Desc = prd_long_Desc;
    }
}

