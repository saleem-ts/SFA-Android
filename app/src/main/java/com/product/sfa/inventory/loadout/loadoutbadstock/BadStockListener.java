package com.product.sfa.inventory.loadout.loadoutbadstock;

public interface BadStockListener {
//    void OpenPopup(int pos ,int index);
//    void Confirm (String offloadHUom, String offloadLUom,String offloadHQty,String offloadLQty, String adjHUom,
//                  String adjLUom,String adjHQty,String adjLQty,String excessQty, int pos,int index);

    void OpenPopup(int pos ,int index);
    void Confirm (String endStkHUom,String endStkLUom,String endStkHQty,String endStkLQty,String offloadHUom,
                  String offloadLUom,String offloadHQty,String offloadLQty, String adjHUom,
                  String adjLUom,String adjHQty,String adjLQty,String excessQty, int pos,int index);
}
