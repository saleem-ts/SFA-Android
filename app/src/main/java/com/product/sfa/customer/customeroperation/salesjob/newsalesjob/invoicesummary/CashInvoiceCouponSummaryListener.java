package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary;

import android.graphics.Bitmap;

public interface CashInvoiceCouponSummaryListener {
    //void PlusPressed(int pos);
    //void SaveData(String Comment,String isPage);
    void SaveData( String amount,String cusid,String transid,String imgReceipt, String imgReceipt2);

}
