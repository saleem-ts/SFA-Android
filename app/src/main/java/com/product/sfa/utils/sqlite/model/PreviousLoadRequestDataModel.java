package com.product.sfa.utils.sqlite.model;

public class PreviousLoadRequestDataModel {
    private String lrdId;
    private int pKey;
    private String lrdLrhId,caseQty,pieceQty,prdName,catId,subCatId,upc,prdId,prdCode;
    private String type,reqDate,reqTime,prdNameArabic;
    private String HigherUpc;
    private String LowerUpc,h_uom_name,l_uom_name,H_van_stock,L_van_stock,StockQty;
    private String prd_brd_id;

    public String getTransaction_id() {
        return transaction_id;
    }

    public void setTransaction_id(String transaction_id) {
        this.transaction_id = transaction_id;
    }

    private String transaction_id;

    public String getWeighingItem() {
        return weighingItem;
    }

    public void setWeighingItem(String weighingItem) {
        this.weighingItem = weighingItem;
    }

    private String weighingItem;

    public String getPrd_brd_id() {
        return prd_brd_id;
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

    public String getStockQty() {
        return StockQty;
    }

    public void setStockQty(String stockQty) {
        StockQty = stockQty;
    }

    public void setPrd_brd_id(String prd_brd_id) {
        this.prd_brd_id = prd_brd_id;
    }

    public String getPrdCode() {
        return prdCode;
    }

    public void setPrdCode(String prdCode) {
        this.prdCode = prdCode;
    }

    public String getHigherUpc() {
        return HigherUpc;
    }

    public void setHigherUpc(String higherUpc) {
        HigherUpc = higherUpc;
    }

    public String getLowerUpc() {
        return LowerUpc;
    }

    public void setLowerUpc(String lowerUpc) {
        LowerUpc = lowerUpc;
    }

    public String getH_uom_id() {
        return h_uom_id;
    }

    public void setH_uom_id(String h_uom_id) {
        this.h_uom_id = h_uom_id;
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

    public String getL_uom_id() {
        return l_uom_id;
    }

    public void setL_uom_id(String l_uom_id) {
        this.l_uom_id = l_uom_id;
    }

    private String h_uom_id;
    private String l_uom_id;

    public String getPrdNameArabic() {
        return prdNameArabic;
    }

    public void setPrdNameArabic(String prdNameArabic) {
        this.prdNameArabic = prdNameArabic;
    }

    public String getType() {
        return type;
    }

    public String getReqDate() {
        return reqDate;
    }

    public void setReqDate(String reqDate) {
        this.reqDate = reqDate;
    }

    public String getReqTime() {
        return reqTime;
    }

    public void setReqTime(String reqTime) {
        this.reqTime = reqTime;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getPrdId() {
        return prdId;
    }

    public void setPrdId(String prdId) {
        this.prdId = prdId;
    }

    public String getPrdName() {
        return prdName;
    }

    public void setPrdName(String prdName) {
        this.prdName = prdName;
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

    public String getUpc() {
        return upc;
    }

    public void setUpc(String upc) {
        this.upc = upc;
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



    public String getLrdId() {
        return lrdId;
    }

    public void setLrdId(String lrdId) {
        this.lrdId = lrdId;
    }

    public String getLrdLrhId() {
        return lrdLrhId;
    }

    public void setLrdLrhId(String lrdLrhId) {
        this.lrdLrhId = lrdLrhId;
    }

    public int getpKey() {
        return pKey;
    }

    public void setpKey(int pKey) {
        this.pKey = pKey;
    }
}
