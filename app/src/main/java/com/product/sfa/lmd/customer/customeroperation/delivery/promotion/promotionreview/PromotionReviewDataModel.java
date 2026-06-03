package com.product.sfa.lmd.customer.customeroperation.delivery.promotion.promotionreview;

import com.product.sfa.utils.spinner.SpinnerDataModelUOM;

import java.util.ArrayList;

public class PromotionReviewDataModel {
    String itemName;
    String prd_code,spec;

    public String getSpec() {
        return spec;
    }

    public void setSpec(String spec) {
        this.spec = spec;
    }

    public String getVan_stk_total() {
        return van_stk_total;
    }

    public void setVan_stk_total(String van_stk_total) {
        this.van_stk_total = van_stk_total;
    }

    String van_stk_total;

    public String getPrd_code() {
        return prd_code;
    }

    public void setPrd_code(String prd_code) {
        this.prd_code = prd_code;
    }

    String upc,enteredtotal,enteredtotalQty;

    public String getEnteredtotal() {
        return enteredtotal;
    }

    public void setEnteredtotal(String enteredtotal) {
        this.enteredtotal = enteredtotal;
    }

    public String getEnteredtotalQty() {
        return enteredtotalQty;
    }

    public void setEnteredtotalQty(String enteredtotalQty) {
        this.enteredtotalQty = enteredtotalQty;
    }

    String soldCsQty;
    String soldtotQty;
    String vanstkhuomname;
    String vanstkluomname;

    public String getPrm_Eligibility() {
        return prm_Eligibility;
    }

    public void setPrm_Eligibility(String prm_Eligibility) {
        this.prm_Eligibility = prm_Eligibility;
    }

    String prm_Eligibility;

    public String getTotalpieceqty() {
        return totalpieceqty;
    }

    public void setTotalpieceqty(String totalpieceqty) {
        this.totalpieceqty = totalpieceqty;
    }

    String totalpieceqty;

    public String getVanstkluomname() {
        return vanstkluomname;
    }

    public void setVanstkluomname(String vanstkluomname) {
        this.vanstkluomname = vanstkluomname;
    }

    public String getVanstkhuomname() {
        return vanstkhuomname;
    }

    public void setVanstkhuomname(String vanstkhuomname) {
        this.vanstkhuomname = vanstkhuomname;
    }

    public String getSoldtotQty() {
        return soldtotQty;
    }

    public void setSoldtotQty(String soldtotQty) {
        this.soldtotQty = soldtotQty;
    }

    String pcQty;
    String assCaseQty;
    String assPieceQty;
    String itemCode;
    String cs;
    String pc;
    String VanStkcsqty;
    String VanStkpcqty;
    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
    private String selectedHigherUom;
    private String selectedLowerUom;
    private String HigherUpc;
    private String LowerUpc;

    public ArrayList<SpinnerDataModelUOM> getUomList() {
        return uomList;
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

    public String getVanStkcsqty() {
        return VanStkcsqty;
    }

    public void setVanStkcsqty(String vanStkcsqty) {
        VanStkcsqty = vanStkcsqty;
    }

    public String getVanStkpcqty() {
        return VanStkpcqty;
    }

    public void setVanStkpcqty(String vanStkpcqty) {
        VanStkpcqty = vanStkpcqty;
    }

    String csplus;
    String csminus;
    String pcplus;
    String disc;
    String tvdisc;
    String promotionType;
    String index;

    public String getPieceprice() {
        return pieceprice;
    }

    public void setPieceprice(String pieceprice) {
        this.pieceprice = pieceprice;
    }

    String pieceprice;
    String caseprice;

    public String getCaseprice() {
        return caseprice;
    }

    public void setCaseprice(String caseprice) {
        this.caseprice = caseprice;
    }

    public String getPromotionType() {
        return promotionType;
    }

    public void setPromotionType(String promotionType) {
        this.promotionType = promotionType;
    }

    public String getIndex() {
        return index;
    }

    public void setIndex(String index) {
        this.index = index;
    }

    public String getTvdisc() {
        return tvdisc;
    }

    public void setTvdisc(String tvdisc) {
        this.tvdisc = tvdisc;
    }

    public String getDisc() {
        return disc;
    }

    public void setDisc(String disc) {
        this.disc = disc;
    }

    public String getCsplus() {
        return csplus;
    }

    public void setCsplus(String csplus) {
        this.csplus = csplus;
    }

    public String getCsminus() {
        return csminus;
    }

    public void setCsminus(String csminus) {
        this.csminus = csminus;
    }

    public String getPcplus() {
        return pcplus;
    }

    public void setPcplus(String pcplus) {
        this.pcplus = pcplus;
    }

    public String getPcminus() {
        return pcminus;
    }

    public void setPcminus(String pcminus) {
        this.pcminus = pcminus;
    }

    String pcminus;

    public String getCs() {
        return cs;
    }

    public void setCs(String cs) {
        this.cs = cs;
    }

    public String getPc() {
        return pc;
    }

    public void setPc(String pc) {
        this.pc = pc;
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

    public String getUpc() {
        return upc;
    }

    public void setUpc(String upc) {
        this.upc = upc;
    }

    public String getSoldCsQty() {
        return soldCsQty;
    }

    public void setSoldCsQty(String soldCsQty) {
        this.soldCsQty = soldCsQty;
    }

    public String getPcQty() {
        return pcQty;
    }

    public void setPcQty(String pcQty) {
        this.pcQty = pcQty;
    }

    public String getAssCaseQty() {
        return assCaseQty;
    }

    public void setAssCaseQty(String assCaseQty) {
        this.assCaseQty = assCaseQty;
    }

    public String getAssPieceQty() {
        return assPieceQty;
    }

    public void setAssPieceQty(String assPieceQty) {
        this.assPieceQty = assPieceQty;
    }

    //arya

    String Itm_code, Itm_name, CsAssQty, PcAssQty, TotPc;
    String Cs_SQty, Pc_SQty;

    public String getItm_code() {
        return Itm_code;
    }

    public void setItm_code(String itm_code) {
        Itm_code = itm_code;
    }

    public String getItm_name() {
        return Itm_name;
    }

    public void setItm_name(String itm_name) {
        Itm_name = itm_name;
    }

    public String getCsAssQty() {
        return CsAssQty;
    }

    public void setCsAssQty(String csAssQty) {
        CsAssQty = csAssQty;
    }

    public String getPcAssQty() {
        return PcAssQty;
    }

    public void setPcAssQty(String pcAssQty) {
        PcAssQty = pcAssQty;
    }

    public String getCs_SQty() {
        return Cs_SQty;
    }

    public void setCs_SQty(String cs_SQty) {
        Cs_SQty = cs_SQty;
    }

    public String getPc_SQty() {
        return Pc_SQty;
    }

    public String getTotPc() {
        return TotPc;
    }

    public void setTotPc(String totPc) {
        TotPc = totPc;
    }

    public void setPc_SQty(String pc_SQty) {
        Pc_SQty = pc_SQty;
    }

}
