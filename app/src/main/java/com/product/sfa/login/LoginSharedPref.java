package com.product.sfa.login;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;

public class LoginSharedPref {

    private static final String USER_NAME = "user_name";
    private static final String USR_ID = "usr_id";
    private static final String ROUTE_ID = "route_id";
    private static final String ROUTE_NAME = "route_name";
    private static final String ROUTE_CODE = "route_code";
    private static final String ROUTE_CUS_SEL_TYPE = "route_cus_sel_type";
    private static final String ROUTE_IS_AR = "route_is_ar";
    private static final String ROUTE_IS_PREV_RETURN = "route_is_prev_return";
    private static final String ROUTE_TYPE = "route_type";
    private static final String USER_CODE = "user_code";
    private static final String TITLE = "title";
    private static final String DESCR = "descr";
    private static final String ROT_ISUNLOAD = "rot_isunload";
    private static final String IS_TRACKING = "is_tracking";
    private static final String TRACK_DURATION = "track_duration";
    private static final String ROUTE_ALLOW_SETTLEMENT_DISCREPENCY = "route_allow_settlement_discrepency";
    private static final String ROUTE_ENABLEODOMETER = "rot_EnableOdometer";
    private static final String ROUTE_ON_CALL_COLUMNS = "rot_OnCallColumns";
    private static final String USR_ARABIC_NAME = "usr_ArabicName";
    private static final String ROT_ARABIC_NAME  = "rot_ArabicName";
    private static final String IS_ROUTINE_CHECK = "is_routine_check";
    private static final String ENABLE_LOADIN_SIGN = "EnableloadinSign";
    private static final String PLATFORM = "Platform";
    private static final String ENABLE_LOADTRANSFER_SIGN = "EnableloadTransferSign";
    private static final String ENABLE_LOADOUT_SIGN = "EnableLoadOutSign";
    private static final String ENABLE_SUGGESTED_LOAD_REQ = "EnableSuggestedLODReq";
    private static final String ROT_TYPE = "rot_Type";
    private static final String ROT_PRODMODES = "rot_ProdModes";
    private static final String ISLOADTRANSFER = "isLoadTransfer";
    private static final String ISLOADREQ = "isLoadReq";
    private static final String ISLOADINEDIT = "isLoadInEdit";
    private static final String ROT_SETTLEMENT = "rot_Settlement";
    private static final String ROT_ISLOADOUTEDIT = "rot_isLoadOutEdit";
    private static final String IS_LOADOUT_EXCESSALLOW = "isLoadOutExcessAllow";
    private static final String RETURN_TYPE = "return_type";
    private static final String ENABLE_LOAD_REJECTION = "EnableLoadRejection";
    private static final String ENABLE_VANTOVAN = "EnableVantoVan";
    private static final String ENABLE_OPT_CREATION = "EnableOptCreation";
    private static final String IS_ENDROSEMENT_ENABLED = "isEndorsementEnabled";
    private static final String ROT_RETURN_TYPE = "rot_ReturnType";
    private static final String ENABLE_PRINTER_MODE = "PrintMode";
   // private static final String PRINT_MODE = "PrintMode";

    private static final String SUPERVISOR = "Supervisor";
    private static final String SUP_MOBILE = "Mobile";
    private static final String INVENTORY_OUT_MODE = "InventoryOutMode";
    private static final String CUS_TRANS_OUT_MODE = "CusTransOutMode";

    private static final String ALT_ROT_CODE = "AltRotCode";
    private static final String ROT_INVTRANS = "rot_InvTrans";
    private static final String ROT_CUSTRANS="rot_CusTrans";
    private static final String ROT_MERCHTRANS="rot_MerchTrans";

    private static final String ENABLE_VEHICLE="EnableVehicle";
    private static final String ENABLE_HELPER="EnableHelper";
    private static final String VEHICLE_NUMBER="VehicleNumber";
    private static final String VEHICLE_ID="VehicleID";



    private static final String HELPER1ID = "Helper1ID";
    private static final String HELPER2ID = "Helper2ID";
    private static final String HELPER1NAME = "Helper1Name";
    private static final String HELPER2NAME = "Helper2Name";
//    private static final String ROT_MERCHTRANS="rot_MerchTrans";
    private static final String MERCHTRANSNAME="MerchTransName";
    private static final String VAN_STOCK_EXCESS_ALLOW="VanstockExcessAllow";
    private static final String NON_VAN_STOCK_ALLOW="NonvanstockAllow";
    private static final String IS_SYSTEM_STK_ENABLE="rot_IsSystemStkEnable";
    private static final String BAD_RETURN_UNLOAD="BadReturnUnload";

    private static final String ROT_OPENRTNIMG="rot_OpnRtnImg";
    private static final String ROT_RESTRICTEDRTNIMG="rot_RestrictedRtnImg";
    private static final String ROT_SCHEDULEDRTNIMG="rot_ScheduledRtnImg";
    private static final String GR_IMAGE="gr_Image";

    private static final String ROT_RESTRICTED_RETURN_APPROVAL="rot_RestrictedRtnApproval";
    private static final String ROT_OPEN_RETURN_APPROVAL="rot_OpenRtnApproval";
    private static final String FIELD_SERVICETRANS="Field_ServiceTrans";
    private static final String PRODUCTIVEVISIT="ProductiveVisit";
    private static final String ISAPPROVED_RETURN_GR="isApproved_Return_GR";
    private static final String ISAPPROVED_RETURN_BR="isApproved_Return_BR";
    private static final String DESELECT="deSelect";
    private static final String LOAD_TRANSFER_REQUEST="loadTransferRequest";
    private static final String ENFORCE_SCHEDULE_VISIT="EnforceScheduledVisit";
    private static final String ENFORCE_JOURNEY_PLAN_SEQ="EnforceJourneyPlanSeq";
    private static final String GRIMAGE_MANDATORY="GRImage_Mandatory";
    private static final String BRIMAGE_MANDATORY="BRImage_Mandatory";
    private static final String WEEKEND_DAYS="WeekEnd_Days";
    private static final String VAN_TO_VAN_APPROVAL="VanToVan_Approval";
    private static final String ROT_ENABLE_KPI_AST_TRACKING="rot_EnableKPIAstTracking";
    private static final String ROT_ENABLE_KPI_SERV_REQ="rot_EnableKPIServReq";
    private static final String AR_CHECKED="ar_Checked";


    private static final String DROP_DOWN_OPEN="Drop_down_open";
    private static final String START_TIME="Start_time";
    public static final String WEB_SERVICE_LIST = "WebServiceList";
    public static final String IS_VEHICLE_NO_MAND = "IsVehicleNo_Mand";
    public static final String ROT_HELPER_MAND = "Rot_Helper_Mand";

    private static final String IS_END_DAY = "is_end_day";
    private static final String Rot_ENABLE_COUPON = "enablecoupons";
    private static final String IS_BANK_UPDATE = "is_bank_update";
    private static final String MUST_SELL_ID = "mustId";
    private static final String ROT_ENABLECOUPONLEAF = "rot_EnableCouponLeaf";
    private static final String ROT_REDEEMCOUPONFLAG = "rot_RedeemCouponFlag";
    private static final String ENABLE_PETTY_CASH = "EnablePettyCash";
    private static final String PETTY_CASH_LIMIT = "PettyCashLimit";
    private static final String ROT_SETLMNTVARLIMIT = "rot_SetlmntVarLimit";
    private static final String ROT_ISLOADIN = "rot_IsLoadIn";
    private static final String ROT_ISLOADOUT = "rot_IsLoadOut";
    private static final String ROT_ISINVENTORY = "rot_IsInventory";
    private static final String ROT_ENABLE_MULTIPLE_UOM = "rotEnableMultipleUom";
    private static final String ROT_KPI_SETTING = "rot_KpiSetting";
    private static final String  ROT_ISOVERRIDEONLINE= "rot_OverrideOnline";
    private static final String  ROT_ALLOW_ZERO_ITEM_PRICING= "rot_AllowZeroItemPricing";
    private static final String  ROT_CUSTOMER_EXIT_ENFORCE= "rot_CustomerExitEnforce";
    private static final String  ROT_VANSTOCK_CHECKING= "rot_VanStockChecking";
    private static final String  ROT_COMPANY_CODE= "rot_CompanyCode";
    private static final String  COM_BASECURRENCY= "com_BaseCurrency";
    private static final String  ROT_ENDDAY_LOGFILEUPLOAD= "rot_EnddayLogfileUpload";

    private static final String HELPER1NAME_AR = "Helper1Name_Ar";
    private static final String HELPER2NAME_AR = "Helper2Name_Ar";
    private static final String VEHICLE_NUMBER_AR="VehicleNumber_Ar";
    private static final String ROT_ENABLEPROCESSVERIFICATION="rot_EnableProcessVerification";
    private static final String ROT_BATCHAUTOALLOCATION="rot_BatchAutoAllocation";
    private static final String ROT_BATCHAUTOALLOCATIONEDIT="rot_BatchAutoAllocationEdit";
    private static final String ROT_ENABLE_TOOLLIST="rot_enable_toollist";
    private static final String ROT_LOAD_OUT_EDIT = "rot_isLoadOutEdit";
    private static final String DELIVERY_TAB="deliveryTab";
    private static final String BASE_CURRENCY="base_currency";
    private static final String ROT_ISASSETMANAGEMENT="rot_IsAssetManagement";
    private static final String ROT_ENABLE_CALENDER_VIEW="rot_EnableCalenderView";
    private static final String ROT_ENABLE_REVERTREQUEST="rot_EnableRevertRequest";
    private static final String ROT_ENABLEBATCHITEMEDIT_APPROVAL="rot_Enablebatchitemeditapproval";

    private static final String ROT_ENABLE_DEVICE_ID_APPROVAL="rot_EnableDeviceIDApproval";

    private static final String ROT_INVOICE_PREFIX="rot_InvoicePrefix";
    private static final String ROT_ORDER_PREFIX="rot_OrderPrefix";
    private static final String ROT_GD_RETURN_PREFIX="rot_GDReturnPrefix";
    private static final String ROT_BD_RETURN_PREFIX="rot_BDReturnPrefix";
    private static final String ROT_AR_PREFIX="rot_ARPrefix";
    private static final String ROT_ADVANCE_PREFIX="rot_AdvancePrefix";
    private static final String ROT_IMPORT_DATABASE="rot_importDatabase";
    private static final String ROT_HOME_SETTING="rot_home_Settings";
    private static final String ROT_GDBD_RETURN_PREFIX="rot_GDBDReturnPrefix";
    private static final String MNTH_YEAR = "MnthYear";
    private static final String WARE_HOUSE_STOCK_UPDATE_DURATION = "wareHouseStockUpdateDuration";
    private static final String USR_IMAGE = "usr_Image";





    private static SharedPreferences loginSharedPref;
    private static final String TAG = "LoginSharedPref";

    public LoginSharedPref() {
    }

    public static void init(Context context) {
        if (loginSharedPref == null) {
            loginSharedPref = context.getSharedPreferences(TAG, Activity.MODE_PRIVATE);
        }
    }

    public static SharedPreferences getLoginSharedPref() {
        return loginSharedPref;
    }

    public static void clearSharedPreferences() {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.clear();
        editor.apply();
    }

    public static String getUserName() {
        return loginSharedPref.getString(USER_NAME, "");
    }

    public static void setUserName(String usr_Names) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(USER_NAME, usr_Names);
        editor.apply();
    }

    public static String getUsrId() {
        return loginSharedPref.getString(USR_ID, "");
    }

    public static void setUsrId(String usrId) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(USR_ID, usrId);
        editor.apply();
    }

    public static String getRouteCode() {
        return loginSharedPref.getString(ROUTE_CODE, "");
    }

    public static void setRouteCode(String rot_Codes) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROUTE_CODE, rot_Codes);
        editor.apply();

    }

    public static String getRouteId() {
        return loginSharedPref.getString(ROUTE_ID, "");
    }

    public static void setRouteId(String rot_IDs) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROUTE_ID, rot_IDs);
        editor.apply();
    }

    public static String getRouteName() {
        return loginSharedPref.getString(ROUTE_NAME, "");
    }

    public static void setRouteName(String rot_Names) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROUTE_NAME, rot_Names);
        editor.apply();
    }

    public static String getRouteCusSelType() {
        return loginSharedPref.getString(ROUTE_CUS_SEL_TYPE, "");
    }

    public static void setRouteCusSelType(String routeCusSelType) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROUTE_CUS_SEL_TYPE, routeCusSelType);
        editor.apply();
    }

    public static String getRouteIsAr() {
        return loginSharedPref.getString(ROUTE_IS_AR, "");
    }

    public static void setRouteIsAr(String routeIsAr) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROUTE_IS_AR, routeIsAr);
        editor.apply();
    }

    public static String getRotIsunload() {
        return loginSharedPref.getString(ROT_ISUNLOAD, "");
    }

    public static void setRotIsunload(String RotIsunload) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_ISUNLOAD, RotIsunload);
        editor.apply();
    }

    public static String getMerchTransName() {
        return loginSharedPref.getString(MERCHTRANSNAME, "");
    }

    public static void setMerchTransName(String MerchTransName) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(MERCHTRANSNAME, MerchTransName);
        editor.apply();
    }


    public static String getRouteIsPrevReturn() {
        return loginSharedPref.getString(ROUTE_IS_PREV_RETURN, "");
    }

    public static void setRouteIsPrevReturn(String routeIsPrevReturn) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROUTE_IS_PREV_RETURN, routeIsPrevReturn);
        editor.apply();
    }

    public static String getRouteType() {
        return loginSharedPref.getString(ROUTE_TYPE, "");
    }

    public static void setRouteType(String routeType) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROUTE_TYPE, routeType);
        editor.apply();
    }


    public static String getUserCode() {
        return loginSharedPref.getString(USER_CODE, "");
    }

    public static void setUserCode(String usr_Codes) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(USER_CODE, usr_Codes);
        editor.apply();
    }

    public static String getTitle() {
        return loginSharedPref.getString(TITLE, "");
    }

    public static void setTitle(String title) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(TITLE, title);
        editor.apply();
    }

    public static String getDescr() {
        return loginSharedPref.getString(DESCR, "");
    }

    public static void setDescr(String descr) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(DESCR, descr);
        editor.apply();
    }
    public static String getIsTracking() {
        return loginSharedPref.getString(IS_TRACKING,"");
    }

    public static void setIsTracking(String isTracking) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(IS_TRACKING,isTracking);
        editor.apply();
    }

    public static String getTrackDuration() {
        return loginSharedPref.getString(TRACK_DURATION,"");
    }

    public static void setTrackDuration(String trackDuration) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(TRACK_DURATION,trackDuration);
        editor.apply();
    }
    public static String getRouteAllowSettlementDiscrepency() {
        return loginSharedPref.getString(ROUTE_ALLOW_SETTLEMENT_DISCREPENCY,"");
    }

    public static void setRouteAllowSettlementDiscrepency(String settlementDiscrepency) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROUTE_ALLOW_SETTLEMENT_DISCREPENCY,settlementDiscrepency);
        editor.apply();
    }

    public static String getRouteEnableOdoMeter() {
        return loginSharedPref.getString(ROUTE_ENABLEODOMETER,"");
    }

    public static void setRouteEnableOdoMeter(String routeEnableOdoMeter) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROUTE_ENABLEODOMETER,routeEnableOdoMeter);
        editor.apply();
    }

    public static String getRouteOnCallColumns() {
        return loginSharedPref.getString(ROUTE_ON_CALL_COLUMNS,"");
    }

    public static void setRouteOnCallColumns(String rot_OnCallColumns) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROUTE_ON_CALL_COLUMNS,rot_OnCallColumns);
        editor.apply();
    }

    public static String getUsrArabicName() {
        return loginSharedPref.getString(USR_ARABIC_NAME,"");
    }

    public static void setUsrArabicName(String usr_ArabicName) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(USR_ARABIC_NAME,usr_ArabicName);
        editor.apply();
    }

    public static String getRotArabicName() {
        return loginSharedPref.getString(ROT_ARABIC_NAME,"");
    }

    public static void setRotArabicName(String rot_ArabicName) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_ARABIC_NAME,rot_ArabicName);
        editor.apply();
    }
    public static String getIsRoutineCheck() {
        return loginSharedPref.getString(IS_ROUTINE_CHECK,"");
    }

    public static void setIsRoutineCheck(String isRoutineCheck) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(IS_ROUTINE_CHECK,isRoutineCheck);
        editor.apply();
    }
    public static String getEnableLoadinSign() {
        return loginSharedPref.getString(ENABLE_LOADIN_SIGN,"");
    }

    public static void setEnableLoadinSign(String EnableLoadinSign) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ENABLE_LOADIN_SIGN,EnableLoadinSign);
        editor.apply();
    }
    public static String getEnableLoadtransferSign() {
        return loginSharedPref.getString(ENABLE_LOADTRANSFER_SIGN,"");
    }

    public static void setEnableLoadtransferSign(String EnableLoadtransferSign) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ENABLE_LOADTRANSFER_SIGN,EnableLoadtransferSign);
        editor.apply();
    }
    public static String getEnableLoadoutSign() {
        return loginSharedPref.getString(ENABLE_LOADOUT_SIGN,"");
    }

    public static void setEnableLoadoutSign(String EnableLoadoutSign) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ENABLE_LOADOUT_SIGN,EnableLoadoutSign);
        editor.apply();
    }
    public static String getEnableSuggestedLODReq() {
        return loginSharedPref.getString(ENABLE_SUGGESTED_LOAD_REQ,"");
    }

    public static void setEnableSuggestedLODReq(String EnableSuggestedLODReq) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ENABLE_SUGGESTED_LOAD_REQ,EnableSuggestedLODReq);
        editor.apply();
    }
    public static String getRotType() {
        return loginSharedPref.getString(ROT_TYPE,"");
    }

    public static void setRotType(String RotType) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_TYPE,RotType);
        editor.apply();
    }

    public static String getRotProdmodes() {
        return loginSharedPref.getString(ROT_PRODMODES,"");
    }

    public static void setRotProdmodes(String RotProdmodes) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_PRODMODES,RotProdmodes);
        editor.apply();
    }

    public static String getIsLoadTransafer() {
        return loginSharedPref.getString(ISLOADTRANSFER,"");
    }

    public static void setIsLoadTransafer(String IsLoadTransafer) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ISLOADTRANSFER,IsLoadTransafer);
        editor.apply();
    }

    public static String getIsLoadReq() {
        return loginSharedPref.getString(ISLOADREQ,"");
    }

    public static void setIsLoadReq(String IsLoadReq) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ISLOADREQ,IsLoadReq);
        editor.apply();
    }
    public static String getIsloadinedit() {
        return loginSharedPref.getString(ISLOADINEDIT,"");
    }

    public static void setIsloadinedit(String IsLoadInEdit) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ISLOADINEDIT,IsLoadInEdit);
        editor.apply();
    }
    public static String getRotSettlement() {
        return loginSharedPref.getString(ROT_SETTLEMENT,"");
    }

    public static void setRotSettlement(String rotSettlement) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_SETTLEMENT,rotSettlement);
        editor.apply();
    }
    public static String getRotIsloadoutedit() {
        return loginSharedPref.getString(ROT_ISLOADOUTEDIT,"");
    }

    public static void setRotIsloadoutedit(String rotIsloadoutedit) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_ISLOADOUTEDIT,rotIsloadoutedit);
        editor.apply();
    }
    public static String getIsLoadoutExcessallow() {
       // return loginSharedPref.getString(getIsLoadoutExcessallow(),"");
        return loginSharedPref.getString(IS_LOADOUT_EXCESSALLOW,"");
    }

    public static void setIsLoadoutExcessallow(String isLoadoutExcessallow) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(IS_LOADOUT_EXCESSALLOW,isLoadoutExcessallow);
        editor.apply();
    }
    public static String getReturnType() {
        // return loginSharedPref.getString(getIsLoadoutExcessallow(),"");
        return loginSharedPref.getString(RETURN_TYPE,"");
    }

    public static void setReturnType(String returnType) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(RETURN_TYPE,returnType);
        editor.apply();
    }



    public static String getEnableLoadRejection() {
        return loginSharedPref.getString(ENABLE_LOAD_REJECTION,"");
    }

    public static void setEnableLoadRejection(String EnableLoadRejection) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ENABLE_LOAD_REJECTION,EnableLoadRejection);
        editor.apply();
    }

    public static String getEnableVantovan() {
        return loginSharedPref.getString(ENABLE_VANTOVAN,"");
    }

    public static void setEnableVantovan(String EnableVanToVan) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ENABLE_VANTOVAN,EnableVanToVan);
        editor.apply();
    }
    public static String getEnableOptCreation() {
        return loginSharedPref.getString(ENABLE_OPT_CREATION,"");
    }

    public static void setEnableOptCreation(String EnableVanToVan) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ENABLE_OPT_CREATION,EnableVanToVan);
        editor.apply();
    }
    public static String getIsEndrosementEnabled() {
        return loginSharedPref.getString(IS_ENDROSEMENT_ENABLED,"");
    }

    public static void setIsEndrosementEnabled(String isEndrosementEnabled) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(IS_ENDROSEMENT_ENABLED,isEndrosementEnabled);
        editor.apply();
    }

    public static String getPlatform() {
        return loginSharedPref.getString(PLATFORM,"");
    }

    public static void setPlatform(String Platform) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(PLATFORM,Platform);
        editor.apply();
    }

    public static String getEnablePrinterMode() {
        return loginSharedPref.getString(ENABLE_PRINTER_MODE,"");
    }

    public static void setEnablePrinterMode(String PrinterMode) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ENABLE_PRINTER_MODE,PrinterMode);
        editor.apply();
    }



//    public static String getPrintMode() {
//        return loginSharedPref.getString(PRINT_MODE,"");
//    }
//
//    public static void setPrintMode(String PrintMode) {
//        SharedPreferences.Editor editor = loginSharedPref.edit();
//        editor.putString(PRINT_MODE,PrintMode);
//        editor.apply();
//    }

    public static String getSupervisor() {
        return loginSharedPref.getString(SUPERVISOR,"");
    }

    public static void setSupervisor(String Supervisor) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(SUPERVISOR,Supervisor);
        editor.apply();
    }


    public static String getMobile() {
        return loginSharedPref.getString(SUP_MOBILE,"");
    }

    public static void setMobile(String Mobile) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(SUP_MOBILE,Mobile);
        editor.apply();
    }

    public static String getEnablePrinterInvMode() {
        return loginSharedPref.getString(INVENTORY_OUT_MODE,"");
    }

    public static void setEnablePrinterInvMode(String PrinterInvMode) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(INVENTORY_OUT_MODE,PrinterInvMode);
        editor.apply();
    }

    public static String getEnablePrinterCusTransactionMode() {
        return loginSharedPref.getString(CUS_TRANS_OUT_MODE,"");
    }

    public static void setEnablePrinterCusTransactionMode(String PrinterCusTransMode) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(CUS_TRANS_OUT_MODE,PrinterCusTransMode);
        editor.apply();
    }

    public static String getAltRotCode() {
        return loginSharedPref.getString(ALT_ROT_CODE,"");
    }

    public static void setAltRotCode(String AltRotCode) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ALT_ROT_CODE,AltRotCode);
        editor.apply();
    }
    public static String getRotInvtrans() {
        return loginSharedPref.getString(ROT_INVTRANS,"");
    }

    public static void setRotInvtrans(String RotInvtrans) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_INVTRANS,RotInvtrans);
        editor.apply();
    }
    public static String getRotCustrans() {
        return loginSharedPref.getString(ROT_CUSTRANS,"");
    }

    public static void setRotCustrans(String RotCustrans) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_CUSTRANS,RotCustrans);
        editor.apply();
    }
    public static String getRotMerchtrans() {
        return loginSharedPref.getString(ROT_MERCHTRANS,"");
    }

    public static void setRotMerchtrans(String RotMerchtrans) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_MERCHTRANS,RotMerchtrans);
        editor.apply();
    }


    public static String getvehicleNumber() {
        // return loginSharedPref.getString(getIsLoadoutExcessallow(),"");
        return loginSharedPref.getString(VEHICLE_NUMBER,"");
    }

    public static void setvehicleNumber(String returnType) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(VEHICLE_NUMBER,returnType);
        editor.apply();
    }
    public static String getEnableHelper() {
        // return loginSharedPref.getString(getIsLoadoutExcessallow(),"");
        return loginSharedPref.getString(ENABLE_HELPER,"");
    }

    public static void setEnableHelper(String returnType) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ENABLE_HELPER,returnType);
        editor.apply();
    }

    public static String getEnableVehicle() {
        // return loginSharedPref.getString(getIsLoadoutExcessallow(),"");
        return loginSharedPref.getString(ENABLE_VEHICLE,"");
    }

    public static void setEnableVehicle(String returnType) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ENABLE_VEHICLE,returnType);
        editor.apply();
    }
    public static String getvehicleID() {
        // return loginSharedPref.getString(getIsLoadoutExcessallow(),"");
        return loginSharedPref.getString(VEHICLE_ID,"");
    }

    public static void setvehicleID(String returnType) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(VEHICLE_ID,returnType);
        editor.apply();
    }

    public static String getHelper1id() {
        // return loginSharedPref.getString(getIsLoadoutExcessallow(),"");
        return loginSharedPref.getString(HELPER1ID,"");
    }

    public static void setHelper1id(String returnType) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(HELPER1ID,returnType);
        editor.apply();
    }
    public static String getHelper1name() {
        // return loginSharedPref.getString(getIsLoadoutExcessallow(),"");
        return loginSharedPref.getString(HELPER1NAME,"");
    }

    public static void setHelper1name(String returnType) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(HELPER1NAME,returnType);
        editor.apply();
    }
    public static String getHelper2id() {
        // return loginSharedPref.getString(getIsLoadoutExcessallow(),"");
        return loginSharedPref.getString(HELPER2ID,"");
    }

    public static void setHelper2id(String returnType) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(HELPER2ID,returnType);
        editor.apply();
    }
    public static String getHelper2name() {
        // return loginSharedPref.getString(getIsLoadoutExcessallow(),"");
        return loginSharedPref.getString(HELPER2NAME,"");
    }

    public static void setHelper2name(String returnType) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(HELPER2NAME,returnType);
        editor.apply();
    }



    public static String getVanStockExcessAllow() {
        // return loginSharedPref.getString(getIsLoadoutExcessallow(),"");
        return loginSharedPref.getString(VAN_STOCK_EXCESS_ALLOW,"");
    }

    public static void setVanStockExcessAllow(String returnType) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(VAN_STOCK_EXCESS_ALLOW,returnType);
        editor.apply();
    }
    public static String getNonVanStockAllow() {
        // return loginSharedPref.getString(getIsLoadoutExcessallow(),"");
        return loginSharedPref.getString(NON_VAN_STOCK_ALLOW,"");
    }

    public static void setNonVanStockAllow(String returnType) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(NON_VAN_STOCK_ALLOW,returnType);
        editor.apply();
    }
    public static String getIsSystemStkEnable() {
        // return loginSharedPref.getString(getIsLoadoutExcessallow(),"");
        return loginSharedPref.getString(IS_SYSTEM_STK_ENABLE,"");
    }

    public static void setIsSystemStkEnable(String returnType) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(IS_SYSTEM_STK_ENABLE,returnType);
        editor.apply();
    }

    public static String getRotRestrictedReturnApproval() {
        // return loginSharedPref.getString(getIsLoadoutExcessallow(),"");
        return loginSharedPref.getString(ROT_RESTRICTED_RETURN_APPROVAL,"");
    }

    public static void setRotRestrictedReturnApproval(String returnType) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_RESTRICTED_RETURN_APPROVAL,returnType);
        editor.apply();
    }

    public static String getRotOpenReturnApproval() {
        // return loginSharedPref.getString(getIsLoadoutExcessallow(),"");
        return loginSharedPref.getString(ROT_OPEN_RETURN_APPROVAL,"");
    }

    public static void setRotOpenReturnApproval(String returnType) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_OPEN_RETURN_APPROVAL,returnType);
        editor.apply();
    }

    public static String getBadReturnUnload() {
        // return loginSharedPref.getString(getIsLoadoutExcessallow(),"");
        return loginSharedPref.getString(BAD_RETURN_UNLOAD,"");
    }

    public static void setBadReturnUnload(String returnType) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(BAD_RETURN_UNLOAD,returnType);
        editor.apply();
    }
    public static String getRot_OpnRtnImg() {
        return loginSharedPref.getString(ROT_OPENRTNIMG,"");
    }

    public static void setRot_OpnRtnImg(String returnType) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_OPENRTNIMG,returnType);
        editor.apply();
    }
    public static String getRot_RestrictedRtnImg() {
        return loginSharedPref.getString(ROT_RESTRICTEDRTNIMG,"");
    }

    public static void setRot_RestrictedRtnImg(String returnType) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_RESTRICTEDRTNIMG,returnType);
        editor.apply();
    }
    public static String getRot_ScheduledRtnImg() {
        return loginSharedPref.getString(ROT_SCHEDULEDRTNIMG,"");
    }

    public static void setRot_ScheduledRtnImg(String returnType) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_SCHEDULEDRTNIMG,returnType);
        editor.apply();
    }
    public static String getFieldServicetrans() {
        return loginSharedPref.getString(FIELD_SERVICETRANS,"");
    }

    public static void setFieldServicetrans(String fieldServicetrans) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(FIELD_SERVICETRANS,fieldServicetrans);
        editor.apply();
    }

    public static String getProductiveVisit() {
        return loginSharedPref.getString(PRODUCTIVEVISIT,"");
    }

    public static void setProductiveVisit(String productiveVisit) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(PRODUCTIVEVISIT,productiveVisit);
        editor.apply();
    }

    public static String getIsapprovedReturnGr() {
        return loginSharedPref.getString(ISAPPROVED_RETURN_GR, "");
    }

    public static void setIsapprovedReturnGr(String isapprovedReturnGr) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ISAPPROVED_RETURN_GR, isapprovedReturnGr);
        editor.apply();
    }
    public static String getGrImage() {
        return loginSharedPref.getString(GR_IMAGE, "");
    }

    public static void setGrImage(String grImage) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(GR_IMAGE, grImage);
        editor.apply();
    }

    public static String getIsapprovedReturnBr() {
        return loginSharedPref.getString(ISAPPROVED_RETURN_BR, "");
    }

    public static void setIsapprovedReturnBr(String isapprovedReturnBr) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ISAPPROVED_RETURN_BR, isapprovedReturnBr);
        editor.apply();
    } public static String getDeselect() {
        return loginSharedPref.getString(DESELECT, "");
    }

    public static void setDeselect(String isapprovedReturnBr) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(DESELECT, isapprovedReturnBr);
        editor.apply();
    }

    public static String getLoadTransferRequest() {
        return loginSharedPref.getString(LOAD_TRANSFER_REQUEST,"");
    }

    public static void setLoadTransferRequest(String productiveVisit) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(LOAD_TRANSFER_REQUEST,productiveVisit);
        editor.apply();
    }
    public static String getEnforceScheduleVisit() {
        return loginSharedPref.getString(ENFORCE_SCHEDULE_VISIT,"");
    }

    public static void setEnforceScheduleVisit(String enforceScheduleVisit) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ENFORCE_SCHEDULE_VISIT,enforceScheduleVisit);
        editor.apply();
    }

    public static String getJourneyPlanSeq() {
        return loginSharedPref.getString(ENFORCE_JOURNEY_PLAN_SEQ,"");
    }

    public static void setJourneyPlanSeq(String journeyplanseq) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ENFORCE_JOURNEY_PLAN_SEQ,journeyplanseq);
        editor.apply();
    }

    public static String getDropdownopen() {
        return loginSharedPref.getString(DROP_DOWN_OPEN, "");
    }

    public static void setDropdownopen(String drop_down_open) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(DROP_DOWN_OPEN, drop_down_open);
        editor.apply();
    }
    public static String getGRImage_Mandatory() {
        return loginSharedPref.getString(GRIMAGE_MANDATORY,"");
    }

    public static void setGRImage_Mandatory(String productiveVisit) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(GRIMAGE_MANDATORY,productiveVisit);
        editor.apply();
    }
    public static String getBRImage_Mandatory() {
        return loginSharedPref.getString(BRIMAGE_MANDATORY,"");
    }

    public static void setBRImage_Mandatory(String productiveVisit) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(BRIMAGE_MANDATORY,productiveVisit);
        editor.apply();
    }
    public static String getRotHelperMand() {
        return loginSharedPref.getString(ROT_HELPER_MAND,"");
    }

    public static void setRotHelperMand(String rotHelperMand) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_HELPER_MAND,rotHelperMand);
        editor.apply();
    }

    public static String getWeekendDays() {
        return loginSharedPref.getString(WEEKEND_DAYS, "");
    }

    public static void setWeekendDays(String weekendDays) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(WEEKEND_DAYS, weekendDays);
        editor.apply();
    }public static String getVanToVanApproval() {
        return loginSharedPref.getString(VAN_TO_VAN_APPROVAL, "");
    }

    public static void setVanToVanApproval(String weekendDays) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(VAN_TO_VAN_APPROVAL, weekendDays);
        editor.apply();
    }


    public static String getStartTime() {
        return loginSharedPref.getString(START_TIME, "");
    }

    public static void setStartTime(String weekendDays) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(START_TIME, weekendDays);
        editor.apply();
    }
    public static String getIsVehicleNoMand() {
        return loginSharedPref.getString(IS_VEHICLE_NO_MAND, "");
    }

    public static void setIsVehicleNoMand(String vehicleNoMand) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(IS_VEHICLE_NO_MAND, vehicleNoMand);
        editor.apply();
    }

    public static String getRot_EnableCoupon() {
        return loginSharedPref.getString(Rot_ENABLE_COUPON, "");
    }

    public static void setRot_EnableCoupon(String enablecoupon) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(Rot_ENABLE_COUPON, enablecoupon);
        editor.apply();
    }

    public static String getIs_Bank_Update() {
        return loginSharedPref.getString(IS_BANK_UPDATE, "");
    }

    public static void setIs_Bank_Update(String is_bank_update) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(IS_BANK_UPDATE, is_bank_update);
        editor.apply();
    }

    public static String getWebServiceList() {
        return loginSharedPref.getString(WEB_SERVICE_LIST, "");
    }

    public static void setWebServiceList(String weekendDays) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(WEB_SERVICE_LIST, weekendDays);
        editor.apply();
    }

    public static String getRotEnableKpiAstTracking() {
        return loginSharedPref.getString(ROT_ENABLE_KPI_AST_TRACKING, "");
    }

    public static void setRotEnableKpiAstTracking(String weekendDays) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_ENABLE_KPI_AST_TRACKING, weekendDays);
        editor.apply();
    }

    public static String getRotEnableKpiServReq() {
        return loginSharedPref.getString(ROT_ENABLE_KPI_SERV_REQ, "");
    }

    public static void setRotEnableKpiServReq(String weekendDays) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_ENABLE_KPI_SERV_REQ, weekendDays);
        editor.apply();
    }
    public static String getArChecked() {
        return loginSharedPref.getString(AR_CHECKED, "");
    }

    public static void setArChecked(String weekendDays) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(AR_CHECKED, weekendDays);
        editor.apply();
    }
    public static String getMustSellId() {
        return loginSharedPref.getString(MUST_SELL_ID, "");
    }

    public static void setMustSellId(String weekendDays) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(MUST_SELL_ID, weekendDays);
        editor.apply();
    }

    public static boolean getIsEndDay() {
        return loginSharedPref.getBoolean(IS_END_DAY, false);
    }

    public static void setIsEndDay(boolean isEndDay) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putBoolean(IS_END_DAY, isEndDay);
        editor.apply();
    }
    public static String getrot_EnableCouponLeaf() {
        return loginSharedPref.getString(ROT_ENABLECOUPONLEAF,"");
    }

    public static void setrot_EnableCouponLeaf(String productiveVisit) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_ENABLECOUPONLEAF,productiveVisit);
        editor.apply();
    }
    public static String getrot_RedeemCouponFlag() {
        return loginSharedPref.getString(ROT_REDEEMCOUPONFLAG,"");
    }

    public static void setrot_RedeemCouponFlag(String productiveVisit) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_REDEEMCOUPONFLAG,productiveVisit);
        editor.apply();
    }
    public static String getEnablePettyCash() {
        return loginSharedPref.getString(ENABLE_PETTY_CASH, "");
    }

    public static void setEnablePettyCash(String weekendDays) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ENABLE_PETTY_CASH, weekendDays);
        editor.apply();
    }
    public static String getPettyCashLimit() {
        return loginSharedPref.getString(PETTY_CASH_LIMIT, "");
    }

    public static void setPettyCashLimit(String pettyCashLimit) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(PETTY_CASH_LIMIT, pettyCashLimit);
        editor.apply();
    }
    public static String getrot_SetlmntVarLimit() {
        return loginSharedPref.getString(ROT_SETLMNTVARLIMIT,"");
    }

    public static void setrot_SetlmntVarLimit(String rot_SetlmntVarLimit) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_SETLMNTVARLIMIT,rot_SetlmntVarLimit);
        editor.apply();
    }
    public static String getrot_IsLoadIn() {
        return loginSharedPref.getString(ROT_ISLOADIN,"");
    }

    public static void setrot_IsLoadIn(String rot_IsLoadIn) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_ISLOADIN,rot_IsLoadIn);
        editor.apply();
    }
    public static String getrot_IsLoadOut() {
        return loginSharedPref.getString(ROT_ISLOADOUT,"");
    }

    public static void setrot_IsLoadOut(String rot_IsLoadOut) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_ISLOADOUT,rot_IsLoadOut);
        editor.apply();
    }
    public static String getrot_IsInventory() {
        return loginSharedPref.getString(ROT_ISINVENTORY,"");
    }

    public static void setrot_IsInventory(String rot_IsInventory) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_ISINVENTORY,rot_IsInventory);
        editor.apply();
    }

    public static String getrot_OverrideOnline() {
        return loginSharedPref.getString(ROT_ISOVERRIDEONLINE,"");
    }

    public static void setrot_OverrideOnline(String rot_OverrideOnline) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_ISOVERRIDEONLINE,rot_OverrideOnline);
        editor.apply();
    }
    public static String getrot_KpiSetting() {
        return loginSharedPref.getString(ROT_KPI_SETTING,"");
    }

    public static void setrot_KpiSetting(String rot_KpiSetting) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_KPI_SETTING,rot_KpiSetting);
        editor.apply();
    }
    public static String getRotEnableMultipleUom() {
        return loginSharedPref.getString(ROT_ENABLE_MULTIPLE_UOM,"");
    }

    public static void setRotEnableMultipleUom(String rotEnableMultipleUom) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_ENABLE_MULTIPLE_UOM,rotEnableMultipleUom);
        editor.apply();
    }
    public static String getRotAllowZeroItemPricing() {
        return loginSharedPref.getString(ROT_ALLOW_ZERO_ITEM_PRICING,"");
    }

    public static void setRotAllowZeroItemPricing(String rot_AllowZeroItemPricing) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_ALLOW_ZERO_ITEM_PRICING,rot_AllowZeroItemPricing);
        editor.apply();
    }
    public static String getRotCustomerExitEnforce() {
        return loginSharedPref.getString(ROT_CUSTOMER_EXIT_ENFORCE,"");
    }

    public static void setRotCustomerExitEnforce(String rot_CustomerExitEnforce) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_CUSTOMER_EXIT_ENFORCE,rot_CustomerExitEnforce);
        editor.apply();
    }
    public static String getRotVanstockChecking() {
        return loginSharedPref.getString(ROT_VANSTOCK_CHECKING,"");
    }

    public static void setRotVanstockChecking(String rot_VanStockChecking) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_VANSTOCK_CHECKING,rot_VanStockChecking);
        editor.apply();
    }
    public static String getRotCompanyCode() {
        return loginSharedPref.getString(ROT_COMPANY_CODE,"");
    }

    public static void setRotCompanyCode(String rot_CompanyCode) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_COMPANY_CODE,rot_CompanyCode);
        editor.apply();
    }
    public static String getComBaseCurrency() {
        return loginSharedPref.getString(COM_BASECURRENCY,"");
    }

    public static void setComBaseCurrency(String com_basecurrency) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(COM_BASECURRENCY,com_basecurrency);
        editor.apply();
    }

    public static String getRotEnddayLogfileUpload() {
        return loginSharedPref.getString(ROT_ENDDAY_LOGFILEUPLOAD,"");
    }

    public static void setRotEnddayLogfileUpload(String rot_EnddayLogfileUpload) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_ENDDAY_LOGFILEUPLOAD,rot_EnddayLogfileUpload);
        editor.apply();
    }
    public static String getHelper1nameAr() {
        // return loginSharedPref.getString(getIsLoadoutExcessallow(),"");
        return loginSharedPref.getString(HELPER1NAME_AR,"");
    }

    public static void setHelper1nameAr(String returnType) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(HELPER1NAME_AR,returnType);
        editor.apply();
    }

    public static String getHelper2nameAr() {
        return loginSharedPref.getString(HELPER2NAME_AR,"");
    }

    public static void setHelper2nameAr(String Helper2NameAr) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(HELPER2NAME_AR,Helper2NameAr);
        editor.apply();
    }

    public static String getVehicleNumberAr() {
        return loginSharedPref.getString(VEHICLE_NUMBER_AR,"");
    }

    public static void setVehicleNumberAr(String VehicleNumberAr) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(VEHICLE_NUMBER_AR,VehicleNumberAr);
        editor.apply();
    }

    public static String getROT_ENABLEPROCESSVERIFICATION() {
        return loginSharedPref.getString(ROT_ENABLEPROCESSVERIFICATION,"");
    }

    public static void setROT_ENABLEPROCESSVERIFICATION(String rot_enableprocessverification) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_ENABLEPROCESSVERIFICATION,rot_enableprocessverification);
        editor.apply();
    }

    public static String getRotBatchautoallocation() {
        return loginSharedPref.getString(ROT_BATCHAUTOALLOCATION,"");
    }

    public static void setRotBatchautoallocation(String rotBatchautoallocation) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_BATCHAUTOALLOCATION,rotBatchautoallocation);
        editor.apply();
    }
    public static String getRotEnabletoollist() {
        return loginSharedPref.getString(ROT_ENABLE_TOOLLIST,"");
    }

    public static void setRotEnabletoollist(String rotEnabletoollist) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_ENABLE_TOOLLIST,rotEnabletoollist);
        editor.apply();
    }
    public static String getRotLoadOutEdit() {
        return loginSharedPref.getString(ROT_LOAD_OUT_EDIT,"");
    }

    public static void setRotLoadOutEdit(String rotLoadOutEdit) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_LOAD_OUT_EDIT,rotLoadOutEdit);
        editor.apply();
    }
    public static String getDeliveryTab() {
        return loginSharedPref.getString(DELIVERY_TAB, "");
    }

    public static void setDeliveryTab(String deliveryTab) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(DELIVERY_TAB, deliveryTab);
        editor.apply();

    }
    public static String getRotIsassetmanagement() {
        return loginSharedPref.getString(ROT_ISASSETMANAGEMENT, "");
    }

    public static void setRotIsassetmanagement(String deliveryTab) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_ISASSETMANAGEMENT, deliveryTab);
        editor.apply();

    }

public static String getRotEnableCalenderView() {
        return loginSharedPref.getString(ROT_ENABLE_CALENDER_VIEW, "");
    }

    public static void setRotEnableCalenderView(String deliveryTab) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_ENABLE_CALENDER_VIEW, deliveryTab);
        editor.apply();

    }


    public static String getBaseCurrency() {
        return loginSharedPref.getString(BASE_CURRENCY,"");
    }

    public static void setBaseCurrency(String baseCurrency) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(BASE_CURRENCY,baseCurrency);
        editor.apply();
    }

    public static String getRotBatchautoallocationedit() {
        return loginSharedPref.getString(ROT_BATCHAUTOALLOCATIONEDIT,"");
    }

    public static void setRotBatchautoallocationedit(String rotBatchautoallocationedit) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_BATCHAUTOALLOCATIONEDIT,rotBatchautoallocationedit);
        editor.apply();
    }

    public static String getRotEnableRevertrequest() {
        return loginSharedPref.getString(ROT_ENABLE_REVERTREQUEST,"");
    }

    public static void setRotEnableRevertrequest(String rotEnableRevertrequest) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_ENABLE_REVERTREQUEST,rotEnableRevertrequest);
        editor.apply();
    }
    public static String getRotEnablebatchitemeditApproval() {
        return loginSharedPref.getString(ROT_ENABLEBATCHITEMEDIT_APPROVAL,"");
    }

    public static void setRotEnablebatchitemeditApproval(String rotEnablebatchitemeditApproval) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_ENABLEBATCHITEMEDIT_APPROVAL,rotEnablebatchitemeditApproval);
        editor.apply();
    }

    public static String getRotEnableDeviceIdApproval() {
        return loginSharedPref.getString(ROT_ENABLE_DEVICE_ID_APPROVAL,"");
    }

    public static void setRotEnableDeviceIdApproval(String rot_EnableDeviceIDApproval) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_ENABLE_DEVICE_ID_APPROVAL,rot_EnableDeviceIDApproval);
        editor.apply();
    }

    public static String getRotInvoicePrefix() {
        return loginSharedPref.getString(ROT_INVOICE_PREFIX, "");
    }

    public static void setRotInvoicePrefix(String rot_InvoicePrefix) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_INVOICE_PREFIX, rot_InvoicePrefix);
        editor.apply();
    }


    public static String getRotOrderPrefix() {
        return loginSharedPref.getString(ROT_ORDER_PREFIX, "");
    }

    public static void setRotOrderPrefix(String rot_OrderPrefix) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_ORDER_PREFIX, rot_OrderPrefix);
        editor.apply();
    }



    public static String getRotGdReturnPrefix() {
        return loginSharedPref.getString(ROT_GD_RETURN_PREFIX, "");
    }

    public static void setRotGdReturnPrefix(String rot_GDReturnPrefix) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_GD_RETURN_PREFIX, rot_GDReturnPrefix);
        editor.apply();
    }


    public static String getRotBdReturnPrefix() {
        return loginSharedPref.getString(ROT_BD_RETURN_PREFIX, "");
    }

    public static void setRotBdReturnPrefix(String rot_BDReturnPrefix) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_BD_RETURN_PREFIX, rot_BDReturnPrefix);
        editor.apply();
    }



    public static String getRotArPrefix() {
        return loginSharedPref.getString(ROT_AR_PREFIX, "");
    }

    public static void setRotArPrefix(String rot_ARPrefix) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_AR_PREFIX, rot_ARPrefix);
        editor.apply();
    }


    public static String getRotAdvancePrefix() {
        return loginSharedPref.getString(ROT_ADVANCE_PREFIX, "");
    }

    public static void setRotAdvancePrefix(String rot_AdvancePrefix) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_ADVANCE_PREFIX, rot_AdvancePrefix);
        editor.apply();
    }
    public static String getRotImportDatabase() {
        return loginSharedPref.getString(ROT_IMPORT_DATABASE, "");
    }

    public static void setRotImportDatabase(String rot_importDatabase) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_IMPORT_DATABASE, rot_importDatabase);
        editor.apply();
    }


    public static String getRotHomeSetting() {
        return loginSharedPref.getString(ROT_HOME_SETTING, "");
    }

    public static void setRotHomeSetting(String rot_importDatabase) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_HOME_SETTING, rot_importDatabase);
        editor.apply();
    }
    public static String getRotGdbdReturnPrefix() {
        return loginSharedPref.getString(ROT_GDBD_RETURN_PREFIX, "");
    }

    public static void setRotGdbdReturnPrefix(String rotGdbdReturnPrefix) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(ROT_GDBD_RETURN_PREFIX, rotGdbdReturnPrefix);
        editor.apply();
    }
    public static String getMnthYear() {
        return loginSharedPref.getString(MNTH_YEAR,"");
    }

    public static void setMnthYear(String PrinterMode) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(MNTH_YEAR,PrinterMode);
        editor.apply();
    }
    public static String getWareHouseStockUpdate() {
        return loginSharedPref.getString(WARE_HOUSE_STOCK_UPDATE_DURATION,"");
    }

    public static void setWareHouseStockUpdate(String PrinterMode) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(WARE_HOUSE_STOCK_UPDATE_DURATION,PrinterMode);
        editor.apply();
    }

    public static String getUsrImage() {
        return loginSharedPref.getString(USR_IMAGE,"");
    }

    public static void setUsrImage(String usr_Image) {
        SharedPreferences.Editor editor = loginSharedPref.edit();
        editor.putString(USR_IMAGE,usr_Image);
        editor.apply();
    }







}

