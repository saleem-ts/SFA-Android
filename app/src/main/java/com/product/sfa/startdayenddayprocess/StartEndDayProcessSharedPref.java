package com.product.sfa.startdayenddayprocess;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;

public class StartEndDayProcessSharedPref {

    private static final String IS_START_DAY = "is_start_day";
    private static final String IS_END_DAY = "is_end_day";
    private static final String UDP_ID = "udp_id";

    private static final  String RES_ID = "res_ID";
    private static final  String IS_SETTLEMENT_DONE = "is_settlement_done";
    private static final  String IS_END_DAY_CALLED = "is_end_day_called";

    private static final String START_TIME = "start_time";
    private static final String END_TIME = "end_time";
    private static final String DECIMALCOUNT = "decimal_Count";
    private static final String CURRENCY = "currency";
    private static final String SETT_FROM = "sett_from";
    private static final String AR_MANUAL_ALLOCATION = "ARManualAlloc";
    private static final String ENFORCE_NOTIFICATION = "Enforce_Notification";
    private static final String SEARCH_TEXT = "search_text";
    private static final String DOWNLOAD_SUCCESS = "download_success";
    private static final String APP_PROCESS_COMPLETE = "app_process_complete";
    private static final String CRASH_REPORT = "crash_report";
    private static final String START_DAY_FLAG = "start_day_flag";
    private static final String START_DATE = "start_date";
    private static final String LO_REV_DATE = "lo_rev_date";
    private static final String LO_REV_TIME = "lo_rev_time";
    private static final String AP_REV_DATE = "ap_rev_date";
    private static final String AP_REV_TIME = "ap_rev_time";
    private static final String ST_REV_DATE = "st_rev_date";
    private static final String ST_REV_TIME = "st_rev_time";

    private static final String PKEY_FOR_NON_SCH_START = "pkey_non_sch_start";
    private static final String Rot_ENABLE_INV_RECONF_APPROVAL = "rot_EnableInvReconfApproval";
    private static final String STARTDAY_APPROVAL = "startday_approval";
    private static final String WEIGHING_QTY_COUNT = "weighing_qty_count";
    private static final String IS_STOCKDATA = "is_stockData";
    private static final String CUS_TYPE = "cus_type";
    private static final String CUS_AREA = "cus_area";
    private static final String ORDER_REQUEST_QTY_MAX_DIGIT = "orderReq_Qty_MaxDigit";



    private static SharedPreferences startEndProcessSharedPref;
    private static final String TAG = "StartEndProcessSharedPref";

    public StartEndDayProcessSharedPref() {
    }


    public static void init(Context context) {
        if (startEndProcessSharedPref == null) {
            startEndProcessSharedPref = context.getSharedPreferences(TAG, Activity.MODE_PRIVATE);
        }
    }

    public static SharedPreferences getStartEndProcessSharedPref() {
        return startEndProcessSharedPref;
    }

    public static void clearSharedPreferences() {
        SharedPreferences.Editor editor = startEndProcessSharedPref.edit();
        editor.clear();
        editor.apply();
    }

    public static boolean getIsStartDay() {
        return startEndProcessSharedPref.getBoolean(IS_START_DAY, false);
    }

    public static void setIsStartDay(boolean isStartDay) {
        SharedPreferences.Editor editor = startEndProcessSharedPref.edit();
        editor.putBoolean(IS_START_DAY, isStartDay);
        editor.apply();
    }


    public static boolean getIsEndDay() {
        return startEndProcessSharedPref.getBoolean(IS_END_DAY, false);
    }

    public static void setIsEndDay(boolean isEndDay) {
        SharedPreferences.Editor editor = startEndProcessSharedPref.edit();
        editor.putBoolean(IS_END_DAY, isEndDay);
        editor.apply();
    }
    public static String getUdpId() {
        return startEndProcessSharedPref.getString(UDP_ID, "");
    }

    public static void  setUdpId(String udpId) {
        SharedPreferences.Editor editor = startEndProcessSharedPref.edit();
        editor.putString(UDP_ID, udpId);
        editor.apply();
    }

    public static void setResId(String resID) {
        SharedPreferences.Editor editor = startEndProcessSharedPref.edit();
        editor.putString(RES_ID, resID);
        editor.apply();
    }

    public static String getResId() {
        return startEndProcessSharedPref.getString(RES_ID, "");
    }

    public static void setIsSettlementDone(Boolean isSettlementDone) {
        SharedPreferences.Editor editor = startEndProcessSharedPref.edit();
        editor.putBoolean(IS_SETTLEMENT_DONE, isSettlementDone);
        editor.apply();
    }

    public static Boolean getIsSettlementDone() {
        return startEndProcessSharedPref.getBoolean(IS_SETTLEMENT_DONE, false);
    }

    public static boolean getIsEndDayCalled() {
        return startEndProcessSharedPref.getBoolean(IS_END_DAY_CALLED, false);
    }

    public static void setIsEndDayCalled(boolean isEndDayCalled) {
        SharedPreferences.Editor editor = startEndProcessSharedPref.edit();
        editor.putBoolean(IS_END_DAY_CALLED, isEndDayCalled);
        editor.apply();
    }

    public static String getStartTime() {
        return startEndProcessSharedPref.getString(START_TIME, "");
    }

    public static void setStartTime(String startTime) {
        SharedPreferences.Editor editor = startEndProcessSharedPref.edit();
        editor.putString(START_TIME, startTime);
        editor.apply();
    }


    public static String getEndTime() {
        return startEndProcessSharedPref.getString(END_TIME, "");
    }

    public static void setEndTime(String endTime) {
        SharedPreferences.Editor editor = startEndProcessSharedPref.edit();
        editor.putString(END_TIME, endTime);
        editor.apply();
    }
    public static String getDecimalcount() {
        return startEndProcessSharedPref.getString(DECIMALCOUNT, "");
    }

    public static void setDecimalcount(String decimalcount) {
        SharedPreferences.Editor editor = startEndProcessSharedPref.edit();
        editor.putString(DECIMALCOUNT, decimalcount);
        editor.apply();
    }

    public static String getSettFrom() {
        return startEndProcessSharedPref.getString(SETT_FROM, "");
    }

    public static void setSettFrom(String SettFrom) {
        SharedPreferences.Editor editor = startEndProcessSharedPref.edit();
        editor.putString(SETT_FROM, SettFrom);
        editor.apply();
    }
    public static String getARManualAlloc() {
        return startEndProcessSharedPref.getString(AR_MANUAL_ALLOCATION, "");
    }

    public static void setARManualAlloc(String SettFrom) {
        SharedPreferences.Editor editor = startEndProcessSharedPref.edit();
        editor.putString(AR_MANUAL_ALLOCATION, SettFrom);
        editor.apply();
    }
    public static String getEnforceNotification() {
        return startEndProcessSharedPref.getString(ENFORCE_NOTIFICATION, "");
    }

    public static void setEnforceNotification(String SettFrom) {
        SharedPreferences.Editor editor = startEndProcessSharedPref.edit();
        editor.putString(ENFORCE_NOTIFICATION, SettFrom);
        editor.apply();
    }
    public static String getRot_EnableInvReconfApproval() {
        return startEndProcessSharedPref.getString(Rot_ENABLE_INV_RECONF_APPROVAL, "");
    }

    public static void setRot_EnableInvReconfApproval(String SettFrom) {
        SharedPreferences.Editor editor = startEndProcessSharedPref.edit();
        editor.putString(Rot_ENABLE_INV_RECONF_APPROVAL, SettFrom);
        editor.apply();
    }





    public static String getCurrency() {
        return startEndProcessSharedPref.getString(CURRENCY, "");
    }

    public static void setCurrency(String currency) {
        SharedPreferences.Editor editor = startEndProcessSharedPref.edit();
        editor.putString(CURRENCY, currency);
        editor.apply();
    }

    public static String getPkeyForNonSchStart() {
        return startEndProcessSharedPref.getString(PKEY_FOR_NON_SCH_START, "");
    }

    public static void setPkeyForNonSchStart(String pkey) {
        SharedPreferences.Editor editor = startEndProcessSharedPref.edit();
        editor.putString(PKEY_FOR_NON_SCH_START, pkey);
        editor.apply();
    }
    public static String getSearchText() {
        return startEndProcessSharedPref.getString(SEARCH_TEXT, "");
    }

    public static void setSearchText(String searchText) {
        SharedPreferences.Editor editor = startEndProcessSharedPref.edit();
        editor.putString(SEARCH_TEXT, searchText);
        editor.apply();
    }

    public static String getDownloadSuccess() {
        return startEndProcessSharedPref.getString(DOWNLOAD_SUCCESS, "");
    }

    public static void setDownloadSuccess(String DownloadSuccess) {
        SharedPreferences.Editor editor = startEndProcessSharedPref.edit();
        editor.putString(DOWNLOAD_SUCCESS, DownloadSuccess);
        editor.apply();
    }



    public static boolean getAppProcessComplete() {
        return startEndProcessSharedPref.getBoolean(APP_PROCESS_COMPLETE, false);
    }

    public static void setAppProcessComplete(boolean AppProcessComplete) {
        SharedPreferences.Editor editor = startEndProcessSharedPref.edit();
        editor.putBoolean(APP_PROCESS_COMPLETE, AppProcessComplete);
        editor.apply();
    }

    public static String getCrashReport() {
        return startEndProcessSharedPref.getString(CRASH_REPORT, "");
    }

    public static void setCrashReport(String crashReport) {
        SharedPreferences.Editor editor = startEndProcessSharedPref.edit();
        editor.putString(CRASH_REPORT, crashReport);
        editor.apply();
    }

    public static String getStartDayFlag() {
        return startEndProcessSharedPref.getString(START_DAY_FLAG, "");
    }

    public static void setStartDayFlag(String startDayFlag) {
        SharedPreferences.Editor editor = startEndProcessSharedPref.edit();
        editor.putString(START_DAY_FLAG, startDayFlag);
        editor.apply();
    }
    public static String getStartDate() {
        return startEndProcessSharedPref.getString(START_DATE, "");
    }

    public static void setStartDate(String startDate) {
        SharedPreferences.Editor editor = startEndProcessSharedPref.edit();
        editor.putString(START_DATE, startDate);
        editor.apply();
    }

    public static String getLoRevDate() {
        return startEndProcessSharedPref.getString(LO_REV_DATE, "");
    }

    public static void setLoRevDate(String loRevDate) {
        SharedPreferences.Editor editor = startEndProcessSharedPref.edit();
        editor.putString(LO_REV_DATE, loRevDate);
        editor.apply();
    }
    public static String getLoRevTime() {
        return startEndProcessSharedPref.getString(LO_REV_TIME, "");
    }

    public static void setLoRevTime(String loRevTime) {
        SharedPreferences.Editor editor = startEndProcessSharedPref.edit();
        editor.putString(LO_REV_TIME, loRevTime);
        editor.apply();
    }

    public static String getApRevDate() {
        return startEndProcessSharedPref.getString(AP_REV_DATE, "");
    }

    public static void setApRevDate(String apRevDate) {
        SharedPreferences.Editor editor = startEndProcessSharedPref.edit();
        editor.putString(AP_REV_DATE, apRevDate);
        editor.apply();
    }
    public static String getApRevTime() {
        return startEndProcessSharedPref.getString(AP_REV_TIME, "");
    }

    public static void setApRevTime(String apRevTime) {
        SharedPreferences.Editor editor = startEndProcessSharedPref.edit();
        editor.putString(AP_REV_TIME, apRevTime);
        editor.apply();
    }

    public static String getStRevDate() {
        return startEndProcessSharedPref.getString(ST_REV_DATE, "");
    }

    public static void setStRevDate(String stRevDate) {
        SharedPreferences.Editor editor = startEndProcessSharedPref.edit();
        editor.putString(ST_REV_DATE, stRevDate);
        editor.apply();
    }
    public static String getStRevTime() {
        return startEndProcessSharedPref.getString(ST_REV_TIME, "");
    }

    public static void setStRevTime(String stRevTime) {
        SharedPreferences.Editor editor = startEndProcessSharedPref.edit();
        editor.putString(ST_REV_TIME, stRevTime);
        editor.apply();
    }

    public static boolean getStartDayApproval() {
        return startEndProcessSharedPref.getBoolean(STARTDAY_APPROVAL, false);
    }

    public static void setStartDayApproval(boolean startDayApproval) {
        SharedPreferences.Editor editor = startEndProcessSharedPref.edit();
        editor.putBoolean(STARTDAY_APPROVAL, startDayApproval);
        editor.apply();
    }
    public static String getweighing_decimalcount() {
        return startEndProcessSharedPref.getString(WEIGHING_QTY_COUNT, "");
    }

    public static void setweighing_decimalcount(String wdecimalcount) {
        SharedPreferences.Editor editor = startEndProcessSharedPref.edit();
        editor.putString(WEIGHING_QTY_COUNT, wdecimalcount);
        editor.apply();
    }
    public static String getIsStockdata() {
        return startEndProcessSharedPref.getString(IS_STOCKDATA, "");
    }

    public static void setIsStockdata(String isStockdata) {
        SharedPreferences.Editor editor = startEndProcessSharedPref.edit();
        editor.putString(IS_STOCKDATA, isStockdata);
        editor.apply();
    }
    public static String getCus_type() {
        return startEndProcessSharedPref.getString(CUS_TYPE, "");
    }

    public static void setCus_type(String custype) {
        SharedPreferences.Editor editor = startEndProcessSharedPref.edit();
        editor.putString(CUS_TYPE, custype);
        editor.apply();
    }
    public static String getOrderRequestQtyMaxDigit() {
        return startEndProcessSharedPref.getString(ORDER_REQUEST_QTY_MAX_DIGIT, "");
    }

    public static void setOrderRequestQtyMaxDigit(String orderReq_Qty_MaxDigit) {
        SharedPreferences.Editor editor = startEndProcessSharedPref.edit();
        editor.putString(ORDER_REQUEST_QTY_MAX_DIGIT, orderReq_Qty_MaxDigit);
        editor.apply();
    }
}
