package com.product.sfa.customer.customeroperation.salesjob.offtakesalesnew;


public interface OffTakeSalesListener {
   // void PlusPressed(int pos);
    //    void TextChange(int pos,String flag,int index,String val);
    void SaveData(String Comment,String isPage,String date);
    void OpenPopup(int pos ,int index);
    void confirm(String tranHUom,String tranLUom,String tranHQty,String tranLQty,int pos,int index,String excess,String ItemID);

}


