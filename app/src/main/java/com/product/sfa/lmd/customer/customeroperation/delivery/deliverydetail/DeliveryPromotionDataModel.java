package com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail;

public class DeliveryPromotionDataModel {
    String itemName,case_sales_qty,piece_sales_qty,case_qual_qty,piece_qual_qty,case_assign_qty,piece_assign_qty,item_code;
    String case_bb_qty,piece_bb_qty,sal_id,sal_itm_id,spec;

    public String getItem_code() {
        return item_code;
    }

    public void setItem_code(String item_code) {
        this.item_code = item_code;
    }

    private String  finHUomUpc;
    private String  finLUomUpc;

    public String getSpec() {
        return spec;
    }

    public void setSpec(String spec) {
        this.spec = spec;
    }

    private String  finHUomName;
    private String  finLUomName;
    private String finHUom;
    private String weighing_item;

    public String getWeighing_item() {
        return weighing_item;
    }

    public void setWeighing_item(String weighing_item) {
        this.weighing_item = weighing_item;
    }

    public String getFinHUomUpc() {
        return finHUomUpc;
    }

    public void setFinHUomUpc(String finHUomUpc) {
        this.finHUomUpc = finHUomUpc;
    }

    public String getFinLUomUpc() {
        return finLUomUpc;
    }

    public void setFinLUomUpc(String finLUomUpc) {
        this.finLUomUpc = finLUomUpc;
    }

    public String getFinHUomName() {
        return finHUomName;
    }

    public void setFinHUomName(String finHUomName) {
        this.finHUomName = finHUomName;
    }

    public String getFinLUomName() {
        return finLUomName;
    }

    public void setFinLUomName(String finLUomName) {
        this.finLUomName = finLUomName;
    }

    public String getFinHUom() {
        return finHUom;
    }

    public void setFinHUom(String finHUom) {
        this.finHUom = finHUom;
    }

    public String getFinHQty() {
        return finHQty;
    }

    public void setFinHQty(String finHQty) {
        this.finHQty = finHQty;
    }

    public String getFinLQty() {
        return finLQty;
    }

    public void setFinLQty(String finLQty) {
        this.finLQty = finLQty;
    }

    public String getFinLUom() {
        return finLUom;
    }

    public void setFinLUom(String finLUom) {
        this.finLUom = finLUom;
    }

    private String finHQty,collected;

    public String getCollected() {
        return collected;
    }

    public void setCollected(String collected) {
        this.collected = collected;
    }

    private String finLQty;
    private String finLUom;

    public String getSal_id() {
        return sal_id;
    }

    public void setSal_id(String sal_id) {
        this.sal_id = sal_id;
    }

    public String getSal_itm_id() {
        return sal_itm_id;
    }

    public void setSal_itm_id(String sal_itm_id) {
        this.sal_itm_id = sal_itm_id;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getCase_sales_qty() {
        return case_sales_qty;
    }

    public void setCase_sales_qty(String case_sales_qty) {
        this.case_sales_qty = case_sales_qty;
    }

    public String getPiece_sales_qty() {
        return piece_sales_qty;
    }

    public void setPiece_sales_qty(String piece_sales_qty) {
        this.piece_sales_qty = piece_sales_qty;
    }

    public String getCase_qual_qty() {
        return case_qual_qty;
    }

    public void setCase_qual_qty(String case_qual_qty) {
        this.case_qual_qty = case_qual_qty;
    }

    public String getPiece_qual_qty() {
        return piece_qual_qty;
    }

    public void setPiece_qual_qty(String piece_qual_qty) {
        this.piece_qual_qty = piece_qual_qty;
    }

    public String getCase_assign_qty() {
        return case_assign_qty;
    }

    public void setCase_assign_qty(String case_assign_qty) {
        this.case_assign_qty = case_assign_qty;
    }

    public String getPiece_assign_qty() {
        return piece_assign_qty;
    }

    public void setPiece_assign_qty(String piece_assign_qty) {
        this.piece_assign_qty = piece_assign_qty;
    }

    public String getCase_bb_qty() {
        return case_bb_qty;
    }

    public void setCase_bb_qty(String case_bb_qty) {
        this.case_bb_qty = case_bb_qty;
    }

    public String getPiece_bb_qty() {
        return piece_bb_qty;
    }

    public void setPiece_bb_qty(String piece_bb_qty) {
        this.piece_bb_qty = piece_bb_qty;
    }
}

