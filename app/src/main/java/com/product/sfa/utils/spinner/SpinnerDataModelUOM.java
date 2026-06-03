package com.product.sfa.utils.spinner;

public class SpinnerDataModelUOM {
    private String name;
    private String id,returnPrice,spclPrice,itemId,UpdatePrice,splPriceId;

    public String getSplPriceId() {
        return splPriceId;
    }

    public void setSplPriceId(String splPriceId) {
        this.splPriceId = splPriceId;
    }

    public String getUpdatePrice() {
        return UpdatePrice;
    }

    public void setUpdatePrice(String updatePrice) {
        UpdatePrice = updatePrice;
    }

    public String getSpclPrice() {
        return spclPrice;
    }

    public void setSpclPrice(String spclPrice) {
        this.spclPrice = spclPrice;
    }

    public String getReturnPrice() {
        return returnPrice;
    }

    public void setReturnPrice(String returnPrice) {
        this.returnPrice = returnPrice;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    private  String uomID,uomName,isDefault,upc,price;

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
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

    public String getIsDefault() {
        return isDefault;
    }

    public void setIsDefault(String isDefault) {
        this.isDefault = isDefault;
    }

    public String getUpc() {
        return upc;
    }

    public void setUpc(String upc) {
        this.upc = upc;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }
}

