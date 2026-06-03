package com.product.sfa.customer.customeroperation.startexitprocess;

import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;

import java.util.ArrayList;

public interface CustomerStartListener {
    void StartSuccessful(String cus_id, String transaction_Id, String startType, ArrayList<ReasonModel> reasonModel,String key,String pass,ArrayList<ReasonModel> reasonModel2);
    void ExitSuccessful(String cus_id, String transaction_Id);
    void RejectSuccessful(ArrayList<ReasonModel> reasonModel);
    void unScheduleData(String cus_id, String transaction_Id, String startType,ArrayList<ReasonModel> reasonModel);
    void sequenceapprovalpage(String custid,String custcode,String cusname,String cusnamearb,String transcount,String trnid);
    void unScheduleDataApproval(String cus_id, String transaction_Id, String startType);

}
