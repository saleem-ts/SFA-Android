package com.product.sfa.customer.customeroperation.inventory.selectitem;

public interface InventoryProductListListener {

    void callPopup(int pos,int index);

    void submitBtnPressed(int pos,int index);
}