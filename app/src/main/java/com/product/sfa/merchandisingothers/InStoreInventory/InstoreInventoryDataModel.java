package com.product.sfa.merchandisingothers.InStoreInventory;

public class InstoreInventoryDataModel {
    String prd_ID, prd_Code, prd_Name, BatchCount, BatchNumber, ExpiryDate, SoldQty, AvailableQty,Location,locId,Status;

    public String getPrd_ID() {
        return prd_ID;
    }

    public String getLocation() {
        return Location;
    }

    public void setLocation(String location) {
        Location = location;
    }

    public String getLocId() {
        return locId;
    }

    public void setLocId(String locId) {
        this.locId = locId;
    }

    public String getStatus() {
        return Status;
    }

    public void setStatus(String status) {
        Status = status;
    }

    public void setPrd_ID(String prd_ID) {
        this.prd_ID = prd_ID;
    }

    public String getPrd_Code() {
        return prd_Code;
    }

    public void setPrd_Code(String prd_Code) {
        this.prd_Code = prd_Code;
    }

    public String getPrd_Name() {
        return prd_Name;
    }

    public void setPrd_Name(String prd_Name) {
        this.prd_Name = prd_Name;
    }

    public String getBatchCount() {
        return BatchCount;
    }

    public void setBatchCount(String batchCount) {
        BatchCount = batchCount;
    }

    public String getBatchNumber() {
        return BatchNumber;
    }

    public void setBatchNumber(String batchNumber) {
        BatchNumber = batchNumber;
    }

    public String getExpiryDate() {
        return ExpiryDate;
    }

    public void setExpiryDate(String expiryDate) {
        ExpiryDate = expiryDate;
    }

    public String getSoldQty() {
        return SoldQty;
    }

    public void setSoldQty(String soldQty) {
        SoldQty = soldQty;
    }

    public String getAvailableQty() {
        return AvailableQty;
    }

    public void setAvailableQty(String availableQty) {
        AvailableQty = availableQty;
    }
}