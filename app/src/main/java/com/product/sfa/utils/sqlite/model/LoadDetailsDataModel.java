package com.product.sfa.utils.sqlite.model;

public class LoadDetailsDataModel {
    private int pKey;
    private String load_header_id;
    private String load_id;
    private String item_id;
    private String sys_hi_qty;
    private String sys_lo_qty;
    private String sys_hi_uom;
    private String sys_lo_uom;
    private String adj_hi_qty;
    private String adj_lo_qty;
    private String adj_hi_uom;
    private String adj_lo_uom;
    private String loadin_hi_qty;
    private String loadin_lo_qty;
    private String loadin_hi_uom;
    private String loadin_lo_uom;
    private String loadin_total_qty;
    private String open_hi_qty;
    private String open_lo_qty;
    private String open_hi_uom;
    private String open_lo_uom;
    private String open_qty;
    private String fresh_hi_qty;
    private String fresh_lo_qty;
    private String fresh_hi_uom;
    private String fresh_lo_uom;
    private String fresh_qty;
    private String itemName;
    private String catId;
    private String subCatId,transType,discPercent,WeighingItem,PromoFlag;

    public String getPromoFlag() {
        return PromoFlag;
    }

    public void setPromoFlag(String promoFlag) {
        PromoFlag = promoFlag;
    }

    public String getWeighingItem() {
        return WeighingItem;
    }

    public void setWeighingItem(String weighingItem) {
        WeighingItem = weighingItem;
    }

    private String arabicItemName;
    private String type;

    private String quantity;

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    private String upc;

    public String getTransType() {
        return transType;
    }

    public void setTransType(String transType) {
        this.transType = transType;
    }

    public String getDiscPercent() {
        return discPercent;
    }

    public void setDiscPercent(String discPercent) {
        this.discPercent = discPercent;
    }

    private String lid_id;
    String id,index;
    private String HigherPrice,LowerPrice,CatId,SubCatId,Spec,DsdId,EnableOrderHold,EnableReturnHold,EnableDeliveryHold,
    Prd_Name,Prd_NameArabic,Prd_Code,VatPercent,BaseUom;
    private int SortOrder;

    public int getSortOrder() {
        return SortOrder;
    }

    public void setSortOrder(int sortOrder) {
        SortOrder = sortOrder;
    }

    public String getId() {
        return id;
    }

    public String getHigherPrice() {
        return HigherPrice;
    }

    public void setHigherPrice(String higherPrice) {
        HigherPrice = higherPrice;
    }

    public String getLowerPrice() {
        return LowerPrice;
    }

    public void setLowerPrice(String lowerPrice) {
        LowerPrice = lowerPrice;
    }

    public String getSpec() {
        return Spec;
    }

    public void setSpec(String spec) {
        Spec = spec;
    }

    public String getDsdId() {
        return DsdId;
    }

    public void setDsdId(String dsdId) {
        DsdId = dsdId;
    }

    public String getEnableOrderHold() {
        return EnableOrderHold;
    }

    public void setEnableOrderHold(String enableOrderHold) {
        EnableOrderHold = enableOrderHold;
    }

    public String getEnableReturnHold() {
        return EnableReturnHold;
    }

    public void setEnableReturnHold(String enableReturnHold) {
        EnableReturnHold = enableReturnHold;
    }

    public String getEnableDeliveryHold() {
        return EnableDeliveryHold;
    }

    public void setEnableDeliveryHold(String enableDeliveryHold) {
        EnableDeliveryHold = enableDeliveryHold;
    }

    public String getPrd_Name() {
        return Prd_Name;
    }

    public void setPrd_Name(String prd_Name) {
        Prd_Name = prd_Name;
    }

    public String getPrd_NameArabic() {
        return Prd_NameArabic;
    }

    public void setPrd_NameArabic(String prd_NameArabic) {
        Prd_NameArabic = prd_NameArabic;
    }

    public String getPrd_Code() {
        return Prd_Code;
    }

    public void setPrd_Code(String prd_Code) {
        Prd_Code = prd_Code;
    }

    public String getVatPercent() {
        return VatPercent;
    }

    public void setVatPercent(String vatPercent) {
        VatPercent = vatPercent;
    }

    public String getBaseUom() {
        return BaseUom;
    }

    public void setBaseUom(String baseUom) {
        BaseUom = baseUom;
    }



    public void setId(String id) {
        this.id = id;
    }

    public String getIndex() {
        return index;
    }

    public void setIndex(String index) {
        this.index = index;
    }

    public String getExcessQty() {
        return ExcessQty;
    }

    public void setExcessQty(String excessQty) {
        ExcessQty = excessQty;
    }

    private String ExcessQty;

    public int getpKey() {
        return pKey;
    }

    public void setpKey(int pKey) {
        this.pKey = pKey;
    }

    public String getLoad_header_id() {
        return load_header_id;
    }

    public void setLoad_header_id(String load_header_id) {
        this.load_header_id = load_header_id;
    }

    public String getLoad_id() {
        return load_id;
    }

    public void setLoad_id(String load_id) {
        this.load_id = load_id;
    }

    public String getItem_id() {
        return item_id;
    }

    public void setItem_id(String item_id) {
        this.item_id = item_id;
    }

    public String getSys_hi_qty() {
        return sys_hi_qty;
    }

    public void setSys_hi_qty(String sys_hi_qty) {
        this.sys_hi_qty = sys_hi_qty;
    }

    public String getSys_lo_qty() {
        return sys_lo_qty;
    }

    public void setSys_lo_qty(String sys_lo_qty) {
        this.sys_lo_qty = sys_lo_qty;
    }

    public String getSys_hi_uom() {
        return sys_hi_uom;
    }

    public void setSys_hi_uom(String sys_hi_uom) {
        this.sys_hi_uom = sys_hi_uom;
    }

    public String getSys_lo_uom() {
        return sys_lo_uom;
    }

    public void setSys_lo_uom(String sys_lo_uom) {
        this.sys_lo_uom = sys_lo_uom;
    }

    public String getAdj_hi_qty() {
        return adj_hi_qty;
    }

    public void setAdj_hi_qty(String adj_hi_qty) {
        this.adj_hi_qty = adj_hi_qty;
    }

    public String getAdj_lo_qty() {
        return adj_lo_qty;
    }

    public void setAdj_lo_qty(String adj_lo_qty) {
        this.adj_lo_qty = adj_lo_qty;
    }

    public String getAdj_hi_uom() {
        return adj_hi_uom;
    }

    public void setAdj_hi_uom(String adj_hi_uom) {
        this.adj_hi_uom = adj_hi_uom;
    }

    public String getAdj_lo_uom() {
        return adj_lo_uom;
    }

    public void setAdj_lo_uom(String adj_lo_uom) {
        this.adj_lo_uom = adj_lo_uom;
    }

    public String getLoadin_hi_qty() {
        return loadin_hi_qty;
    }

    public void setLoadin_hi_qty(String loadin_hi_qty) {
        this.loadin_hi_qty = loadin_hi_qty;
    }

    public String getLoadin_lo_qty() {
        return loadin_lo_qty;
    }

    public void setLoadin_lo_qty(String loadin_lo_qty) {
        this.loadin_lo_qty = loadin_lo_qty;
    }

    public String getLoadin_hi_uom() {
        return loadin_hi_uom;
    }

    public void setLoadin_hi_uom(String loadin_hi_uom) {
        this.loadin_hi_uom = loadin_hi_uom;
    }

    public String getLoadin_lo_uom() {
        return loadin_lo_uom;
    }

    public void setLoadin_lo_uom(String loadin_lo_uom) {
        this.loadin_lo_uom = loadin_lo_uom;
    }

    public String getLoadin_total_qty() {
        return loadin_total_qty;
    }

    public void setLoadin_total_qty(String loadin_total_qty) {
        this.loadin_total_qty = loadin_total_qty;
    }

    public String getOpen_hi_qty() {
        return open_hi_qty;
    }

    public void setOpen_hi_qty(String open_hi_qty) {
        this.open_hi_qty = open_hi_qty;
    }

    public String getOpen_lo_qty() {
        return open_lo_qty;
    }

    public void setOpen_lo_qty(String open_lo_qty) {
        this.open_lo_qty = open_lo_qty;
    }

    public String getOpen_hi_uom() {
        return open_hi_uom;
    }

    public void setOpen_hi_uom(String open_hi_uom) {
        this.open_hi_uom = open_hi_uom;
    }

    public String getOpen_lo_uom() {
        return open_lo_uom;
    }

    public void setOpen_lo_uom(String open_lo_uom) {
        this.open_lo_uom = open_lo_uom;
    }

    public String getOpen_qty() {
        return open_qty;
    }

    public void setOpen_qty(String open_qty) {
        this.open_qty = open_qty;
    }

    public String getFresh_hi_qty() {
        return fresh_hi_qty;
    }

    public void setFresh_hi_qty(String fresh_hi_qty) {
        this.fresh_hi_qty = fresh_hi_qty;
    }

    public String getFresh_lo_qty() {
        return fresh_lo_qty;
    }

    public void setFresh_lo_qty(String fresh_lo_qty) {
        this.fresh_lo_qty = fresh_lo_qty;
    }

    public String getFresh_hi_uom() {
        return fresh_hi_uom;
    }

    public void setFresh_hi_uom(String fresh_hi_uom) {
        this.fresh_hi_uom = fresh_hi_uom;
    }

    public String getFresh_lo_uom() {
        return fresh_lo_uom;
    }

    public void setFresh_lo_uom(String fresh_lo_uom) {
        this.fresh_lo_uom = fresh_lo_uom;
    }

    public String getFresh_qty() {
        return fresh_qty;
    }

    public void setFresh_qty(String fresh_qty) {
        this.fresh_qty = fresh_qty;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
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

    public String getArabicItemName() {
        return arabicItemName;
    }

    public void setArabicItemName(String arabicItemName) {
        this.arabicItemName = arabicItemName;
    }

    public String getUpc() {
        return upc;
    }

    public void setUpc(String upc) {
        this.upc = upc;
    }

    public String getLid_id() {
        return lid_id;
    }

    public void setLid_id(String lid_id) {
        this.lid_id = lid_id;
    }
}
