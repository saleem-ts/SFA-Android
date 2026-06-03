package com.product.sfa.customer.customeroperation.startexitprocess;

import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;

import java.util.ArrayList;

public interface StartDayListener {
    void ExitSuccessful(String date, String time,String udpID);
    void RejectedStatus();
    void importDatabase(String dbURL);
}
