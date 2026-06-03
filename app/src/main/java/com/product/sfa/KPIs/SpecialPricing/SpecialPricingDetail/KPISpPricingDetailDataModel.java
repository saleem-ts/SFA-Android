package com.product.sfa.KPIs.SpecialPricing.SpecialPricingDetail;

public class KPISpPricingDetailDataModel {
    String ItemCode;
    String ItemName;
    String HUOM;
    String LUOM;
    String HstdPrice;
    String LstdPrice;
    String HSpclPrice;
    String LSpclPrice;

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

    public String getHUOM() {
        return HUOM;
    }

    public void setHUOM(String HUOM) {
        this.HUOM = HUOM;
    }

    public String getLUOM() {
        return LUOM;
    }

    public void setLUOM(String LUOM) {
        this.LUOM = LUOM;
    }

    public String getHstdPrice() {
        return HstdPrice;
    }

    public void setHstdPrice(String hstdPrice) {
        HstdPrice = hstdPrice;
    }

    public String getLstdPrice() {
        return LstdPrice;
    }

    public void setLstdPrice(String lstdPrice) {
        LstdPrice = lstdPrice;
    }

    public String getHSpclPrice() {
        return HSpclPrice;
    }

    public void setHSpclPrice(String HSpclPrice) {
        this.HSpclPrice = HSpclPrice;
    }

    public String getLSpclPrice() {
        return LSpclPrice;
    }

    public void setLSpclPrice(String LSpclPrice) {
        this.LSpclPrice = LSpclPrice;
    }

    public String getHRetPrice() {
        return HRetPrice;
    }

    public void setHRetPrice(String HRetPrice) {
        this.HRetPrice = HRetPrice;
    }

    public String getLRetPrice() {
        return LRetPrice;
    }

    public void setLRetPrice(String LRetPrice) {
        this.LRetPrice = LRetPrice;
    }

    String HRetPrice;
    String LRetPrice;
}

