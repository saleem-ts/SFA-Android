package com.product.sfa.customer.customeroperation.startexitprocess;

public interface ManualStartCancelListener {
    void Cancel();
    void overRideOnline(String cusId,String type,String radius,String currRadius);
}
