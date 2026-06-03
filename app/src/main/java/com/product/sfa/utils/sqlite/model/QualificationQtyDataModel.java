package com.product.sfa.utils.sqlite.model;

import java.util.ArrayList;

public class QualificationQtyDataModel {
    private String Prm_ID;
    private String Qual_ID;
    ArrayList<RouteItemsSelUOMDataModel> uomList = new ArrayList<>();
    private String selectedHigherUom;
    private String selectedLowerUom;
    private String HigherUpc,Collection_ID;

    public String getCollection_ID() {
        return Collection_ID;
    }

    public void setCollection_ID(String collection_ID) {
        Collection_ID = collection_ID;
    }

    public String getMin_range() {
        return min_range;
    }

    public void setMin_range(String min_range) {
        this.min_range = min_range;
    }

    public String getMax_range() {
        return max_range;
    }

    public void setMax_range(String max_range) {
        this.max_range = max_range;
    }

    private String min_range;
    private String max_range;

    public ArrayList<RouteItemsSelUOMDataModel> getUomList() {
        return uomList;
    }

    public void setUomList(ArrayList<RouteItemsSelUOMDataModel> uomList) {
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

    private String LowerUpc;
    public String getQual_ID() {
        return Qual_ID;
    }

    public void setQual_ID(String qual_ID) {
        Qual_ID = qual_ID;
    }

    private String Itm_ID;
    private String csQty;
    private String pcQty;
    private String totQty;
    private String cld_clr_id;

    public String getCld_clr_id() {
        return cld_clr_id;
    }

    public void setCld_clr_id(String cld_clr_id) {
        this.cld_clr_id = cld_clr_id;
    }

    public String getPrm_ID() {
        return Prm_ID;
    }

    public void setPrm_ID(String prm_ID) {
        Prm_ID = prm_ID;
    }



    public String getItm_ID() {
        return Itm_ID;
    }

    public void setItm_ID(String itm_ID) {
        Itm_ID = itm_ID;
    }

    public String getCsQty() {
        return csQty;
    }

    public void setCsQty(String csQty) {
        this.csQty = csQty;
    }

    public String getPcQty() {
        return pcQty;
    }

    public void setPcQty(String pcQty) {
        this.pcQty = pcQty;
    }

    public String getTotQty() {
        return totQty;
    }

    public void setTotQty(String totQty) {
        this.totQty = totQty;
    }
}
