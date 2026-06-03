package com.product.sfa.lmd.Inventory.lmdloadout.notdelivered;

public class LoadInDetailsDataModel {
    private String loadin_header_id;
    private String loadOut_header_id;
    private String sys_hi_qty;
    private String sys_lo_qty;
    private String sys_hi_uom;
    private String sys_lo_uom;
    private String adj_hi_qty;
    private String adj_lo_qty;
    private String adj_hi_uom;
    private String adj_lo_uom;
    private String loadin_hi_qty,cusId;

    public String getDspId() {
        return dspId;
    }

    public String getCusId() {
        return cusId;
    }

    public void setCusId(String cusId) {
        this.cusId = cusId;
    }

    public void setDspId(String dspId) {
        this.dspId = dspId;
    }

    private String lineNumber,dspId;

    public String getItemprice() {
        return itemprice;
    }

    public void setItemprice(String itemprice) {
        this.itemprice = itemprice;
    }

    private String itemprice;
    private String disc_amt;
    private String disc_percentage;


    public String getDisc_amt() {
        return disc_amt;
    }

    public void setDisc_amt(String disc_amt) {
        this.disc_amt = disc_amt;
    }

    public String getDisc_percentage() {
        return disc_percentage;
    }

    public void setDisc_percentage(String disc_percentage) {
        this.disc_percentage = disc_percentage;
    }

    public String getLineNumber() {
        return lineNumber;
    }

    public void setLineNumber(String lineNumber) {
        this.lineNumber = lineNumber;
    }

    public String getSpec() {
        return spec;
    }

    public void setSpec(String spec) {
        this.spec = spec;
    }

    private String loadin_lo_qty,spec;

    public String getLocationName() {
        return locationName;
    }

    public void setLocationName(String locationName) {
        this.locationName = locationName;
    }

    public String getLocationId() {
        return locationId;
    }

    public void setLocationId(String locationId) {
        this.locationId = locationId;
    }

    private String loadin_hi_uom;
    private String loadin_lo_uom;
    private String itemName;
    private String catId;
    private String subCatId;
    private String itemId;
    private String transtype,locationName,locationId;

    public String getTranstype() {
        return transtype;
    }

    public void setTranstype(String transtype) {
        this.transtype = transtype;
    }

    private String arabicItemName,itmCode;
    private String excessQty;
    private String loadOut_hi_qty;
    private String loadOut_lo_qty;
    private String loadOut_hi_uom;
    private String loadOut_lo_uom;
    private String del_hi_qty;
    private String del_lo_qty;
    private String del_hi_uom;
    private String del_lo_uom;
    private String item_desc;

    public String getItem_desc() {
        return item_desc;
    }

    public void setItem_desc(String item_desc) {
        this.item_desc = item_desc;
    }

    public String getLoadOut_header_id() {
        return loadOut_header_id;
    }

    public void setLoadOut_header_id(String loadOut_header_id) {
        this.loadOut_header_id = loadOut_header_id;
    }

    public String getDel_hi_qty() {
        return del_hi_qty;
    }

    public void setDel_hi_qty(String del_hi_qty) {
        this.del_hi_qty = del_hi_qty;
    }

    public String getDel_lo_qty() {
        return del_lo_qty;
    }

    public void setDel_lo_qty(String del_lo_qty) {
        this.del_lo_qty = del_lo_qty;
    }

    public String getDel_hi_uom() {
        return del_hi_uom;
    }

    public void setDel_hi_uom(String del_hi_uom) {
        this.del_hi_uom = del_hi_uom;
    }

    public String getDel_lo_uom() {
        return del_lo_uom;
    }

    public void setDel_lo_uom(String del_lo_uom) {
        this.del_lo_uom = del_lo_uom;
    }

    public String getLoadOut_hi_qty() {
        return loadOut_hi_qty;
    }

    public void setLoadOut_hi_qty(String loadOut_hi_qty) {
        this.loadOut_hi_qty = loadOut_hi_qty;
    }

    public String getLoadOut_lo_qty() {
        return loadOut_lo_qty;
    }

    public void setLoadOut_lo_qty(String loadOut_lo_qty) {
        this.loadOut_lo_qty = loadOut_lo_qty;
    }

    public String getLoadOut_hi_uom() {
        return loadOut_hi_uom;
    }

    public void setLoadOut_hi_uom(String loadOut_hi_uom) {
        this.loadOut_hi_uom = loadOut_hi_uom;
    }

    public String getLoadOut_lo_uom() {
        return loadOut_lo_uom;
    }

    public void setLoadOut_lo_uom(String loadOut_lo_uom) {
        this.loadOut_lo_uom = loadOut_lo_uom;
    }

    public String getExcessQty() {
        return excessQty;
    }

    public void setExcessQty(String excessQty) {
        this.excessQty = excessQty;
    }

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public String getItmCode() {
        return itmCode;
    }

    public void setItmCode(String itmCode) {
        this.itmCode = itmCode;
    }

    public String getLoadin_header_id() {
        return loadin_header_id;
    }

    public void setLoadin_header_id(String loadin_header_id) {
        this.loadin_header_id = loadin_header_id;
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
}
