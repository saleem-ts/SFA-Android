package com.product.sfa.inventory.VanToVanTransfer;

public interface VanToVanListener {

    void PlusHPressed(int pos, int index, String value);
    void PlusLPressed(int pos, int index, String value);
    void MinusHPressed(int pos, int index, String value);
    void MinusLPressed(int pos, int index, String value);
    //    void TextChange(int pos,String flag,int index,String val);
    void SaveData(String Comment,String isPage,String date);
}

