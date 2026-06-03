package com.product.sfa.merchandisingothers.customerinventory;

public interface InventoryProductListListener {
    void PlusPressed(int pos,int index, String value);
    void MinusPressed(int pos,int index, String value);

    void callPopup(InventoryProductArrayList model,int pos,int index);

//    void submitBtnPressed(int pos,int index);
   void confirm();
    void updateDoneFlag(int pos, int index);


}
