package com.product.sfa.customer.customeroperation.salesjob.ReturnItemFilter;

public class OpenReturnItemFilterDataModel {
    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    String itemName;
    public String getItemcode() {
        return itemcode;
    }

    public void setItemcode(String itemcode) {
        this.itemcode = itemcode;
    }

    String itemcode;
    String catId;
    private String spec,weighingItem;

    public String getWeighingItem() {
        return weighingItem;
    }

    public void setWeighingItem(String weighingItem) {
        this.weighingItem = weighingItem;
    }

    public String getSpec() {
        return spec;
    }

    public void setSpec(String spec) {
        this.spec = spec;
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

    String subCatId;

    public String getDld_itm_ID() {
        return Dld_itm_ID;
    }

    public void setDld_itm_ID(String dld_itm_ID) {
        Dld_itm_ID = dld_itm_ID;
    }

    String Dld_itm_ID;
}
