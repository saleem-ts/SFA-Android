package com.product.sfa.merchandisingothers.itemexpiry;

public class ExpiryAlertDataModel {
    String itemName;
    String itemCode;
    String itemId;
    String totalPieces;
    String numberOfBatches;

    public String getItemTotExpiryCount() {
        return ItemTotExpiryCount;
    }

    public void setItemTotExpiryCount(String itemTotExpiryCount) {
        ItemTotExpiryCount = itemTotExpiryCount;
    }

    String ItemTotExpiryCount;
    String batchCode,expDate,batchTotalPieces,numberOfInvoices,expDays;
    String invoiceNumber;
    String invDate;
    String invTime;

    public String getBatchCount() {
        return BatchCount;
    }

    public void setBatchCount(String batchCount) {
        BatchCount = batchCount;
    }

    public String getItemCount() {
        return ItemCount;
    }

    public void setItemCount(String itemCount) {
        ItemCount = itemCount;
    }

    public String getItemUOM() {
        return ItemUOM;
    }

    public void setItemUOM(String itemUOM) {
        ItemUOM = itemUOM;
    }

    String routeCode,BatchCount,ItemCount,ItemUOM;

    public String getRouteCode() {
        return routeCode;
    }

    public void setRouteCode(String routeCode) {
        this.routeCode = routeCode;
    }

    public String getRouteName() {
        return routeName;
    }

    public void setRouteName(String routeName) {
        this.routeName = routeName;
    }

    public String getCusCode() {
        return cusCode;
    }

    public void setCusCode(String cusCode) {
        this.cusCode = cusCode;
    }

    public String getCusName() {
        return cusName;
    }

    public void setCusName(String cusName) {
        this.cusName = cusName;
    }

    String routeName;
    String cusCode;
    String cusName;

    public String getInvoiceNumber() {
        return invoiceNumber;
    }

    public void setInvoiceNumber(String invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
    }

    public String getInvDate() {
        return invDate;
    }

    public void setInvDate(String invDate) {
        this.invDate = invDate;
    }

    public String getInvTime() {
        return invTime;
    }

    public void setInvTime(String invTime) {
        this.invTime = invTime;
    }

    public String getExpDays() {
        return expDays;
    }

    public void setExpDays(String expDays) {
        this.expDays = expDays;
    }

    public String getBatchCode() {
        return batchCode;
    }

    public void setBatchCode(String batchCode) {
        this.batchCode = batchCode;
    }

    public String getExpDate() {
        return expDate;
    }

    public void setExpDate(String expDate) {
        this.expDate = expDate;
    }

    public String getBatchTotalPieces() {
        return batchTotalPieces;
    }

    public void setBatchTotalPieces(String batchTotalPieces) {
        this.batchTotalPieces = batchTotalPieces;
    }

    public String getNumberOfInvoices() {
        return numberOfInvoices;
    }

    public void setNumberOfInvoices(String numberOfInvoices) {
        this.numberOfInvoices = numberOfInvoices;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getItemCode() {
        return itemCode;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public String getTotalPieces() {
        return totalPieces;
    }

    public void setTotalPieces(String totalPieces) {
        this.totalPieces = totalPieces;
    }

    public String getNumberOfBatches() {
        return numberOfBatches;
    }

    public void setNumberOfBatches(String numberOfBatches) {
        this.numberOfBatches = numberOfBatches;
    }
}
