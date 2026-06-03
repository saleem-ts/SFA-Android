package com.product.sfa.inventory.coupons.couponCollection;
public interface SerialNumberListener {
    void SerialDataupdate(int pos,String bookid,String status);
    void delete(int pos);
}
