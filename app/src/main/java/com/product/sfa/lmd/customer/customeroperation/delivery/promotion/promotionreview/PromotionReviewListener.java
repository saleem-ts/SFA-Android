package com.product.sfa.lmd.customer.customeroperation.delivery.promotion.promotionreview;

public interface PromotionReviewListener {
    void PlusPressed(int pos);
    //    void TextChange(int pos,String flag,int index,String val);
    void SaveData(String Comment,String isPage,String date,String pKey);
}


