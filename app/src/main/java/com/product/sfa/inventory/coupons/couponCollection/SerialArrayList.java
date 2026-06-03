package com.product.sfa.inventory.coupons.couponCollection;

public class SerialArrayList {
    String cpb_ID;
    String cpb_Cph_ID;
    String cpb_Cpd_ID;
    String header_id,RetQty,balance;
    public String getBalance() {
        return balance;
    }

    public void setBalance(String balance) {
        this.balance = balance;
    }

    public String getRetQty() {
        return RetQty;
    }

    public void setRetQty(String retQty) {
        RetQty = retQty;
    }
    public String getCph_ID() {
        return Cph_ID;
    }

    public void setCph_ID(String cph_ID) {
        Cph_ID = cph_ID;
    }

    String Cph_ID;
    String cpm_Code;
    String cpm_NoOfLeaf;

    public String getCpm_NoOfLeaf() {
        return cpm_NoOfLeaf;
    }

    public void setCpm_NoOfLeaf(String cpm_NoOfLeaf) {
        this.cpm_NoOfLeaf = cpm_NoOfLeaf;
    }


    public String getCpm_Code() {
        return cpm_Code;
    }

    public void setCpm_Code(String cpm_Code) {
        this.cpm_Code = cpm_Code;
    }

    public String getLeafCount() {
        return leafCount;
    }

    public void setLeafCount(String leafCount) {
        this.leafCount = leafCount;
    }

    String leafCount;
    String  crb_ID;
    String crb_crh_ID;

    public String getCrb_ID() {
        return crb_ID;
    }

    public void setCrb_ID(String crb_ID) {
        this.crb_ID = crb_ID;
    }

    public String getCrb_crh_ID() {
        return crb_crh_ID;
    }

    public void setCrb_crh_ID(String crb_crh_ID) {
        this.crb_crh_ID = crb_crh_ID;
    }

    public String getCrb_crd_ID() {
        return crb_crd_ID;
    }

    public void setCrb_crd_ID(String crb_crd_ID) {
        this.crb_crd_ID = crb_crd_ID;
    }

    public String getCrb_BookNumber() {
        return crb_BookNumber;
    }

    public void setCrb_BookNumber(String crb_BookNumber) {
        this.crb_BookNumber = crb_BookNumber;
    }

    String crb_crd_ID;
    String crb_BookNumber;

    public String getHeader_id() {
        return header_id;
    }

    public void setHeader_id(String header_id) {
        this.header_id = header_id;
    }

    public String getCreated_date() {
        return created_date;
    }

    public void setCreated_date(String created_date) {
        this.created_date = created_date;
    }

    public String getCreated_time() {
        return created_time;
    }

    public void setCreated_time(String created_time) {
        this.created_time = created_time;
    }

    public String getCreated_date_new() {
        return created_date_new;
    }

    public void setCreated_date_new(String created_date_new) {
        this.created_date_new = created_date_new;
    }

    String created_date;
    String created_time;
    String created_date_new;

    public String getCus_ID() {
        return cus_ID;
    }

    public void setCus_ID(String cus_ID) {
        this.cus_ID = cus_ID;
    }

    String cus_ID;

    public String getQty() {
        return qty;
    }

    public void setQty(String qty) {
        this.qty = qty;
    }

    String qty;

    public String getCpm_Name() {
        return cpm_Name;
    }

    public void setCpm_Name(String cpm_Name) {
        this.cpm_Name = cpm_Name;
    }

    String cpm_Name;

    public String getCpm_ArName() {
        return cpm_ArName;
    }

    public void setCpm_ArName(String cpm_ArName) {
        this.cpm_ArName = cpm_ArName;
    }

    String cpm_ArName;

    public String getHeaderstatus() {
        return headerstatus;
    }

    public void setHeaderstatus(String headerstatus) {
        this.headerstatus = headerstatus;
    }

    String headerstatus;

    public String getCpb_Cpd_ID() {
        return cpb_Cpd_ID;
    }

    public void setCpb_Cpd_ID(String cpb_Cpd_ID) {
        this.cpb_Cpd_ID = cpb_Cpd_ID;
    }

    String cpb_Cpm_ID;

    public String getCpb_Cpm_ID() {
        return cpb_Cpm_ID;
    }

    public void setCpb_Cpm_ID(String cpb_Cpm_ID) {
        this.cpb_Cpm_ID = cpb_Cpm_ID;
    }

    String cpb_BookNumber;
    String Status;

    public String getIsChecked() {
        return IsChecked;
    }

    public void setIsChecked(String isChecked) {
        IsChecked = isChecked;
    }

    String IsChecked;

    public String getCpb_ID() {
        return cpb_ID;
    }

    public void setCpb_ID(String cpb_ID) {
        this.cpb_ID = cpb_ID;
    }

    public String getCpb_Cph_ID() {
        return cpb_Cph_ID;
    }

    public void setCpb_Cph_ID(String cpb_Cph_ID) {
        this.cpb_Cph_ID = cpb_Cph_ID;
    }



    public String getCpb_BookNumber() {
        return cpb_BookNumber;
    }

    public void setCpb_BookNumber(String cpb_BookNumber) {
        this.cpb_BookNumber = cpb_BookNumber;
    }

    public String getStatus() {
        return Status;
    }

    public void setStatus(String status) {
        Status = status;
    }

    public void toggleChecked() {
        if ("Y".equals(this.IsChecked)) {
            this.IsChecked = "N";
        } else {
            this.IsChecked = "Y";
        }
    }

    public String getCbl_BookLeaf() {
        return Cbl_BookLeaf;
    }

    public void setCbl_BookLeaf(String cbl_BookLeaf) {
        Cbl_BookLeaf = cbl_BookLeaf;
    }

    String Cbl_BookLeaf;

    public String getCbl_ID() {
        return Cbl_ID;
    }

    public void setCbl_ID(String cbl_ID) {
        Cbl_ID = cbl_ID;
    }

    String Cbl_ID;


    String itemID;
    String itemCode;
    String itemName;

    public String getItemID() {
        return itemID;
    }

    public void setItemID(String itemID) {
        this.itemID = itemID;
    }

    public String getItemCode() {
        return itemCode;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getItemQty() {
        return itemQty;
    }

    public void setItemQty(String itemQty) {
        this.itemQty = itemQty;
    }

    public String getItemLineTotal() {
        return itemLineTotal;
    }

    public void setItemLineTotal(String itemLineTotal) {
        this.itemLineTotal = itemLineTotal;
    }

    public String getItemPrice() {
        return itemPrice;
    }

    public void setItemPrice(String itemPrice) {
        this.itemPrice = itemPrice;
    }

    String itemQty;
    String itemLineTotal;
    String itemPrice;

}
