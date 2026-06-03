package com.product.sfa.inventory.VanToVanTransfer.TransferIn;

public interface TransferInListener {
    void OpenPopup(int pos ,int index);
    void confirms(String tranHUom,String tranLUom,String tranLHQty,String tranLQty,String balHUom,String balLUom,String balHQty,String balLQty,int pos,int index,String excess);

}