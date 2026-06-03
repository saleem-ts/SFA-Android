package com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ScheduleReturnRequestDetail;

import com.product.sfa.utils.spinner.SpinnerDataModelUOM;

import java.util.ArrayList;

public class ReturnRequestDetailDataModel {
    public String getInvoice_no() {
        return Invoice_no;
    }

    public void setInvoice_no(String invoice_no) {
        Invoice_no = invoice_no;
    }

    public String Invoice_no;

    public String getTransType() {
        return transType;
    }

    public void setTransType(String transType) {
        this.transType = transType;
    }

    public String transType;
    public String getINV_ID() {
        return INV_ID;
    }

    public void setINV_ID(String INV_ID) {
        this.INV_ID = INV_ID;
    }

    String INV_ID;

    String reasonId,Img;

    public String getImg() {
        return Img;
    }

    public void setImg(String img) {
        Img = img;
    }

    public String getReasonId() {
        return reasonId;
    }

    public void setReasonId(String reasonId) {
        this.reasonId = reasonId;
    }

    String ItemCode;
    String ItemName;
    String Huom;
    String Luom;
    String prd_id;

    public String getIndex() {
        return index;
    }

    public void setIndex(String index) {
        this.index = index;
    }

    String index;
    private String HigherUpc;
    private String LowerUpc;
    private String h_uom_id;
    private String price;
    private String casePrice;
    private String piecePrice;
    String HuomName,LuomName;
    String CaseQty,pieceQty;
    String vatPercent;
    String h_uom_price;
    String spec;

    public String getWeighingItem() {
        return weighingItem;
    }

    public void setWeighingItem(String weighingItem) {
        this.weighingItem = weighingItem;
    }

    String weighingItem;

    public String getSpec() {
        return spec;
    }

    public void setSpec(String spec) {
        this.spec = spec;
    }

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    String l_uom_price;
    String lineTotal;

    int Id;

    public String getLineTotal() {
        return lineTotal;
    }

    public void setLineTotal(String lineTotal) {
        this.lineTotal = lineTotal;
    }

    public byte[] getItem_img() {
        return item_img;
    }

    public void setItem_img(byte[] item_img) {
        this.item_img = item_img;
    }

    byte[] item_img;

    public String getH_uom_price() {
        return h_uom_price;
    }

    public void setH_uom_price(String h_uom_price) {
        this.h_uom_price = h_uom_price;
    }

    public String getL_uom_price() {
        return l_uom_price;
    }

    public void setL_uom_price(String l_uom_price) {
        this.l_uom_price = l_uom_price;
    }

    public String getVatPercent() {
        return vatPercent;
    }

    public void setVatPercent(String vatPercent) {
        this.vatPercent = vatPercent;
    }

    public String getCaseQty() {
        return CaseQty;
    }

    public void setCaseQty(String caseQty) {
        CaseQty = caseQty;
    }

    public String getPieceQty() {
        return pieceQty;
    }

    public void setPieceQty(String pieceQty) {
        this.pieceQty = pieceQty;
    }

    public String getHuomName() {
        return HuomName;
    }

    public void setHuomName(String huomName) {
        HuomName = huomName;
    }

    public String getLuomName() {
        return LuomName;
    }

    public void setLuomName(String luomName) {
        LuomName = luomName;
    }

    public String getL_uom_id() {
        return l_uom_id;
    }

    public void setL_uom_id(String l_uom_id) {
        this.l_uom_id = l_uom_id;
    }

    private String l_uom_id;

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getCasePrice() {
        return casePrice;
    }

    public void setCasePrice(String casePrice) {
        this.casePrice = casePrice;
    }

    public String getPiecePrice() {
        return piecePrice;
    }

    public void setPiecePrice(String piecePrice) {
        this.piecePrice = piecePrice;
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

    public String getH_uom_id() {
        return h_uom_id;
    }

    public void setH_uom_id(String h_uom_id) {
        this.h_uom_id = h_uom_id;
    }

    public String getPrd_id() {
        return prd_id;
    }

    public void setPrd_id(String prd_id) {
        this.prd_id = prd_id;
    }

    public void setUomList(ArrayList<SpinnerDataModelUOM> uomList) {
        this.uomList = uomList;
    }

    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
    private String selectedHigherUom;
    private String selectedLowerUom;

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

    public ArrayList<SpinnerDataModelUOM> getUomList() {
        return uomList;
    }


    public String getItemCode() {
        return ItemCode;
    }

    public void setItemCode(String itemCode) {
        ItemCode = itemCode;
    }

    public String getItemName() {
        return ItemName;
    }

    public void setItemName(String itemName) {
        ItemName = itemName;
    }

    public String getHuom() {
        return Huom;
    }

    public void setHuom(String huom) {
        Huom = huom;
    }

    public String getLuom() {
        return Luom;
    }

    public void setLuom(String luom) {
        Luom = luom;
    }

    public String getHQty() {
        return HQty;
    }

    public void setHQty(String HQty) {
        this.HQty = HQty;
    }

    public String getLQty() {
        return LQty;
    }

    public void setLQty(String LQty) {
        this.LQty = LQty;
    }

    String HQty;
    String LQty;


}
