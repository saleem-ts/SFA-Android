package com.product.sfa.inventory.loadtransfer.batch.BadReturnBatch;

public class LoadTransferBRBatchDataModel {
  String id;

    public String getHeaderId() {
        return headerId;
    }

    public void setHeaderId(String headerId) {
        this.headerId = headerId;
    }

    public String getVan_stk_qty() {
        return van_stk_qty;
    }

    public void setVan_stk_qty(String van_stk_qty) {
        this.van_stk_qty = van_stk_qty;
    }

    String headerId,van_stk_qty;
    String item_id;
    String batch_date;
    String batch_no;
    String batch_uom;
    String lih_id;
    String sys_qty;
    String adj_qty;
    String li_qty;
    String dsp_detail_id;
    String dsp_serial_id;

    public String getChecked() {
        return checked;
    }

    public void setChecked(String checked) {
        this.checked = checked;
    }

    String checked;


    public String getBatchqty() {
        return batchqty;
    }

    public void setBatchqty(String batchqty) {
        this.batchqty = batchqty;
    }

    String batchqty;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getItem_id() {
        return item_id;
    }

    public void setItem_id(String item_id) {
        this.item_id = item_id;
    }

    public String getBatch_date() {
        return batch_date;
    }

    public void setBatch_date(String batch_date) {
        this.batch_date = batch_date;
    }

    public String getBatch_no() {
        return batch_no;
    }

    public void setBatch_no(String batch_no) {
        this.batch_no = batch_no;
    }

    public String getBatch_uom() {
        return batch_uom;
    }

    public void setBatch_uom(String batch_uom) {
        this.batch_uom = batch_uom;
    }

    public String getLih_id() {
        return lih_id;
    }

    public void setLih_id(String lih_id) {
        this.lih_id = lih_id;
    }

    public String getSys_qty() {
        return sys_qty;
    }

    public void setSys_qty(String sys_qty) {
        this.sys_qty = sys_qty;
    }

    public String getAdj_qty() {
        return adj_qty;
    }

    public void setAdj_qty(String adj_qty) {
        this.adj_qty = adj_qty;
    }

    public String getLi_qty() {
        return li_qty;
    }

    public void setLi_qty(String li_qty) {
        this.li_qty = li_qty;
    }

    public String getDsp_detail_id() {
        return dsp_detail_id;
    }

    public void setDsp_detail_id(String dsp_detail_id) {
        this.dsp_detail_id = dsp_detail_id;
    }

    public String getDsp_serial_id() {
        return dsp_serial_id;
    }

    public void setDsp_serial_id(String dsp_serial_id) {
        this.dsp_serial_id = dsp_serial_id;
    }

    public String getLine_number() {
        return line_number;
    }

    public void setLine_number(String line_number) {
        this.line_number = line_number;
    }

    public String getCreated_date() {
        return created_date;
    }

    public void setCreated_date(String created_date) {
        this.created_date = created_date;
    }

    public String getCreated_by() {
        return created_by;
    }

    public void setCreated_by(String created_by) {
        this.created_by = created_by;
    }

    public String getModified_date() {
        return modified_date;
    }

    public void setModified_date(String modified_date) {
        this.modified_date = modified_date;
    }

    public String getModified_by() {
        return modified_by;
    }

    public void setModified_by(String modified_by) {
        this.modified_by = modified_by;
    }

    String line_number;
    String created_date;
    String created_by;
    String modified_date;
    String modified_by;

    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    int index;

}

