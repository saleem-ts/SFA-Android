package com.product.sfa;

import android.graphics.Bitmap;

public interface ServiceJobSummaryListener {
    void SaveDataCash(String payType,String subTotal);
    void SaveDataConfirm(String Comment, String amount, Bitmap img,Bitmap imgReceipt,String PaymentType,String Status_type,String actionType);
}
