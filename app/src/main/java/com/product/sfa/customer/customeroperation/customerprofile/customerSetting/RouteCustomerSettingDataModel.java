package com.product.sfa.customer.customeroperation.customerprofile.customerSetting;

public class RouteCustomerSettingDataModel {
    public String getId() {
        return Id;
    }

    public void setId(String id) {
        Id = id;
    }

    private String Id;

    public String getOfflineValue() {
        return offlineValue;
    }

    public void setOfflineValue(String offlineValue) {
        this.offlineValue = offlineValue;
    }

    String headerCode,offlineValue;

    public String getSettingName() {
        return SettingName;
    }

    public void setSettingName(String settingName) {
        SettingName = settingName;
    }

    public String getColumnName() {
        return ColumnName;
    }

    public void setColumnName(String columnName) {
        ColumnName = columnName;
    }

    public String getValueText() {
        return ValueText;
    }

    public void setValueText(String valueText) {
        ValueText = valueText;
    }

    public String getColumnValue() {
        return ColumnValue;
    }

    public void setColumnValue(String columnValue) {
        ColumnValue = columnValue;
    }

    public String getType() {
        return Type;
    }

    public void setType(String type) {
        Type = type;
    }

    public String getGroupCode() {
        return GroupCode;
    }

    public void setGroupCode(String groupCode) {
        GroupCode = groupCode;
    }

    String SettingName,
            ColumnName,
            ValueText,
            ColumnValue,
            Type,
            GroupCode;

    public String getHeaderCode() {
        return headerCode;
    }

    public void setHeaderCode(String headerCode) {
        this.headerCode = headerCode;
    }

    public String getHeaderName() {
        return headerName;
    }

    public void setHeaderName(String headerName) {
        this.headerName = headerName;
    }

    String headerName;

}
