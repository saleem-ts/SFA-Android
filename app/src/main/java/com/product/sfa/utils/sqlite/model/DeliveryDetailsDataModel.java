package com.product.sfa.utils.sqlite.model;

public class DeliveryDetailsDataModel {
    private int pKey;
    private int index;

    private String item_id;
    private String head_id;
    private String transaction_id;
    private String dsd_FinalQty;
    private String dsd_PcFinalQty;
    private String dsd_ID ;
    private String dsp_ID  ;
    private String reqQty;
    private String collected;
    private String prevDelivered;
    private String price;
    private String caseprice;
    private String pieceprice;
    private String itm_name;
    private String lo_qty;
    private String adj_qty;
    private String final_qty;
    private String lo_qty_Piece;
    private String adj_qty_Piece;
    private String final_qty_Piece;
    private String item_upc;
    private String lineTotal;
    private String is_partially_delivered,PromoFlag;

    public String getPromoFlag() {
        return PromoFlag;
    }

    public void setPromoFlag(String promoFlag) {
        PromoFlag = promoFlag;
    }

    private String cat_id;

    public String getWeighingItem() {
        return weighingItem;
    }

    public void setWeighingItem(String weighingItem) {
        this.weighingItem = weighingItem;
    }

    private String sub_id,discPercent,weighingItem;
    //LMD


    public String getItemCode() {
        return ItemCode;
    }

    public void setItemCode(String itemCode) {
        ItemCode = itemCode;
    }

    private String ItemCode;

    private String AdjHUOM;
    private String AdjHQty;
    private String AdjLUOM;

    public String getAdjHUOM() {
        return AdjHUOM;
    }

    public void setAdjHUOM(String adjHUOM) {
        AdjHUOM = adjHUOM;
    }

    public String getAdjHQty() {
        return AdjHQty;
    }

    public void setAdjHQty(String adjHQty) {
        AdjHQty = adjHQty;
    }

    public String getAdjLUOM() {
        return AdjLUOM;
    }

    public void setAdjLUOM(String adjLUOM) {
        AdjLUOM = adjLUOM;
    }

    public String getAdjLQty() {
        return AdjLQty;
    }

    public void setAdjLQty(String adjLQty) {
        AdjLQty = adjLQty;
    }

    public String getFinalHUOM() {
        return finalHUOM;
    }

    public void setFinalHUOM(String finalHUOM) {
        this.finalHUOM = finalHUOM;
    }

    public String getFinalHQty() {
        return finalHQty;
    }

    public void setFinalHQty(String finalHQty) {
        this.finalHQty = finalHQty;
    }

    public String getFinalLUOM() {
        return finalLUOM;
    }

    public void setFinalLUOM(String finalLUOM) {
        this.finalLUOM = finalLUOM;
    }

    public String getFinalLQty() {
        return finalLQty;
    }

    public void setFinalLQty(String finalLQty) {
        this.finalLQty = finalLQty;
    }

    public String getDsd_TotalQty() {
        return dsd_TotalQty;
    }

    public void setDsd_TotalQty(String dsd_TotalQty) {
        this.dsd_TotalQty = dsd_TotalQty;
    }

    private String AdjLQty;
    private String finalHUOM;
    private String finalHQty;
    private String finalLUOM;
    private String finalLQty;
    private String dsd_TotalQty;
    private String HUOM;
    private String EnableOrderHold;
    private String prd_BaseUOM;

    public String getPrd_BaseUOM() {
        return prd_BaseUOM;
    }

    public void setPrd_BaseUOM(String prd_BaseUOM) {
        this.prd_BaseUOM = prd_BaseUOM;
    }

    public String getDsd_rsn_ID() {
        return dsd_rsn_ID;
    }

    public void setDsd_rsn_ID(String dsd_rsn_ID) {
        this.dsd_rsn_ID = dsd_rsn_ID;
    }

    private String dsd_rsn_ID;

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

    private String EnableReturnHold;
    private String EnableDeliveryHold;

    public String getDsd_dsp_ID() {
        return dsd_dsp_ID;
    }

    public void setDsd_dsp_ID(String dsd_dsp_ID) {
        this.dsd_dsp_ID = dsd_dsp_ID;
    }

    private String dsd_dsp_ID;

    public String getHUOM() {
        return HUOM;
    }

    public void setHUOM(String HUOM) {
        this.HUOM = HUOM;
    }

    public String getHQty() {
        return HQty;
    }

    public void setHQty(String HQty) {
        this.HQty = HQty;
    }

    public String getLUOM() {
        return LUOM;
    }

    public void setLUOM(String LUOM) {
        this.LUOM = LUOM;
    }

    public String getLQty() {
        return LQty;
    }

    public void setLQty(String LQty) {
        this.LQty = LQty;
    }

    private String HQty;
    private String LUOM;
    private String LQty;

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

    public String getTrans_type() {
        return Trans_type;
    }

    public String getDiscPercent() {
        return discPercent;
    }

    public void setDiscPercent(String discPercent) {
        this.discPercent = discPercent;
    }

    public void setTrans_type(String trans_type) {
        Trans_type = trans_type;
    }


    private String Trans_type;

    public String getVat_percentage() {
        return Vat_percentage;
    }

    public void setVat_percentage(String vat_percentage) {
        Vat_percentage = vat_percentage;
    }


    private String Vat_percentage;

    public String getSpec() {
        return spec;
    }

    public void setSpec(String spec) {
        this.spec = spec;
    }

    private String spec;

    public String getFinalHuom() {
        return finalHuom;
    }

    public void setFinalHuom(String finalHuom) {
        this.finalHuom = finalHuom;
    }

    public String getFinalLuom() {
        return finalLuom;
    }

    public void setFinalLuom(String finalLuom) {
        this.finalLuom = finalLuom;
    }


    private String finalHuom,finalLuom;



    private int sortOrder;


    ////////////////

    public String getCat_id() {
        return cat_id;
    }

    public void setCat_id(String cat_id) {
        this.cat_id = cat_id;
    }

    public String getSub_id() {
        return sub_id;
    }

    public void setSub_id(String sub_id) {
        this.sub_id = sub_id;
    }

    public String getDsd_PcFinalQty() {
        return dsd_PcFinalQty;
    }

    public void setDsd_PcFinalQty(String dsd_PcFinalQty) {
        this.dsd_PcFinalQty = dsd_PcFinalQty;
    }

    public String getIs_partially_delivered() {
        return is_partially_delivered;
    }

    public void setIs_partially_delivered(String is_partially_delivered) {
        this.is_partially_delivered = is_partially_delivered;
    }



    public String getHead_id() {
        return head_id;
    }

    public void setHead_id(String head_id) {
        this.head_id = head_id;
    }

    public String getTransaction_id() {
        return transaction_id;
    }

    public void setTransaction_id(String transaction_id) {
        this.transaction_id = transaction_id;
    }

    public int getpKey() {
        return pKey;
    }

    public void setpKey(int pKey) {
        this.pKey = pKey;
    }

    public String getItem_id() {
        return item_id;
    }

    public void setItem_id(String item_id) {
        this.item_id = item_id;
    }

    public String getDsd_FinalQty() {
        return dsd_FinalQty;
    }

    public void setDsd_FinalQty(String dsd_FinalQty) {
        this.dsd_FinalQty = dsd_FinalQty;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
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

    public String getReqQty() {
        return reqQty;
    }

    public void setReqQty(String reqQty) {
        this.reqQty = reqQty;
    }

    public String getDsd_ID() {
        return dsd_ID;
    }

    public void setDsd_ID(String dsd_ID) {
        this.dsd_ID = dsd_ID;
    }

    public String getDsp_ID() {
        return dsp_ID;
    }

    public void setDsp_ID(String dsp_ID) {
        this.dsp_ID = dsp_ID;
    }

    public String getCollected() {
        return collected;
    }

    public void setCollected(String collected) {
        this.collected = collected;
    }

    public String getPrevDelivered() {
        return prevDelivered;
    }

    public void setPrevDelivered(String prevDelivered) {
        this.prevDelivered = prevDelivered;
    }

    public String getLo_qty() {
        return lo_qty;
    }

    public void setLo_qty(String lo_qty) {
        this.lo_qty = lo_qty;
    }

    public String getAdj_qty() {
        return adj_qty;
    }

    public void setAdj_qty(String adj_qty) {
        this.adj_qty = adj_qty;
    }

    public String getFinal_qty() {
        return final_qty;
    }

    public void setFinal_qty(String final_qty) {
        this.final_qty = final_qty;
    }

    public String getLo_qty_Piece() {
        return lo_qty_Piece;
    }

    public void setLo_qty_Piece(String lo_qty_Piece) {
        this.lo_qty_Piece = lo_qty_Piece;
    }

    public String getAdj_qty_Piece() {
        return adj_qty_Piece;
    }

    public void setAdj_qty_Piece(String adj_qty_Piece) {
        this.adj_qty_Piece = adj_qty_Piece;
    }

    public String getFinal_qty_Piece() {
        return final_qty_Piece;
    }

    public void setFinal_qty_Piece(String final_qty_Piece) {
        this.final_qty_Piece = final_qty_Piece;
    }


    public int getSortOrder() {
        return sortOrder;
    }

    public void setSortOrder(int sortOrder) {
        this.sortOrder = sortOrder;
    }

    public String getCaseprice() {
        return caseprice;
    }

    public void setCaseprice(String caseprice) {
        this.caseprice = caseprice;
    }

    public String getPieceprice() {
        return pieceprice;
    }

    public void setPieceprice(String pieceprice) {
        this.pieceprice = pieceprice;
    }

    public String getItem_upc() {
        return item_upc;
    }

    public void setItem_upc(String item_upc) {
        this.item_upc = item_upc;
    }

    public String getLineTotal() {
        return lineTotal;
    }

    public void setLineTotal(String lineTotal) {
        this.lineTotal = lineTotal;
    }



}
