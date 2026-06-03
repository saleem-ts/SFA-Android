package com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail;

public class PriceUpdateDataModel {
    String Itm_code, Itm_name, CsAssQty, PcAssQty, TotPc;
    String Cs_SQty, Pc_SQty;
    String Checked;
    String currentUomPrice,updatedUomPrice,UomId,UomName,reasonId;
    String Itm_id;
    String itemDesc;
    String lineNumber;

    public String getTransType() {
        return transType;
    }

    public void setTransType(String transType) {
        this.transType = transType;
    }

    String transType;
    private int sortOrder;
    private String cat_id;
    private String sub_id;

    public String getLineNumber() {
        return lineNumber;
    }

    public void setLineNumber(String lineNumber) {
        this.lineNumber = lineNumber;
    }

    public String getItemDesc() {
        return itemDesc;
    }

    public void setItemDesc(String itemDesc) {
        this.itemDesc = itemDesc;
    }

    public String getReasonId() {
        return reasonId;
    }

    public String getCurrentUomPrice() {
        return currentUomPrice;
    }

    public void setCurrentUomPrice(String currentUomPrice) {
        this.currentUomPrice = currentUomPrice;
    }

    public String getUpdatedUomPrice() {
        return updatedUomPrice;
    }

    public void setUpdatedUomPrice(String updatedUomPrice) {
        this.updatedUomPrice = updatedUomPrice;
    }

    public String getUomId() {
        return UomId;
    }

    public void setUomId(String uomId) {
        UomId = uomId;
    }

    public String getUomName() {
        return UomName;
    }

    public void setUomName(String uomName) {
        UomName = uomName;
    }

    public void setReasonId(String reasonId) {
        this.reasonId = reasonId;
    }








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

    public int getSortOrder() {
        return sortOrder;
    }

    public void setSortOrder(int sortOrder) {
        this.sortOrder = sortOrder;
    }

    public String getItm_id() {
        return Itm_id;
    }

    public void setItm_id(String itm_id) {
        Itm_id = itm_id;
    }

    public String getChecked() {
        return Checked;
    }

    public void setChecked(String checked) {
        Checked = checked;
    }

    public String getItm_code() {
        return Itm_code;
    }

    public void setItm_code(String itm_code) {
        Itm_code = itm_code;
    }

    public String getItm_name() {
        return Itm_name;
    }

    public void setItm_name(String itm_name) {
        Itm_name = itm_name;
    }


    public String getCsAssQty() {
        return CsAssQty;
    }

    public void setCsAssQty(String csAssQty) {
        CsAssQty = csAssQty;
    }

    public String getPcAssQty() {
        return PcAssQty;
    }

    public void setPcAssQty(String pcAssQty) {
        PcAssQty = pcAssQty;
    }

    public String getCs_SQty() {
        return Cs_SQty;
    }

    public void setCs_SQty(String cs_SQty) {
        Cs_SQty = cs_SQty;
    }

    public String getPc_SQty() {
        return Pc_SQty;
    }

    public String getTotPc() {
        return TotPc;
    }

    public void setTotPc(String totPc) {
        TotPc = totPc;
    }

    public void setPc_SQty(String pc_SQty) {
        Pc_SQty = pc_SQty;
    }
}
