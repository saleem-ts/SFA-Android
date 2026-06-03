package com.product.sfa.promotion;

public interface PromotionListListener {
    void PlusPressed(int pos);
    //    void TextChange(int pos,String flag,int index,String val);
    void SaveData(String Comment,String isPage,String date,String pKey);
}


