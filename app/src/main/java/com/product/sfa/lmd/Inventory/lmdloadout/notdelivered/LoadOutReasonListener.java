package com.product.sfa.lmd.Inventory.lmdloadout.notdelivered;

public interface LoadOutReasonListener {
    void SerialData(int pos,String reasonId);
    void delete(int pos);
}
