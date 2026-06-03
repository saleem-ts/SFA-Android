package com.product.sfa.utils.sqlite.model.merchandisingdatamodel;

public class OutOfStockSelItemModel {
    String type, itemID;
    Integer id;

    public OutOfStockSelItemModel() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getItemID() {
        return itemID;
    }

    public void setItemID(String itemID) {
        this.itemID = itemID;
    }

}
