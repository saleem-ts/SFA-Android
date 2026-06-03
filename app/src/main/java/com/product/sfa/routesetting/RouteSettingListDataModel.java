package com.product.sfa.routesetting;

public class RouteSettingListDataModel {
    String BasicInfo;
    String GeneralRouteSettings;
    String DeviceConnectivitySettings;
    String TransactionalBehaviorSettings;

    public String getRouteHomeSetting() {
        return RouteHomeSetting;
    }

    public void setRouteHomeSetting(String routeHomeSetting) {
        RouteHomeSetting = routeHomeSetting;
    }

    String RouteHomeSetting;

    public String getBasicInfo() {
        return BasicInfo;
    }

    public void setBasicInfo(String basicInfo) {
        BasicInfo = basicInfo;
    }

    public String getGeneralRouteSettings() {
        return GeneralRouteSettings;
    }

    public void setGeneralRouteSettings(String generalRouteSettings) {
        GeneralRouteSettings = generalRouteSettings;
    }

    public String getDeviceConnectivitySettings() {
        return DeviceConnectivitySettings;
    }

    public void setDeviceConnectivitySettings(String deviceConnectivitySettings) {
        DeviceConnectivitySettings = deviceConnectivitySettings;
    }

    public String getTransactionalBehaviorSettings() {
        return TransactionalBehaviorSettings;
    }

    public void setTransactionalBehaviorSettings(String transactionalBehaviorSettings) {
        TransactionalBehaviorSettings = transactionalBehaviorSettings;
    }

    public String getAdvancedRouteConfigurationSettings() {
        return AdvancedRouteConfigurationSettings;
    }

    public void setAdvancedRouteConfigurationSettings(String advancedRouteConfigurationSettings) {
        AdvancedRouteConfigurationSettings = advancedRouteConfigurationSettings;
    }

    public String getVanStockSettings() {
        return VanStockSettings;
    }

    public void setVanStockSettings(String vanStockSettings) {
        VanStockSettings = vanStockSettings;
    }

    public String getLoadSettings() {
        return LoadSettings;
    }

    public void setLoadSettings(String loadSettings) {
        LoadSettings = loadSettings;
    }

    public String getReturnSettings() {
        return ReturnSettings;
    }

    public void setReturnSettings(String returnSettings) {
        ReturnSettings = returnSettings;
    }

    String AdvancedRouteConfigurationSettings;
    String VanStockSettings;
    String LoadSettings;
    String ReturnSettings;
    String SettingName;
    String HeaderCode;

    public String getSettingName() {
        return SettingName;
    }

    public void setSettingName(String settingName) {
        SettingName = settingName;
    }

    public String getHeaderCode() {
        return HeaderCode;
    }

    public void setHeaderCode(String headerCode) {
        HeaderCode = headerCode;
    }

    public String getHeaderName() {
        return HeaderName;
    }

    public void setHeaderName(String headerName) {
        HeaderName = headerName;
    }

    String HeaderName;

    String ColumnName;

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

    String ValueText;
    String ColumnValue;
    String Type;
    String GroupCode;

    public String getId() {
        return Id;
    }

    public void setId(String id) {
        Id = id;
    }

    public String getActualValue() {
        return ActualValue;
    }

    public void setActualValue(String actualValue) {
        ActualValue = actualValue;
    }

    String Id,ActualValue;

    public String getOfflineValue() {
        return OfflineValue;
    }

    public void setOfflineValue(String offlineValue) {
        OfflineValue = offlineValue;
    }

    String OfflineValue;
}
