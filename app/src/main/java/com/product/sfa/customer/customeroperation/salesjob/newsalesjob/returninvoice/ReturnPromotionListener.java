package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice;

public interface ReturnPromotionListener {
    void PlusPressed(int pos);
    //    void TextChange(int pos,String flag,int index,String val);
    void SaveData(String Comment,String isPage,String date);
}


