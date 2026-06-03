package com.product.sfa.lmd.Inventory.lmdloadout.notprocessed;

public interface LoadOutFragmentListener {

    void Confirm (String s1HUom, String s1LUom,String s1HQty,String s1LQty, String s2HUom,
                  String s2LUom,String s2HQty,String s2LQty,String excessQty, int pos,int index,String reasonId);

}
