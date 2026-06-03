package com.product.sfa.inventory.vanstock.goodstock;

public class VanGoodStockArrayList {
    String item_id,ItemType;

    public String getItemType() {
        return ItemType;
    }

    public void setItemType(String itemType) {
        ItemType = itemType;
    }

    String HuomQty,LuomQty,Huomupc,Luomupc,Huomid,Luomid,Huomname,Luomname,Totalpcs;
    String TotalLoadinQty;
    String TotalGrQty;
    String TotalSlQty;
    String TotalOffloadQty;
    String TotalAdjQty;

    public String getWeighingItem() {
        return weighingItem;
    }

    public void setWeighingItem(String weighingItem) {
        this.weighingItem = weighingItem;
    }

    String TotalEndStkQty;
    String excessQty,Approval_status,weighingItem;

    public String getSpec() {
        return Spec;
    }

    public void setSpec(String spec) {
        Spec = spec;
    }

    String Spec;


    public String getApproval_status() {
        return Approval_status;
    }

    public void setApproval_status(String approval_status) {
        Approval_status = approval_status;
    }

    public String getInvExcess() {
        return invExcess;
    }

    public void setInvExcess(String invExcess) {
        this.invExcess = invExcess;
    }

    public String getInvShort() {
        return invShort;
    }

    public void setInvShort(String invShort) {
        this.invShort = invShort;
    }

    String invExcess;
    String invShort;

    private String tr_in_qty,tr_out_qty;

    public String getTr_in_qty() {
        return tr_in_qty;
    }

    public void setTr_in_qty(String tr_in_qty) {
        this.tr_in_qty = tr_in_qty;
    }

    public String getTr_out_qty() {
        return tr_out_qty;
    }

    public void setTr_out_qty(String tr_out_qty) {
        this.tr_out_qty = tr_out_qty;
    }

    public String getExcessQty() {
        return excessQty;
    }

    public void setExcessQty(String excessQty) {
        this.excessQty = excessQty;
    }

    public String getTotalLoadinQty() {
        return TotalLoadinQty;
    }

    public void setTotalLoadinQty(String totalLoadinQty) {
        TotalLoadinQty = totalLoadinQty;
    }

    public String getTotalGrQty() {
        return TotalGrQty;
    }

    public void setTotalGrQty(String totalGrQty) {
        TotalGrQty = totalGrQty;
    }

    public String getTotalSlQty() {
        return TotalSlQty;
    }

    public void setTotalSlQty(String totalSlQty) {
        TotalSlQty = totalSlQty;
    }

    public String getTotalOffloadQty() {
        return TotalOffloadQty;
    }

    public void setTotalOffloadQty(String totalOffloadQty) {
        TotalOffloadQty = totalOffloadQty;
    }

    public String getTotalAdjQty() {
        return TotalAdjQty;
    }

    public void setTotalAdjQty(String totalAdjQty) {
        TotalAdjQty = totalAdjQty;
    }

    public String getTotalEndStkQty() {
        return TotalEndStkQty;
    }

    public void setTotalEndStkQty(String totalEndStkQty) {
        TotalEndStkQty = totalEndStkQty;
    }

    String curntStkUomL;
    String curntStkUomH;
    String balVanUomH;
    String balVanUomL;
    String OffloadUomL;
    String OffloadUomH;
    String curntStkQtyL;
    String curntStkQtyH;
    String OffloadLQty;
    String OffloadHQty;
    String balVanHQty;
    String balVanLQty;
    String itemName;
    String enableorderhold,enablesaleshold,enablereturnhold;

    public String getEnableorderhold() {
        return enableorderhold;
    }

    public void setEnableorderhold(String enableorderhold) {
        this.enableorderhold = enableorderhold;
    }

    public String getEnablesaleshold() {
        return enablesaleshold;
    }

    public void setEnablesaleshold(String enablesaleshold) {
        this.enablesaleshold = enablesaleshold;
    }

    public String getEnablereturnhold() {
        return enablereturnhold;
    }

    public void setEnablereturnhold(String enablereturnhold) {
        this.enablereturnhold = enablereturnhold;
    }

    String ItemCode;
    String arabicItemName;
    String totalQty;
    String index;

    public String getTotalpcs() {
        return Totalpcs;
    }

    public void setTotalpcs(String totalpcs) {
        Totalpcs = totalpcs;
    }

    public String getHuomname() {
        return Huomname;
    }

    public void setHuomname(String huomname) {
        Huomname = huomname;
    }

    public String getLuomname() {
        return Luomname;
    }

    public void setLuomname(String luomname) {
        Luomname = luomname;
    }

    public String getHuomQty() {
        return HuomQty;
    }

    public void setHuomQty(String huomQty) {
        HuomQty = huomQty;
    }

    public String getLuomQty() {
        return LuomQty;
    }

    public void setLuomQty(String luomQty) {
        LuomQty = luomQty;
    }

    public String getHuomupc() {
        return Huomupc;
    }

    public void setHuomupc(String huomupc) {
        Huomupc = huomupc;
    }

    public String getLuomupc() {
        return Luomupc;
    }

    public void setLuomupc(String luomupc) {
        Luomupc = luomupc;
    }

    public String getHuomid() {
        return Huomid;
    }

    public void setHuomid(String huomid) {
        Huomid = huomid;
    }

    public String getLuomid() {
        return Luomid;
    }

    public void setLuomid(String luomid) {
        Luomid = luomid;
    }

    public String getIndex() {
        return index;
    }

    public void setIndex(String index) {
        this.index = index;
    }

    public String getTotalQty() {
        return totalQty;
    }

    public void setTotalQty(String totalQty) {
        this.totalQty = totalQty;
    }

    String productId;

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getCurntStkUomL() {
        return curntStkUomL;
    }

    public void setCurntStkUomL(String curntStkUomL) {
        this.curntStkUomL = curntStkUomL;
    }

    public String getCurntStkUomH() {
        return curntStkUomH;
    }

    public void setCurntStkUomH(String curntStkUomH) {
        this.curntStkUomH = curntStkUomH;
    }

    public String getBalVanUomH() {
        return balVanUomH;
    }

    public void setBalVanUomH(String balVanUomH) {
        this.balVanUomH = balVanUomH;
    }

    public String getBalVanUomL() {
        return balVanUomL;
    }

    public void setBalVanUomL(String balVanUomL) {
        this.balVanUomL = balVanUomL;
    }

    public String getOffloadUomL() {
        return OffloadUomL;
    }

    public void setOffloadUomL(String offloadUomL) {
        OffloadUomL = offloadUomL;
    }

    public String getOffloadUomH() {
        return OffloadUomH;
    }

    public void setOffloadUomH(String offloadUomH) {
        OffloadUomH = offloadUomH;
    }

    public String getCurntStkQtyL() {
        return curntStkQtyL;
    }

    public void setCurntStkQtyL(String curntStkQtyL) {
        this.curntStkQtyL = curntStkQtyL;
    }

    public String getCurntStkQtyH() {
        return curntStkQtyH;
    }

    public void setCurntStkQtyH(String curntStkQtyH) {
        this.curntStkQtyH = curntStkQtyH;
    }

    public String getOffloadLQty() {
        return OffloadLQty;
    }

    public void setOffloadLQty(String offloadQtyL) {
        OffloadLQty = offloadQtyL;
    }

    public String getOffloadHQty() {
        return OffloadHQty;
    }

    public void setOffloadHQty(String offloadHQty) {
        OffloadHQty = offloadHQty;
    }

    public String getBalVanHQty() {
        return balVanHQty;
    }

    public void setBalVanHQty(String balVanHQty) {
        this.balVanHQty = balVanHQty;
    }

    public String getBalVanLQty() {
        return balVanLQty;
    }

    public void setBalVanLQty(String balVanLQty) {
        this.balVanLQty = balVanLQty;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getItemCode() {
        return ItemCode;
    }

    public void setItemCode(String itemCode) {
        ItemCode = itemCode;
    }

    public String getArabicItemName() {
        return arabicItemName;
    }

    public void setArabicItemName(String arabicItemName) {
        this.arabicItemName = arabicItemName;
    }

    public String getBalVanL() {
        return balVanL;
    }

    public void setBalVanL(String balVanL) {
        this.balVanL = balVanL;
    }

    public String getEtOffloadHigher() {
        return etOffloadHigher;
    }

    public void setEtOffloadHigher(String etOffloadHigher) {
        this.etOffloadHigher = etOffloadHigher;
    }












    String balVanL;




    String etOffloadHigher;
    private int pKey;

    String upc;
    private String case_qty,case_uom;
    private String piece_qty,piece_uom;

    private String quantity,catId,subCatId,brandId;

    String csLiQty,csGrQty,csSaleQty,csOffload,csOffloadUom,csAdjQty,csAdjQtyUom,csBalance,csEndStock,csEndStockUom;
    String pcLiQty,pcGrQty,pcSaleQty,pcOffload,pcOffloadUom,pcAdjQty,pcAdjQtyUom,pcBalance,pcEndStock,pcEndStockUom;


    String lod_loh_ID,lod_itm_ID;


    public String getCsAdjQtyUom() {
        return csAdjQtyUom;
    }

    public void setCsAdjQtyUom(String csAdjQtyUom) {
        this.csAdjQtyUom = csAdjQtyUom;
    }

    public String getPcAdjQtyUom() {
        return pcAdjQtyUom;
    }

    public void setPcAdjQtyUom(String pcAdjQtyUom) {
        this.pcAdjQtyUom = pcAdjQtyUom;
    }

    public String getCsOffloadUom() {
        return csOffloadUom;
    }

    public void setCsOffloadUom(String csOffloadUom) {
        this.csOffloadUom = csOffloadUom;
    }

    public String getPcOffloadUom() {
        return pcOffloadUom;
    }

    public void setPcOffloadUom(String pcOffloadUom) {
        this.pcOffloadUom = pcOffloadUom;
    }

    public String getCsEndStockUom() {
        return csEndStockUom;
    }

    public void setCsEndStockUom(String csEndStockUom) {
        this.csEndStockUom = csEndStockUom;
    }

    public String getPcEndStockUom() {
        return pcEndStockUom;
    }

    public void setPcEndStockUom(String pcEndStockUom) {
        this.pcEndStockUom = pcEndStockUom;
    }

    public String getCase_uom() {
        return case_uom;
    }

    public void setCase_uom(String case_uom) {
        this.case_uom = case_uom;
    }

    public String getPiece_uom() {
        return piece_uom;
    }

    public void setPiece_uom(String piece_uom) {
        this.piece_uom = piece_uom;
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

    public String getBrandId() {
        return brandId;
    }

    public void setBrandId(String brandId) {
        this.brandId = brandId;
    }

    public String getCsEndStock() {
        return csEndStock;
    }

    public void setCsEndStock(String csEndStock) {
        this.csEndStock = csEndStock;
    }

    public String getPcEndStock() {
        return pcEndStock;
    }

    public void setPcEndStock(String pcEndStock) {
        this.pcEndStock = pcEndStock;
    }

    public String getLod_loh_ID() {
        return lod_loh_ID;
    }

    public void setLod_loh_ID(String lod_loh_ID) {
        this.lod_loh_ID = lod_loh_ID;
    }

    public String getLod_itm_ID() {
        return lod_itm_ID;
    }

    public void setLod_itm_ID(String lod_itm_ID) {
        this.lod_itm_ID = lod_itm_ID;
    }



    public String getUpc() {
        return upc;
    }

    public void setUpc(String upc) {
        this.upc = upc;
    }

    public String getCsLiQty() {
        return csLiQty;
    }

    public void setCsLiQty(String csLiQty) {
        this.csLiQty = csLiQty;
    }

    public String getCsGrQty() {
        return csGrQty;
    }

    public void setCsGrQty(String csGrQty) {
        this.csGrQty = csGrQty;
    }

    public String getCsSaleQty() {
        return csSaleQty;
    }

    public void setCsSaleQty(String csSaleQty) {
        this.csSaleQty = csSaleQty;
    }

    public String getCsOffload() {
        return csOffload;
    }

    public void setCsOffload(String csOffload) {
        this.csOffload = csOffload;
    }

    public String getCsAdjQty() {
        return csAdjQty;
    }

    public void setCsAdjQty(String csAdjQty) {
        this.csAdjQty = csAdjQty;
    }

    public String getCsBalance() {
        return csBalance;
    }

    public void setCsBalance(String csBalance) {
        this.csBalance = csBalance;
    }

    public String getPcLiQty() {
        return pcLiQty;
    }

    public void setPcLiQty(String pcLiQty) {
        this.pcLiQty = pcLiQty;
    }

    public String getPcGrQty() {
        return pcGrQty;
    }

    public void setPcGrQty(String pcGrQty) {
        this.pcGrQty = pcGrQty;
    }

    public String getPcSaleQty() {
        return pcSaleQty;
    }

    public void setPcSaleQty(String pcSaleQty) {
        this.pcSaleQty = pcSaleQty;
    }

    public String getPcOffload() {
        return pcOffload;
    }

    public void setPcOffload(String pcOffload) {
        this.pcOffload = pcOffload;
    }

    public String getPcAdjQty() {
        return pcAdjQty;
    }

    public void setPcAdjQty(String pcAdjQty) {
        this.pcAdjQty = pcAdjQty;
    }

    public String getPcBalance() {
        return pcBalance;
    }

    public void setPcBalance(String pcBalance) {
        this.pcBalance = pcBalance;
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

    public String getCase_qty() {
        return case_qty;
    }

    public void setCase_qty(String case_qty) {
        this.case_qty = case_qty;
    }

    public String getPiece_qty() {
        return piece_qty;
    }

    public void setPiece_qty(String piece_qty) {
        this.piece_qty = piece_qty;
    }

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public String getLod_ID() {
        return Lod_ID;
    }

    public void setLod_ID(String lod_ID) {
        Lod_ID = lod_ID;
    }

    String Lod_ID;
    String CsEndStockUomId;
    String PcEndStockUomId;

    public String getCsEndStockUomId() {
        return CsEndStockUomId;
    }

    public void setCsEndStockUomId(String csEndStockUomId) {
        CsEndStockUomId = csEndStockUomId;
    }

    public String getPcEndStockUomId() {
        return PcEndStockUomId;
    }

    public void setPcEndStockUomId(String pcEndStockUomId) {
        PcEndStockUomId = pcEndStockUomId;
    }

    String CsOffloadUomId;
    String PcOffloadUomId;

    public String getCsOffloadUomId() {
        return CsOffloadUomId;
    }

    public void setCsOffloadUomId(String csOffloadUomId) {
        CsOffloadUomId = csOffloadUomId;
    }

    public String getPcOffloadUomId() {
        return PcOffloadUomId;
    }

    public void setPcOffloadUomId(String pcOffloadUomId) {
        PcOffloadUomId = pcOffloadUomId;
    }

    public String getCsAdjQtyUomId() {
        return CsAdjQtyUomId;
    }

    public void setCsAdjQtyUomId(String csAdjQtyUomId) {
        CsAdjQtyUomId = csAdjQtyUomId;
    }

    public String getPcAdjQtyUomId() {
        return PcAdjQtyUomId;
    }

    public void setPcAdjQtyUomId(String pcAdjQtyUomId) {
        PcAdjQtyUomId = pcAdjQtyUomId;
    }

    String CsAdjQtyUomId;
    String PcAdjQtyUomId;


}
