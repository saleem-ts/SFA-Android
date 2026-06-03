package com.product.sfa.inventory.loadin.loadindetails;

public interface LoadInDetailsListener {
    void PlusPressed(int pos,int index, String val,String flag);
    void MinusPressed(int pos,int index, String val,String flag);
//    void TextChange(int pos, String flag, int index, String val);
//    void SaveData(String Comment,String isPage);

    void OpenPopup(int pos ,int index);
    void confirm(String adjHUom,String adjLUom,String adjHQty,String adjLQty,String LoadInHUom,String LoadInLUom,String LoadInHQty,String LoadInLQty,int pos,int index);
}
