package com.product.sfa.customer.customeroperation.salesjob.selectinvoice.Promotion;

public interface PromotionReviewListener {
    void PlusPressed(int pos);
    void confirm(String hQty,String lQty,int pos,String reasonId);

}
