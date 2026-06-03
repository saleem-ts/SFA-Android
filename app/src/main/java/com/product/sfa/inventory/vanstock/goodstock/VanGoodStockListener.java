package com.product.sfa.inventory.vanstock.goodstock;

import com.product.sfa.inventory.vanstock.badstock.VanBadStockArrayList;

public interface VanGoodStockListener {
    void Popup(VanGoodStockArrayList model);
    void PopupBadStk(VanBadStockArrayList model);
}

