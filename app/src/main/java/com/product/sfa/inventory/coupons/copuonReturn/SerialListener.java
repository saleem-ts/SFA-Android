package com.product.sfa.inventory.coupons.copuonReturn;

public interface SerialListener {
    void SerialDataupdate(int pos,String bookid,String status);
    void delete(int pos);
}
