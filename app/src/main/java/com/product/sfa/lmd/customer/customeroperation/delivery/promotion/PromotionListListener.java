package com.product.sfa.lmd.customer.customeroperation.delivery.promotion;

public interface PromotionListListener {
    void PlusPressed(int pos);
    //    void TextChange(int pos,String flag,int index,String val);
    void SaveData(String Comment,String isPage,String date,String pKey);
}


