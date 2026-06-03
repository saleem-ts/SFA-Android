package com.product.sfa.merchandisingothers.customerrequest;

public interface CustomerRequestImgListener {
    void captureImage();
    void showImage(int pos, String flag);
    void showImage(int pos, String flag,String img);
    void deleteImage(int pos);
}
