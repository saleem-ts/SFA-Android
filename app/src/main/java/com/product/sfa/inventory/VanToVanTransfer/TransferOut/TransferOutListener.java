package com.product.sfa.inventory.VanToVanTransfer.TransferOut;

public interface TransferOutListener {
    void OpenPopup(int pos ,int index);
    void confirm(String tranHUom,String tranLUom,String tranLHQty,String tranLQty,String balHUom,String balLUom,String balHQty,String balLQty,int pos,int index,String excess);

}