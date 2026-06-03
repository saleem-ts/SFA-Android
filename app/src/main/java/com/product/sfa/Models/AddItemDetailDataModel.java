package com.product.sfa.Models;

import com.product.sfa.utils.spinner.SpinnerDataModelUOM;

import java.util.ArrayList;

public class AddItemDetailDataModel {

    String sellingPrice, retailPrice;
    String selectedUOM = "";
    String selectedUOMID = "";


    private String selectedHigherUom;
    private String selectedLowerUom;
    private String HigherUpc;
    private String LowerUpc;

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

    public void setUomList(ArrayList<SpinnerDataModelUOM> uomList) {
        this.uomList = uomList;
    }

    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
    int id = 0;
    boolean isInDB = false;


    public AddItemDetailDataModel(String sellingPrice, String retailPrice, String selectedUOM) {
        this.sellingPrice = sellingPrice;
        this.retailPrice = retailPrice;
        this.selectedUOM = selectedUOM;
    }

    public AddItemDetailDataModel() {
    }

    public String getSellingPrice() {
        return sellingPrice;
    }

    public void setSellingPrice(String sellingPrice) {
        this.sellingPrice = sellingPrice;
    }

    public String getRetailPrice() {
        return retailPrice;
    }

    public void setRetailPrice(String retailPrice) {
        this.retailPrice = retailPrice;
    }

    public String getSelectedUOM() {
        return selectedUOM;
    }

    public void setSelectedUOM(String selectedUOM) {
        this.selectedUOM = selectedUOM;
    }

    public String getSelectedUOMID() {
        return selectedUOMID;
    }

    public void setSelectedUOMID(String selectedUOMID) {
        this.selectedUOMID = selectedUOMID;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean getIsInDB() {
        return isInDB;
    }

    public void setInDB(boolean inDB) {
        isInDB = inDB;
    }
}
