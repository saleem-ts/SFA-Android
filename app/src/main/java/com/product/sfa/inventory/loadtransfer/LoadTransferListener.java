package com.product.sfa.inventory.loadtransfer;

public interface LoadTransferListener {
    void OpenPopup(int pos ,int index);
    void Confirm (String offloadUomH,String offloadUomL,String offloadHQty,String offloadLQty,String ExpVanStkUomH,
                  String ExpVanStkUomL,String ExpVanStkHQty,String ExpVanStkLQty,int pos,int index);
}
