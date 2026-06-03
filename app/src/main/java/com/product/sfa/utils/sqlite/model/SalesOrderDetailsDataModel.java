package com.product.sfa.utils.sqlite.model;

public class SalesOrderDetailsDataModel {
    private int pKey;
    private String cld_clr_id;
    private String cld_itm_id;
    private String price;
    private String casePrice;
    private String piecePrice;
    private String h_uom_price;
    private String l_uom_price;
    private String h_uom_id;
    private String l_uom_id;
    private String h_uom_upc;
    private String l_uom_upc;
    private String h_uom_qty;
    private String l_uom_qty;
    private String upc;
    private String lineTotal;
    private String Odd_TotalQty;
    private String cat_name,sub_cat_name;
    private String is_mus_sell_item;
    private String type;
    private String H_uom_name;
    private String L_uom_name,rcs_EnableFrequentlyBoughtItems;
    private String higherSpclPriceId,lowerSpclPriceId;
    private String weighingItem;

    public String getWeighingItem() {
        return weighingItem;
    }

    public void setWeighingItem(String weighingItem) {
        this.weighingItem = weighingItem;
    }

    public String getHigherSpclPriceId() {
        return higherSpclPriceId;
    }

    public void setHigherSpclPriceId(String higherSpclPriceId) {
        this.higherSpclPriceId = higherSpclPriceId;
    }

    public String getLowerSpclPriceId() {
        return lowerSpclPriceId;
    }

    public void setLowerSpclPriceId(String lowerSpclPriceId) {
        this.lowerSpclPriceId = lowerSpclPriceId;
    }

    public String getRcs_EnableFrequentlyBoughtItems() {
        return rcs_EnableFrequentlyBoughtItems;
    }

    public void setRcs_EnableFrequentlyBoughtItems(String rcs_EnableFrequentlyBoughtItems) {
        this.rcs_EnableFrequentlyBoughtItems = rcs_EnableFrequentlyBoughtItems;
    }

    public String getStatus() {
        return Status;
    }

    public void setStatus(String status) {
        Status = status;
    }

    String Status;

    public String getApproval_status() {
        return approval_status;
    }

    public void setApproval_status(String approval_status) {
        this.approval_status = approval_status;
    }

    String approval_status;


    byte[] item_img;

    public String getH_uom_name() {
        return H_uom_name;
    }

    public void setH_uom_name(String h_uom_name) {
        H_uom_name = h_uom_name;
    }

    public String getL_uom_name() {
        return L_uom_name;
    }

    public void setL_uom_name(String l_uom_name) {
        L_uom_name = l_uom_name;
    }

    public byte[] getItem_img() {
        return item_img;
    }
    String reasonId;

    public String getReasonId() {
        return reasonId;
    }

    public void setReasonId(String reasonId) {
        this.reasonId = reasonId;
    }

    public void setItem_img(byte[] item_img) {
        this.item_img = item_img;
    }


    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getIs_promotion() {
        return is_promotion;
    }

    public void setIs_promotion(String is_promotion) {
        this.is_promotion = is_promotion;
    }

    private String is_promotion;

    public String getIs_mus_sell_item() {
        return is_mus_sell_item;
    }

    public void setIs_mus_sell_item(String is_mus_sell_item) {
        this.is_mus_sell_item = is_mus_sell_item;
    }
    public String getStdCasePiece() {
        return stdCasePiece;
    }

    public void setStdCasePiece(String stdCasePiece) {
        this.stdCasePiece = stdCasePiece;
    }

    public String getStdPiecePrice() {
        return stdPiecePrice;
    }

    public void setStdPiecePrice(String stdPiecePrice) {
        this.stdPiecePrice = stdPiecePrice;
    }

    public String getSellingCasePrice() {
        return sellingCasePrice;
    }

    public void setSellingCasePrice(String sellingCasePrice) {
        this.sellingCasePrice = sellingCasePrice;
    }

    public String getSellingPiecePrice() {
        return sellingPiecePrice;
    }

    public void setSellingPiecePrice(String sellingPiecePrice) {
        this.sellingPiecePrice = sellingPiecePrice;
    }

    private String qty;
    private String caseQty;
    private String pieceQty;
    private String reqQty,stdCasePiece,stdPiecePrice,sellingCasePrice,sellingPiecePrice;

    public String getCusId() {
        return cusId;
    }

    public void setCusId(String cusId) {
        this.cusId = cusId;
    }

    private String datetime;
    private String itm_name,prdImage,cusId;

    public String getPrdImage() {
        return prdImage;
    }

    public void setPrdImage(String prdImage) {
        this.prdImage = prdImage;
    }

    private int index;
    private int sortOrder;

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

    private String vatPercent;
    private String isVatEnabled,catId,subCatId;
    private Double discount;

    public Double getVat_amt() {
        return vat_amt;
    }

    public void setVat_amt(Double vat_amt) {
        this.vat_amt = vat_amt;
    }

    private Double vat_amt;

    public String getH_uom_qty() {
        return h_uom_qty;
    }

    public void setH_uom_qty(String h_uom_qty) {
        this.h_uom_qty = h_uom_qty;
    }

    public String getL_uom_qty() {
        return l_uom_qty;
    }

    public void setL_uom_qty(String l_uom_qty) {
        this.l_uom_qty = l_uom_qty;
    }


    public String getH_uom_price() {
        return h_uom_price;
    }

    public void setH_uom_price(String h_uom_price) {
        this.h_uom_price = h_uom_price;
    }

    public String getL_uom_price() {
        return l_uom_price;
    }

    public void setL_uom_price(String l_uom_price) {
        this.l_uom_price = l_uom_price;
    }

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


    public Double getDiscount() {
        return discount;
    }

    public void setDiscount(Double discount) {
        this.discount = discount;
    }

    public String getIsVatEnabled() {
        return isVatEnabled;
    }

    public void setIsVatEnabled(String isVatEnabled) {
        this.isVatEnabled = isVatEnabled;
    }

    public String getVatPercent() {
        return vatPercent;
    }

    public void setVatPercent(String vatPercent) {
        this.vatPercent = vatPercent;
    }

    public String getCat_name() {
        return cat_name;
    }

    public void setCat_name(String cat_name) {
        this.cat_name = cat_name;
    }

    public String getSub_cat_name() {
        return sub_cat_name;
    }

    public void setSub_cat_name(String sub_cat_name) {
        this.sub_cat_name = sub_cat_name;
    }

    public String getOdd_TotalQty() {
        return Odd_TotalQty;
    }

    public void setOdd_TotalQty(String odd_TotalQty) {
        Odd_TotalQty = odd_TotalQty;
    }

    public String getLineTotal() {
        return lineTotal;
    }

    public void setLineTotal(String lineTotal) {
        this.lineTotal = lineTotal;
    }

    public String getUpc() {
        return upc;
    }

    public void setUpc(String upc) {
        this.upc = upc;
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

    public String getCaseQty() {
        return caseQty;
    }

    public void setCaseQty(String caseQty) {
        this.caseQty = caseQty;
    }

    public String getPieceQty() {
        return pieceQty;
    }

    public void setPieceQty(String pieceQty) {
        this.pieceQty = pieceQty;
    }

    public int getpKey() {
        return pKey;
    }

    public void setpKey(int pKey) {
        this.pKey = pKey;
    }

    public String getCld_clr_id() {
        return cld_clr_id;
    }

    public void setCld_clr_id(String cld_clr_id) {
        this.cld_clr_id = cld_clr_id;
    }

    public String getCld_itm_id() {
        return cld_itm_id;
    }

    public void setCld_itm_id(String cld_itm_id) {
        this.cld_itm_id = cld_itm_id;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getQty() {
        return qty;
    }

    public void setQty(String qty) {
        this.qty = qty;
    }

    public String getDatetime() {
        return datetime;
    }

    public void setDatetime(String datetime) {
        this.datetime = datetime;
    }

    public String getItm_name() {
        return itm_name;
    }

    public void setItm_name(String itm_name) {
        this.itm_name = itm_name;
    }
    String prdCode,prdNameArabic,spec;

    public String getSpec() {
        return spec;
    }

    public void setSpec(String spec) {
        this.spec = spec;
    }

    public String getPrdCode() {
        return prdCode;
    }

    public void setPrdCode(String prdCode) {
        this.prdCode = prdCode;
    }

    public String getPrdNameArabic() {
        return prdNameArabic;
    }

    public void setPrdNameArabic(String prdNameArabic) {
        this.prdNameArabic = prdNameArabic;
    }

    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public String getReqQty() {
        return reqQty;
    }

    public void setReqQty(String reqQty) {
        this.reqQty = reqQty;
    }

    public int getSortOrder() {
        return sortOrder;
    }

    public void setSortOrder(int sortOrder) {
        this.sortOrder = sortOrder;
    }

    @Override
    public String toString() {
        return "CollectionReqDetailsDataModel{" +
                "pKey=" + pKey +
                ", cld_clr_id='" + cld_clr_id + '\'' +
                ", cld_itm_id='" + cld_itm_id + '\'' +
                ", price='" + price + '\'' +
                ", casePrice='" + casePrice + '\'' +
                ", piecePrice='" + piecePrice + '\'' +
                ", upc='" + upc + '\'' +
                ", lineTotal='" + lineTotal + '\'' +
                ", Odd_TotalQty='" + Odd_TotalQty + '\'' +
                ", cat_name='" + cat_name + '\'' +
                ", sub_cat_name='" + sub_cat_name + '\'' +
                ", qty='" + qty + '\'' +
                ", caseQty='" + caseQty + '\'' +
                ", pieceQty='" + pieceQty + '\'' +
                ", reqQty='" + reqQty + '\'' +
                ", datetime='" + datetime + '\'' +
                ", itm_name='" + itm_name + '\'' +
                ", index=" + index +
                ", sortOrder=" + sortOrder +
                ", vatPercent='" + vatPercent + '\'' +
                ", isVatEnabled='" + isVatEnabled + '\'' +
                '}';
    }
}
