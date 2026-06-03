package com.product.sfa.utils.sqlite.model;

public class PrinterDataModel {
    int pKey;
    String rpr_ID;
    String MacID;
    String PrinterType;
    String PrinterModel;

    public String getRpr_ID() {
        return rpr_ID;
    }

    public void setRpr_ID(String rpr_ID) {
        this.rpr_ID = rpr_ID;
    }

    public String getMacID() {
        return MacID;
    }

    public void setMacID(String macID) {
        MacID = macID;
    }

    public String getPrinterType() {
        return PrinterType;
    }

    public void setPrinterType(String printerType) {
        PrinterType = printerType;
    }

    public String getPrinterModel() {
        return PrinterModel;
    }

    public void setPrinterModel(String printerModel) {
        PrinterModel = printerModel;
    }
}
