package com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail;

import android.graphics.Bitmap;

public interface DeliveryDetailsListener {
    void PlusPressed();
//    void PlusPressed(int pos,int index, String val,String uom);

    void MinusPressed(int pos,int index, String val,String uom);
    void TextChange();
    void SaveData(String Comment,String Paymode, String amount, Bitmap img);
}
