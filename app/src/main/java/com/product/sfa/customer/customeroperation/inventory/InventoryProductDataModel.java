package com.product.sfa.customer.customeroperation.inventory;

public class InventoryProductDataModel {
    String inv_header_id,prd_id,prd_code,prd_name,cust_id,prd_cat_ID,prd_cat_name,prd_sct_ID,prd_sct_name,prd_brd_ID,prd_brd_name,
            exp_date,batch_code, prd_loc_name,case_qty,pieces_qty,prd_loc_id,sub_code,totalQty,remarks,uomId,transactionId,quantity;

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getUomId() {
        return uomId;
    }

    public void setUomId(String uomId) {
        this.uomId = uomId;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public String getTotalQty() {
        return totalQty;
    }

    public String getInv_header_id() {
        return inv_header_id;
    }

    public void setInv_header_id(String inv_header_id) {
        this.inv_header_id = inv_header_id;
    }

    public void setTotalQty(String totalQty) {
        this.totalQty = totalQty;
    }

    public String getSub_code() {
        return sub_code;
    }

    public void setSub_code(String sub_code) {
        this.sub_code = sub_code;
    }

    int id,index;

    public String getPrd_id() {
        return prd_id;
    }

    public void setPrd_id(String prd_id) {
        this.prd_id = prd_id;
    }

    public String getPrd_code() {
        return prd_code;
    }

    public void setPrd_code(String prd_code) {
        this.prd_code = prd_code;
    }

    public String getPrd_name() {
        return prd_name;
    }

    public void setPrd_name(String prd_name) {
        this.prd_name = prd_name;
    }

    public String getCust_id() {
        return cust_id;
    }

    public void setCust_id(String cust_id) {
        this.cust_id = cust_id;
    }

    public String getPrd_cat_ID() {
        return prd_cat_ID;
    }

    public void setPrd_cat_ID(String prd_cat_ID) {
        this.prd_cat_ID = prd_cat_ID;
    }

    public String getPrd_cat_name() {
        return prd_cat_name;
    }

    public void setPrd_cat_name(String prd_cat_name) {
        this.prd_cat_name = prd_cat_name;
    }

    public String getPrd_sct_ID() {
        return prd_sct_ID;
    }

    public void setPrd_sct_ID(String prd_sct_ID) {
        this.prd_sct_ID = prd_sct_ID;
    }

    public String getPrd_sct_name() {
        return prd_sct_name;
    }

    public void setPrd_sct_name(String prd_sct_name) {
        this.prd_sct_name = prd_sct_name;
    }

    public String getPrd_brd_ID() {
        return prd_brd_ID;
    }

    public void setPrd_brd_ID(String prd_brd_ID) {
        this.prd_brd_ID = prd_brd_ID;
    }

    public String getPrd_brd_name() {
        return prd_brd_name;
    }

    public void setPrd_brd_name(String prd_brd_name) {
        this.prd_brd_name = prd_brd_name;
    }

    public String getExp_date() {
        return exp_date;
    }

    public void setExp_date(String exp_date) {
        this.exp_date = exp_date;
    }

    public String getBatch_code() {
        return batch_code;
    }

    public void setBatch_code(String batch_code) {
        this.batch_code = batch_code;
    }

    public String getPrd_loc_name() {
        return prd_loc_name;
    }

    public void setPrd_loc_name(String prd_loc_name) {
        this.prd_loc_name = prd_loc_name;
    }

    public String getCase_qty() {
        return case_qty;
    }

    public void setCase_qty(String case_qty) {
        this.case_qty = case_qty;
    }

    public String getPieces_qty() {
        return pieces_qty;
    }

    public void setPieces_qty(String pieces_qty) {
        this.pieces_qty = pieces_qty;
    }

    public String getPrd_loc_id() {
        return prd_loc_id;
    }

    public void setPrd_loc_id(String prd_loc_id) {
        this.prd_loc_id = prd_loc_id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }
}
