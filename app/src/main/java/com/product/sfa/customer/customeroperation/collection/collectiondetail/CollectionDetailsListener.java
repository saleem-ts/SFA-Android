package com.product.sfa.customer.customeroperation.collection.collectiondetail;

public interface CollectionDetailsListener {
    void PlusPressed(int pos);
//    void TextChange(int pos,String flag,int index,String val);
    void SaveData(String Comment,String isPage,String date,String pKey);
}
