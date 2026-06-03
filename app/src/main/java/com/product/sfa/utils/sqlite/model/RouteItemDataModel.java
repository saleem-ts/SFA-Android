package com.product.sfa.utils.sqlite.model;

public class RouteItemDataModel {

    private int pKey;
    public String prd_ID;


    private String weighingItem,BaseUom,StockQty;

    public String getBaseUom() {
        return BaseUom;
    }

    public void setBaseUom(String baseUom) {
        BaseUom = baseUom;
    }

    public String getStockQty() {
        return StockQty;
    }

    public void setStockQty(String stockQty) {
        StockQty = stockQty;
    }

    private String prd_Name;
    private String prd_upc;
    private String h_uom_Qty;
    private String l_uom_Qty;
    private String h_uom_upc;
    private String l_uom_upc;
    private String h_uom_id,h_uom_name,l_uom_name,h_name,l_name,H_van_stock,L_van_stock,h_van_uom_name,l_van_uom_name,h_van_Upc,l_van_Upc;
    String spec,l_van_upc,h_van_upc;

    public String getWeighingItem() {
        return weighingItem;
    }

    public void setWeighingItem(String weighingItem) {
        this.weighingItem = weighingItem;
    }

    public String getH_name() {
        return h_name;
    }

    public void setH_name(String h_name) {
        this.h_name = h_name;
    }

    public String getL_name() {
        return l_name;
    }

    public void setL_name(String l_name) {
        this.l_name = l_name;
    }

    int Index;

    public String getH_van_uom_name() {
        return h_van_uom_name;
    }

    public void setH_van_uom_name(String h_van_uom_name) {
        this.h_van_uom_name = h_van_uom_name;
    }

    public String getL_van_uom_name() {
        return l_van_uom_name;
    }

    public void setL_van_uom_name(String l_van_uom_name) {
        this.l_van_uom_name = l_van_uom_name;
    }

    public String getL_van_upc() {
        return l_van_upc;
    }

    public void setL_van_upc(String l_van_upc) {
        this.l_van_upc = l_van_upc;
    }

    public String getH_van_upc() {
        return h_van_upc;
    }

    public void setH_van_upc(String h_van_upc) {
        this.h_van_upc = h_van_upc;
    }

    byte[] item_img;

    public byte[] getItem_img() {
        return item_img;
    }

    public String getH_van_Upc() {
        return h_van_Upc;
    }

    public void setH_van_Upc(String h_van_Upc) {
        this.h_van_Upc = h_van_Upc;
    }

    public String getL_van_Upc() {
        return l_van_Upc;
    }

    public void setL_van_Upc(String l_van_Upc) {
        this.l_van_Upc = l_van_Upc;
    }

    public String getH_van_stock() {
        return H_van_stock;
    }

    public void setH_van_stock(String h_van_stock) {
        H_van_stock = h_van_stock;
    }

    public String getL_van_stock() {
        return L_van_stock;
    }

    public void setL_van_stock(String l_van_stock) {
        L_van_stock = l_van_stock;
    }

    String reasonId,h_pru_uom_id,l_pru_uom_id;

    public String getH_pru_uom_id() {
        return h_pru_uom_id;
    }

    public void setH_pru_uom_id(String h_pru_uom_id) {
        this.h_pru_uom_id = h_pru_uom_id;
    }

    public String getL_pru_uom_id() {
        return l_pru_uom_id;
    }

    public void setL_pru_uom_id(String l_pru_uom_id) {
        this.l_pru_uom_id = l_pru_uom_id;
    }

    public String getReasonId() {
        return reasonId;
    }

    public void setReasonId(String reasonId) {
        this.reasonId = reasonId;
    }

    public void setItem_img(byte[] item_img) {
        this.item_img = item_img;
    }

    public int getIndex() {
        return Index;
    }

    public void setIndex(int index) {
        Index = index;
    }

    public String getH_uom_name() {
        return h_uom_name;
    }

    public void setH_uom_name(String h_uom_name) {
        this.h_uom_name = h_uom_name;
    }

    public String getL_uom_name() {
        return l_uom_name;
    }

    public void setL_uom_name(String l_uom_name) {
        this.l_uom_name = l_uom_name;
    }

    public String getIsChargable() {
        return isChargable;
    }

    public void setIsChargable(String isChargable) {
        this.isChargable = isChargable;
    }

    private String l_uom_id,isChargable;
    private String is_mus_sell_item;
    private String is_promotion;

    public String getIs_promotion() {
        return is_promotion;
    }

    public void setIs_promotion(String is_promotion) {
        this.is_promotion = is_promotion;
    }

    public String getIs_mus_sell_item() {
        return is_mus_sell_item;
    }

    public void setIs_mus_sell_item(String is_mus_sell_item) {
        this.is_mus_sell_item = is_mus_sell_item;
    }

    private int sortorder;

    public int getSortorder() {
        return sortorder;
    }

    public void setSortorder(int sortorder) {
        this.sortorder = sortorder;
    }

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

    private String prd_cat_id;

    public String getH_prh_id() {
        return h_prh_id;
    }

    public void setH_prh_id(String h_prh_id) {
        this.h_prh_id = h_prh_id;
    }

    public String getL_prh_id() {
        return l_prh_id;
    }

    public void setL_prh_id(String l_prh_id) {
        this.l_prh_id = l_prh_id;
    }

    private String h_prh_id;

    public String getOos_item() {
        return oos_item;
    }

    public void setOos_item(String oos_item) {
        this.oos_item = oos_item;
    }

    private String oos_item;
    private String l_prh_id;
    private String prd_sct_id;
    private String prd_brd_id;
    private String prd_code,Rcs_cus_ID,Itm_upc,CasePrice,PiecePrice,VatPerc,Stockquantity,Prd_id,IsVat,Itm_name,CatID,SubCatID;
    private String prd_nameArabic;
    private String enableOrderHold;
    private String prd_Image;
    private String prd_item_long_desc,rcs_EnableFrequentlyBoughtItems;

    public String getRcs_EnableFrequentlyBoughtItems() {
        return rcs_EnableFrequentlyBoughtItems;
    }

    public void setRcs_EnableFrequentlyBoughtItems(String rcs_EnableFrequentlyBoughtItems) {
        this.rcs_EnableFrequentlyBoughtItems = rcs_EnableFrequentlyBoughtItems;
    }

    public String getSpec() {
        return spec;
    }

    public void setSpec(String spec) {
        this.spec = spec;
    }

    public String getPrd_nameArabicdesc() {
        return prd_nameArabicdesc;
    }

    public void setPrd_nameArabicdesc(String prd_nameArabicdesc) {
        this.prd_nameArabicdesc = prd_nameArabicdesc;
    }

    private String prd_nameArabicdesc;

    public String getPrd_item_long_desc() {
        return prd_item_long_desc;
    }

    public void setPrd_item_long_desc(String prd_item_long_desc) {
        this.prd_item_long_desc = prd_item_long_desc;
    }

    public String getPrd_Image() {
        return prd_Image;
    }

    public void setPrd_Image(String prd_Image) {
        this.prd_Image = prd_Image;
    }

    public String getEnableOrderHold() {
        return enableOrderHold;
    }

    public void setEnableOrderHold(String enableOrderHold) {
        this.enableOrderHold = enableOrderHold;
    }

    public String getPrd_nameArabic() {
        return prd_nameArabic;
    }

    public void setPrd_nameArabic(String prd_nameArabic) {
        this.prd_nameArabic = prd_nameArabic;
    }

    public int getpKey() {
        return pKey;
    }

    public void setpKey(int pKey) {
        this.pKey = pKey;
    }

    public String getRcs_cus_ID() {
        return Rcs_cus_ID;
    }

    public void setRcs_cus_ID(String rcs_cus_ID) {
        Rcs_cus_ID = rcs_cus_ID;
    }

    public String getItm_upc() {
        return Itm_upc;
    }

    public void setItm_upc(String itm_upc) {
        Itm_upc = itm_upc;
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

    public String getVatPerc() {
        return VatPerc;
    }

    public void setVatPerc(String vatPerc) {
        VatPerc = vatPerc;
    }

    public String getStockquantity() {
        return Stockquantity;
    }

    public void setStockquantity(String stockquantity) {
        Stockquantity = stockquantity;
    }

    public String getPrd_id() {
        return Prd_id;
    }

    public void setPrd_id(String prd_id) {
        Prd_id = prd_id;
    }

    public String getIsVat() {
        return IsVat;
    }

    public void setIsVat(String isVat) {
        IsVat = isVat;
    }

    public String getItm_name() {
        return Itm_name;
    }

    public void setItm_name(String itm_name) {
        Itm_name = itm_name;
    }

    public String getCatID() {
        return CatID;
    }

    public void setCatID(String catID) {
        CatID = catID;
    }

    public String getSubCatID() {
        return SubCatID;
    }

    public void setSubCatID(String subCatID) {
        SubCatID = subCatID;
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

    public String getPrd_code() {
        return prd_code;
    }

    public void setPrd_code(String prd_code) {
        this.prd_code = prd_code;
    }
    
}
