package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice;

import com.product.sfa.utils.spinner.SpinnerDataModelUOM;

import java.util.ArrayList;

public class ReturnPromotionDataModel {
    String itemName;

    public String getItemName_ar() {
        return itemName_ar;
    }

    public void setItemName_ar(String itemName_ar) {
        this.itemName_ar = itemName_ar;
    }

    String itemName_ar;
    String total_sales_qty;

    public String getTotal_sales_qty() {
        return total_sales_qty;
    }

    public void setTotal_sales_qty(String total_sales_qty) {
        this.total_sales_qty = total_sales_qty;
    }

    String case_sales_qty;
    String piece_sales_qty;
    String case_qual_qty;
    String piece_qual_qty;
    String case_assign_qty;
    String piece_assign_qty;

    public String getCase_assign_uom() {
        return case_assign_uom;
    }

    public void setCase_assign_uom(String case_assign_uom) {
        this.case_assign_uom = case_assign_uom;
    }

    public String getPiece_assign_uom() {
        return piece_assign_uom;
    }

    public void setPiece_assign_uom(String piece_assign_uom) {
        this.piece_assign_uom = piece_assign_uom;
    }

    String case_assign_uom;
    String piece_assign_uom;
    String case_bb_qty,piece_bb_qty,sal_id,sal_itm_id,ElgQty;
    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
    private String selectedHigherUom;
    private String selectedHigherUomName;
    private String selectedLowerUom;
    private String selectedLowerUomName;
    private String HigherUpc;
    private String LowerUpc;
    private String spec,Weighing_item;
    String case_assign_uomId;
    String piece_assign_uomId;
    private int index;

    public String getWeighing_item() {
        return Weighing_item;
    }

    public void setWeighing_item(String weighing_item) {
        Weighing_item = weighing_item;
    }

    public String getSelectedHigherUomName() {
        return selectedHigherUomName;
    }

    public void setSelectedHigherUomName(String selectedHigherUomName) {
        this.selectedHigherUomName = selectedHigherUomName;
    }

    public String getSelectedLowerUomName() {
        return selectedLowerUomName;
    }

    public void setSelectedLowerUomName(String selectedLowerUomName) {
        this.selectedLowerUomName = selectedLowerUomName;
    }

    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public String getCase_assign_uomId() {
        return case_assign_uomId;
    }

    public void setCase_assign_uomId(String case_assign_uomId) {
        this.case_assign_uomId = case_assign_uomId;
    }

    public String getPiece_assign_uomId() {
        return piece_assign_uomId;
    }

    public void setPiece_assign_uomId(String piece_assign_uomId) {
        this.piece_assign_uomId = piece_assign_uomId;
    }

    public String getSpec() {
        return spec;
    }

    public void setSpec(String spec) {
        this.spec = spec;
    }

    public void setUomList(ArrayList<SpinnerDataModelUOM> uomList) {
        this.uomList = uomList;
    }

    public String getSelectedHigherUom() {
        return selectedHigherUom;
    }

    public void setSelectedHigherUom(String selectedHigherUom) {
        this.selectedHigherUom = selectedHigherUom;
    }

    public String getSelectedLowerUom() {
        return selectedLowerUom;
    }

    public void setSelectedLowerUom(String selectedLowerUom) {
        this.selectedLowerUom = selectedLowerUom;
    }

    public String getHigherUpc() {
        return HigherUpc;
    }

    public void setHigherUpc(String higherUpc) {
        HigherUpc = higherUpc;
    }

    public String getLowerUpc() {
        return LowerUpc;
    }

    public void setLowerUpc(String lowerUpc) {
        LowerUpc = lowerUpc;
    }

    public ArrayList<SpinnerDataModelUOM> getUomList() {
        return uomList;
    }


    public String getElgQty() {
        return ElgQty;
    }

    public void setElgQty(String elgQty) {
        ElgQty = elgQty;
    }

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

    String itmcode;

    public String getItmcode() {
        return itmcode;
    }

    public void setItmcode(String itmcode) {
        this.itmcode = itmcode;
    }
}
