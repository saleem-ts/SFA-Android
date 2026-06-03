package com.product.sfa.lmd.Inventory.loadin;

public interface LoadInDetailsLMDListener {
    void PlusPressed(int pos,int index, String val,String flag);
    void MinusPressed(int pos,int index, String val,String flag);
//    void TextChange(int pos, String flag, int index, String val);
//    void SaveData(String Comment,String isPage);

    void OpenPopup(int pos ,int index);
    void confirm(String adjHUom,String adjLUom,String adjHQty,String adjLQty,String LoadInHUom,String LoadInLUom,String LoadInHQty,String LoadInLQty,String ReasonId,int pos,int index);
}

