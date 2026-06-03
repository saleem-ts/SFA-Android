package com.product.sfa.merchandising.ItemPricing;

public class PriceChangeDataModel {
    String uomName,uomId,stdPrice,spclPrice,updatePrice,priceRange,itemId,uomUpc,returnPrice;
    String hPercentRange;
    String lPercentRange;
    String isApproved;
    String isChanged;
    String CurrentHPrice;
    String UpdatedHPrice;
    String DspId;
    String DlnID;
    String ReasonId;
    String CreatedDate;
    String splPriceId;

    public String getPch_ID() {
        return pch_ID;
    }

    public void setPch_ID(String pch_ID) {
        this.pch_ID = pch_ID;
    }

    String pch_ID;

    public String getSplPriceId() {
        return splPriceId;
    }

    public void setSplPriceId(String splPriceId) {
        this.splPriceId = splPriceId;
    }

    public String getTransType() {
        return transType;
    }

    public void setTransType(String transType) {
        this.transType = transType;
    }

    String transType;

    public String getUomUpc() {
        return uomUpc;
    }

    public String getIsChanged() {
        return isChanged;
    }

    public String getCurrentHPrice() {
        return CurrentHPrice;
    }

    public String getCreatedDate() {
        return CreatedDate;
    }

    public void setCreatedDate(String createdDate) {
        CreatedDate = createdDate;
    }

    public void setCurrentHPrice(String currentHPrice) {
        CurrentHPrice = currentHPrice;
    }

    public String getUpdatedHPrice() {
        return UpdatedHPrice;
    }

    public void setUpdatedHPrice(String updatedHPrice) {
        UpdatedHPrice = updatedHPrice;
    }

    public String getDspId() {
        return DspId;
    }

    public void setDspId(String dspId) {
        DspId = dspId;
    }

    public String getDlnID() {
        return DlnID;
    }

    public void setDlnID(String dlnID) {
        DlnID = dlnID;
    }

    public String getReasonId() {
        return ReasonId;
    }

    public void setReasonId(String reasonId) {
        ReasonId = reasonId;
    }

    public void setIsChanged(String isChanged) {
        this.isChanged = isChanged;
    }

    public String getIsApproved() {
        return isApproved;
    }

    public void setIsApproved(String isApproved) {
        this.isApproved = isApproved;
    }

    public void setUomUpc(String uomUpc) {
        this.uomUpc = uomUpc;
    }

    public String getReturnPrice() {
        return returnPrice;
    }

    public void setReturnPrice(String returnPrice) {
        this.returnPrice = returnPrice;
    }

    public String gethPercentRange() {
        return hPercentRange;
    }

    public void sethPercentRange(String hPercentRange) {
        this.hPercentRange = hPercentRange;
    }

    public String getlPercentRange() {
        return lPercentRange;
    }

    public void setlPercentRange(String lPercentRange) {
        this.lPercentRange = lPercentRange;
    }

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }




    public String getUomName() {
        return uomName;
    }



    public String getPriceRange() {
        return priceRange;
    }

    public void setPriceRange(String priceRange) {
        this.priceRange = priceRange;
    }

    public void setUomName(String uomName) {
        this.uomName = uomName;
    }

    public String getUomId() {
        return uomId;
    }

    public void setUomId(String uomId) {
        this.uomId = uomId;
    }

    public String getStdPrice() {
        return stdPrice;
    }

    public void setStdPrice(String stdPrice) {
        this.stdPrice = stdPrice;
    }

    public String getSpclPrice() {
        return spclPrice;
    }

    public void setSpclPrice(String spclPrice) {
        this.spclPrice = spclPrice;
    }

    public String getUpdatePrice() {
        return updatePrice;
    }

    public void setUpdatePrice(String updatePrice) {
        this.updatePrice = updatePrice;
    }
}
