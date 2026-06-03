package com.product.sfa.utils.sqlite.model.merchandisingdatamodel;

public class ItemPricingProductDataModel {
    String transaction_id,prd_id,prd_code,prd_name,cust_id,prd_cat_ID,prd_sct_ID, prd_loc_name,case_qty,pricing_header_id,stock_type;
    int id,index;

    public String getTransaction_id() {
        return transaction_id;
    }

    public void setTransaction_id(String transaction_id) {
        this.transaction_id = transaction_id;
    }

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

    public String getPrd_sct_ID() {
        return prd_sct_ID;
    }

    public void setPrd_sct_ID(String prd_sct_ID) {
        this.prd_sct_ID = prd_sct_ID;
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

    public String getPricing_header_id() {
        return pricing_header_id;
    }

    public void setPricing_header_id(String pricing_header_id) {
        this.pricing_header_id = pricing_header_id;
    }

    public String getStock_type() {
        return stock_type;
    }

    public void setStock_type(String stock_type) {
        this.stock_type = stock_type;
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
