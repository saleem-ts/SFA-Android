package com.product.sfa.fieldservice.servicejob;

import android.graphics.Bitmap;

public interface CashInvoiceSummaryServiceListener {
    void SaveDataWithoutConfirmfromCashscreen(String Comment, String amount, Bitmap img, Bitmap imgReceipt, String key, String pass, String overridetype);

}
