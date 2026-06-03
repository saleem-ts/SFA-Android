package com.product.sfa.customer.customeroperation.customercoupon;

public interface CouponListener {
    void PlusPressed(int pos);
    void click(String itemid,String position,String itemname,String qty ,String cusid,String transactionid,String Img,String Leafcount);
}
