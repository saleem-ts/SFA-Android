package com.product.sfa.utils.sqlite.adapter.master;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.io.IOException;
import java.io.StringReader;

public class RouteSettingTableAdapter {
    private static final String TAG = "DBUserSettingsAdapter";
    private static final String TABLE_ROUTE_SETTINGS = "Tb_Route_Settings";

    // Columns (based on JSON keys)
    private static final String ID = "id";
    private static final String ROT_IS_UNLOAD = "rot_IsUnload";
    private static final String USR_IS_TRACKING_NEEDED = "usr_IsTrackingNeeded";
    private static final String USR_TRACKING_DURATION = "usr_TrackingDuration";
    private static final String ROT_ALLOW_SETTLMNT_DISCREPANCY = "rot_AllowSetlmntDiscrepancy";
    private static final String ENFORCE_JP = "EnforceJP";
    private static final String ROT_ENABLE_ODOMETER = "rot_EnableOdometer";
    private static final String IS_ROUTINE_CHECK = "IsRoutineCheck";
    private static final String ENABLE_LOADIN_SIGN = "EnableloadinSign";
    private static final String ENABLE_LOAD_TRANSFER_SIGN = "EnableloadTransferSign";
    private static final String ENABLE_LOAD_OUT_SIGN = "EnableLoadOutSign";
    private static final String ENABLE_SUGGESTED_LOD_REQ = "EnableSuggestedLODReq";
    private static final String ROT_IS_LOAD_TRANSFER = "rot_isLoadTransfer";
    private static final String ROT_IS_LOAD_REQ = "rot_isLoadReq";
    private static final String ROT_IS_LOADIN_EDIT = "rot_isLoadInEdit";
    private static final String ROT_IS_LOADOUT_EDIT = "rot_isLoadOutEdit";
    private static final String IS_LOADOUT_EXCESS_ALLOW = "isLoadOutExcessAllow";
    private static final String ROT_SETTLEMENT = "rot_Settlement";
    private static final String ENABLE_LOAD_REJECTION = "rot_EnableLoadRejection";
    private static final String ENABLE_VANTOVAN = "rot_EnableVantoVan";
    private static final String ENABLE_OPT_CREATION = "rot_EnableOptCreation";
    private static final String ROT_IS_ENDORSEMENT_ENABLED = "rot_IsEndorsementEnabled";
    private static final String ROT_RETURN_TYPE = "rot_ReturnType";
    private static final String PRINT_MODE = "PrintMode";
    private static final String SUPERVISOR = "Supervisor";
    private static final String MOBILE = "Mobile";
    private static final String INVENTORY_OUT_MODE = "InventoryOutMode";
    private static final String CUS_TRANS_OUT_MODE = "CusTransOutMode";
    private static final String ALT_ROT_CODE = "AltRotCode";
    private static final String ROT_INV_TRANS = "rot_InvTrans";
    private static final String ROT_CUS_TRANS = "rot_CusTrans";
    private static final String ROT_MERCH_TRANS = "rot_MerchTrans";
    private static final String MERCH_TRANS_NAME = "MerchTransName";
    private static final String VANSTOCK_EXCESS_ALLOW = "rot_VanstockExcessAllow";
    private static final String NONVANSTOCK_ALLOW = "rot_NonvanstockAllow";
    private static final String BAD_RETURN_UNLOAD = "rot_BadReturnUnload";
    private static final String ROT_OPN_RTN_IMG = "rot_OpnRtnImg";
    private static final String ROT_RESTRICTED_RTN_IMG = "rot_RestrictedRtnImg";
    private static final String ROT_SCHEDULED_RTN_IMG = "rot_ScheduledRtnImg";
    private static final String ROT_RESTRICTED_RTN_APPROVAL = "rot_RestrictedRtnApproval";
    private static final String ROT_OPEN_RTN_APPROVAL = "rot_OpenRtnApproval";
    private static final String ROT_IS_SYSTEM_STK_ENABLE = "rot_IsSystemStkEnable";
    private static final String ROT_TYPE = "rot_Type";
    private static final String FIELD_SERVICE_TRANS = "rot_FieldServiceTrans";
    private static final String PRODUCTIVE_VISIT = "rot_ProductiveVisit";
    private static final String ROT_IS_LOADTRANS_APPRVL_ENABLE = "rot_IsLoadTransApprvlEnable";
    private static final String ENFORCE_SCHEDULED_VISIT = "rot_EnforceSchVisit";
    private static final String ENFORCE_JOURNEYPLAN_SEQ = "rot_EnforceJrnyplanSeq";
    private static final String GR_IMAGE = "rot_GRImage";
    private static final String GR_IMAGE_MANDATORY = "rot_GRImg_IsMandatory";
    private static final String BR_IMAGE_MANDATORY = "rot_BRImg_IsMandatory";
    private static final String WEEKEND_DAYS = "WeekEnd_Days";
    private static final String VANTOVAN_APPROVAL = "rot_VanToVan_Approval";
    private static final String ROT_ENABLE_KPI_AST_TRACKING = "rot_EnableKPIAstTracking";
    private static final String ROT_ENABLE_KPI_SERV_REQ = "rot_EnableKPIServReq";
    private static final String ENABLE_PETTY_CASH = "rot_EnablePettyCash";
    private static final String IS_VEHICLE_NO_MAND = "rot_IsVehicleNo_Mand";
    private static final String ROT_HELPER_MAND = "rot_HelperMand";
    private static final String ROT_SETTLEMENT_FROM = "rot_SettlementFrom";
    private static final String AR_MANUAL_ALLOC = "rot_ARManualAlloc";
    private static final String ROT_ENFORCE_NOTIFICATION = "rot_EnforceNotification";
    private static final String ROT_ENABLE_INV_RECONF_APPROVAL = "rot_EnableInvReconfApproval";
    private static final String ENABLE_COUPON = "rot_EnableCoupon";
    private static final String IS_BANK_UPDATE = "rot_IsBankUpdate";
    private static final String ROT_ENABLE_FUTURE_EXP_DEL = "rot_EnableFutureExpDel";
    private static final String ROT_SETTLMNT_VAR_LIMIT = "rot_SetlmntVarLimit";
    private static final String ROT_ENABLE_COUPON_LEAF = "rot_EnableCouponLeaf";
    private static final String PETTY_CASH_LIMIT = "rot_PettyCash_Limit";
    private static final String ROT_IS_LOADIN = "rot_IsLoadIn";
    private static final String ROT_IS_LOADOUT = "rot_IsLoadOut";
    private static final String ROT_IS_INVENTORY = "rot_IsInventory";
    private static final String ROT_KPI_SETTINGS = "rot_KPISettings";
    private static final String ROT_OVERRIDE_ONLINE = "rot_OverrideOnline";
    private static final String ROT_ENABLE_MULTIPLE_UOM = "rot_EnableMultipleUOM";
    private static final String ROT_ALLOW_ZERO_ITEM_PRICING = "rot_AllowZeroItemPricing";
    private static final String ROT_CUSTOMER_EXIT_ENFORCE = "rot_CustomerExitEnforce";
    private static final String ROT_VANSTOCK_CHECKING = "rot_VanStockChecking";
    private static final String ROT_ENDDAY_LOGFILE_UPLOAD = "rot_EnddayLogfileUpload";
    private static final String ROT_PRINTER_TYPE = "rot_PrinterType";
    private static final String ROT_ENABLE_PROCESS_VERIFICATION = "rot_EnableProcessVerification";
    private static final String ROT_BATCH_AUTO_ALLOCATION = "rot_BatchAutoAllocation";
    private static final String ROT_ENABLE_REVERT_REQUEST = "rot_EnableRevertRequest";
    private static final String ROT_BATCH_AUTO_ALLOCATION_EDIT = "rot_BatchAutoAllocationEdit";
    private static final String ROT_ENABLE_CALENDER_VIEW = "rot_EnableCalenderView";
    private static final String ROT_IS_ASSET_MANAGEMENT = "rot_IsAssetManagement";
    private static final String ROT_ENABLE_LOGOUT_AFTER_ENDDAY = "rot_EnableLogoutafterendday";
    private static final String ROT_ENABLE_DEVICEID_APPROVAL = "rot_EnableDeviceIDApproval";
    private static final String ROT_INVOICE_PREFIX = "rot_InvoicePrefix";
    private static final String ROT_ORDER_PREFIX = "rot_OrderPrefix";
    private static final String ROT_GDRETURN_PREFIX = "rot_GDReturnPrefix";
    private static final String ROT_BDRETURN_PREFIX = "rot_BDReturnPrefix";
    private static final String ROT_ARPREFIX = "rot_ARPrefix";
    private static final String ROT_ADVANCE_PREFIX = "rot_AdvancePrefix";
    private static final String ROT_ENABLE_BATCH_ITEM_EDIT_APPROVAL = "rot_EnableBatchItemEditApproval";
    private static final String STATUS = "Status";
    private static final String ENABLEVEHICLE = "rot_EnableVehicle";
    private static final String ENABLEHELPER = "rot_EnableHelper";
    private static final String ENABLETOOLLIST = "rot_EnableToolList";
    private static final String ROT_IMPORT_DATABASE = "rot_ImportDatabase";
    private static final String ROT_FENCINGRADIUS = "rot_FencingRadius";
    private static final String ROT_ISADVANCE = "rot_IsAdvPayment";
    private static final String ROT_HOMESETTINGS = "rot_HomeScreenSettings";

    // Create table query
    private static final String CREATE_ROUTE_SETTINGS_TABLE = "CREATE TABLE " + TABLE_ROUTE_SETTINGS + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ROT_IS_UNLOAD + " TEXT,"
            + USR_IS_TRACKING_NEEDED + " TEXT,"
            + USR_TRACKING_DURATION + " TEXT,"
            + ROT_ALLOW_SETTLMNT_DISCREPANCY + " TEXT,"
            + ENFORCE_JP + " TEXT,"
            + ROT_ENABLE_ODOMETER + " TEXT,"
            + IS_ROUTINE_CHECK + " TEXT,"
            + ENABLE_LOADIN_SIGN + " TEXT,"
            + ENABLE_LOAD_TRANSFER_SIGN + " TEXT,"
            + ENABLE_LOAD_OUT_SIGN + " TEXT,"
            + ENABLE_SUGGESTED_LOD_REQ + " TEXT,"
            + ROT_IS_LOAD_TRANSFER + " TEXT,"
            + ROT_IS_LOAD_REQ + " TEXT,"
            + ROT_IS_LOADIN_EDIT + " TEXT,"
            + ROT_IS_LOADOUT_EDIT + " TEXT,"
            + IS_LOADOUT_EXCESS_ALLOW + " TEXT,"
            + ROT_SETTLEMENT + " TEXT,"
            + ENABLE_LOAD_REJECTION + " TEXT,"
            + ENABLE_VANTOVAN + " TEXT,"
            + ENABLE_OPT_CREATION + " TEXT,"
            + ROT_IS_ENDORSEMENT_ENABLED + " TEXT,"
            + ROT_RETURN_TYPE + " TEXT,"
            + PRINT_MODE + " TEXT,"
            + SUPERVISOR + " TEXT,"
            + MOBILE + " TEXT,"
            + INVENTORY_OUT_MODE + " TEXT,"
            + CUS_TRANS_OUT_MODE + " TEXT,"
            + ALT_ROT_CODE + " TEXT,"
            + ROT_INV_TRANS + " TEXT,"
            + ROT_CUS_TRANS + " TEXT,"
            + ROT_MERCH_TRANS + " TEXT,"
            + MERCH_TRANS_NAME + " TEXT,"
            + VANSTOCK_EXCESS_ALLOW + " TEXT,"
            + NONVANSTOCK_ALLOW + " TEXT,"
            + BAD_RETURN_UNLOAD + " TEXT,"
            + ROT_OPN_RTN_IMG + " TEXT,"
            + ROT_RESTRICTED_RTN_IMG + " TEXT,"
            + ROT_SCHEDULED_RTN_IMG + " TEXT,"
            + ROT_RESTRICTED_RTN_APPROVAL + " TEXT,"
            + ROT_OPEN_RTN_APPROVAL + " TEXT,"
            + ROT_IS_SYSTEM_STK_ENABLE + " TEXT,"
            + ROT_TYPE + " TEXT,"
            + FIELD_SERVICE_TRANS + " TEXT,"
            + PRODUCTIVE_VISIT + " TEXT,"
            + ROT_IS_LOADTRANS_APPRVL_ENABLE + " TEXT,"
            + ENFORCE_SCHEDULED_VISIT + " TEXT,"
            + ENFORCE_JOURNEYPLAN_SEQ + " TEXT,"
            + GR_IMAGE + " TEXT,"
            + GR_IMAGE_MANDATORY + " TEXT,"
            + BR_IMAGE_MANDATORY + " TEXT,"
            + WEEKEND_DAYS + " TEXT,"
            + VANTOVAN_APPROVAL + " TEXT,"
            + ROT_ENABLE_KPI_AST_TRACKING + " TEXT,"
            + ROT_ENABLE_KPI_SERV_REQ + " TEXT,"
            + ENABLE_PETTY_CASH + " TEXT,"
            + IS_VEHICLE_NO_MAND + " TEXT,"
            + ROT_HELPER_MAND + " TEXT,"
            + ROT_SETTLEMENT_FROM + " TEXT,"
            + AR_MANUAL_ALLOC + " TEXT,"
            + ROT_ENFORCE_NOTIFICATION + " TEXT,"
            + ROT_ENABLE_INV_RECONF_APPROVAL + " TEXT,"
            + ENABLE_COUPON + " TEXT,"
            + IS_BANK_UPDATE + " TEXT,"
            + ROT_ENABLE_FUTURE_EXP_DEL + " TEXT,"
            + ROT_SETTLMNT_VAR_LIMIT + " TEXT,"
            + ROT_ENABLE_COUPON_LEAF + " TEXT,"
            + PETTY_CASH_LIMIT + " TEXT,"
            + ROT_IS_LOADIN + " TEXT,"
            + ROT_IS_LOADOUT + " TEXT,"
            + ROT_IS_INVENTORY + " TEXT,"
            + ROT_KPI_SETTINGS + " TEXT,"
            + ROT_OVERRIDE_ONLINE + " TEXT,"
            + ROT_ENABLE_MULTIPLE_UOM + " TEXT,"
            + ROT_ALLOW_ZERO_ITEM_PRICING + " TEXT,"
            + ROT_CUSTOMER_EXIT_ENFORCE + " TEXT,"
            + ROT_VANSTOCK_CHECKING + " TEXT,"
            + ROT_ENDDAY_LOGFILE_UPLOAD + " TEXT,"
            + ROT_PRINTER_TYPE + " TEXT,"
            + ROT_ENABLE_PROCESS_VERIFICATION + " TEXT,"
            + ROT_BATCH_AUTO_ALLOCATION + " TEXT,"
            + ROT_ENABLE_REVERT_REQUEST + " TEXT,"
            + ROT_BATCH_AUTO_ALLOCATION_EDIT + " TEXT,"
            + ROT_ENABLE_CALENDER_VIEW + " TEXT,"
            + ROT_IS_ASSET_MANAGEMENT + " TEXT,"
            + ROT_ENABLE_LOGOUT_AFTER_ENDDAY + " TEXT,"
            + ROT_ENABLE_DEVICEID_APPROVAL + " TEXT,"
            + ROT_INVOICE_PREFIX + " TEXT,"
            + ROT_ORDER_PREFIX + " TEXT,"
            + ROT_GDRETURN_PREFIX + " TEXT,"
            + ROT_BDRETURN_PREFIX + " TEXT,"
            + ROT_ARPREFIX + " TEXT,"
            + ROT_ADVANCE_PREFIX + " TEXT,"
            + ROT_ENABLE_BATCH_ITEM_EDIT_APPROVAL + " TEXT,"
            + STATUS + " TEXT,"
            + ENABLEVEHICLE + " TEXT,"
            + ENABLEHELPER + " TEXT,"
            + ENABLETOOLLIST + " TEXT,"
            + ROT_IMPORT_DATABASE + " TEXT,"
            + ROT_FENCINGRADIUS + " TEXT,"
            + ROT_ISADVANCE + " TEXT,"
            + ROT_HOMESETTINGS + " TEXT"
            + ")";

    private static DatabaseHelper DBHelper = null;

    public static void init(Context context) {
        if (DBHelper == null) {
            DBHelper = DatabaseHelper.getInstance(context);
        }
    }

    private static synchronized SQLiteDatabase open() throws SQLException {
        return DBHelper.getWritableDatabase();
    }

    public static void onCreate(SQLiteDatabase db) {

        db.execSQL(CREATE_ROUTE_SETTINGS_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ROUTE_SETTINGS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_ROUTE_SETTINGS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_ROUTE_SETTINGS);
    }

    public static void insertData(String json) {
        int counter = 0;
        Gson gson = new Gson();
        JsonReader reader = new JsonReader(new StringReader(json));
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            reader.beginArray();
            while (reader.hasNext()) {
                JsonToken token = reader.peek();
                if (token == JsonToken.BEGIN_OBJECT) {
                    JsonObject object = gson.fromJson(reader, JsonObject.class);
                    ContentValues values = new ContentValues();

                    // Explicitly insert each field
                    values.put("rot_IsUnload", object.get("rot_IsUnload") == null || object.get("rot_IsUnload").isJsonNull() ? "" : object.get("rot_IsUnload").getAsString());
                    values.put("usr_IsTrackingNeeded", object.get("usr_IsTrackingNeeded") == null || object.get("usr_IsTrackingNeeded").isJsonNull() ? "" : object.get("usr_IsTrackingNeeded").getAsString());
                    values.put("usr_TrackingDuration", object.get("usr_TrackingDuration") == null || object.get("usr_TrackingDuration").isJsonNull() ? "" : object.get("usr_TrackingDuration").getAsString());
                    values.put("rot_AllowSetlmntDiscrepancy", object.get("rot_AllowSetlmntDiscrepancy") == null || object.get("rot_AllowSetlmntDiscrepancy").isJsonNull() ? "" : object.get("rot_AllowSetlmntDiscrepancy").getAsString());
                    values.put("EnforceJP", object.get("EnforceJP") == null || object.get("EnforceJP").isJsonNull() ? "" : object.get("EnforceJP").getAsString());
                    values.put("rot_EnableOdometer", object.get("rot_EnableOdometer") == null || object.get("rot_EnableOdometer").isJsonNull() ? "" : object.get("rot_EnableOdometer").getAsString());
                    values.put("IsRoutineCheck", object.get("IsRoutineCheck") == null || object.get("IsRoutineCheck").isJsonNull() ? "" : object.get("IsRoutineCheck").getAsString());
                    values.put("EnableloadinSign", object.get("EnableloadinSign") == null || object.get("EnableloadinSign").isJsonNull() ? "" : object.get("EnableloadinSign").getAsString());
                    values.put("EnableloadTransferSign", object.get("EnableloadTransferSign") == null || object.get("EnableloadTransferSign").isJsonNull() ? "" : object.get("EnableloadTransferSign").getAsString());
                    values.put("EnableLoadOutSign", object.get("EnableLoadOutSign") == null || object.get("EnableLoadOutSign").isJsonNull() ? "" : object.get("EnableLoadOutSign").getAsString());
                    values.put("EnableSuggestedLODReq", object.get("EnableSuggestedLODReq") == null || object.get("EnableSuggestedLODReq").isJsonNull() ? "" : object.get("EnableSuggestedLODReq").getAsString());
                    values.put("rot_isLoadTransfer", object.get("rot_isLoadTransfer") == null || object.get("rot_isLoadTransfer").isJsonNull() ? "" : object.get("rot_isLoadTransfer").getAsString());
                    values.put("rot_isLoadReq", object.get("rot_isLoadReq") == null || object.get("rot_isLoadReq").isJsonNull() ? "" : object.get("rot_isLoadReq").getAsString());
                    values.put("rot_isLoadInEdit", object.get("rot_isLoadInEdit") == null || object.get("rot_isLoadInEdit").isJsonNull() ? "" : object.get("rot_isLoadInEdit").getAsString());
                    values.put("rot_isLoadOutEdit", object.get("rot_isLoadOutEdit") == null || object.get("rot_isLoadOutEdit").isJsonNull() ? "" : object.get("rot_isLoadOutEdit").getAsString());
                    values.put("isLoadOutExcessAllow", object.get("isLoadOutExcessAllow") == null || object.get("isLoadOutExcessAllow").isJsonNull() ? "" : object.get("isLoadOutExcessAllow").getAsString());
                    values.put("rot_Settlement", object.get("rot_Settlement") == null || object.get("rot_Settlement").isJsonNull() ? "" : object.get("rot_Settlement").getAsString());
                    values.put("rot_EnableLoadRejection", object.get("EnableLoadRejection") == null || object.get("EnableLoadRejection").isJsonNull() ? "" : object.get("EnableLoadRejection").getAsString());
                    values.put("rot_EnableVantoVan", object.get("EnableVantoVan") == null || object.get("EnableVantoVan").isJsonNull() ? "" : object.get("EnableVantoVan").getAsString());
                    values.put("rot_EnableOptCreation", object.get("EnableOptCreation") == null || object.get("EnableOptCreation").isJsonNull() ? "" : object.get("EnableOptCreation").getAsString());
                    values.put("rot_IsEndorsementEnabled", object.get("rot_IsEndorsementEnabled") == null || object.get("rot_IsEndorsementEnabled").isJsonNull() ? "" : object.get("rot_IsEndorsementEnabled").getAsString());
                    values.put("rot_ReturnType", object.get("rot_ReturnType") == null || object.get("rot_ReturnType").isJsonNull() ? "" : object.get("rot_ReturnType").getAsString());
                    values.put("PrintMode", object.get("PrintMode") == null || object.get("PrintMode").isJsonNull() ? "" : object.get("PrintMode").getAsString());
                    values.put("Supervisor", object.get("Supervisor") == null || object.get("Supervisor").isJsonNull() ? "" : object.get("Supervisor").getAsString());
                    values.put("Mobile", object.get("Mobile") == null || object.get("Mobile").isJsonNull() ? "" : object.get("Mobile").getAsString());
                    values.put("InventoryOutMode", object.get("InventoryOutMode") == null || object.get("InventoryOutMode").isJsonNull() ? "" : object.get("InventoryOutMode").getAsString());
                    values.put("CusTransOutMode", object.get("CusTransOutMode") == null || object.get("CusTransOutMode").isJsonNull() ? "" : object.get("CusTransOutMode").getAsString());
                    values.put("AltRotCode", object.get("AltRotCode") == null || object.get("AltRotCode").isJsonNull() ? "" : object.get("AltRotCode").getAsString());
                     values.put("rot_InvTrans", object.get("rot_InvTrans") == null || object.get("rot_InvTrans").isJsonNull() ? "" : object.get("rot_InvTrans").getAsString());
                    values.put("rot_CusTrans", object.get("rot_CusTrans") == null || object.get("rot_CusTrans").isJsonNull() ? "" : object.get("rot_CusTrans").getAsString());
                    values.put("rot_MerchTrans", object.get("rot_MerchTrans") == null || object.get("rot_MerchTrans").isJsonNull() ? "" : object.get("rot_MerchTrans").getAsString());
                    values.put("MerchTransName", object.get("MerchTransName") == null || object.get("MerchTransName").isJsonNull() ? "" : object.get("MerchTransName").getAsString());
                    values.put("rot_VanstockExcessAllow", object.get("VanstockExcessAllow") == null || object.get("VanstockExcessAllow").isJsonNull() ? "" : object.get("VanstockExcessAllow").getAsString());
                    values.put("rot_NonvanstockAllow", object.get("NonvanstockAllow") == null || object.get("NonvanstockAllow").isJsonNull() ? "" : object.get("NonvanstockAllow").getAsString());
                    values.put("rot_BadReturnUnload", object.get("BadReturnUnload") == null || object.get("BadReturnUnload").isJsonNull() ? "" : object.get("BadReturnUnload").getAsString());
                    values.put("rot_OpnRtnImg", object.get("rot_OpnRtnImg") == null || object.get("rot_OpnRtnImg").isJsonNull() ? "" : object.get("rot_OpnRtnImg").getAsString());
                    values.put("rot_RestrictedRtnImg", object.get("rot_RestrictedRtnImg") == null || object.get("rot_RestrictedRtnImg").isJsonNull() ? "" : object.get("rot_RestrictedRtnImg").getAsString());
                    values.put("rot_ScheduledRtnImg", object.get("rot_ScheduledRtnImg") == null || object.get("rot_ScheduledRtnImg").isJsonNull() ? "" : object.get("rot_ScheduledRtnImg").getAsString());
                    values.put("rot_RestrictedRtnApproval", object.get("rot_RestrictedRtnApproval") == null || object.get("rot_RestrictedRtnApproval").isJsonNull() ? "" : object.get("rot_RestrictedRtnApproval").getAsString());
                    values.put("rot_OpenRtnApproval", object.get("rot_OpenRtnApproval") == null || object.get("rot_OpenRtnApproval").isJsonNull() ? "" : object.get("rot_OpenRtnApproval").getAsString());
                    values.put("rot_IsSystemStkEnable", object.get("rot_IsSystemStkEnable") == null || object.get("rot_IsSystemStkEnable").isJsonNull() ? "" : object.get("rot_IsSystemStkEnable").getAsString());
                    values.put("rot_Type", object.get("rot_Type") == null || object.get("rot_Type").isJsonNull() ? "" : object.get("rot_Type").getAsString());
                    values.put("rot_FieldServiceTrans", object.get("FieldServiceTrans") == null || object.get("FieldServiceTrans").isJsonNull() ? "" : object.get("FieldServiceTrans").getAsString());
                    values.put("rot_ProductiveVisit", object.get("ProductiveVisit") == null || object.get("ProductiveVisit").isJsonNull() ? "" : object.get("ProductiveVisit").getAsString());
                    values.put("rot_IsLoadTransApprvlEnable", object.get("rot_IsLoadTransApprvlEnable") == null || object.get("rot_IsLoadTransApprvlEnable").isJsonNull() ? "" : object.get("rot_IsLoadTransApprvlEnable").getAsString());
                    values.put("rot_EnforceSchVisit", object.get("EnforceScheduledVisit") == null || object.get("EnforceScheduledVisit").isJsonNull() ? "" : object.get("EnforceScheduledVisit").getAsString());
                    values.put("rot_EnforceJrnyplanSeq", object.get("EnforceJourneyPlanSeq") == null || object.get("EnforceJourneyPlanSeq").isJsonNull() ? "" : object.get("EnforceJourneyPlanSeq").getAsString());
                    values.put("rot_GRImage", object.get("GRImage") == null || object.get("GRImage").isJsonNull() ? "" : object.get("GRImage").getAsString());
                    values.put("rot_GRImg_IsMandatory", object.get("GRImage_Mandatory") == null || object.get("GRImage_Mandatory").isJsonNull() ? "" : object.get("GRImage_Mandatory").getAsString());
                    values.put("rot_BRImg_IsMandatory", object.get("BRImage_Mandatory") == null || object.get("BRImage_Mandatory").isJsonNull() ? "" : object.get("BRImage_Mandatory").getAsString());
                    values.put("WeekEnd_Days", object.get("WeekEnd_Days") == null || object.get("WeekEnd_Days").isJsonNull() ? "" : object.get("WeekEnd_Days").getAsString());
                    values.put("rot_VanToVan_Approval", object.get("VanToVan_Approval") == null || object.get("VanToVan_Approval").isJsonNull() ? "" : object.get("VanToVan_Approval").getAsString());
                    values.put("rot_EnableKPIAstTracking", object.get("rot_EnableKPIAstTracking") == null || object.get("rot_EnableKPIAstTracking").isJsonNull() ? "" : object.get("rot_EnableKPIAstTracking").getAsString());
                    values.put("rot_EnableKPIServReq", object.get("rot_EnableKPIServReq") == null || object.get("rot_EnableKPIServReq").isJsonNull() ? "" : object.get("rot_EnableKPIServReq").getAsString());
                    values.put("rot_EnablePettyCash", object.get("EnablePettyCash") == null || object.get("EnablePettyCash").isJsonNull() ? "" : object.get("EnablePettyCash").getAsString());
                    values.put("rot_IsVehicleNo_Mand", object.get("IsVehicleNo_Mand") == null || object.get("IsVehicleNo_Mand").isJsonNull() ? "" : object.get("IsVehicleNo_Mand").getAsString());
                    values.put("rot_HelperMand", object.get("rot_HelperMand") == null || object.get("rot_HelperMand").isJsonNull() ? "" : object.get("rot_HelperMand").getAsString());
                    values.put("rot_SettlementFrom", object.get("rot_SettlementFrom") == null || object.get("rot_SettlementFrom").isJsonNull() ? "" : object.get("rot_SettlementFrom").getAsString());
                    values.put("rot_ARManualAlloc", object.get("ARManualAlloc") == null || object.get("ARManualAlloc").isJsonNull() ? "" : object.get("ARManualAlloc").getAsString());
                    values.put("rot_EnforceNotification", object.get("rot_EnforceNotification") == null || object.get("rot_EnforceNotification").isJsonNull() ? "" : object.get("rot_EnforceNotification").getAsString());
                    values.put("rot_EnableInvReconfApproval", object.get("rot_EnableInvReconfApproval") == null || object.get("rot_EnableInvReconfApproval").isJsonNull() ? "" : object.get("rot_EnableInvReconfApproval").getAsString());
                    values.put("rot_EnableCoupon", object.get("EnableCoupon") == null || object.get("EnableCoupon").isJsonNull() ? "" : object.get("EnableCoupon").getAsString());
                    values.put("rot_IsBankUpdate", object.get("IsBankUpdate") == null || object.get("IsBankUpdate").isJsonNull() ? "" : object.get("IsBankUpdate").getAsString());
                    values.put("rot_EnableFutureExpDel", object.get("rot_EnableFutureExpDel") == null || object.get("rot_EnableFutureExpDel").isJsonNull() ? "" : object.get("rot_EnableFutureExpDel").getAsString());
                    values.put("rot_SetlmntVarLimit", object.get("rot_SetlmntVarLimit") == null || object.get("rot_SetlmntVarLimit").isJsonNull() ? "" : object.get("rot_SetlmntVarLimit").getAsString());
                    values.put("rot_EnableCouponLeaf", object.get("rot_EnableCouponLeaf") == null || object.get("rot_EnableCouponLeaf").isJsonNull() ? "" : object.get("rot_EnableCouponLeaf").getAsString());
                    values.put("rot_PettyCash_Limit", object.get("PettyCashLimit") == null || object.get("PettyCashLimit").isJsonNull() ? "" : object.get("PettyCashLimit").getAsString());
                    values.put("rot_IsLoadIn", object.get("rot_IsLoadIn") == null || object.get("rot_IsLoadIn").isJsonNull() ? "" : object.get("rot_IsLoadIn").getAsString());
                    values.put("rot_IsLoadOut", object.get("rot_IsLoadOut") == null || object.get("rot_IsLoadOut").isJsonNull() ? "" : object.get("rot_IsLoadOut").getAsString());
                    values.put("rot_IsInventory", object.get("rot_IsInventory") == null || object.get("rot_IsInventory").isJsonNull() ? "" : object.get("rot_IsInventory").getAsString());
                    values.put("rot_KPISettings", object.get("rot_KPISettings") == null || object.get("rot_KPISettings").isJsonNull() ? "" : object.get("rot_KPISettings").getAsString());
                    values.put("rot_OverrideOnline", object.get("rot_OverrideOnline") == null || object.get("rot_OverrideOnline").isJsonNull() ? "" : object.get("rot_OverrideOnline").getAsString());
                    values.put("rot_EnableMultipleUOM", object.get("rot_EnableMultipleUOM") == null || object.get("rot_EnableMultipleUOM").isJsonNull() ? "" : object.get("rot_EnableMultipleUOM").getAsString());
                    values.put("rot_AllowZeroItemPricing", object.get("rot_AllowZeroItemPricing") == null || object.get("rot_AllowZeroItemPricing").isJsonNull() ? "" : object.get("rot_AllowZeroItemPricing").getAsString());
                    values.put("rot_CustomerExitEnforce", object.get("rot_CustomerExitEnforce") == null || object.get("rot_CustomerExitEnforce").isJsonNull() ? "" : object.get("rot_CustomerExitEnforce").getAsString());
                    values.put("rot_VanStockChecking", object.get("rot_VanStockChecking") == null || object.get("rot_VanStockChecking").isJsonNull() ? "" : object.get("rot_VanStockChecking").getAsString());
                    values.put("rot_EnddayLogfileUpload", object.get("rot_EnddayLogfileUpload") == null || object.get("rot_EnddayLogfileUpload").isJsonNull() ? "" : object.get("rot_EnddayLogfileUpload").getAsString());
                    values.put("rot_PrinterType", object.get("rot_PrinterType") == null || object.get("rot_PrinterType").isJsonNull() ? "" : object.get("rot_PrinterType").getAsString());
                    values.put("rot_EnableProcessVerification", object.get("rot_EnableProcessVerification") == null || object.get("rot_EnableProcessVerification").isJsonNull() ? "" : object.get("rot_EnableProcessVerification").getAsString());
                    values.put("rot_BatchAutoAllocation", object.get("rot_BatchAutoAllocation") == null || object.get("rot_BatchAutoAllocation").isJsonNull() ? "" : object.get("rot_BatchAutoAllocation").getAsString());
                    values.put("rot_EnableRevertRequest", object.get("rot_EnableRevertRequest") == null || object.get("rot_EnableRevertRequest").isJsonNull() ? "" : object.get("rot_EnableRevertRequest").getAsString());
                    values.put("rot_BatchAutoAllocationEdit", object.get("rot_BatchAutoAllocationEdit") == null || object.get("rot_BatchAutoAllocationEdit").isJsonNull() ? "" : object.get("rot_BatchAutoAllocationEdit").getAsString());
                    values.put("rot_EnableCalenderView", object.get("rot_EnableCalenderView") == null || object.get("rot_EnableCalenderView").isJsonNull() ? "" : object.get("rot_EnableCalenderView").getAsString());
                    values.put("rot_IsAssetManagement", object.get("rot_IsAssetManagement") == null || object.get("rot_IsAssetManagement").isJsonNull() ? "" : object.get("rot_IsAssetManagement").getAsString());
                    values.put("rot_EnableLogoutafterendday", object.get("rot_EnableLogoutafterendday") == null || object.get("rot_EnableLogoutafterendday").isJsonNull() ? "" : object.get("rot_EnableLogoutafterendday").getAsString());
                    values.put("rot_EnableDeviceIDApproval", object.get("rot_EnableDeviceIDApproval") == null || object.get("rot_EnableDeviceIDApproval").isJsonNull() ? "" : object.get("rot_EnableDeviceIDApproval").getAsString());
                    values.put("rot_InvoicePrefix", object.get("rot_InvoicePrefix") == null || object.get("rot_InvoicePrefix").isJsonNull() ? "" : object.get("rot_InvoicePrefix").getAsString());
                    values.put("rot_OrderPrefix", object.get("rot_OrderPrefix") == null || object.get("rot_OrderPrefix").isJsonNull() ? "" : object.get("rot_OrderPrefix").getAsString());
                    values.put("rot_GDReturnPrefix", object.get("rot_GDReturnPrefix") == null || object.get("rot_GDReturnPrefix").isJsonNull() ? "" : object.get("rot_GDReturnPrefix").getAsString());
                    values.put("rot_BDReturnPrefix", object.get("rot_BDReturnPrefix") == null || object.get("rot_BDReturnPrefix").isJsonNull() ? "" : object.get("rot_BDReturnPrefix").getAsString());
                    values.put("rot_ARPrefix", object.get("rot_ARPrefix") == null || object.get("rot_ARPrefix").isJsonNull() ? "" : object.get("rot_ARPrefix").getAsString());
                    values.put("rot_AdvancePrefix", object.get("rot_AdvancePrefix") == null || object.get("rot_AdvancePrefix").isJsonNull() ? "" : object.get("rot_AdvancePrefix").getAsString());
                    values.put("rot_EnableBatchItemEditApproval", object.get("rot_EnableBatchItemEditApproval") == null || object.get("rot_EnableBatchItemEditApproval").isJsonNull() ? "" : object.get("rot_EnableBatchItemEditApproval").getAsString());
                    values.put("Status", "Y");
                    values.put("rot_EnableHelper", LoginSharedPref.getEnableHelper());
                    values.put("rot_EnableVehicle", LoginSharedPref.getEnableVehicle());
                    values.put("rot_EnableToolList", LoginSharedPref.getRotEnabletoollist());
                    values.put("rot_ImportDatabase", object.get("rot_ImportDatabase") == null || object.get("rot_ImportDatabase").isJsonNull() ? "" : object.get("rot_ImportDatabase").getAsString());
                    values.put("rot_ImportDatabase", object.get("rot_ImportDatabase") == null || object.get("rot_ImportDatabase").isJsonNull() ? "" : object.get("rot_ImportDatabase").getAsString());
                    values.put("rot_ImportDatabase", object.get("rot_ImportDatabase") == null || object.get("rot_ImportDatabase").isJsonNull() ? "" : object.get("rot_ImportDatabase").getAsString());
                    values.put("rot_ImportDatabase", object.get("rot_ImportDatabase") == null || object.get("rot_ImportDatabase").isJsonNull() ? "" : object.get("rot_ImportDatabase").getAsString());
                    values.put("rot_FencingRadius", object.get("rot_FencingRadius") == null || object.get("rot_FencingRadius").isJsonNull() ? "" : object.get("rot_FencingRadius").getAsString());
                    values.put("rot_IsAdvPayment", object.get("rot_IsAdvPayment") == null || object.get("rot_IsAdvPayment").isJsonNull() ? "" : object.get("rot_IsAdvPayment").getAsString());
                    values.put("rot_HomeScreenSettings", object.get("rot_HomeScreenSettings") == null || object.get("rot_HomeScreenSettings").isJsonNull() ? "" : object.get("rot_HomeScreenSettings").getAsString());

                    int updatedCount = db.update(TABLE_ROUTE_SETTINGS,values,"AltRotCode = " + object.get("AltRotCode"), null);

                    if(updatedCount <= 0){
                        db.insert(TABLE_ROUTE_SETTINGS, null, values);
                    }

                } else {
                    reader.skipValue();
                }

                if (counter++ % 1000 == 0) {
                    db.setTransactionSuccessful();
                    db.endTransaction();
                    db.beginTransaction();
                }
            }
            reader.endArray();
            db.setTransactionSuccessful();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static String getSettingValue(String columnName) {
        String value = null;
        SQLiteDatabase db = null;
        Cursor cursor = null;

        try {
            db = open();  // use your DBHelper
            cursor = db.query(
                    TABLE_ROUTE_SETTINGS,            // Table name
                    new String[]{columnName},        // Column to select
                    null,                            // WHERE
                    null,                            // WHERE args
                    null,                            // GROUP BY
                    null,                            // HAVING
                    null,                            // ORDER BY
                    "1"                              // LIMIT 1
            );

            if (cursor != null && cursor.moveToFirst()) {
                value = cursor.getString(0); // first column value
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (cursor != null) cursor.close();
            if (db != null && db.isOpen()) db.close();
        }

        return value;
    }



}
