package com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail;

import android.graphics.Bitmap;

public interface InvoiceSummaryDeliveryListener {
        void PlusPressed(int pos);
        //void SaveData(String Comment,String isPage);
        void SaveData(String Comment, String paymode, String amount, Bitmap img, Bitmap imgReceipt, String remark,String transCurrency,String transAmt);
        void SaveData(String Comment, String paymode, String amount, Bitmap img, Bitmap imgReceipt, String remark);

}
