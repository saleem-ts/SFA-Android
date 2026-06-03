package com.product.sfa.merchandisingothers.customerinventory;

import java.io.Serializable;

public class InventoryProductArrayList implements Serializable {
private int index;
private int id;
private String headerid;
private String prdID;
private String prdCode;
private String prdName;
private String catID;
private String catName;
private String catNameArabic;
private String sctID;
private String uomID,uomName,locId;
private String isDone;

    public String getIsDone() {
        return isDone;
    }

    public void setIsDone(String isDone) {
        this.isDone = isDone;
    }

    public String getLocId() {
        return locId;
    }

    public void setLocId(String locId) {
        this.locId = locId;
    }

    public String getUomID() {
        return uomID;
    }

    public void setUomID(String uomID) {
        this.uomID = uomID;
    }

    public String getUomName() {
        return uomName;
    }

    public void setUomName(String uomName) {
        this.uomName = uomName;
    }

    public String getCatNameArabic() {
        return catNameArabic;
    }

    public void setCatNameArabic(String catNameArabic) {
        this.catNameArabic = catNameArabic;
    }

    public String getSctNameArabic() {
        return sctNameArabic;
    }

    public void setSctNameArabic(String sctNameArabic) {
        this.sctNameArabic = sctNameArabic;
    }

    private String sctName;
private String sctNameArabic;
private String brdID;
private String brdName;
private String caseQty;
private String pieceQty;
private String upc;



    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getHeaderid() {
        return headerid;
    }

    public void setHeaderid(String headerid) {
        this.headerid = headerid;
    }

    public String getPrdID() {
        return prdID;
    }

    public void setPrdID(String prdID) {
        this.prdID = prdID;
    }

    public String getPrdCode() {
        return prdCode;
    }

    public void setPrdCode(String prdCode) {
        this.prdCode = prdCode;
    }

    public String getPrdName() {
        return prdName;
    }

    public void setPrdName(String prdName) {
        this.prdName = prdName;
    }

    public String getCatID() {
        return catID;
    }

    public void setCatID(String catID) {
        this.catID = catID;
    }

    public String getCatName() {
        return catName;
    }

    public void setCatName(String catName) {
        this.catName = catName;
    }

    public String getSctID() {
        return sctID;
    }

    public void setSctID(String sctID) {
        this.sctID = sctID;
    }

    public String getSctName() {
        return sctName;
    }

    public void setSctName(String sctName) {
        this.sctName = sctName;
    }

    public String getBrdID() {
        return brdID;
    }

    public void setBrdID(String brdID) {
        this.brdID = brdID;
    }

    public String getBrdName() {
        return brdName;
    }

    public void setBrdName(String brdName) {
        this.brdName = brdName;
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

    public String getUpc() {
        return upc;
    }

    public void setUpc(String upc) {
        this.upc = upc;
    }
}
