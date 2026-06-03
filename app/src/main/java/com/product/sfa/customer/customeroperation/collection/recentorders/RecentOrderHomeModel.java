package com.product.sfa.customer.customeroperation.collection.recentorders;

public class RecentOrderHomeModel {
    private String ordNumber;
    private String orderId;
    private int pKey;
    private String cusID;
    private String ordRemarks,orderNumber;
    private String HigherUpc,higherQty,lowerQty,hUomId,lUomId,prd_Image,prd_item_long_desc;
    private String itm_DescArabic,isVatEnabled,H_uom_name,L_uom_name;


    private String is_mus_sell_item;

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

    public String getIs_mus_sell_item() {
        return is_mus_sell_item;
    }

    public void setIs_mus_sell_item(String is_mus_sell_item) {
        this.is_mus_sell_item = is_mus_sell_item;
    }

    private String is_promotion;

    public String getIs_promotion() {
        return is_promotion;
    }

    public void setIs_promotion(String is_promotion) {
        this.is_promotion = is_promotion;
    }

    public String getItm_DescArabic() {
        return itm_DescArabic;
    }

    public void setItm_DescArabic(String itm_DescArabic) {
        this.itm_DescArabic = itm_DescArabic;
    }

    public String getIsVatEnabled() {
        return isVatEnabled;
    }

    public void setIsVatEnabled(String isVatEnabled) {
        this.isVatEnabled = isVatEnabled;
    }

    private String prdcode,h_uom_upc,l_uom_upc;

    public String getPrdcode() {
        return prdcode;
    }

    public void setPrdcode(String prdcode) {
        this.prdcode = prdcode;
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

    public String getPrd_Image() {
        return prd_Image;
    }

    public void setPrd_Image(String prd_Image) {
        this.prd_Image = prd_Image;
    }

    public String getPrd_item_long_desc() {
        return prd_item_long_desc;
    }

    public void setPrd_item_long_desc(String prd_item_long_desc) {
        this.prd_item_long_desc = prd_item_long_desc;
    }

    public String getHigherUpc() {
        return HigherUpc;
    }

    public void setHigherUpc(String higherUpc) {
        HigherUpc = higherUpc;
    }

    public String getHigherQty() {
        return higherQty;
    }

    public void setHigherQty(String higherQty) {
        this.higherQty = higherQty;
    }

    public String getLowerQty() {
        return lowerQty;
    }

    public void setLowerQty(String lowerQty) {
        this.lowerQty = lowerQty;
    }

    public String gethUomId() {
        return hUomId;
    }

    public void sethUomId(String hUomId) {
        this.hUomId = hUomId;
    }

    public String getlUomId() {
        return lUomId;
    }

    public void setlUomId(String lUomId) {
        this.lUomId = lUomId;
    }

    public String getLowerUpc() {
        return LowerUpc;
    }

    public void setLowerUpc(String lowerUpc) {
        LowerUpc = lowerUpc;
    }

    private String LowerUpc;

    public String getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
    }

    public String getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(String orderDate) {
        this.orderDate = orderDate;
    }

    public String getOrderTime() {
        return orderTime;
    }

    public void setOrderTime(String orderTime) {
        this.orderTime = orderTime;
    }

    private String typee,orderDate,orderTime;

    public String getTypee() {
        return typee;
    }

    public void setTypee(String typee) {
        this.typee = typee;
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

    private String transactionID,Stockquantity,IsVat,catID,subCatId;

    public String getIsVat() {
        return IsVat;
    }

    public void setIsVat(String isVat) {
        IsVat = isVat;
    }

    public String getStockquantity() {
        return Stockquantity;
    }

    public void setStockquantity(String stockquantity) {
        Stockquantity = stockquantity;
    }

    public String getTransactionID() {
        return transactionID;
    }

    public void setTransactionID(String transactionID) {
        this.transactionID = transactionID;
    }

    public String getOrdRemarks() {
        return ordRemarks;
    }

    public void setOrdRemarks(String ordRemarks) {
        this.ordRemarks = ordRemarks;
    }
    public String getOrdNumber() {
        return ordNumber;
    }

    public void setOrdNumber(String ordNumber) {
        this.ordNumber = ordNumber;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    private String cld_clr_id;
    private String cld_itm_id;
    private String price;
    private String casePrice;
    private String piecePrice;
    private String upc;
    private String lineTotal;
    private String Odd_TotalQty;
    private String cat_name,sub_cat_name,vatPercent,prdArabicName,rcs_EnableFrequentlyBoughtItems;

    public String getRcs_EnableFrequentlyBoughtItems() {
        return rcs_EnableFrequentlyBoughtItems;
    }

    public void setRcs_EnableFrequentlyBoughtItems(String rcs_EnableFrequentlyBoughtItems) {
        this.rcs_EnableFrequentlyBoughtItems = rcs_EnableFrequentlyBoughtItems;
    }

    public String getPrdArabicName() {
        return prdArabicName;
    }

    public void setPrdArabicName(String prdArabicName) {
        this.prdArabicName = prdArabicName;
    }

    public String getVatPercent() {
        return vatPercent;
    }

    public void setVatPercent(String vatPercent) {
        this.vatPercent = vatPercent;
    }

    private String qty;
    private String caseQty;
    private String pieceQty;
    private String reqQty;
    private String datetime;
    private String itm_name;
    private int index;
    private int sortOrder;

    public String getReqQty() {
        return reqQty;
    }

    public void setReqQty(String reqQty) {
        this.reqQty = reqQty;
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

    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public int getSortOrder() {
        return sortOrder;
    }

    public void setSortOrder(int sortOrder) {
        this.sortOrder = sortOrder;
    }

    public String getQty() {
        return qty;
    }

    public void setQty(String qty) {
        this.qty = qty;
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

    public String getUpc() {
        return upc;
    }

    public void setUpc(String upc) {
        this.upc = upc;
    }

    public String getLineTotal() {
        return lineTotal;
    }

    public void setLineTotal(String lineTotal) {
        this.lineTotal = lineTotal;
    }

    public String getOdd_TotalQty() {
        return Odd_TotalQty;
    }

    public void setOdd_TotalQty(String odd_TotalQty) {
        Odd_TotalQty = odd_TotalQty;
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

    public int getpKey() {
        return pKey;
    }

    public void setpKey(int pKey) {
        this.pKey = pKey;
    }

    public String getCusID() {
        return cusID;
    }

    public void setCusID(String cusID) {
        this.cusID = cusID;
    }

    public String getWeighingItem() {
        return WeighingItem;
    }

    public void setWeighingItem(String weighingItem) {
        WeighingItem = weighingItem;
    }

    String WeighingItem;

}
