package com.product.sfa.merchandising.coolertracking;


import org.checkerframework.checker.nullness.qual.NonNull;

public class CoolerInfoDataModel {

    private String coolerCleanlinessID;

    public CoolerInfoDataModel() {
    }

    public String getCoolerCleanlinessID() {
        return coolerCleanlinessID;
    }

    public void setCoolerCleanlinessID(String coolerCleanlinessID) {
        this.coolerCleanlinessID = coolerCleanlinessID;
    }

    @NonNull
    @Override
    public String toString() {
        return "CoolerInfoDataModel{" +
                "coolerCleanlinessID='" + coolerCleanlinessID + '\'' +
                '}';
    }
}
