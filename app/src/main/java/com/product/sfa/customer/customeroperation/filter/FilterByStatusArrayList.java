package com.product.sfa.customer.customeroperation.filter;

public class FilterByStatusArrayList {

    String name;
    String id;
    Boolean isSelect;
    Boolean isChangeValue;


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

    public Boolean getSelect() {
        return isSelect;
    }

    public void setSelect(Boolean select) {
        isSelect = select;
    }

    public Boolean getChangeValue() {
        return isChangeValue;
    }

    public void setChangeValue(Boolean changeValue) {
        isChangeValue = changeValue;
    }
}
