package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary;

import android.graphics.Bitmap;

public interface CashInvoiceSummaryListener {
    //void PlusPressed(int pos);
    //void SaveData(String Comment,String isPage);
    void SaveDataWithoutConfirmfromCashscreen(String Comment, String amount, Bitmap img,Bitmap imgReceipt,String key,String pass,String overridetype);

}
