package com.product.sfa.customer.customeroperation.inventory.selectitem;

public class AddItemArrayList {
    String sellingPrice, retailPrice;
    String selectedUOM = "";
    String selectedUOMID = "";
    int id = 0;
    boolean isInDB = false;
    String date,batchCode,caseQty,PieceQty,itemNo,casePrice,piecePrice;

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

    public String getItemNo() {
        return itemNo;
    }

    public void setItemNo(String itemNo) {
        this.itemNo = itemNo;
    }

    public boolean isInDB() {
        return isInDB;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getBatchCode() {
        return batchCode;
    }

    public void setBatchCode(String batchCode) {
        this.batchCode = batchCode;
    }

    public String getCaseQty() {
        return caseQty;
    }

    public void setCaseQty(String caseQty) {
        this.caseQty = caseQty;
    }

    public String getPieceQty() {
        return PieceQty;
    }

    public void setPieceQty(String pieceQty) {
        PieceQty = pieceQty;
    }

    public AddItemArrayList(String sellingPrice, String retailPrice, String selectedUOM) {
        this.sellingPrice = sellingPrice;
        this.retailPrice = retailPrice;
        this.selectedUOM = selectedUOM;
    }

    public AddItemArrayList() {
    }

    public String getSellingPrice() {
        return sellingPrice;
    }

    public void setSellingPrice(String sellingPrice) {
        this.sellingPrice = sellingPrice;
    }

    public String getRetailPrice() {
        return retailPrice;
    }

    public void setRetailPrice(String retailPrice) {
        this.retailPrice = retailPrice;
    }

    public String getSelectedUOM() {
        return selectedUOM;
    }

    public void setSelectedUOM(String selectedUOM) {
        this.selectedUOM = selectedUOM;
    }

    public String getSelectedUOMID() {
        return selectedUOMID;
    }

    public void setSelectedUOMID(String selectedUOMID) {
        this.selectedUOMID = selectedUOMID;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean getIsInDB() {
        return isInDB;
    }

    public void setInDB(boolean inDB) {
        isInDB = inDB;
    }
}
