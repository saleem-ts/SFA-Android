package com.product.sfa.lmd.customer.customeroperation.Return;

import android.graphics.Bitmap;

public interface NewPreviousReturnListenerLMD {
    void TextChange(int pos,int index, String val);
    void cancel(int pos,String prmtrnid,int type);
    void PopUp(int pos);
    void Save(String Comment, String amount, Bitmap img);
}
