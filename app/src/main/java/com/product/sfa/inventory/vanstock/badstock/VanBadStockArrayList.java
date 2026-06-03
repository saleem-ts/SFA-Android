package com.product.sfa.inventory.vanstock.badstock;

public class VanBadStockArrayList {

    private int pKey;
    private String item_id,ItemCode,item_code;
    String HuomQty,LuomQty,Huomupc,Luomupc,Huomid,Luomid,Huomname,Luomname,Totalpcs,TotalAdjQty;
    String index,excessQty;
    String csBalance,csEndStock,csEndStockUom;
    String pcBalance,pcEndStock,pcEndStockUom;

    public String getSpec() {
        return Spec;
    }

    public void setSpec(String spec) {
        Spec = spec;
    }

    String Spec,weighingItem;

    public String getWeighingItem() {
        return weighingItem;
    }

    public void setWeighingItem(String weighingItem) {
        this.weighingItem = weighingItem;
    }

    public String getExcessQty() {
        return excessQty;
    }

    public void setExcessQty(String excessQty) {
        this.excessQty = excessQty;
    }

    public String getIndex() {
        return index;
    }

    public void setIndex(String index) {
        this.index = index;
    }

    public String getTotalAdjQty() {
        return TotalAdjQty;
    }

    public void setTotalAdjQty(String totalAdjQty) {
        TotalAdjQty = totalAdjQty;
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

    public String getTotalpcs() {
        return Totalpcs;
    }

    public void setTotalpcs(String totalpcs) {
        Totalpcs = totalpcs;
    }

    public String getItemCode() {
        return ItemCode;
    }

    public void setItemCode(String itemCode) {
        ItemCode = itemCode;
    }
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


    String itemName,upc;
    private String case_qty,case_uom;
    private String piece_qty,piece_uom;
    private String quantity;
    private String catId;
    private String subCatId,brandId;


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

    public String getItem_code() {
        return item_code;
    }

    public void setItem_code(String item_code) {
        this.item_code = item_code;
    }

    public String getArabicItemName() {
        return arabicItemName;
    }

    public void setArabicItemName(String arabicItemName) {
        this.arabicItemName = arabicItemName;
    }

    private String arabicItemName;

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

    String csLiQty,csGrQty,csSaleQty, csOffloadQty,csOffloadUom,csAdjQty,csAdjUom;
    String pcLiQty,pcGrQty,pcSaleQty, pcOffloadQty,pcOffloadUom,pcAdjQty,pcAdjUom;

    public String getCsOffloadUom() {
        return csOffloadUom;
    }

    public void setCsOffloadUom(String csOffloadUom) {
        this.csOffloadUom = csOffloadUom;
    }

    public String getCsAdjUom() {
        return csAdjUom;
    }

    public void setCsAdjUom(String csAdjUom) {
        this.csAdjUom = csAdjUom;
    }

    public String getPcOffloadUom() {
        return pcOffloadUom;
    }

    public void setPcOffloadUom(String pcOffloadUom) {
        this.pcOffloadUom = pcOffloadUom;
    }

    public String getPcAdjUom() {
        return pcAdjUom;
    }

    public void setPcAdjUom(String pcAdjUom) {
        this.pcAdjUom = pcAdjUom;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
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

    public String getCsOffloadQty() {
        return csOffloadQty;
    }

    public void setCsOffloadQty(String csOffloadQty) {
        this.csOffloadQty = csOffloadQty;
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

    public String getPcOffloadQty() {
        return pcOffloadQty;
    }

    public void setPcOffloadQty(String pcOffloadQty) {
        this.pcOffloadQty = pcOffloadQty;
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

}
