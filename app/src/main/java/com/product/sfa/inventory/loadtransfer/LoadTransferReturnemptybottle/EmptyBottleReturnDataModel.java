package com.product.sfa.inventory.loadtransfer.LoadTransferReturnemptybottle;

public class EmptyBottleReturnDataModel {
    String ItemCode;

    public String getAdj_qty() {
        return adj_qty;
    }

    public void setAdj_qty(String adj_qty) {
        this.adj_qty = adj_qty;
    }

    String adj_qty;

    public String getCatid() {
        return catid;
    }

    public void setCatid(String catid) {
        this.catid = catid;
    }

    public String getSubcatid() {
        return subcatid;
    }

    public void setSubcatid(String subcatid) {
        this.subcatid = subcatid;
    }

    String catid,subcatid;


    public Integer getpKey() {
        return pKey;
    }

    public void setpKey(Integer pKey) {
        this.pKey = pKey;
    }

    Integer pKey;

    public String getLoad_out_header_id() {
        return Load_out_header_id;
    }

    public void setLoad_out_header_id(String load_out_header_id) {
        Load_out_header_id = load_out_header_id;
    }

    String Load_out_header_id;

    public String getIndex() {
        return index;
    }

    public void setIndex(String index) {
        this.index = index;
    }

    String index;

    public String getSys_qty() {
        return Sys_qty;
    }

    public void setSys_qty(String sys_qty) {
        Sys_qty = sys_qty;
    }

    String Sys_qty;

    public String getBal_Qty() {
        return bal_Qty;
    }

    public void setBal_Qty(String bal_Qty) {
        this.bal_Qty = bal_Qty;
    }

    String bal_Qty;

    public String getReturn_qty() {
        return return_qty;
    }

    public void setReturn_qty(String return_qty) {
        this.return_qty = return_qty;
    }

    String return_qty;

    public String getReturn_qty_du() {
        return return_qty_du;
    }

    public void setReturn_qty_du(String return_qty_du) {
        this.return_qty_du = return_qty_du;
    }

    String return_qty_du;

    public String getItemCode() {
        return ItemCode;
    }

    public void setItemCode(String itemCode) {
        ItemCode = itemCode;
    }

    public String getItemname() {
        return Itemname;
    }

    public void setItemname(String itemname) {
        Itemname = itemname;
    }

    String Itemname;

    public String getItemID() {
        return ItemID;
    }

    public void setItemID(String itemID) {
        ItemID = itemID;
    }

    String ItemID;
}
