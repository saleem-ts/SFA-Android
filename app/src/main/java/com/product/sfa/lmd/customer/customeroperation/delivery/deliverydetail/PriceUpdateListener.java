package com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail;

public interface PriceUpdateListener {
    void updatePrice(String price,String itemId,String reasonId,String index);
    void clearPriceChange(String itemId,String index);

}
