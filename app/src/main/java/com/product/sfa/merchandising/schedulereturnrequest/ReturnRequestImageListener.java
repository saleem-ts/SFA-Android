package com.product.sfa.merchandising.schedulereturnrequest;

public interface ReturnRequestImageListener {
        void confirm1(byte[] byteArray,String reasonId);
        void confirms(byte[] byteArray,String reasonId,String Pos);
        void callPopup(int pos);

}
