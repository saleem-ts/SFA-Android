package com.product.sfa.utils.sqlite.model;

public class StockDataModel {
    private int pKey;
    private String item_id;
    private String itemName;
    private String weighingItem;

    public String getCpm_Code() {
        return cpm_Code;
    }

    public void setCpm_Code(String cpm_Code) {
        this.cpm_Code = cpm_Code;
    }

    private String cpm_Code;

    public String getWeighingItem() {
        return weighingItem;
    }

    public void setWeighingItem(String weighingItem) {
        this.weighingItem = weighingItem;
    }

    public String getItemNameAR() {
        return itemNameAR;
    }

    public void setItemNameAR(String itemNameAR) {
        this.itemNameAR = itemNameAR;
    }

    private String itemNameAR;
    private String itemCode;
    private String ItemType;

    public String getItemImg() {
        return ItemImg;
    }

    public void setItemImg(String itemImg) {
        ItemImg = itemImg;
    }

    private String ItemImg;

    public String getSpec() {
        return spec;
    }

    public void setSpec(String spec) {
        this.spec = spec;
    }

    private String spec;


    public String getTrans_id() {
        return trans_id;
    }

    public void setTrans_id(String trans_id) {
        this.trans_id = trans_id;
    }

    private String trans_id;

    public String getCus_id() {
        return cus_id;
    }

    public void setCus_id(String cus_id) {
        this.cus_id = cus_id;
    }

    private String cus_id;

    public String getAdj_qty() {
        return adj_qty;
    }

    public void setAdj_qty(String adj_qty) {
        this.adj_qty = adj_qty;
    }

    public String getRet_qty() {
        return ret_qty;
    }

    public void setRet_qty(String ret_qty) {
        this.ret_qty = ret_qty;
    }

    private String adj_qty;
    private String ret_qty;

    public String getItemType() {
        return ItemType;
    }

    public void setItemType(String itemType) {
        ItemType = itemType;
    }

    private String case_qty,invExcess,invShort;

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

    private String piece_qty;
    private String quantity;
    private String offloadqty,adjqty;
    private String enstk,catID,subCatID,brandID,arabicItemName;
    private String enableorderhold,enablesaleshold,enablereturnhold;
    private String tr_in_qty,tr_out_qty,excessOrShortage,newlyAdded;

    public String getExcessOrShortage() {
        return excessOrShortage;
    }

    public void setExcessOrShortage(String excessOrShortage) {
        this.excessOrShortage = excessOrShortage;
    }

    public String getNewlyAdded() {
        return newlyAdded;
    }

    public void setNewlyAdded(String newlyAdded) {
        this.newlyAdded = newlyAdded;
    }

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

    public String getArabicItemName() {
        return arabicItemName;
    }

    public void setArabicItemName(String arabicItemName) {
        this.arabicItemName = arabicItemName;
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

    public String getBrandID() {
        return brandID;
    }

    public void setBrandID(String brandID) {
        this.brandID = brandID;
    }

    public String getEnstk() {
        return enstk;
    }

    public void setEnstk(String enstk) {
        this.enstk = enstk;
    }

    private String loadinqty;
    private String slqty;
    private String grqty;

    public String getFreeqty() {
        return freeqty;
    }

    public void setFreeqty(String freeqty) {
        this.freeqty = freeqty;
    }

    private String freeqty;

    public String getLoadinqty() {
        return loadinqty;
    }

    public void setLoadinqty(String loadinqty) {
        this.loadinqty = loadinqty;
    }

    public String getSlqty() {
        return slqty;
    }

    public void setSlqty(String slqty) {
        this.slqty = slqty;
    }

    public String getGrqty() {
        return grqty;
    }

    public void setGrqty(String grqty) {
        this.grqty = grqty;
    }

    public String getOffloadqty() {
        return offloadqty;
    }

    public void setOffloadqty(String offloadqty) {
        this.offloadqty = offloadqty;
    }

    public String getAdjqty() {
        return adjqty;
    }

    public void setAdjqty(String adjqty) {
        this.adjqty = adjqty;
    }

    private String upc,Weighing_item;

    public String getWeighing_item() {
        return Weighing_item;
    }

    public void setWeighing_item(String weighing_item) {
        Weighing_item = weighing_item;
    }

    public String getLeaf_count() {
        return leaf_count;
    }

    public void setLeaf_count(String leaf_count) {
        this.leaf_count = leaf_count;
    }

    private String leaf_count;

    String csLiQty,csGrQty,csSaleQty,csOffload,csAdjQty,csBalance;
    String pcLiQty,pcGrQty,pcSaleQty,pcOffload,pcAdjQty,pcBalance;

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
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

    public String getUpc() {
        return upc;
    }

    public void setUpc(String upc) {
        this.upc = upc;
    }


    public int getpKey() {
        return pKey;
    }

    public void setpKey(int pKey) {
        this.pKey = pKey;
    }

    public String getItemCode() {
        return itemCode;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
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

    private String headerId;

    public String getHeaderId() {
        return headerId;
    }

    public void setHeaderId(String headerId) {
        this.headerId = headerId;
    }
}
