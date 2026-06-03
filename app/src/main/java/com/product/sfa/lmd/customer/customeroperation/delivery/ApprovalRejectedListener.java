package com.product.sfa.lmd.customer.customeroperation.delivery;

public interface ApprovalRejectedListener {
    void RejectApproval(int pos, String dlnid1,String transaction_id1,String cusId1,String dspid1,String custype1
            ,String deptid1,String ispickuporders1,String delnumber1,String delnumberloadin1,String type1);
}
