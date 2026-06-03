package com.product.sfa.utils.sqlite.adapter.master;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.util.Log;


import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.product.sfa.KPIs.SpecialPricing.SpecialPricingCustomerList.SpclPricingCustomerListDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel;

import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;


public class CustomerTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_CUSTOMER = "tb_Customer";

    //Columns
    private static final String ID = "id";
    private static final String CUSTOMER_ID = "customer_id";
    private static final String CUSTOMER_NAME = "customer_name";
    private static final String CUSTOMER_CODE = "customer_code";
    private static final String CUSTOMER_EMAIL = "cus_Email";
    private static final String CUSTOMER_PHONE = "cus_Phone";
    private static final String CUSTOMER_ADDRESS = "cus_Address";
    private static final String CUSTOMER_GEOCODE = "cus_GeoCode";
    private static final String CUSTOMER_TOTAL_CREDIT_LIMIT = "rcs_TotalCreditLimit";
    private static final String CUSTOMER_USED_CREDIT_LIMIT = "rcs_UsedCreditLimit";
    private static final String ROUTE_CUSTOMER = "RouteCustomer";
    private static final String ISINVOICING = "IsInvoicing";
    private static final String RCS_ROT_ID = "rcs_rot_ID";
    private static final String RCS_ISVAT = "rcs_IsVAT";
    private static final String ISAR = "IsAR";
    private static final String ISSALESORDER = "IsSalesOrder";
    private static final String ISMERCHANDISING = "IsMerchandising";
    private static final String ISACTIVITYMANAGEMENT = "IsActivityManagement";
    private static final String ISCUSTOMERSERVICE = "IsCustomerService";
    private static final String ISINVOICINGSALES = "IsInvoicing_Sales";
    private static final String ISINVOICING_GR = "IsInvoicing_GR";
    private static final String ISINVOICING_BR = "IsInvoicing_BR";
    private static final String ISINVOICING_FG = "IsInvoicing_FG";
    private static final String RCS_VOIDENABLE = "rcs_VoidEnable";
    private static final String RCS_EDITENABLE = "rcs_EditEnable";
    private static final String RCS_STOCKENABLE = "rcs_StockEnable";
    private static final String RCS_PAYMENTTERMS = "rcs_PaymentTerms";
    private static final String RCS_SIGNATURE = "rcs_Signature";
    private static final String RCS_ROUNDAMOUNT = "rcs_RoundAmount";
    private static final String RCS_ISINVOICEDRAFT = "rcs_IsInvoiceDraft";
    private static final String RCS_ISPRINTOUT = "rcs_IsPrintOut";
    private static final String CUSTOMER_TYPE = "rcs_cusType";
    private static final String CUSTOMER_AVAILABLE_CREDIT_LIMIT = "rcs_AvailableCreditLimit";
    private static final String CUSTOMER_CREDIT_DAYS = "rcs_CreditDays";
    private static final String CREATED_DATE = "created_date";
    private static final String CUSTOMER_SHORT_NAME = "cus_ShortName";
    private static final String RCS_ISSIGNATURE_INVOICE = "rcs_IsSignatureInvoice";
    private static final String RCS_ISREMARK_INVOICE = "rcs_IsRemarkInvoice";
    private static final String RCS_ISSIGNATURE_AR = "rcs_IsSignatureAR";
    private static final String RCS_ISREMARK_AR = "rcs_IsRemarkAR";
    private static final String RCS_ISREMARK_ORDERREQ = "rcs_IsRemarkOrderReq";
    private static final String CBR_PATH = "cbr_Path";
    private static final String RCS_HOLD = "rcs_IsHold";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "Status";
    private static final String TRANSACTION_COUNT = "transaction_count";
    private static final String IS_SCHEDULED = "isScheduled";
    private static final String EXIT_STATUS = "exit_status";
    private static final String CUS_AREA = "cus_Area";
    private static final String CUS_TYPE = "cus_Type";
    private static final String CUS_RECAPTURE_GEO = "cus_RecaptureGeo";
    private static final String RCS_SELECTION_TYPE = "rcs_SelectionType";
    private static final String RCS_FENCING_RADIUS = "rcs_FencingRadius";
    private static final String RCS_ISORDERPROMO = "rcs_IsOrderPromo";
    private static final String VISIT_SEQ_NO = "visit_seqNo";
    private static final String RCS_NOOFINVOICE = "rcs_NoOfInvoice";
    private static final String CUS_HOLD = "cus_hold";
    private static final String RCS_ON_CALL_FEATURES = "rcs_OnCallFeatures";
    private static final String CUS_NAME_ARABIC = "cus_NameArabic";
    private static final String CUS_ADDRESS_ARABIC = "cus_AddressArabic";
    private static final String CUS_SHORT_NAME_ARABIC = "cus_ShortNameArabic";
    private static final String CUS_ENFORCE_CUSTSELECTION = "rcs_EnforceCustSelection";
    private static final String CUS_ENFORCE_VOID = "rcs_EnforceVoid";
    private static final String CUS_TYPE_ARABIC = "cus_TypeArabic";
    private static final String CUS_AREA_ARABIC = "cus_AreaArabic";
    private static final String FG_EXEMPTION = "rcs_IsFGExemption";
    private static final String CASH_PAY_ENABLE = "CashPayEnable";
    private static final String ENABLE_SUGGEST_ORD = "EnableSuggestedOrd";
    private static final String ENABLE_SUGGEST_LOAD_REQ = "EnableSuggestedLODReq";
    private static final String MANDATORY = "Mandatory";
    private static final String USEDORDERCREDITAMT = "cus_UsedOrdLimit";
    private static final String USEDSALESCREDITAMT = "cus_UsedInvLimit";
    private static final String CUSTCATEGORYTYPE = "rcs_CustCategoryType";
    private static final String ISADVPAYMENT = "rcs_IsAdvPayment";
    private static final String RCS_MERCHFEATURES = "rcs_MerchFeatures";
    private static final String RCS_ISSALESJOB = "rcs_IsSalesJob";
    private static final String RCS_PAYMENTMODES = "rcs_PaymentModes";
    private static final String ENABLE_ORDER_SIGN = "rcs_EnableOrderSign";
    private static final String ENABLE_SALES_SIGN = "rcs_EnableSalesSign";
    private static final String INVOICE_MODE = "rcs_InvoiceMode";

    private static final String GROUP_CODE = "GroupCode";
    private static final String GROUP_NAME = "GroupName";
    private static final String ALTERNATE_GROUP_CODE = "AlternateGroupCode";
    private static final String IS_ALT_INV_REQ = "rcs_IsAltInvReq";
    private static final String RCS_IS_PRICE_CHANGE = "rcs_IsPriceChange";
    private static final String RCS_FGSEPERATE = "rcs_FGSeperate";
    private static final String GR_SETTINGS = "rcs_GRSettings";
    private static final String BR_SETTINGS = "rcs_BRSettings";
    private static final String IS_FS = "IsFS";
    private static final String RCS_FS_FEATURES  = "rcs_FSFeatures";
    private static final String NEGATIVEINVOICEAMT  = "rcs_IsNegativeInvoiceAmt";
    private static final String ENABLEINSIGHT = "rcs_EnableInsight";
    private static final String RCS_CUSPROFILESETTINGS = "rcs_CusProfileSettings";
    private static final String AR_MANUAL = "rcs_IsArManualAllocation";
    private static final String ENABLE_INVOICE_APPROVAL = "EnableInvoiceApproval";
    private static final String MIN_INVOICE_VALUE = "rcs_MinInvoiceValue";
    private static final String RCS_NO_MUST_SELL_ITM = "rcs_MustSellItemCount";
    private static final String RCS_GRACE_AMOUNT = "rcs_GraceAmount";
    private static final String RCS_GRACE_PERIOD = "rcs_GracePeriod";
    private static final String RCS_ENABLE_PD_APPROVAL = "rcs_EnablePD";
    // private static final String RCS_ENABLE_PRICE_CHANGE_APPROVAL = "rcs_EnablePriceChange";
    private static final String RCS_ENABLE_PRICE_CHANGE = "rcs_EnablePriceChange";
    private static final String RCS_ENABLE_ORD_PRICE_CHANGE = "rcs_EnableOrdPriceChange";
    private static final String RCS_ENABLE_DEL_PRICE_CHANGE = "rcs_EnableDelPriceChange";
    private static final String RCS_ENFORCE_SCHEDULE_CUSTOMER = "rcs_enforce_schedule_customer";
    private static final String ORDER_MIN_VALUE = "rcs_OrderMinValue";

    private static final String ENABLE_CUS_DOC_EXPIRY_ALERT = "rcs_EnableCusDocExpiryAlert";
    private static final String ALERT_DAYS = "rcs_AlertDays";

    private static final String INV_HC_RCPT_IMG_MAND = "rcs_INV_HCRcpt_Img_Mand";
    private static final String INV_POS_RCPT_IMG_MAND = "rcs_INV_POSRcpt_Img_Mand";
    private static final String INV_OP_RCPT_IMG_MAND = "rcs_INV_OPRcpt_Img_Mand";
    private static final String AR_HC_RCPT_IMG_MAND = "rcs_AR_HCRcpt_Img_Mand";
    private static final String AR_POS_RCPT_IMG_MAND = "rcs_AR_POSRcpt_Img_Mand";
    private static final String AR_OP_RCPT_IMG_MAND = "rcs_AR_OPRcpt_Img_Mand";
    private static final String AR_CH_RCPT_IMG_MAND = "rcs_AR_CHRcpt_Img_Mand";
    private static final String CUS_SERVICE_SEQ = "cus_ServiceSeq";
    private static final String ENABLE_SUGGESTED_ORDER = "EnableSuggestedOrder";
    private static final String ENABLE_SUGGESTED_SALES = "rcs_EnableForecastSales";
    private static final String ENABLE_QUOTATION = "rcs_EnableQuotation";
    private static final String CSH_TRN = "csh_TRN";
    private static final String RCS_ENABLE_ORDER = "rcs_EnableRecentOrder";
    private static final String RCS_ENABLE_SALES = "rcs_EnableRecentSales";
    private static final String RCS_VOIDENABLEINSIGHTCUSTOMER = "rcs_VoidEnableInsightCustomer";
    private static final String RCS_IS_COUPON = "rcs_IsCoupon";
    private static final String IS_MUST_SELL_APPROVAL = "rcs_IsMustSellApproval";
    private static final String RCS_CUS_INSIGHT = "rcs_InsightCustomerSettings";
    private static final String RCS_IS_ATTACHAR = "rcs_IsAttachmentsAR";
    private static final String RCS_IS_ATTACHORDER = "rcs_IsAttachmentsOrder";
    private static final String RCS_IS_ATTACHINVOICE = "rcs_IsAttachmentsInvoice";
    private static final String RCS_AR_PAYMODES = "rcs_ArPaymodes";
    private static final String RCS_ENABLEFREESAMPLEORDER = "rcs_EnableFreeSampleOrder";
    private static final String RCS_ENFORECE_BUY_BACK_FREE = "rcs_EnforceBuyBackFree";
    private static final String RCS_COUPON_PAYMODE = "rcs_CouponPayMode";
    private static final String RCS_CURRENT_SECURITY_AMOUNT = "rcs_CurrentSecurityDeposit";
    private static final String RCS_ENABLEFREESAMPLEORDERAPPROVAL = "rcs_EnableFreeSampleOrderApproval";
    private static final String ENABLEINSTANTDELIVERY = "rcs_EnableInstantDelivery";
    private static final String ENABLELPONUMBER = "rcs_EnableLPONumber";
    private static final String LPONUMBERMAND = "rcs_LPONumberMand";
    private static final String RCS_OPTION_FOR_FULL_DELIVERY = "rcs_OptionForFullDelivery";
    private static final String RCS_RESTRICTEDRTNSINGLEITEMINVOICE = "rcs_RestrictedRtnSingleItemInvoice";
    private static final String ENABLE_CASH_DEPOSIT = "rcs_EnableCashDeposit";
    private static final String ENABLE_RETURN_REQUEST_BATCH = "rcs_EnableReturnRequestBatch";
    private static final String RCS_SECURITYDEPOSITAPPROVAL = "rcs_SecurityDepositApproval";
    private static final String RCS_MINSALEVALUE = "rcs_MinSalesValue";
    private static final String RCS_ENABLERDCINVCOUNTHCAR = "rcs_EnableRdcInvcountHCAR";
    private static final String CUS_CURRENCY_CODE= "cus_CurrencyCode";
    private static final String IS_DELIVERY = "IsDelivery";
    private static final String IS_RETURN = "IsReturn";
    private static final String RCS_ENABLEMULTIPLECURRENCYAR = "rcs_EnableMultipleCurrencyAR";
    private static final String RCS_ENABLEMULTIPLECURRENCYSL = "rcs_EnableMultipleCurrencySL";
    private static final String CSH_DUEDATESETTINGS = "csh_DueDateSettings";
    private static final String RCS_ENABLEASSET = "rcs_EnableAsset";
    private static final String RCS_ASSETFEATURES = "rcs_AssetFeatures";
    private static final String RCS_ENABLE_RET_REQ_PRICE_CHANGE = "rcs_EnableRetPriceChange";
    private static final String RCS_ENABLE_RET_REQ_PRICE_CHANGE_APPROVAL = "rcs_EnableRetPriceChangeApproval";
    private static final String RCS_AVAILABLE_CREDIT_LIMIT_PERCENTAGE = "rcs_AvailableCreditLimitPercentage";

    private static final String RCS_SALES_INVOICE_OPTION = "rcs_SalesInvoiceOptions";
    private static final String RCS_IS_EMPTYBOTTLE = "rcs_IsEmptyBottle";
    private static final String RCS_AUTOALLCTNCOUPONREDEEM = "rcs_AutoAllctnCouponRedeem";
    private static final String RCS_ENABLE_FREQUENTLY_BOUGHTITEMS = "rcs_EnableFrequentlyBoughtItems";
    private static final String RCS_DOCUPLOAD = "rcs_DocUpload";
    private static final String RCS_CHEQUEINVOICECOUNT = "rcs_ChequeInvoiceCount";
    private static final String RCS_CUSINSIDEMANUALDOWLOAD = "rcs_CusInsideManualDownLoad";
    private static final String RCS_ENABLEEXPNOTIFICATION = "rcs_EnableExpNotification";
    private static final String RCS_ENABLECUSDISCOUNTLEFTOVER = "rcs_EnableCusDiscountLeftover";
    private static final String RCS_ORDERREQUEST = "rcs_OrderRequest";
    private static final String RCS_CUS_DET_SETTINGS = "rcs_CusDetSettings";
    private static final String CSH_ID = "csh_ID";
    private static final String RCS_ENABLE_OFFLINE_ACTIONS = "rcs_EnableOfflineActions";
    private static final String ASSET_FLAG = "Is_AssetFlag";


    private static final String RCS_DELNOTEINVOICETYPE = "rcs_DelNoteInvoiceType";
    private static final String RCS_ENABLE_OFFLINE_FG_QTY = "rcs_EnableOfflineFGQty";
    private static final String RCS_OFFLINE_FG_QTY = "rcs_OfflineFGQty";
    private static final String RCS_ENABLE_CANCEL_APPROVAL = "rcs_EnableCancelApproval";
    private static final String RCS_ALLOW_PARTIAL_FREE_QTY_DELIVERY = "rcs_AllowPartialFreeQtyDelivery";

    //Create table query
    private static final String CREATE_CUSTOMER_TABLE = "CREATE TABLE " + TABLE_CUSTOMER
            + "("

            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CUSTOMER_ID + " TEXT NOT NULL UNIQUE,"
            + CUSTOMER_NAME + " TEXT,"
            + CUSTOMER_CODE + " TEXT,"
            + CUSTOMER_EMAIL + " TEXT,"
            + CUSTOMER_PHONE + " TEXT,"
            + CUSTOMER_ADDRESS + " TEXT,"
            + CUSTOMER_GEOCODE + " TEXT,"
            + CUSTOMER_TOTAL_CREDIT_LIMIT + " TEXT,"
            + CUSTOMER_USED_CREDIT_LIMIT + " TEXT,"
            + ROUTE_CUSTOMER + " TEXT,"
            + ISINVOICING + " TEXT,"
            + RCS_ROT_ID + " TEXT,"
            + RCS_ISVAT + " TEXT,"
            + ISAR + " TEXT,"
            + ISSALESORDER + " TEXT,"
            + ISMERCHANDISING + " TEXT,"
            + ISACTIVITYMANAGEMENT + " TEXT,"
            + ISCUSTOMERSERVICE + " TEXT,"
            + ISINVOICINGSALES + " TEXT,"
            + ISINVOICING_GR + " TEXT,"
            + ISINVOICING_BR + " TEXT,"
            + ISINVOICING_FG + " TEXT,"
            + RCS_VOIDENABLE + " TEXT,"
            + RCS_EDITENABLE + " TEXT,"
            + RCS_STOCKENABLE + " TEXT,"
            + RCS_PAYMENTTERMS + " TEXT,"
            + RCS_SIGNATURE + " TEXT,"
            + RCS_ROUNDAMOUNT + " TEXT,"
            + RCS_ISINVOICEDRAFT + " TEXT,"
            + RCS_ISPRINTOUT + " TEXT,"
            + CUSTOMER_TYPE + " TEXT,"
            + CUSTOMER_AVAILABLE_CREDIT_LIMIT + " TEXT,"
            + CUSTOMER_CREDIT_DAYS + " TEXT,"
            + CUSTOMER_SHORT_NAME + " TEXT,"
            + RCS_ISSIGNATURE_INVOICE + " TEXT,"
            + RCS_ISREMARK_INVOICE + " TEXT,"
            + RCS_ISSIGNATURE_AR + " TEXT,"
            + RCS_ISREMARK_AR + " TEXT,"
            + RCS_ISREMARK_ORDERREQ + " TEXT,"
            + RCS_HOLD + " TEXT,"
            + CBR_PATH + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + STATUS + " TEXT,"
            + TRANSACTION_COUNT + " TEXT,"
            + IS_SCHEDULED + " TEXT,"
            + EXIT_STATUS + " TEXT,"
            + CUS_TYPE + " TEXT,"
            + CUS_AREA + " TEXT,"
            + CUS_RECAPTURE_GEO + " TEXT,"
            + RCS_SELECTION_TYPE + " TEXT,"
            + RCS_FENCING_RADIUS + " TEXT,"
            + RCS_ISORDERPROMO + " TEXT,"
            + VISIT_SEQ_NO + " TEXT,"
            + RCS_NOOFINVOICE + " TEXT,"
            + CUS_HOLD + " TEXT,"
            + RCS_ON_CALL_FEATURES + " TEXT,"
            + CUS_NAME_ARABIC + " TEXT,"
            + CUS_ADDRESS_ARABIC + " TEXT,"
            + CUS_SHORT_NAME_ARABIC + " TEXT,"
            + CUS_ENFORCE_CUSTSELECTION + " TEXT,"
            + CUS_ENFORCE_VOID + " TEXT,"
            + CUS_TYPE_ARABIC + " TEXT,"
            + CUS_AREA_ARABIC + " TEXT,"
            + FG_EXEMPTION + " TEXT,"
            + CASH_PAY_ENABLE + " TEXT,"
            + ENABLE_SUGGEST_ORD + " TEXT,"
            + ENABLE_SUGGEST_LOAD_REQ + " TEXT,"
            + MANDATORY + " TEXT,"
            + USEDORDERCREDITAMT + " TEXT,"
            + USEDSALESCREDITAMT + " TEXT,"
            + CUSTCATEGORYTYPE + " TEXT,"
            + ISADVPAYMENT + " TEXT,"
            + RCS_MERCHFEATURES + " TEXT,"
            + RCS_ISSALESJOB + " TEXT,"
            + RCS_PAYMENTMODES + " TEXT,"
            + ENABLE_ORDER_SIGN + " TEXT,"
            + ENABLE_SALES_SIGN + " TEXT,"
            + INVOICE_MODE + " TEXT,"
            + GROUP_CODE + " TEXT,"
            + GROUP_NAME + " TEXT,"
            + ALTERNATE_GROUP_CODE + " TEXT,"
            + IS_ALT_INV_REQ + " TEXT,"
            + RCS_IS_PRICE_CHANGE + " TEXT,"
            + RCS_FGSEPERATE + " TEXT,"
            + GR_SETTINGS + " TEXT,"
            + BR_SETTINGS + " TEXT,"
            + IS_FS + " TEXT,"
            + RCS_FS_FEATURES + " TEXT,"
            + NEGATIVEINVOICEAMT + " TEXT,"
            + ENABLEINSIGHT + " TEXT,"
            + RCS_CUSPROFILESETTINGS + " TEXT,"
            + AR_MANUAL + " TEXT,"
            + ENABLE_INVOICE_APPROVAL + " TEXT,"
            + MIN_INVOICE_VALUE + " TEXT,"
            + RCS_NO_MUST_SELL_ITM + " TEXT,"
            + RCS_GRACE_AMOUNT + " TEXT,"
            + RCS_GRACE_PERIOD + " TEXT,"
            + RCS_ENABLE_PD_APPROVAL + " TEXT,"
            // + RCS_ENABLE_PRICE_CHANGE_APPROVAL + " TEXT"
            // + RCS_GRACE_PERIOD + " TEXT,"
            + RCS_ENABLE_PRICE_CHANGE + " TEXT,"
            + RCS_ENABLE_ORD_PRICE_CHANGE + " TEXT,"
            + RCS_ENABLE_DEL_PRICE_CHANGE + " TEXT,"
            + RCS_ENFORCE_SCHEDULE_CUSTOMER + " TEXT,"
            + ORDER_MIN_VALUE + " TEXT,"
            + ENABLE_CUS_DOC_EXPIRY_ALERT + " TEXT,"
            + ALERT_DAYS + " TEXT,"
            + INV_HC_RCPT_IMG_MAND + " TEXT,"
            + INV_POS_RCPT_IMG_MAND + " TEXT,"
            + INV_OP_RCPT_IMG_MAND + " TEXT,"
            + AR_HC_RCPT_IMG_MAND + " TEXT,"
            + AR_POS_RCPT_IMG_MAND + " TEXT,"
            + AR_OP_RCPT_IMG_MAND + " TEXT,"
            + AR_CH_RCPT_IMG_MAND + " TEXT,"
            + ENABLE_SUGGESTED_ORDER + " TEXT,"
            + ENABLE_SUGGESTED_SALES + " TEXT,"
            + ENABLE_QUOTATION + " TEXT,"
            + CUS_SERVICE_SEQ + " INTEGER NOT NULL,"
            + CSH_TRN + " TEXT,"
            + RCS_ENABLE_ORDER + " TEXT,"
            + RCS_ENABLE_SALES + " TEXT,"
            + RCS_VOIDENABLEINSIGHTCUSTOMER + " TEXT,"
            + RCS_IS_COUPON + " TEXT,"
            + IS_MUST_SELL_APPROVAL + " TEXT,"
            + RCS_CUS_INSIGHT + " TEXT,"
            + RCS_IS_ATTACHAR + " TEXT,"
            + RCS_IS_ATTACHORDER + " TEXT,"
            + RCS_IS_ATTACHINVOICE + " TEXT,"
            + RCS_AR_PAYMODES + " TEXT,"
            + RCS_ENABLEFREESAMPLEORDER + " TEXT,"
            + RCS_ENFORECE_BUY_BACK_FREE + " TEXT,"
            + RCS_COUPON_PAYMODE + " TEXT,"
            + RCS_CURRENT_SECURITY_AMOUNT + " TEXT,"
            + RCS_ENABLEFREESAMPLEORDERAPPROVAL + " TEXT,"
            + ENABLEINSTANTDELIVERY + " TEXT,"
            + ENABLELPONUMBER + " TEXT,"
            + LPONUMBERMAND + " TEXT,"
            + RCS_OPTION_FOR_FULL_DELIVERY + " TEXT,"
            + RCS_RESTRICTEDRTNSINGLEITEMINVOICE + " TEXT,"
            + ENABLE_CASH_DEPOSIT + " TEXT,"
            + ENABLE_RETURN_REQUEST_BATCH + " TEXT,"
            + RCS_SECURITYDEPOSITAPPROVAL + " TEXT,"
            + RCS_MINSALEVALUE + " TEXT,"
            + RCS_ENABLERDCINVCOUNTHCAR + " TEXT,"
            + IS_DELIVERY + " TEXT,"
            + IS_RETURN + " TEXT,"
            + CUS_CURRENCY_CODE + " TEXT,"
            + RCS_ENABLEMULTIPLECURRENCYAR + " TEXT,"
            + RCS_ENABLEMULTIPLECURRENCYSL + " TEXT,"
            + CSH_DUEDATESETTINGS + " TEXT,"
            + RCS_ENABLEASSET + " TEXT,"
            + RCS_ASSETFEATURES + " TEXT,"
            + RCS_ENABLE_RET_REQ_PRICE_CHANGE + " TEXT,"
            + RCS_ENABLE_RET_REQ_PRICE_CHANGE_APPROVAL + " TEXT,"
            + RCS_AVAILABLE_CREDIT_LIMIT_PERCENTAGE + " TEXT,"
            + RCS_SALES_INVOICE_OPTION + " TEXT,"
            + RCS_IS_EMPTYBOTTLE + " TEXT,"
            + RCS_ENABLE_FREQUENTLY_BOUGHTITEMS + " TEXT,"
            + RCS_AUTOALLCTNCOUPONREDEEM + " TEXT,"
            + RCS_CHEQUEINVOICECOUNT + " TEXT,"
            + RCS_DOCUPLOAD + " TEXT,"
            + RCS_CUSINSIDEMANUALDOWLOAD + " TEXT,"
            + RCS_ENABLEEXPNOTIFICATION + " TEXT,"
            + RCS_ENABLECUSDISCOUNTLEFTOVER + " TEXT,"
            + RCS_ORDERREQUEST + " TEXT,"
            + CSH_ID + " TEXT,"
            + RCS_CUS_DET_SETTINGS + " TEXT,"
            + RCS_ENABLE_OFFLINE_ACTIONS + " TEXT,"
            + ASSET_FLAG + " TEXT,"
            + RCS_DELNOTEINVOICETYPE + " TEXT,"
            + RCS_ENABLE_OFFLINE_FG_QTY + " TEXT,"
            + RCS_OFFLINE_FG_QTY + " TEXT,"
            + RCS_ALLOW_PARTIAL_FREE_QTY_DELIVERY + " TEXT,"
            + RCS_ENABLE_CANCEL_APPROVAL + " TEXT"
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
        db.execSQL(CREATE_CUSTOMER_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CUSTOMER);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_CUSTOMER + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_CUSTOMER);
    }

    public static void deleteCustomerData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_CUSTOMER,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete Customer data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static int deleteCustomerById(String customerId) {

        final SQLiteDatabase db = open();
        int rows = 0;
        db.beginTransaction();
        try {
            rows = db.delete(TABLE_CUSTOMER, CUSTOMER_ID + " = ?", new String[]{customerId});
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "deleteCustomerById exception : " + e.getMessage());

        } finally {
            db.endTransaction();
            db.close();
        }
        return rows;
    }
    public static void insertDataFS(String json) {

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

                    values.put(CUSTOMER_ID, object.get("cus_ID") == null || object.get("cus_ID").isJsonNull() ? "" : object.get("cus_ID").getAsString());

                    values.put(CUSTOMER_NAME, object.get("cus_Name") == null || object.get("cus_Name").isJsonNull() ? "" : object.get("cus_Name").getAsString());
                    values.put(CUSTOMER_CODE, object.get("cus_Code") == null || object.get("cus_Code").isJsonNull() ? "" : object.get("cus_Code").getAsString());
                    values.put(CUSTOMER_EMAIL, object.get("cus_Email") == null || object.get("cus_Email").isJsonNull() ? "" : object.get("cus_Email").getAsString());
                    values.put(CUSTOMER_PHONE, object.get("cus_Phone") == null || object.get("cus_Phone").isJsonNull() ? "" : object.get("cus_Phone").getAsString());
                    values.put(CUSTOMER_ADDRESS, object.get("cus_Address") == null || object.get("cus_Address").isJsonNull() ? "" : object.get("cus_Address").getAsString());
                    values.put(CUSTOMER_GEOCODE, object.get("cus_GeoCode") == null || object.get("cus_GeoCode").isJsonNull() ? "" : object.get("cus_GeoCode").getAsString());
                    values.put(CUSTOMER_TOTAL_CREDIT_LIMIT, object.get("rcs_TotalCreditLimit") == null || object.get("rcs_TotalCreditLimit").isJsonNull() ? "" : String.valueOf(Double.parseDouble(object.get("rcs_TotalCreditLimit").getAsString())+Double.parseDouble(object.get("rcs_GraceAmount").getAsString())));
                    values.put(CUSTOMER_USED_CREDIT_LIMIT, object.get("rcs_UsedCreditLimit") == null || object.get("rcs_UsedCreditLimit").isJsonNull() ? "" : object.get("rcs_UsedCreditLimit").getAsString());
                    values.put(ROUTE_CUSTOMER, object.get("RouteCustomer") == null || object.get("RouteCustomer").isJsonNull() ? "" : object.get("RouteCustomer").getAsString());
                    values.put(ISINVOICING, object.get("IsInvoicing") == null || object.get("IsInvoicing").isJsonNull() ? "" : object.get("IsInvoicing").getAsString());
                    values.put(RCS_ROT_ID, object.get("rcs_rot_ID") == null || object.get("rcs_rot_ID").isJsonNull() ? "" : object.get("rcs_rot_ID").getAsString());
                    values.put(RCS_ISVAT, object.get("rcs_IsVAT") == null || object.get("rcs_IsVAT").isJsonNull() ? "" : object.get("rcs_IsVAT").getAsString());
                    values.put(ISAR, object.get("IsAR") == null || object.get("IsAR").isJsonNull() ? "" : object.get("IsAR").getAsString());
                    values.put(ISSALESORDER, object.get("IsSalesOrder") == null || object.get("IsSalesOrder").isJsonNull() ? "" : object.get("IsSalesOrder").getAsString());
                    values.put(ISMERCHANDISING, object.get("IsMerchandising") == null || object.get("IsMerchandising").isJsonNull() ? "" : object.get("IsMerchandising").getAsString());
                    values.put(ISINVOICINGSALES, object.get("IsInvoicing_Sales") == null || object.get("IsInvoicing_Sales").isJsonNull() ? "" : object.get("IsInvoicing_Sales").getAsString());
                    values.put(ISINVOICING_GR, object.get("IsInvoicing_GR") == null || object.get("IsInvoicing_GR").isJsonNull() ? "" : object.get("IsInvoicing_GR").getAsString());
                    values.put(ISINVOICING_BR, object.get("IsInvoicing_BR") == null || object.get("IsInvoicing_BR").isJsonNull() ? "" : object.get("IsInvoicing_BR").getAsString());
                    values.put(ISINVOICING_FG, object.get("IsInvoicing_FG") == null || object.get("IsInvoicing_FG").isJsonNull() ? "" : object.get("IsInvoicing_FG").getAsString());
                    values.put(RCS_VOIDENABLE, object.get("rcs_VoidEnable") == null || object.get("rcs_VoidEnable").isJsonNull() ? "" : object.get("rcs_VoidEnable").getAsString());
                    values.put(RCS_EDITENABLE, object.get("rcs_EditEnable") == null || object.get("rcs_EditEnable").isJsonNull() ? "" : object.get("rcs_EditEnable").getAsString());
                    values.put(RCS_STOCKENABLE, object.get("rcs_StockEnable") == null || object.get("rcs_StockEnable").isJsonNull() ? "" : object.get("rcs_StockEnable").getAsString());
                    values.put(RCS_PAYMENTTERMS, object.get("rcs_PaymentTerms") == null || object.get("rcs_PaymentTerms").isJsonNull() ? "" : object.get("rcs_PaymentTerms").getAsString());
                    values.put(RCS_SIGNATURE, object.get("rcs_Signature") == null || object.get("rcs_Signature").isJsonNull() ? "" : object.get("rcs_Signature").getAsString());
                    values.put(RCS_ROUNDAMOUNT, object.get("rcs_RoundAmount") == null || object.get("rcs_RoundAmount").isJsonNull() ? "" : object.get("rcs_RoundAmount").getAsString());
                    values.put(RCS_ISINVOICEDRAFT, object.get("rcs_IsInvoiceDraft") == null || object.get("rcs_IsInvoiceDraft").isJsonNull() ? "" : object.get("rcs_IsInvoiceDraft").getAsString());
                    values.put(RCS_ISPRINTOUT, object.get("rcs_IsPrintOut") == null || object.get("rcs_IsPrintOut").isJsonNull() ? "" : object.get("rcs_IsPrintOut").getAsString());
                    values.put(CUSTOMER_TYPE, object.get("rcs_cusType") == null || object.get("rcs_cusType").isJsonNull() ? "" : object.get("rcs_cusType").getAsString());
                    values.put(CUSTOMER_AVAILABLE_CREDIT_LIMIT, object.get("rcs_AvailableCreditLimit") == null || object.get("rcs_AvailableCreditLimit").isJsonNull() ? "" : object.get("rcs_AvailableCreditLimit").getAsString());
                    values.put(CUSTOMER_CREDIT_DAYS, object.get("rcs_CreditDays") == null || object.get("rcs_CreditDays").isJsonNull() ? "" : String.valueOf(Integer.parseInt(object.get("rcs_CreditDays").getAsString())+Integer.parseInt(object.get("rcs_GracePeriod").getAsString())));
                    values.put(CUSTOMER_SHORT_NAME, object.get("cus_ShortName") == null || object.get("cus_ShortName").isJsonNull() ? "" : object.get("cus_ShortName").getAsString());
                    values.put(RCS_ISSIGNATURE_INVOICE, object.get("rcs_IsSignatureInvoice") == null || object.get("rcs_IsSignatureInvoice").isJsonNull() ? "" : object.get("rcs_IsSignatureInvoice").getAsString());
                    values.put(RCS_ISREMARK_INVOICE, object.get("rcs_IsRemarkInvoice") == null || object.get("rcs_IsRemarkInvoice").isJsonNull() ? "" : object.get("rcs_IsRemarkInvoice").getAsString());
                    values.put(RCS_ISSIGNATURE_AR, object.get("rcs_IsSignatureAR") == null || object.get("rcs_IsSignatureAR").isJsonNull() ? "" : object.get("rcs_IsSignatureAR").getAsString());
                    values.put(RCS_ISREMARK_AR, object.get("rcs_IsRemarkAR") == null || object.get("rcs_IsRemarkAR").isJsonNull() ? "" : object.get("rcs_IsRemarkAR").getAsString());
                    values.put(RCS_ISREMARK_ORDERREQ, object.get("rcs_IsRemarkOrderReq") == null || object.get("rcs_IsRemarkOrderReq").isJsonNull() ? "" : object.get("rcs_IsRemarkOrderReq").getAsString());
                    values.put(IS_SCHEDULED, object.get("isScheduled") == null || object.get("isScheduled").isJsonNull() ? "" : object.get("isScheduled").getAsString());
                    values.put(CBR_PATH, object.get("cbr_Path") == null || object.get("cbr_Path").isJsonNull() ? "" : object.get("cbr_Path").getAsString());
                    values.put(CUS_TYPE, object.get("cus_Type") == null || object.get("cus_Type").isJsonNull() ? "" : object.get("cus_Type").getAsString());
                    values.put(CUS_AREA, object.get("cus_Area") == null || object.get("cus_Area").isJsonNull() ? "" : object.get("cus_Area").getAsString());
                    values.put(CUS_RECAPTURE_GEO, object.get("cus_RecaptureGeo") == null || object.get("cus_RecaptureGeo").isJsonNull() ? "" : object.get("cus_RecaptureGeo").getAsString());
                    values.put(RCS_SELECTION_TYPE, object.get("rcs_SelectionType") == null || object.get("rcs_SelectionType").isJsonNull() ? "" : object.get("rcs_SelectionType").getAsString());
                    values.put(RCS_HOLD, object.get("rcs_IsHold") == null || object.get("rcs_IsHold").isJsonNull() ? "" : object.get("rcs_IsHold").getAsString());
                    values.put(RCS_FENCING_RADIUS, object.get("rcs_FencingRadius") == null || object.get("rcs_FencingRadius").isJsonNull() ? "" : object.get("rcs_FencingRadius").getAsString());
                    values.put(RCS_ISORDERPROMO, object.get("rcs_IsOrderPromo") == null || object.get("rcs_IsOrderPromo").isJsonNull() ? "" : object.get("rcs_IsOrderPromo").getAsString());
//                    values.put(VISIT_SEQ_NO, object.get("visit_seqNo") == null || object.get("visit_seqNo").isJsonNull() || object.get("visit_seqNo").equals("0") ? "999" : object.get("visit_seqNo").getAsString());
                    values.put(VISIT_SEQ_NO, object.get("visit_seqNo") == null || object.get("visit_seqNo").isJsonNull()|| object.get("visit_seqNo").getAsString().equals("0") ? "999" : object.get("visit_seqNo").getAsString());
                    values.put(RCS_NOOFINVOICE, object.get("rcs_NoOfInvoice") == null || object.get("rcs_NoOfInvoice").isJsonNull() ? "" : object.get("rcs_NoOfInvoice").getAsString());
                    values.put(CUS_HOLD, object.get("cus_hold") == null || object.get("cus_hold").isJsonNull() ? "" : object.get("cus_hold").getAsString());
                    values.put(RCS_ON_CALL_FEATURES, object.get("rcs_OnCallFeatures") == null || object.get("rcs_OnCallFeatures").isJsonNull() ? "" : object.get("rcs_OnCallFeatures").getAsString());
                    values.put(CUS_NAME_ARABIC, object.get("cus_NameArabic") == null || object.get("cus_NameArabic").isJsonNull() ? "" : object.get("cus_NameArabic").getAsString());
                    values.put(CUS_ADDRESS_ARABIC, object.get("cus_AddressArabic") == null || object.get("cus_AddressArabic").isJsonNull() ? "" : object.get("cus_AddressArabic").getAsString());
                    values.put(CUS_SHORT_NAME_ARABIC, object.get("cus_ShortNameArabic") == null || object.get("cus_ShortNameArabic").isJsonNull() ? "" : object.get("cus_ShortNameArabic").getAsString());
                    values.put(CUS_ENFORCE_CUSTSELECTION, object.get("cus_EnforceCustSelection") == null || object.get("cus_EnforceCustSelection").isJsonNull() ? "" : object.get("cus_EnforceCustSelection").getAsString());
                    values.put(CUS_ENFORCE_VOID, object.get("cus_EnforceVoid") == null || object.get("cus_EnforceVoid").isJsonNull() ? "" : object.get("cus_EnforceVoid").getAsString());
                    values.put(CUS_TYPE_ARABIC, object.get("cus_TypeArabic") == null || object.get("cus_TypeArabic").isJsonNull() ? "" : object.get("cus_TypeArabic").getAsString());
                    values.put(CUS_AREA_ARABIC, object.get("cus_AreaArabic") == null || object.get("cus_AreaArabic").isJsonNull() ? "" : object.get("cus_AreaArabic").getAsString());
                    values.put(FG_EXEMPTION, object.get("FGExemption") == null || object.get("FGExemption").isJsonNull() ? "" : object.get("FGExemption").getAsString());
                    values.put(CASH_PAY_ENABLE, object.get("CashPayEnable") == null || object.get("CashPayEnable").isJsonNull() ? "" : object.get("CashPayEnable").getAsString());
                    values.put(ENABLE_SUGGEST_ORD, object.get("EnableSuggestedOrd") == null || object.get("EnableSuggestedOrd").isJsonNull() ? "" : object.get("EnableSuggestedOrd").getAsString());
                    values.put(ENABLE_SUGGEST_LOAD_REQ, object.get("EnableSuggestedLODReq") == null || object.get("EnableSuggestedLODReq").isJsonNull() ? "" : object.get("EnableSuggestedLODReq").getAsString());
                    values.put(MANDATORY, object.get("Mandatory") == null || object.get("Mandatory").isJsonNull() ? "" : object.get("Mandatory").getAsString());
                    values.put(USEDSALESCREDITAMT, object.get("cus_UsedInvLimit") == null || object.get("cus_UsedInvLimit").isJsonNull() ? "" : object.get("cus_UsedInvLimit").getAsString());
                    values.put(USEDORDERCREDITAMT, object.get("cus_UsedOrdLimit") == null || object.get("cus_UsedOrdLimit").isJsonNull() ? "" : object.get("cus_UsedOrdLimit").getAsString());
                    values.put(CUSTCATEGORYTYPE, object.get("CustCategoryType") == null || object.get("CustCategoryType").isJsonNull() ? "" : object.get("CustCategoryType").getAsString());
                    values.put(ISADVPAYMENT, object.get("IsAdvPayment") == null || object.get("IsAdvPayment").isJsonNull() ? "" : object.get("IsAdvPayment").getAsString());
                    values.put(RCS_MERCHFEATURES, object.get("rcs_MerchFeatures") == null || object.get("rcs_MerchFeatures").isJsonNull() ? "" : object.get("rcs_MerchFeatures").getAsString());
                    values.put(RCS_ISSALESJOB, object.get("rcs_IsSalesJob") == null || object.get("rcs_IsSalesJob").isJsonNull() ? "" : object.get("rcs_IsSalesJob").getAsString());
                    values.put(RCS_PAYMENTMODES, object.get("rcs_PaymentModes") == null || object.get("rcs_PaymentModes").isJsonNull() ? "" : object.get("rcs_PaymentModes").getAsString());
                    values.put(ENABLE_ORDER_SIGN, object.get("EnableOrderSign") == null || object.get("EnableOrderSign").isJsonNull() ? "" : object.get("EnableOrderSign").getAsString());
                    values.put(ENABLE_SALES_SIGN, object.get("EnableSalesSign") == null || object.get("EnableSalesSign").isJsonNull() ? "" : object.get("EnableSalesSign").getAsString());
                    values.put(INVOICE_MODE, object.get("InvoiceMode") == null || object.get("InvoiceMode").isJsonNull() ? "" : object.get("InvoiceMode").getAsString());
                    values.put(GROUP_CODE, object.get("GroupCode") == null || object.get("GroupCode").isJsonNull() ? "" : object.get("GroupCode").getAsString());
                    values.put(GROUP_NAME, object.get("GroupName") == null || object.get("GroupName").isJsonNull() ? "" : object.get("GroupName").getAsString());
                    values.put(ALTERNATE_GROUP_CODE, object.get("AlternateGroupCode") == null || object.get("AlternateGroupCode").isJsonNull() ? "" : object.get("AlternateGroupCode").getAsString());
                    values.put(IS_ALT_INV_REQ, object.get("IsAltInvReq") == null || object.get("IsAltInvReq").isJsonNull() ? "" : object.get("IsAltInvReq").getAsString());
                    values.put(RCS_IS_PRICE_CHANGE, object.get("rcs_IsPriceChange") == null || object.get("rcs_IsPriceChange").isJsonNull() ? "" : object.get("rcs_IsPriceChange").getAsString());
                    values.put(RCS_FGSEPERATE, object.get("rcs_FGSeperate") == null || object.get("rcs_FGSeperate").isJsonNull() ? "" : object.get("rcs_FGSeperate").getAsString());
                    values.put(GR_SETTINGS, object.get("GR_Settings") == null || object.get("GR_Settings").isJsonNull() ? "" : object.get("GR_Settings").getAsString());
                    values.put(BR_SETTINGS, object.get("BR_Settings") == null || object.get("BR_Settings").isJsonNull() ? "" : object.get("BR_Settings").getAsString());
                    values.put(IS_FS, object.get("IsFS") == null || object.get("IsFS").isJsonNull() ? "" : object.get("IsFS").getAsString());
                    values.put(RCS_FS_FEATURES, object.get("rcs_FSFeatures") == null || object.get("rcs_FSFeatures").isJsonNull() ? "" : object.get("rcs_FSFeatures").getAsString());
                    values.put(NEGATIVEINVOICEAMT, object.get("NegativeInvoiceAmt") == null || object.get("NegativeInvoiceAmt").isJsonNull() ? "" : object.get("NegativeInvoiceAmt").getAsString());
                    values.put(ENABLEINSIGHT, object.get("EnableInsight") == null || object.get("EnableInsight").isJsonNull() ? "" : object.get("EnableInsight").getAsString());
                    values.put(RCS_CUSPROFILESETTINGS, object.get("rcs_CusProfileSettings") == null || object.get("rcs_CusProfileSettings").isJsonNull() ? "" : object.get("rcs_CusProfileSettings").getAsString());
                    values.put(AR_MANUAL, object.get("ArManualAllocation") == null || object.get("ArManualAllocation").isJsonNull() ? "" : object.get("ArManualAllocation").getAsString());
                    values.put(MIN_INVOICE_VALUE, object.get("rcs_MinInvoiceValue") == null || object.get("rcs_MinInvoiceValue").isJsonNull() ? "" : object.get("rcs_MinInvoiceValue").getAsString());
                    values.put(RCS_NO_MUST_SELL_ITM, object.get("rcs_No_Must_Sell_Itm") == null || object.get("rcs_No_Must_Sell_Itm").isJsonNull() ? "" : object.get("rcs_No_Must_Sell_Itm").getAsString());
                    values.put(ENABLE_INVOICE_APPROVAL, object.get("EnableInvoiceApproval") == null || object.get("EnableInvoiceApproval").isJsonNull() ? "" : object.get("EnableInvoiceApproval").getAsString());
                    values.put(RCS_GRACE_AMOUNT, object.get("rcs_GraceAmount") == null || object.get("rcs_GraceAmount").isJsonNull() ? "" : object.get("rcs_GraceAmount").getAsString());
                    values.put(RCS_GRACE_PERIOD, object.get("rcs_GracePeriod") == null || object.get("rcs_GracePeriod").isJsonNull() ? "" : object.get("rcs_GracePeriod").getAsString());
                    values.put(RCS_ENABLE_PD_APPROVAL, object.get("rcs_EnablePD") == null || object.get("rcs_EnablePD").isJsonNull() ? "" : object.get("rcs_EnablePD").getAsString());
                    //  values.put(RCS_ENABLE_PRICE_CHANGE_APPROVAL, object.get("rcs_EnablePriceChange") == null || object.get("rcs_EnablePriceChange").isJsonNull() ? "" : object.get("rcs_EnablePriceChange").getAsString());
                    values.put(RCS_ENABLE_PRICE_CHANGE, object.get("rcs_EnablePriceChange") == null || object.get("rcs_EnablePriceChange").isJsonNull() ? "" : object.get("rcs_EnablePriceChange").getAsString());
                    values.put(RCS_ENABLE_ORD_PRICE_CHANGE, object.get("rcs_EnableOrdPriceChange") == null || object.get("rcs_EnableOrdPriceChange").isJsonNull() ? "" : object.get("rcs_EnableOrdPriceChange").getAsString());
                    values.put(RCS_ENABLE_DEL_PRICE_CHANGE, object.get("rcs_EnableDelPriceChange") == null || object.get("rcs_EnableDelPriceChange").isJsonNull() ? "" : object.get("rcs_EnableDelPriceChange").getAsString());
                    values.put(ORDER_MIN_VALUE, object.get("OrderMinValue") == null || object.get("OrderMinValue").isJsonNull() ? "" : object.get("OrderMinValue").getAsString());
                    values.put(ENABLE_CUS_DOC_EXPIRY_ALERT, object.get("EnableCusDocExpiryAlert") == null || object.get("EnableCusDocExpiryAlert").isJsonNull() ? "" : object.get("EnableCusDocExpiryAlert").getAsString());
                    values.put(ISACTIVITYMANAGEMENT, object.get("IsActivityManagement") == null || object.get("IsActivityManagement").isJsonNull() ? "" : object.get("IsActivityManagement").getAsString());
                    values.put(ISCUSTOMERSERVICE, object.get("IsCustomerService") == null || object.get("IsCustomerService").isJsonNull() ? "" : object.get("IsCustomerService").getAsString());
                    values.put(ALERT_DAYS, object.get("AlertDays") == null || object.get("AlertDays").isJsonNull() ? "" : object.get("AlertDays").getAsString());
                    values.put(INV_HC_RCPT_IMG_MAND, object.get("INV_HCRcpt_img_Mand") == null || object.get("INV_HCRcpt_img_Mand").isJsonNull() ? "" : object.get("INV_HCRcpt_img_Mand").getAsString());
                    values.put(INV_POS_RCPT_IMG_MAND, object.get("INV_POSRcpt_img_Mand") == null || object.get("INV_POSRcpt_img_Mand").isJsonNull() ? "" : object.get("INV_POSRcpt_img_Mand").getAsString());
                    values.put(INV_OP_RCPT_IMG_MAND, object.get("INV_OPRcpt_img_Mand") == null || object.get("INV_OPRcpt_img_Mand").isJsonNull() ? "" : object.get("INV_OPRcpt_img_Mand").getAsString());
                    values.put(AR_HC_RCPT_IMG_MAND, object.get("AR_HCRcpt_img_Mand") == null || object.get("AR_HCRcpt_img_Mand").isJsonNull() ? "" : object.get("AR_HCRcpt_img_Mand").getAsString());
                    values.put(AR_POS_RCPT_IMG_MAND, object.get("AR_POScpt_img_Mand") == null || object.get("AR_POScpt_img_Mand").isJsonNull() ? "" : object.get("AR_POScpt_img_Mand").getAsString());
                    values.put(AR_OP_RCPT_IMG_MAND, object.get("AR_OPRcpt_img_Mand") == null || object.get("AR_OPRcpt_img_Mand").isJsonNull() ? "" : object.get("AR_OPRcpt_img_Mand").getAsString());
                    values.put(AR_CH_RCPT_IMG_MAND, object.get("AR_CHRcpt_img_Mand") == null || object.get("AR_CHRcpt_img_Mand").isJsonNull() ? "" : object.get("AR_CHRcpt_img_Mand").getAsString());
                    values.put(CUS_SERVICE_SEQ, object.get("cus_ServiceSeq") == null || object.get("cus_ServiceSeq").isJsonNull() ? "" : object.get("cus_ServiceSeq").getAsString());
                    values.put(ENABLE_QUOTATION, object.get("EnableQuotation") == null || object.get("EnableQuotation").isJsonNull() ? "" : object.get("EnableQuotation").getAsString());
                    values.put(CSH_TRN, object.get("csh_TRN") == null || object.get("csh_TRN").isJsonNull() ? "" : object.get("csh_TRN").getAsString());
                    values.put(ENABLE_SUGGESTED_ORDER, object.get("EnableSuggestedOrd") == null || object.get("EnableSuggestedOrd").isJsonNull() ? "" : object.get("EnableSuggestedOrd").getAsString());
                    values.put(ENABLE_SUGGESTED_SALES, object.get("EnableForecastSales") == null || object.get("EnableForecastSales").isJsonNull() ? "" : object.get("EnableForecastSales").getAsString());
                    values.put(RCS_ENABLE_ORDER, object.get("rcs_EnableRecentOrder") == null || object.get("rcs_EnableRecentOrder").isJsonNull() ? "" : object.get("rcs_EnableRecentOrder").getAsString());
                    values.put(RCS_ENABLE_SALES, object.get("rcs_EnableRecentSales") == null || object.get("rcs_EnableRecentSales").isJsonNull() ? "" : object.get("rcs_EnableRecentSales").getAsString());
                    values.put(RCS_VOIDENABLEINSIGHTCUSTOMER, object.get("rcs_VoidEnableInsightCustomer") == null || object.get("rcs_VoidEnableInsightCustomer").isJsonNull() ? "" : object.get("rcs_VoidEnableInsightCustomer").getAsString());
                    values.put(EXIT_STATUS, "N");
                    values.put(STATUS, "Active");
                    values.put(RCS_ENFORCE_SCHEDULE_CUSTOMER, "Y");
                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
                    values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
                    values.put(RCS_IS_COUPON, object.get("rcs_IsCoupon") == null || object.get("rcs_IsCoupon").isJsonNull() ? "" : object.get("rcs_IsCoupon").getAsString());
                    values.put(IS_MUST_SELL_APPROVAL, object.get("rcs_IsMustSellApproval") == null || object.get("rcs_IsMustSellApproval").isJsonNull() ? "" : object.get("rcs_IsMustSellApproval").getAsString());
                    values.put(RCS_CUS_INSIGHT, object.get("rcs_InsightCustomerSettings") == null || object.get("rcs_InsightCustomerSettings").isJsonNull() ? "" : object.get("rcs_InsightCustomerSettings").getAsString());
                    values.put(RCS_IS_ATTACHAR, object.get("IsAttachmentsAR") == null || object.get("IsAttachmentsAR").isJsonNull() ? "" : object.get("IsAttachmentsAR").getAsString());
                    values.put(RCS_IS_ATTACHORDER, object.get("IsAttachmentsOrder") == null || object.get("IsAttachmentsOrder").isJsonNull() ? "" : object.get("IsAttachmentsOrder").getAsString());
                    values.put(RCS_IS_ATTACHINVOICE, object.get("IsAttachmentsInvoice") == null || object.get("IsAttachmentsInvoice").isJsonNull() ? "" : object.get("IsAttachmentsInvoice").getAsString());
                    values.put(RCS_AR_PAYMODES, object.get("rcs_ArPaymodes") == null || object.get("rcs_ArPaymodes").isJsonNull() ? "" : object.get("rcs_ArPaymodes").getAsString());
                    values.put(RCS_ENABLEFREESAMPLEORDER, object.get("rcs_EnableFreeSampleOrder") == null || object.get("rcs_EnableFreeSampleOrder").isJsonNull() ? "N" : object.get("rcs_EnableFreeSampleOrder").getAsString());
                    values.put(RCS_ENFORECE_BUY_BACK_FREE, object.get("rcs_EnforceBuyBackFree") == null || object.get("rcs_EnforceBuyBackFree").isJsonNull() ? "N" : object.get("rcs_EnforceBuyBackFree").getAsString());
                    values.put(RCS_COUPON_PAYMODE, object.get("rcs_CouponPayMode") == null || object.get("rcs_CouponPayMode").isJsonNull() ? "N" : object.get("rcs_CouponPayMode").getAsString());
                    values.put(RCS_CURRENT_SECURITY_AMOUNT, object.get("rcs_CurrentSecurityDeposit") == null || object.get("rcs_CurrentSecurityDeposit").isJsonNull() ? "N" : object.get("rcs_CurrentSecurityDeposit").getAsString());
                    values.put(RCS_ENABLEFREESAMPLEORDERAPPROVAL, object.get("rcs_EnableFreeSampleOrderApproval") == null || object.get("rcs_EnableFreeSampleOrderApproval").isJsonNull() ? "N" : object.get("rcs_EnableFreeSampleOrderApproval").getAsString());
                    values.put(ENABLEINSTANTDELIVERY, object.get("EnableInstantDelivery") == null || object.get("EnableInstantDelivery").isJsonNull() ? "N" : object.get("EnableInstantDelivery").getAsString());
                    values.put(ENABLELPONUMBER, object.get("EnableLPONumber") == null || object.get("EnableLPONumber").isJsonNull() ? "N" : object.get("EnableLPONumber").getAsString());
                    values.put(LPONUMBERMAND, object.get("LPONumberMand") == null || object.get("LPONumberMand").isJsonNull() ? "N" : object.get("LPONumberMand").getAsString());
                    values.put(RCS_OPTION_FOR_FULL_DELIVERY, object.get("rcs_OptionForFullDelivery") == null || object.get("rcs_OptionForFullDelivery").isJsonNull() ? "N" : object.get("rcs_OptionForFullDelivery").getAsString());
                    values.put(RCS_RESTRICTEDRTNSINGLEITEMINVOICE, object.get("rcs_RestrictedRtnSingleItemInvoice") == null || object.get("rcs_RestrictedRtnSingleItemInvoice").isJsonNull() ? "N" : object.get("rcs_RestrictedRtnSingleItemInvoice").getAsString());
                    values.put(ENABLE_RETURN_REQUEST_BATCH, object.get("rcs_EnableReturnRequestBatch") == null || object.get("rcs_EnableReturnRequestBatch").isJsonNull() ? "N" : object.get("rcs_EnableReturnRequestBatch").getAsString());
                    values.put(ENABLE_CASH_DEPOSIT, object.get("rcs_EnableCashDeposit") == null || object.get("rcs_EnableCashDeposit").isJsonNull() ? "N" : object.get("rcs_EnableCashDeposit").getAsString());
                    values.put(RCS_SECURITYDEPOSITAPPROVAL, object.get("rcs_SecurityDepositApproval") == null || object.get("rcs_SecurityDepositApproval").isJsonNull() ? "N" : object.get("rcs_SecurityDepositApproval").getAsString());
                    values.put(RCS_MINSALEVALUE, object.get("rcs_MinSalesValue") == null || object.get("rcs_MinSalesValue").isJsonNull() ? "N" : object.get("rcs_MinSalesValue").getAsString());
                    values.put(RCS_ENABLERDCINVCOUNTHCAR, object.get("rcs_EnableRdcInvcountHCAR") == null || object.get("rcs_EnableRdcInvcountHCAR").isJsonNull() ? "N" : object.get("rcs_EnableRdcInvcountHCAR").getAsString());
                    values.put(CUS_CURRENCY_CODE, object.get("cus_CurrencyCode") == null || object.get("cus_CurrencyCode").isJsonNull() ? "N" : object.get("cus_CurrencyCode").getAsString());
                    values.put(IS_DELIVERY, object.get("IsDelivery") == null || object.get("IsDelivery").isJsonNull() ? "N" : object.get("IsDelivery").getAsString());
                    values.put(IS_RETURN, object.get("IsReturn") == null || object.get("IsReturn").isJsonNull() ? "N" : object.get("IsReturn").getAsString());
                    values.put(RCS_ENABLEMULTIPLECURRENCYAR, object.get("rcs_EnableMultipleCurrencyAR") == null || object.get("rcs_EnableMultipleCurrencyAR").isJsonNull() ? "N" : object.get("rcs_EnableMultipleCurrencyAR").getAsString());
                    values.put(RCS_ENABLEMULTIPLECURRENCYSL, object.get("rcs_EnableMultipleCurrencySL") == null || object.get("rcs_EnableMultipleCurrencySL").isJsonNull() ? "N" : object.get("rcs_EnableMultipleCurrencySL").getAsString());
                    values.put(CSH_DUEDATESETTINGS, object.get("csh_DueDateSettings") == null || object.get("csh_DueDateSettings").isJsonNull() ? "INV" : object.get("csh_DueDateSettings").getAsString());
                    values.put(RCS_ENABLEASSET, object.get("rcs_EnableAsset") == null || object.get("rcs_EnableAsset").isJsonNull() ? "" : object.get("rcs_EnableAsset").getAsString());
                    values.put(RCS_ASSETFEATURES, object.get("rcs_AssetFeatures") == null || object.get("rcs_AssetFeatures").isJsonNull() ? "" : object.get("rcs_AssetFeatures").getAsString());
                    values.put(RCS_ENABLE_RET_REQ_PRICE_CHANGE, object.get("rcs_EnableRetPriceChange") == null || object.get("rcs_EnableRetPriceChange").isJsonNull() ? "" : object.get("rcs_EnableRetPriceChange").getAsString());
                    values.put(RCS_ENABLE_RET_REQ_PRICE_CHANGE_APPROVAL, object.get("rcs_EnableRetPriceChangeApproval") == null || object.get("rcs_EnableRetPriceChangeApproval").isJsonNull() ? "" : object.get("rcs_EnableRetPriceChangeApproval").getAsString());
                    values.put(RCS_AVAILABLE_CREDIT_LIMIT_PERCENTAGE, object.get("rcs_AvailableCreditLimitPercentage") == null || object.get("rcs_AvailableCreditLimitPercentage").isJsonNull() ? "" : object.get("rcs_AvailableCreditLimitPercentage").getAsString());
                    values.put(RCS_SALES_INVOICE_OPTION, object.get("rcs_SalesInvoiceOptions") == null || object.get("rcs_SalesInvoiceOptions").isJsonNull() ? "" : object.get("rcs_SalesInvoiceOptions").getAsString());
                    values.put(RCS_IS_EMPTYBOTTLE, object.get("rcs_IsEmptyBottle") == null || object.get("rcs_IsEmptyBottle").isJsonNull() ? "N" : object.get("rcs_IsEmptyBottle").getAsString());
                    values.put(RCS_AUTOALLCTNCOUPONREDEEM, object.get("rcs_AutoAllctnCouponRedeem") == null || object.get("rcs_AutoAllctnCouponRedeem").isJsonNull() ? "N" : object.get("rcs_AutoAllctnCouponRedeem").getAsString());
                    values.put(RCS_DOCUPLOAD, object.get("rcs_DocUpload") == null || object.get("rcs_DocUpload").isJsonNull() ? "N" : object.get("rcs_DocUpload").getAsString());
                    values.put(RCS_CHEQUEINVOICECOUNT, object.get("rcs_ChequeInvoiceCount") == null || object.get("rcs_ChequeInvoiceCount").isJsonNull() ? "0" : object.get("rcs_ChequeInvoiceCount").getAsString());
                    values.put(RCS_CUSINSIDEMANUALDOWLOAD, object.get("rcs_CusInsideManualDownLoad") == null || object.get("rcs_CusInsideManualDownLoad").isJsonNull() ? "N" : object.get("rcs_CusInsideManualDownLoad").getAsString());
                    values.put(RCS_ENABLEEXPNOTIFICATION, object.get("rcs_EnableExpNotification") == null || object.get("rcs_EnableExpNotification").isJsonNull() ? "N" : object.get("rcs_EnableExpNotification").getAsString());
                    values.put(RCS_ENABLECUSDISCOUNTLEFTOVER, object.get("rcs_EnableCusDiscountLeftover") == null || object.get("rcs_EnableCusDiscountLeftover").isJsonNull() ? "N" : object.get("rcs_EnableCusDiscountLeftover").getAsString());
                    values.put(RCS_ORDERREQUEST, object.get("rcs_OrderRequest") == null || object.get("rcs_OrderRequest").isJsonNull() ? "N" : object.get("rcs_OrderRequest").getAsString());
                    values.put(RCS_ENABLE_FREQUENTLY_BOUGHTITEMS, object.get("rcs_EnableFrequentlyBoughtItems") == null || object.get("rcs_EnableFrequentlyBoughtItems").isJsonNull() ? "N" : object.get("rcs_EnableFrequentlyBoughtItems").getAsString());
                    values.put(RCS_CUS_DET_SETTINGS, object.get("rcs_CusDetSettings") == null || object.get("rcs_CusDetSettings").isJsonNull() ? "N" : object.get("rcs_CusDetSettings").getAsString());
                    values.put(CSH_ID, object.get("csh_ID") == null || object.get("csh_ID").isJsonNull() ? "0" : object.get("csh_ID").getAsString());
                    values.put(RCS_ENABLE_OFFLINE_ACTIONS, object.get("rcs_EnableOfflineActions") == null || object.get("rcs_EnableOfflineActions").isJsonNull() ? "N" : object.get("rcs_EnableOfflineActions").getAsString());
                    values.put(ASSET_FLAG, "Y");
                    int updatedCount = db.update(TABLE_CUSTOMER, values, "customer_id = " + object.get("cus_ID")  + "", null);

                    if(updatedCount <= 0){
                        values.put(TRANSACTION_COUNT, "0");
                        db.insert(TABLE_CUSTOMER, null, values);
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

                    values.put(CUSTOMER_ID, object.get("cus_ID") == null || object.get("cus_ID").isJsonNull() ? "" : object.get("cus_ID").getAsString());

                    values.put(CUSTOMER_NAME, object.get("cus_Name") == null || object.get("cus_Name").isJsonNull() ? "" : object.get("cus_Name").getAsString());
                    values.put(CUSTOMER_CODE, object.get("cus_Code") == null || object.get("cus_Code").isJsonNull() ? "" : object.get("cus_Code").getAsString());
                    values.put(CUSTOMER_EMAIL, object.get("cus_Email") == null || object.get("cus_Email").isJsonNull() ? "" : object.get("cus_Email").getAsString());
                    values.put(CUSTOMER_PHONE, object.get("cus_Phone") == null || object.get("cus_Phone").isJsonNull() ? "" : object.get("cus_Phone").getAsString());
                    values.put(CUSTOMER_ADDRESS, object.get("cus_Address") == null || object.get("cus_Address").isJsonNull() ? "" : object.get("cus_Address").getAsString());
                    values.put(CUSTOMER_GEOCODE, object.get("cus_GeoCode") == null || object.get("cus_GeoCode").isJsonNull() ? "" : object.get("cus_GeoCode").getAsString());
                    values.put(CUSTOMER_TOTAL_CREDIT_LIMIT, object.get("rcs_TotalCreditLimit") == null || object.get("rcs_TotalCreditLimit").isJsonNull() ? "" : String.valueOf(Double.parseDouble(object.get("rcs_TotalCreditLimit").getAsString())+Double.parseDouble(object.get("rcs_GraceAmount").getAsString())));
                    values.put(CUSTOMER_USED_CREDIT_LIMIT, object.get("rcs_UsedCreditLimit") == null || object.get("rcs_UsedCreditLimit").isJsonNull() ? "" : object.get("rcs_UsedCreditLimit").getAsString());
                    values.put(ROUTE_CUSTOMER, object.get("RouteCustomer") == null || object.get("RouteCustomer").isJsonNull() ? "" : object.get("RouteCustomer").getAsString());
                    values.put(ISINVOICING, object.get("IsInvoicing") == null || object.get("IsInvoicing").isJsonNull() ? "" : object.get("IsInvoicing").getAsString());
                    values.put(RCS_ROT_ID, object.get("rcs_rot_ID") == null || object.get("rcs_rot_ID").isJsonNull() ? "" : object.get("rcs_rot_ID").getAsString());
                    values.put(RCS_ISVAT, object.get("rcs_IsVAT") == null || object.get("rcs_IsVAT").isJsonNull() ? "" : object.get("rcs_IsVAT").getAsString());
                    values.put(ISAR, object.get("IsAR") == null || object.get("IsAR").isJsonNull() ? "" : object.get("IsAR").getAsString());
                    values.put(ISSALESORDER, object.get("IsSalesOrder") == null || object.get("IsSalesOrder").isJsonNull() ? "" : object.get("IsSalesOrder").getAsString());
                    values.put(ISMERCHANDISING, object.get("IsMerchandising") == null || object.get("IsMerchandising").isJsonNull() ? "" : object.get("IsMerchandising").getAsString());
                    values.put(ISINVOICINGSALES, object.get("IsInvoicing_Sales") == null || object.get("IsInvoicing_Sales").isJsonNull() ? "" : object.get("IsInvoicing_Sales").getAsString());
                    values.put(ISINVOICING_GR, object.get("IsInvoicing_GR") == null || object.get("IsInvoicing_GR").isJsonNull() ? "" : object.get("IsInvoicing_GR").getAsString());
                    values.put(ISINVOICING_BR, object.get("IsInvoicing_BR") == null || object.get("IsInvoicing_BR").isJsonNull() ? "" : object.get("IsInvoicing_BR").getAsString());
                    values.put(ISINVOICING_FG, object.get("IsInvoicing_FG") == null || object.get("IsInvoicing_FG").isJsonNull() ? "" : object.get("IsInvoicing_FG").getAsString());
                    values.put(RCS_VOIDENABLE, object.get("rcs_VoidEnable") == null || object.get("rcs_VoidEnable").isJsonNull() ? "" : object.get("rcs_VoidEnable").getAsString());
                    values.put(RCS_EDITENABLE, object.get("rcs_EditEnable") == null || object.get("rcs_EditEnable").isJsonNull() ? "" : object.get("rcs_EditEnable").getAsString());
                    values.put(RCS_STOCKENABLE, object.get("rcs_StockEnable") == null || object.get("rcs_StockEnable").isJsonNull() ? "" : object.get("rcs_StockEnable").getAsString());
                    values.put(RCS_PAYMENTTERMS, object.get("rcs_PaymentTerms") == null || object.get("rcs_PaymentTerms").isJsonNull() ? "" : object.get("rcs_PaymentTerms").getAsString());
                    values.put(RCS_SIGNATURE, object.get("rcs_Signature") == null || object.get("rcs_Signature").isJsonNull() ? "" : object.get("rcs_Signature").getAsString());
                    values.put(RCS_ROUNDAMOUNT, object.get("rcs_RoundAmount") == null || object.get("rcs_RoundAmount").isJsonNull() ? "" : object.get("rcs_RoundAmount").getAsString());
                    values.put(RCS_ISINVOICEDRAFT, object.get("rcs_IsInvoiceDraft") == null || object.get("rcs_IsInvoiceDraft").isJsonNull() ? "" : object.get("rcs_IsInvoiceDraft").getAsString());
                    values.put(RCS_ISPRINTOUT, object.get("rcs_IsPrintOut") == null || object.get("rcs_IsPrintOut").isJsonNull() ? "" : object.get("rcs_IsPrintOut").getAsString());
                    values.put(CUSTOMER_TYPE, object.get("rcs_cusType") == null || object.get("rcs_cusType").isJsonNull() ? "" : object.get("rcs_cusType").getAsString());
                    values.put(CUSTOMER_AVAILABLE_CREDIT_LIMIT, object.get("rcs_AvailableCreditLimit") == null || object.get("rcs_AvailableCreditLimit").isJsonNull() ? "" : object.get("rcs_AvailableCreditLimit").getAsString());
                    values.put(CUSTOMER_CREDIT_DAYS, object.get("rcs_CreditDays") == null || object.get("rcs_CreditDays").isJsonNull() ? "" : String.valueOf(Integer.parseInt(object.get("rcs_CreditDays").getAsString())+Integer.parseInt(object.get("rcs_GracePeriod").getAsString())));
                    values.put(CUSTOMER_SHORT_NAME, object.get("cus_ShortName") == null || object.get("cus_ShortName").isJsonNull() ? "" : object.get("cus_ShortName").getAsString());
                    values.put(RCS_ISSIGNATURE_INVOICE, object.get("rcs_IsSignatureInvoice") == null || object.get("rcs_IsSignatureInvoice").isJsonNull() ? "" : object.get("rcs_IsSignatureInvoice").getAsString());
                    values.put(RCS_ISREMARK_INVOICE, object.get("rcs_IsRemarkInvoice") == null || object.get("rcs_IsRemarkInvoice").isJsonNull() ? "" : object.get("rcs_IsRemarkInvoice").getAsString());
                    values.put(RCS_ISSIGNATURE_AR, object.get("rcs_IsSignatureAR") == null || object.get("rcs_IsSignatureAR").isJsonNull() ? "" : object.get("rcs_IsSignatureAR").getAsString());
                    values.put(RCS_ISREMARK_AR, object.get("rcs_IsRemarkAR") == null || object.get("rcs_IsRemarkAR").isJsonNull() ? "" : object.get("rcs_IsRemarkAR").getAsString());
                    values.put(RCS_ISREMARK_ORDERREQ, object.get("rcs_IsRemarkOrderReq") == null || object.get("rcs_IsRemarkOrderReq").isJsonNull() ? "" : object.get("rcs_IsRemarkOrderReq").getAsString());
                    values.put(IS_SCHEDULED, object.get("isScheduled") == null || object.get("isScheduled").isJsonNull() ? "" : object.get("isScheduled").getAsString());
                    values.put(CBR_PATH, object.get("cbr_Path") == null || object.get("cbr_Path").isJsonNull() ? "" : object.get("cbr_Path").getAsString());
                    values.put(CUS_TYPE, object.get("cus_Type") == null || object.get("cus_Type").isJsonNull() ? "" : object.get("cus_Type").getAsString());
                    values.put(CUS_AREA, object.get("cus_Area") == null || object.get("cus_Area").isJsonNull() ? "" : object.get("cus_Area").getAsString());
                    values.put(CUS_RECAPTURE_GEO, object.get("cus_RecaptureGeo") == null || object.get("cus_RecaptureGeo").isJsonNull() ? "" : object.get("cus_RecaptureGeo").getAsString());
                    values.put(RCS_SELECTION_TYPE, object.get("rcs_SelectionType") == null || object.get("rcs_SelectionType").isJsonNull() ? "" : object.get("rcs_SelectionType").getAsString());
                    values.put(RCS_HOLD, object.get("rcs_IsHold") == null || object.get("rcs_IsHold").isJsonNull() ? "" : object.get("rcs_IsHold").getAsString());
                    values.put(RCS_FENCING_RADIUS, object.get("rcs_FencingRadius") == null || object.get("rcs_FencingRadius").isJsonNull() ? "" : object.get("rcs_FencingRadius").getAsString());
                    values.put(RCS_ISORDERPROMO, object.get("rcs_IsOrderPromo") == null || object.get("rcs_IsOrderPromo").isJsonNull() ? "" : object.get("rcs_IsOrderPromo").getAsString());
//                    values.put(VISIT_SEQ_NO, object.get("visit_seqNo") == null || object.get("visit_seqNo").isJsonNull() || object.get("visit_seqNo").equals("0") ? "999" : object.get("visit_seqNo").getAsString());
                    values.put(VISIT_SEQ_NO, object.get("visit_seqNo") == null || object.get("visit_seqNo").isJsonNull()|| object.get("visit_seqNo").getAsString().equals("0") ? "999" : object.get("visit_seqNo").getAsString());
                    values.put(RCS_NOOFINVOICE, object.get("rcs_NoOfInvoice") == null || object.get("rcs_NoOfInvoice").isJsonNull() ? "" : object.get("rcs_NoOfInvoice").getAsString());
                    values.put(CUS_HOLD, object.get("cus_hold") == null || object.get("cus_hold").isJsonNull() ? "" : object.get("cus_hold").getAsString());
                    values.put(RCS_ON_CALL_FEATURES, object.get("rcs_OnCallFeatures") == null || object.get("rcs_OnCallFeatures").isJsonNull() ? "" : object.get("rcs_OnCallFeatures").getAsString());
                    values.put(CUS_NAME_ARABIC, object.get("cus_NameArabic") == null || object.get("cus_NameArabic").isJsonNull() ? "" : object.get("cus_NameArabic").getAsString());
                    values.put(CUS_ADDRESS_ARABIC, object.get("cus_AddressArabic") == null || object.get("cus_AddressArabic").isJsonNull() ? "" : object.get("cus_AddressArabic").getAsString());
                    values.put(CUS_SHORT_NAME_ARABIC, object.get("cus_ShortNameArabic") == null || object.get("cus_ShortNameArabic").isJsonNull() ? "" : object.get("cus_ShortNameArabic").getAsString());
                    values.put(CUS_ENFORCE_CUSTSELECTION, object.get("cus_EnforceCustSelection") == null || object.get("cus_EnforceCustSelection").isJsonNull() ? "" : object.get("cus_EnforceCustSelection").getAsString());
                    values.put(CUS_ENFORCE_VOID, object.get("cus_EnforceVoid") == null || object.get("cus_EnforceVoid").isJsonNull() ? "" : object.get("cus_EnforceVoid").getAsString());
                    values.put(CUS_TYPE_ARABIC, object.get("cus_TypeArabic") == null || object.get("cus_TypeArabic").isJsonNull() ? "" : object.get("cus_TypeArabic").getAsString());
                    values.put(CUS_AREA_ARABIC, object.get("cus_AreaArabic") == null || object.get("cus_AreaArabic").isJsonNull() ? "" : object.get("cus_AreaArabic").getAsString());
                    values.put(FG_EXEMPTION, object.get("FGExemption") == null || object.get("FGExemption").isJsonNull() ? "" : object.get("FGExemption").getAsString());
                    values.put(CASH_PAY_ENABLE, object.get("CashPayEnable") == null || object.get("CashPayEnable").isJsonNull() ? "" : object.get("CashPayEnable").getAsString());
                    values.put(ENABLE_SUGGEST_ORD, object.get("EnableSuggestedOrd") == null || object.get("EnableSuggestedOrd").isJsonNull() ? "" : object.get("EnableSuggestedOrd").getAsString());
                    values.put(ENABLE_SUGGEST_LOAD_REQ, object.get("EnableSuggestedLODReq") == null || object.get("EnableSuggestedLODReq").isJsonNull() ? "" : object.get("EnableSuggestedLODReq").getAsString());
                    values.put(MANDATORY, object.get("Mandatory") == null || object.get("Mandatory").isJsonNull() ? "" : object.get("Mandatory").getAsString());
                    values.put(USEDSALESCREDITAMT, object.get("cus_UsedInvLimit") == null || object.get("cus_UsedInvLimit").isJsonNull() ? "" : object.get("cus_UsedInvLimit").getAsString());
                    values.put(USEDORDERCREDITAMT, object.get("cus_UsedOrdLimit") == null || object.get("cus_UsedOrdLimit").isJsonNull() ? "" : object.get("cus_UsedOrdLimit").getAsString());
                    values.put(CUSTCATEGORYTYPE, object.get("CustCategoryType") == null || object.get("CustCategoryType").isJsonNull() ? "" : object.get("CustCategoryType").getAsString());
                    values.put(ISADVPAYMENT, object.get("IsAdvPayment") == null || object.get("IsAdvPayment").isJsonNull() ? "" : object.get("IsAdvPayment").getAsString());
                    values.put(RCS_MERCHFEATURES, object.get("rcs_MerchFeatures") == null || object.get("rcs_MerchFeatures").isJsonNull() ? "" : object.get("rcs_MerchFeatures").getAsString());
                    values.put(RCS_ISSALESJOB, object.get("rcs_IsSalesJob") == null || object.get("rcs_IsSalesJob").isJsonNull() ? "" : object.get("rcs_IsSalesJob").getAsString());
                    values.put(RCS_PAYMENTMODES, object.get("rcs_PaymentModes") == null || object.get("rcs_PaymentModes").isJsonNull() ? "" : object.get("rcs_PaymentModes").getAsString());
                    values.put(ENABLE_ORDER_SIGN, object.get("EnableOrderSign") == null || object.get("EnableOrderSign").isJsonNull() ? "" : object.get("EnableOrderSign").getAsString());
                    values.put(ENABLE_SALES_SIGN, object.get("EnableSalesSign") == null || object.get("EnableSalesSign").isJsonNull() ? "" : object.get("EnableSalesSign").getAsString());
                    values.put(INVOICE_MODE, object.get("InvoiceMode") == null || object.get("InvoiceMode").isJsonNull() ? "" : object.get("InvoiceMode").getAsString());
                    values.put(GROUP_CODE, object.get("GroupCode") == null || object.get("GroupCode").isJsonNull() ? "" : object.get("GroupCode").getAsString());
                    values.put(GROUP_NAME, object.get("GroupName") == null || object.get("GroupName").isJsonNull() ? "" : object.get("GroupName").getAsString());
                    values.put(ALTERNATE_GROUP_CODE, object.get("AlternateGroupCode") == null || object.get("AlternateGroupCode").isJsonNull() ? "" : object.get("AlternateGroupCode").getAsString());
                    values.put(IS_ALT_INV_REQ, object.get("IsAltInvReq") == null || object.get("IsAltInvReq").isJsonNull() ? "" : object.get("IsAltInvReq").getAsString());
                    values.put(RCS_IS_PRICE_CHANGE, object.get("rcs_IsPriceChange") == null || object.get("rcs_IsPriceChange").isJsonNull() ? "" : object.get("rcs_IsPriceChange").getAsString());
                    values.put(RCS_FGSEPERATE, object.get("rcs_FGSeperate") == null || object.get("rcs_FGSeperate").isJsonNull() ? "" : object.get("rcs_FGSeperate").getAsString());
                    values.put(GR_SETTINGS, object.get("GR_Settings") == null || object.get("GR_Settings").isJsonNull() ? "" : object.get("GR_Settings").getAsString());
                    values.put(BR_SETTINGS, object.get("BR_Settings") == null || object.get("BR_Settings").isJsonNull() ? "" : object.get("BR_Settings").getAsString());
                    values.put(IS_FS, object.get("IsFS") == null || object.get("IsFS").isJsonNull() ? "" : object.get("IsFS").getAsString());
                    values.put(RCS_FS_FEATURES, object.get("rcs_FSFeatures") == null || object.get("rcs_FSFeatures").isJsonNull() ? "" : object.get("rcs_FSFeatures").getAsString());
                    values.put(NEGATIVEINVOICEAMT, object.get("NegativeInvoiceAmt") == null || object.get("NegativeInvoiceAmt").isJsonNull() ? "" : object.get("NegativeInvoiceAmt").getAsString());
                    values.put(ENABLEINSIGHT, object.get("EnableInsight") == null || object.get("EnableInsight").isJsonNull() ? "" : object.get("EnableInsight").getAsString());
                    values.put(RCS_CUSPROFILESETTINGS, object.get("rcs_CusProfileSettings") == null || object.get("rcs_CusProfileSettings").isJsonNull() ? "" : object.get("rcs_CusProfileSettings").getAsString());
                    values.put(AR_MANUAL, object.get("ArManualAllocation") == null || object.get("ArManualAllocation").isJsonNull() ? "" : object.get("ArManualAllocation").getAsString());
                    values.put(MIN_INVOICE_VALUE, object.get("rcs_MinInvoiceValue") == null || object.get("rcs_MinInvoiceValue").isJsonNull() ? "" : object.get("rcs_MinInvoiceValue").getAsString());
                    values.put(RCS_NO_MUST_SELL_ITM, object.get("rcs_No_Must_Sell_Itm") == null || object.get("rcs_No_Must_Sell_Itm").isJsonNull() ? "" : object.get("rcs_No_Must_Sell_Itm").getAsString());
                    values.put(ENABLE_INVOICE_APPROVAL, object.get("EnableInvoiceApproval") == null || object.get("EnableInvoiceApproval").isJsonNull() ? "" : object.get("EnableInvoiceApproval").getAsString());
                    values.put(RCS_GRACE_AMOUNT, object.get("rcs_GraceAmount") == null || object.get("rcs_GraceAmount").isJsonNull() ? "" : object.get("rcs_GraceAmount").getAsString());
                    values.put(RCS_GRACE_PERIOD, object.get("rcs_GracePeriod") == null || object.get("rcs_GracePeriod").isJsonNull() ? "" : object.get("rcs_GracePeriod").getAsString());
                    values.put(RCS_ENABLE_PD_APPROVAL, object.get("rcs_EnablePD") == null || object.get("rcs_EnablePD").isJsonNull() ? "" : object.get("rcs_EnablePD").getAsString());
                    //  values.put(RCS_ENABLE_PRICE_CHANGE_APPROVAL, object.get("rcs_EnablePriceChange") == null || object.get("rcs_EnablePriceChange").isJsonNull() ? "" : object.get("rcs_EnablePriceChange").getAsString());
                    values.put(RCS_ENABLE_PRICE_CHANGE, object.get("rcs_EnablePriceChange") == null || object.get("rcs_EnablePriceChange").isJsonNull() ? "" : object.get("rcs_EnablePriceChange").getAsString());
                    values.put(RCS_ENABLE_ORD_PRICE_CHANGE, object.get("rcs_EnableOrdPriceChange") == null || object.get("rcs_EnableOrdPriceChange").isJsonNull() ? "" : object.get("rcs_EnableOrdPriceChange").getAsString());
                    values.put(RCS_ENABLE_DEL_PRICE_CHANGE, object.get("rcs_EnableDelPriceChange") == null || object.get("rcs_EnableDelPriceChange").isJsonNull() ? "" : object.get("rcs_EnableDelPriceChange").getAsString());
                    values.put(ORDER_MIN_VALUE, object.get("OrderMinValue") == null || object.get("OrderMinValue").isJsonNull() ? "" : object.get("OrderMinValue").getAsString());
                    values.put(ENABLE_CUS_DOC_EXPIRY_ALERT, object.get("EnableCusDocExpiryAlert") == null || object.get("EnableCusDocExpiryAlert").isJsonNull() ? "" : object.get("EnableCusDocExpiryAlert").getAsString());
                    values.put(ISACTIVITYMANAGEMENT, object.get("IsActivityManagement") == null || object.get("IsActivityManagement").isJsonNull() ? "" : object.get("IsActivityManagement").getAsString());
                    values.put(ISCUSTOMERSERVICE, object.get("IsCustomerService") == null || object.get("IsCustomerService").isJsonNull() ? "" : object.get("IsCustomerService").getAsString());
                    values.put(ALERT_DAYS, object.get("AlertDays") == null || object.get("AlertDays").isJsonNull() ? "" : object.get("AlertDays").getAsString());
                    values.put(INV_HC_RCPT_IMG_MAND, object.get("INV_HCRcpt_img_Mand") == null || object.get("INV_HCRcpt_img_Mand").isJsonNull() ? "" : object.get("INV_HCRcpt_img_Mand").getAsString());
                    values.put(INV_POS_RCPT_IMG_MAND, object.get("INV_POSRcpt_img_Mand") == null || object.get("INV_POSRcpt_img_Mand").isJsonNull() ? "" : object.get("INV_POSRcpt_img_Mand").getAsString());
                    values.put(INV_OP_RCPT_IMG_MAND, object.get("INV_OPRcpt_img_Mand") == null || object.get("INV_OPRcpt_img_Mand").isJsonNull() ? "" : object.get("INV_OPRcpt_img_Mand").getAsString());
                    values.put(AR_HC_RCPT_IMG_MAND, object.get("AR_HCRcpt_img_Mand") == null || object.get("AR_HCRcpt_img_Mand").isJsonNull() ? "" : object.get("AR_HCRcpt_img_Mand").getAsString());
                    values.put(AR_POS_RCPT_IMG_MAND, object.get("AR_POScpt_img_Mand") == null || object.get("AR_POScpt_img_Mand").isJsonNull() ? "" : object.get("AR_POScpt_img_Mand").getAsString());
                    values.put(AR_OP_RCPT_IMG_MAND, object.get("AR_OPRcpt_img_Mand") == null || object.get("AR_OPRcpt_img_Mand").isJsonNull() ? "" : object.get("AR_OPRcpt_img_Mand").getAsString());
                    values.put(AR_CH_RCPT_IMG_MAND, object.get("AR_CHRcpt_img_Mand") == null || object.get("AR_CHRcpt_img_Mand").isJsonNull() ? "" : object.get("AR_CHRcpt_img_Mand").getAsString());
                    values.put(CUS_SERVICE_SEQ, object.get("cus_ServiceSeq") == null || object.get("cus_ServiceSeq").isJsonNull() ? "" : object.get("cus_ServiceSeq").getAsString());
                    values.put(ENABLE_QUOTATION, object.get("EnableQuotation") == null || object.get("EnableQuotation").isJsonNull() ? "" : object.get("EnableQuotation").getAsString());
                    values.put(CSH_TRN, object.get("csh_TRN") == null || object.get("csh_TRN").isJsonNull() ? "" : object.get("csh_TRN").getAsString());
                    values.put(ENABLE_SUGGESTED_ORDER, object.get("EnableSuggestedOrd") == null || object.get("EnableSuggestedOrd").isJsonNull() ? "" : object.get("EnableSuggestedOrd").getAsString());
                    values.put(ENABLE_SUGGESTED_SALES, object.get("EnableForecastSales") == null || object.get("EnableForecastSales").isJsonNull() ? "" : object.get("EnableForecastSales").getAsString());
                    values.put(RCS_ENABLE_ORDER, object.get("rcs_EnableRecentOrder") == null || object.get("rcs_EnableRecentOrder").isJsonNull() ? "" : object.get("rcs_EnableRecentOrder").getAsString());
                    values.put(RCS_ENABLE_SALES, object.get("rcs_EnableRecentSales") == null || object.get("rcs_EnableRecentSales").isJsonNull() ? "" : object.get("rcs_EnableRecentSales").getAsString());
                    values.put(RCS_VOIDENABLEINSIGHTCUSTOMER, object.get("rcs_VoidEnableInsightCustomer") == null || object.get("rcs_VoidEnableInsightCustomer").isJsonNull() ? "" : object.get("rcs_VoidEnableInsightCustomer").getAsString());
                    values.put(EXIT_STATUS, "N");
                    values.put(STATUS, "Active");
                    values.put(RCS_ENFORCE_SCHEDULE_CUSTOMER, "Y");
                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
                    values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
                    values.put(RCS_IS_COUPON, object.get("rcs_IsCoupon") == null || object.get("rcs_IsCoupon").isJsonNull() ? "" : object.get("rcs_IsCoupon").getAsString());
                    values.put(IS_MUST_SELL_APPROVAL, object.get("rcs_IsMustSellApproval") == null || object.get("rcs_IsMustSellApproval").isJsonNull() ? "" : object.get("rcs_IsMustSellApproval").getAsString());
                    values.put(RCS_CUS_INSIGHT, object.get("rcs_InsightCustomerSettings") == null || object.get("rcs_InsightCustomerSettings").isJsonNull() ? "" : object.get("rcs_InsightCustomerSettings").getAsString());
                    values.put(RCS_IS_ATTACHAR, object.get("IsAttachmentsAR") == null || object.get("IsAttachmentsAR").isJsonNull() ? "" : object.get("IsAttachmentsAR").getAsString());
                    values.put(RCS_IS_ATTACHORDER, object.get("IsAttachmentsOrder") == null || object.get("IsAttachmentsOrder").isJsonNull() ? "" : object.get("IsAttachmentsOrder").getAsString());
                    values.put(RCS_IS_ATTACHINVOICE, object.get("IsAttachmentsInvoice") == null || object.get("IsAttachmentsInvoice").isJsonNull() ? "" : object.get("IsAttachmentsInvoice").getAsString());
                    values.put(RCS_AR_PAYMODES, object.get("rcs_ArPaymodes") == null || object.get("rcs_ArPaymodes").isJsonNull() ? "" : object.get("rcs_ArPaymodes").getAsString());
                    values.put(RCS_ENABLEFREESAMPLEORDER, object.get("rcs_EnableFreeSampleOrder") == null || object.get("rcs_EnableFreeSampleOrder").isJsonNull() ? "N" : object.get("rcs_EnableFreeSampleOrder").getAsString());
                    values.put(RCS_ENFORECE_BUY_BACK_FREE, object.get("rcs_EnforceBuyBackFree") == null || object.get("rcs_EnforceBuyBackFree").isJsonNull() ? "N" : object.get("rcs_EnforceBuyBackFree").getAsString());
                    values.put(RCS_COUPON_PAYMODE, object.get("rcs_CouponPayMode") == null || object.get("rcs_CouponPayMode").isJsonNull() ? "N" : object.get("rcs_CouponPayMode").getAsString());
                    values.put(RCS_CURRENT_SECURITY_AMOUNT, object.get("rcs_CurrentSecurityDeposit") == null || object.get("rcs_CurrentSecurityDeposit").isJsonNull() ? "N" : object.get("rcs_CurrentSecurityDeposit").getAsString());
                    values.put(RCS_ENABLEFREESAMPLEORDERAPPROVAL, object.get("rcs_EnableFreeSampleOrderApproval") == null || object.get("rcs_EnableFreeSampleOrderApproval").isJsonNull() ? "N" : object.get("rcs_EnableFreeSampleOrderApproval").getAsString());
                    values.put(ENABLEINSTANTDELIVERY, object.get("EnableInstantDelivery") == null || object.get("EnableInstantDelivery").isJsonNull() ? "N" : object.get("EnableInstantDelivery").getAsString());
                    values.put(ENABLELPONUMBER, object.get("EnableLPONumber") == null || object.get("EnableLPONumber").isJsonNull() ? "N" : object.get("EnableLPONumber").getAsString());
                    values.put(LPONUMBERMAND, object.get("LPONumberMand") == null || object.get("LPONumberMand").isJsonNull() ? "N" : object.get("LPONumberMand").getAsString());
                    values.put(RCS_OPTION_FOR_FULL_DELIVERY, object.get("rcs_OptionForFullDelivery") == null || object.get("rcs_OptionForFullDelivery").isJsonNull() ? "N" : object.get("rcs_OptionForFullDelivery").getAsString());
                    values.put(RCS_RESTRICTEDRTNSINGLEITEMINVOICE, object.get("rcs_RestrictedRtnSingleItemInvoice") == null || object.get("rcs_RestrictedRtnSingleItemInvoice").isJsonNull() ? "N" : object.get("rcs_RestrictedRtnSingleItemInvoice").getAsString());
                    values.put(ENABLE_RETURN_REQUEST_BATCH, object.get("rcs_EnableReturnRequestBatch") == null || object.get("rcs_EnableReturnRequestBatch").isJsonNull() ? "N" : object.get("rcs_EnableReturnRequestBatch").getAsString());
                    values.put(ENABLE_CASH_DEPOSIT, object.get("rcs_EnableCashDeposit") == null || object.get("rcs_EnableCashDeposit").isJsonNull() ? "N" : object.get("rcs_EnableCashDeposit").getAsString());
                    values.put(RCS_SECURITYDEPOSITAPPROVAL, object.get("rcs_SecurityDepositApproval") == null || object.get("rcs_SecurityDepositApproval").isJsonNull() ? "N" : object.get("rcs_SecurityDepositApproval").getAsString());
                    values.put(RCS_MINSALEVALUE, object.get("rcs_MinSalesValue") == null || object.get("rcs_MinSalesValue").isJsonNull() ? "N" : object.get("rcs_MinSalesValue").getAsString());
                    values.put(RCS_ENABLERDCINVCOUNTHCAR, object.get("rcs_EnableRdcInvcountHCAR") == null || object.get("rcs_EnableRdcInvcountHCAR").isJsonNull() ? "N" : object.get("rcs_EnableRdcInvcountHCAR").getAsString());
                    values.put(CUS_CURRENCY_CODE, object.get("cus_CurrencyCode") == null || object.get("cus_CurrencyCode").isJsonNull() ? "N" : object.get("cus_CurrencyCode").getAsString());
                    values.put(IS_DELIVERY, object.get("IsDelivery") == null || object.get("IsDelivery").isJsonNull() ? "N" : object.get("IsDelivery").getAsString());
                    values.put(IS_RETURN, object.get("IsReturn") == null || object.get("IsReturn").isJsonNull() ? "N" : object.get("IsReturn").getAsString());
                    values.put(RCS_ENABLEMULTIPLECURRENCYAR, object.get("rcs_EnableMultipleCurrencyAR") == null || object.get("rcs_EnableMultipleCurrencyAR").isJsonNull() ? "N" : object.get("rcs_EnableMultipleCurrencyAR").getAsString());
                    values.put(RCS_ENABLEMULTIPLECURRENCYSL, object.get("rcs_EnableMultipleCurrencySL") == null || object.get("rcs_EnableMultipleCurrencySL").isJsonNull() ? "N" : object.get("rcs_EnableMultipleCurrencySL").getAsString());
                    values.put(CSH_DUEDATESETTINGS, object.get("csh_DueDateSettings") == null || object.get("csh_DueDateSettings").isJsonNull() ? "INV" : object.get("csh_DueDateSettings").getAsString());
                    values.put(RCS_ENABLEASSET, object.get("rcs_EnableAsset") == null || object.get("rcs_EnableAsset").isJsonNull() ? "" : object.get("rcs_EnableAsset").getAsString());
                    values.put(RCS_ASSETFEATURES, object.get("rcs_AssetFeatures") == null || object.get("rcs_AssetFeatures").isJsonNull() ? "" : object.get("rcs_AssetFeatures").getAsString());
                    values.put(RCS_ENABLE_RET_REQ_PRICE_CHANGE, object.get("rcs_EnableRetPriceChange") == null || object.get("rcs_EnableRetPriceChange").isJsonNull() ? "" : object.get("rcs_EnableRetPriceChange").getAsString());
                    values.put(RCS_ENABLE_RET_REQ_PRICE_CHANGE_APPROVAL, object.get("rcs_EnableRetPriceChangeApproval") == null || object.get("rcs_EnableRetPriceChangeApproval").isJsonNull() ? "" : object.get("rcs_EnableRetPriceChangeApproval").getAsString());
                    values.put(RCS_AVAILABLE_CREDIT_LIMIT_PERCENTAGE, object.get("rcs_AvailableCreditLimitPercentage") == null || object.get("rcs_AvailableCreditLimitPercentage").isJsonNull() ? "" : object.get("rcs_AvailableCreditLimitPercentage").getAsString());
                    values.put(RCS_SALES_INVOICE_OPTION, object.get("rcs_SalesInvoiceOptions") == null || object.get("rcs_SalesInvoiceOptions").isJsonNull() ? "" : object.get("rcs_SalesInvoiceOptions").getAsString());
                    values.put(RCS_IS_EMPTYBOTTLE, object.get("rcs_IsEmptyBottle") == null || object.get("rcs_IsEmptyBottle").isJsonNull() ? "N" : object.get("rcs_IsEmptyBottle").getAsString());
                    values.put(RCS_AUTOALLCTNCOUPONREDEEM, object.get("rcs_AutoAllctnCouponRedeem") == null || object.get("rcs_AutoAllctnCouponRedeem").isJsonNull() ? "N" : object.get("rcs_AutoAllctnCouponRedeem").getAsString());
                    values.put(RCS_DOCUPLOAD, object.get("rcs_DocUpload") == null || object.get("rcs_DocUpload").isJsonNull() ? "N" : object.get("rcs_DocUpload").getAsString());
                    values.put(RCS_CHEQUEINVOICECOUNT, object.get("rcs_ChequeInvoiceCount") == null || object.get("rcs_ChequeInvoiceCount").isJsonNull() ? "0" : object.get("rcs_ChequeInvoiceCount").getAsString());
                    values.put(RCS_CUSINSIDEMANUALDOWLOAD, object.get("rcs_CusInsideManualDownLoad") == null || object.get("rcs_CusInsideManualDownLoad").isJsonNull() ? "N" : object.get("rcs_CusInsideManualDownLoad").getAsString());
                    values.put(RCS_ENABLEEXPNOTIFICATION, object.get("rcs_EnableExpNotification") == null || object.get("rcs_EnableExpNotification").isJsonNull() ? "N" : object.get("rcs_EnableExpNotification").getAsString());
                    values.put(RCS_ENABLECUSDISCOUNTLEFTOVER, object.get("rcs_EnableCusDiscountLeftover") == null || object.get("rcs_EnableCusDiscountLeftover").isJsonNull() ? "N" : object.get("rcs_EnableCusDiscountLeftover").getAsString());
                    values.put(RCS_ORDERREQUEST, object.get("rcs_OrderRequest") == null || object.get("rcs_OrderRequest").isJsonNull() ? "N" : object.get("rcs_OrderRequest").getAsString());
                    values.put(RCS_ENABLE_FREQUENTLY_BOUGHTITEMS, object.get("rcs_EnableFrequentlyBoughtItems") == null || object.get("rcs_EnableFrequentlyBoughtItems").isJsonNull() ? "N" : object.get("rcs_EnableFrequentlyBoughtItems").getAsString());
                    values.put(RCS_CUS_DET_SETTINGS, object.get("rcs_CusDetSettings") == null || object.get("rcs_CusDetSettings").isJsonNull() ? "N" : object.get("rcs_CusDetSettings").getAsString());
                    values.put(CSH_ID, object.get("csh_ID") == null || object.get("csh_ID").isJsonNull() ? "0" : object.get("csh_ID").getAsString());
                    values.put(RCS_ENABLE_OFFLINE_ACTIONS, object.get("rcs_EnableOfflineActions") == null || object.get("rcs_EnableOfflineActions").isJsonNull() ? "N" : object.get("rcs_EnableOfflineActions").getAsString());
                    values.put(ASSET_FLAG, "N");
                    values.put(RCS_DELNOTEINVOICETYPE, object.get("rcs_DelNoteInvoiceType") == null || object.get("rcs_DelNoteInvoiceType").isJsonNull() ? "" : object.get("rcs_DelNoteInvoiceType").getAsString());
                    values.put(RCS_ENABLE_OFFLINE_FG_QTY, object.get("rcs_EnableOfflineFGQty") == null || object.get("rcs_EnableOfflineFGQty").isJsonNull() ? "" : object.get("rcs_EnableOfflineFGQty").getAsString());
                    values.put(RCS_OFFLINE_FG_QTY, object.get("rcs_OfflineFGQty") == null || object.get("rcs_OfflineFGQty").isJsonNull() ? "" : object.get("rcs_OfflineFGQty").getAsString());
                    values.put(RCS_ENABLE_CANCEL_APPROVAL, object.get("rcs_EnableCancelApproval") == null || object.get("rcs_EnableCancelApproval").isJsonNull() ? "" : object.get("rcs_EnableCancelApproval").getAsString());
                    values.put(RCS_ALLOW_PARTIAL_FREE_QTY_DELIVERY, object.get("rcs_AllowPartialFreeQtyDelivery") == null || object.get("rcs_AllowPartialFreeQtyDelivery").isJsonNull() ? "" : object.get("rcs_AllowPartialFreeQtyDelivery").getAsString());

                    int updatedCount = db.update(TABLE_CUSTOMER, values, "customer_id = " + object.get("cus_ID")  + "", null);

                    if(updatedCount <= 0){
                        values.put(TRANSACTION_COUNT, "0");
                        db.insert(TABLE_CUSTOMER, null, values);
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
//public static void insertData(String json) {
//    int counter = 0;
//    Gson gson = new Gson();
//    JsonReader reader = new JsonReader(new StringReader(json));
//    final SQLiteDatabase db = open();
//    db.beginTransaction();
//    try {
//        reader.beginArray();
//        while (reader.hasNext()) {
//            JsonToken token = reader.peek();
//            if (token == JsonToken.BEGIN_OBJECT) {
//                JsonObject object = gson.fromJson(reader, JsonObject.class);
//                ContentValues values = new ContentValues();
//
//                values.put(CUSTOMER_ID, getStringSafe(object, "cus_ID"));
//                values.put(CUSTOMER_NAME, getStringSafe(object, "cus_Name"));
//                values.put(CUSTOMER_CODE, getStringSafe(object, "cus_Code"));
//                values.put(CUSTOMER_EMAIL, getStringSafe(object, "cus_Email"));
//                values.put(CUSTOMER_PHONE, getStringSafe(object, "cus_Phone"));
//                values.put(CUSTOMER_ADDRESS, getStringSafe(object, "cus_Address"));
//                values.put(CUSTOMER_GEOCODE, getStringSafe(object, "cus_GeoCode"));
//                values.put(CUSTOMER_TOTAL_CREDIT_LIMIT, getStringSafe(object, "rcs_TotalCreditLimit"));
//                values.put(CUSTOMER_USED_CREDIT_LIMIT, getStringSafe(object, "rcs_UsedCreditLimit"));
//                values.put(ROUTE_CUSTOMER, getStringSafe(object, "RouteCustomer"));
//                values.put(ISINVOICING, getStringSafe(object, "IsInvoicing"));
//                values.put(RCS_ROT_ID, getStringSafe(object, "rcs_rot_ID"));
//                values.put(RCS_ISVAT, getStringSafe(object, "rcs_IsVAT"));
//                values.put(ISAR, getStringSafe(object, "IsAR"));
//                values.put(ISSALESORDER, getStringSafe(object, "IsSalesOrder"));
//                values.put(ISMERCHANDISING, getStringSafe(object, "IsMerchandising"));
//                values.put(ISINVOICINGSALES, getStringSafe(object, "IsInvoicing_Sales"));
//                values.put(ISINVOICING_GR, getStringSafe(object, "IsInvoicing_GR"));
//                values.put(ISINVOICING_BR, getStringSafe(object, "IsInvoicing_BR"));
//                values.put(ISINVOICING_FG, getStringSafe(object, "IsInvoicing_FG"));
//                values.put(RCS_VOIDENABLE, getStringSafe(object, "rcs_VoidEnable"));
//                values.put(RCS_EDITENABLE, getStringSafe(object, "rcs_EditEnable"));
//                values.put(RCS_STOCKENABLE, getStringSafe(object, "rcs_StockEnable"));
//                values.put(RCS_PAYMENTTERMS, getStringSafe(object, "rcs_PaymentTerms"));
//                values.put(RCS_SIGNATURE, getStringSafe(object, "rcs_Signature"));
//                values.put(RCS_ROUNDAMOUNT, getStringSafe(object, "rcs_RoundAmount"));
//                values.put(RCS_ISINVOICEDRAFT, getStringSafe(object, "rcs_IsInvoiceDraft"));
//                values.put(RCS_ISPRINTOUT, getStringSafe(object, "rcs_IsPrintOut"));
//                values.put(CUSTOMER_TYPE, getStringSafe(object, "rcs_cusType"));
//                values.put(CUSTOMER_AVAILABLE_CREDIT_LIMIT, getStringSafe(object, "rcs_AvailableCreditLimit"));
//                values.put(CUSTOMER_CREDIT_DAYS, getStringSafe(object, "rcs_CreditDays"));
//                values.put(CUSTOMER_SHORT_NAME, getStringSafe(object, "cus_ShortName"));
//                values.put(RCS_ISSIGNATURE_INVOICE, getStringSafe(object, "rcs_IsSignatureInvoice"));
//                values.put(RCS_ISREMARK_INVOICE, getStringSafe(object, "rcs_IsRemarkInvoice"));
//                values.put(RCS_ISSIGNATURE_AR, getStringSafe(object, "rcs_IsSignatureAR"));
//                values.put(RCS_ISREMARK_AR, getStringSafe(object, "rcs_IsRemarkAR"));
//                values.put(RCS_ISREMARK_ORDERREQ, getStringSafe(object, "rcs_IsRemarkOrderReq"));
//                values.put(IS_SCHEDULED, getStringSafe(object, "isScheduled"));
//                values.put(CBR_PATH,  getStringSafe(object,"cbr_Path"));
//                values.put(CUS_TYPE, getStringSafe(object,"cus_Type"));
//                values.put(CUS_AREA, getStringSafe(object,"cus_Area"));
//                values.put(CUS_RECAPTURE_GEO, getStringSafe(object,"cus_RecaptureGeo"));
//                values.put(RCS_SELECTION_TYPE, getStringSafe(object,"rcs_SelectionType"));
//                values.put(RCS_HOLD, getStringSafe(object,"rcs_IsHold"));
//                values.put(RCS_FENCING_RADIUS, getStringSafe(object,"rcs_FencingRadius"));
//                values.put(RCS_ISORDERPROMO, getStringSafe(object,"rcs_IsOrderPromo"));
//                values.put(VISIT_SEQ_NO, getStringSafe(object,"visit_seqNo"));
//                values.put(RCS_NOOFINVOICE, getStringSafe(object,"rcs_NoOfInvoice"));
//                values.put(CUS_HOLD, getStringSafe(object,"cus_hold"));
//                values.put(RCS_ON_CALL_FEATURES, getStringSafe(object,"rcs_OnCallFeatures"));
//                values.put(CUS_NAME_ARABIC, getStringSafe(object,"cus_NameArabic"));
//                values.put(CUS_ADDRESS_ARABIC, getStringSafe(object,"cus_AddressArabic"));
//                values.put(CUS_SHORT_NAME_ARABIC, getStringSafe(object,"cus_ShortNameArabic"));
//                values.put(CUS_ENFORCE_CUSTSELECTION, getStringSafe(object,"cus_EnforceCustSelection"));
//                values.put(CUS_ENFORCE_VOID, getStringSafe(object,"cus_EnforceVoid"));
//                values.put(CUS_TYPE_ARABIC, getStringSafe(object,"cus_TypeArabic"));
//                values.put(CUS_AREA_ARABIC, getStringSafe(object,"cus_AreaArabic"));
//                values.put(FG_EXEMPTION, getStringSafe(object,"FGExemption"));
//                values.put(CASH_PAY_ENABLE, getStringSafe(object,"CashPayEnable"));
//                values.put(ENABLE_SUGGEST_ORD, getStringSafe(object,"EnableSuggestedOrd"));
//                values.put(ENABLE_SUGGEST_LOAD_REQ, getStringSafe(object,"EnableSuggestedLODReq"));
//                values.put(MANDATORY, getStringSafe(object,"Mandatory"));
//                values.put(USEDSALESCREDITAMT, getStringSafe(object,"cus_UsedInvLimit"));
//                values.put(USEDORDERCREDITAMT, getStringSafe(object,"cus_UsedOrdLimit"));
//                values.put(CUSTCATEGORYTYPE, getStringSafe(object,"CustCategoryType"));
//                values.put(ISADVPAYMENT, getStringSafe(object,"IsAdvPayment"));
//                values.put(RCS_MERCHFEATURES, getStringSafe(object,"rcs_MerchFeatures"));
//                values.put(RCS_ISSALESJOB, getStringSafe(object,"rcs_IsSalesJob"));
//                values.put(RCS_PAYMENTMODES, getStringSafe(object,"rcs_PaymentModes"));
//                values.put(ENABLE_ORDER_SIGN, getStringSafe(object,"EnableOrderSign"));
//                values.put(ENABLE_SALES_SIGN, getStringSafe(object,"EnableSalesSign"));
//                values.put(INVOICE_MODE, getStringSafe(object,"InvoiceMode"));
//                values.put(GROUP_CODE, getStringSafe(object,"GroupCode"));
//                values.put(GROUP_NAME, getStringSafe(object,"GroupName"));
//                values.put(ALTERNATE_GROUP_CODE, getStringSafe(object,"AlternateGroupCode"));
//                values.put(IS_ALT_INV_REQ, getStringSafe(object,"IsAltInvReq"));
//                values.put(RCS_IS_PRICE_CHANGE, getStringSafe(object,"rcs_IsPriceChange"));
//                values.put(RCS_FGSEPERATE, getStringSafe(object,"rcs_FGSeperate"));
//                values.put(GR_SETTINGS, getStringSafe(object,"GR_Settings"));
//                values.put(BR_SETTINGS, getStringSafe(object,"BR_Settings"));
//                values.put(IS_FS, getStringSafe(object,"IsFS"));
//                values.put(RCS_FS_FEATURES, getStringSafe(object,"rcs_FSFeatures"));
//                values.put(NEGATIVEINVOICEAMT, getStringSafe(object,"NegativeInvoiceAmt"));
//                values.put(ENABLEINSIGHT, getStringSafe(object,"EnableInsight"));
//                values.put(RCS_CUSPROFILESETTINGS, getStringSafe(object,"rcs_CusProfileSettings"));
//                values.put(AR_MANUAL, getStringSafe(object,"ArManualAllocation"));
//                values.put(MIN_INVOICE_VALUE, getStringSafe(object,"rcs_MinInvoiceValue"));
//                values.put(RCS_NO_MUST_SELL_ITM, getStringSafe(object,"rcs_No_Must_Sell_Itm"));
//                values.put(ENABLE_INVOICE_APPROVAL, getStringSafe(object,"EnableInvoiceApproval"));
//                values.put(RCS_GRACE_AMOUNT, getStringSafe(object,"rcs_GraceAmount"));
//                values.put(RCS_GRACE_PERIOD, getStringSafe(object,"rcs_GracePeriod"));
//                values.put(RCS_ENABLE_PD_APPROVAL, getStringSafe(object,"rcs_EnablePD"));
//                //  values.put(RCS_ENABLE_PRICE_CHANGE_APPROVAL, object.get("rcs_EnablePriceChange") == null || object.get("rcs_EnablePriceChange").isJsonNull() ? "" : object.get("rcs_EnablePriceChange").getAsString());
//                values.put(RCS_ENABLE_PRICE_CHANGE, getStringSafe(object,"rcs_EnablePriceChange"));
//                values.put(RCS_ENABLE_ORD_PRICE_CHANGE, getStringSafe(object,"rcs_EnableOrdPriceChange"));
//                values.put(RCS_ENABLE_DEL_PRICE_CHANGE, getStringSafe(object,"rcs_EnableDelPriceChange"));
//                values.put(ORDER_MIN_VALUE, getStringSafe(object,"OrderMinValue"));
//                values.put(ENABLE_CUS_DOC_EXPIRY_ALERT, getStringSafe(object,"EnableCusDocExpiryAlert"));
//                values.put(ISACTIVITYMANAGEMENT, getStringSafe(object,"IsActivityManagement"));
//                values.put(ISCUSTOMERSERVICE, getStringSafe(object,"IsCustomerService"));
//                values.put(ALERT_DAYS, getStringSafe(object,"AlertDays"));
//                values.put(INV_HC_RCPT_IMG_MAND, getStringSafe(object,"INV_HCRcpt_img_Mand"));
//                values.put(INV_POS_RCPT_IMG_MAND, getStringSafe(object,"INV_POSRcpt_img_Mand"));
//                values.put(INV_OP_RCPT_IMG_MAND, getStringSafe(object,"INV_OPRcpt_img_Mand"));
//                values.put(AR_HC_RCPT_IMG_MAND, getStringSafe(object,"AR_HCRcpt_img_Mand"));
//                values.put(AR_POS_RCPT_IMG_MAND, getStringSafe(object,"AR_POScpt_img_Mand"));
//                values.put(AR_OP_RCPT_IMG_MAND, getStringSafe(object,"AR_OPRcpt_img_Mand"));
//                values.put(AR_CH_RCPT_IMG_MAND, getStringSafe(object,"AR_CHRcpt_img_Mand"));
//                values.put(CUS_SERVICE_SEQ, getStringSafe(object,"cus_ServiceSeq"));
//                values.put(ENABLE_QUOTATION, getStringSafe(object,"EnableQuotation"));
//                values.put(CSH_TRN, getStringSafe(object,"csh_TRN"));
//                values.put(ENABLE_SUGGESTED_ORDER, getStringSafe(object,"EnableSuggestedOrd"));
//                values.put(ENABLE_SUGGESTED_SALES, getStringSafe(object,"EnableForecastSales"));
//                values.put(RCS_ENABLE_ORDER, getStringSafe(object,"rcs_EnableRecentOrder"));
//                values.put(RCS_ENABLE_SALES, getStringSafe(object,"rcs_EnableRecentSales"));
//                values.put(RCS_VOIDENABLEINSIGHTCUSTOMER, getStringSafe(object,"rcs_VoidEnableInsightCustomer"));
//                values.put(EXIT_STATUS, "N");
//                values.put(RCS_ENFORCE_SCHEDULE_CUSTOMER, "Y");
//                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
//                values.put(CREATED_BY, LoginSharedPref.getUsrId());
//                values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
//                values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
//                values.put(RCS_IS_COUPON, getStringSafe(object,"rcs_IsCoupon"));
//                values.put(IS_MUST_SELL_APPROVAL, getStringSafe(object,"rcs_IsMustSellApproval"));
//                values.put(RCS_CUS_INSIGHT, getStringSafe(object,"rcs_InsightCustomerSettings"));
//                values.put(RCS_IS_ATTACHAR, getStringSafe(object,"IsAttachmentsAR"));
//                values.put(RCS_IS_ATTACHORDER, getStringSafe(object,"IsAttachmentsOrder"));
//                values.put(RCS_IS_ATTACHINVOICE, getStringSafe(object,"IsAttachmentsInvoice"));
//                values.put(RCS_AR_PAYMODES, getStringSafe(object,"rcs_ArPaymodes"));
//                values.put(RCS_ENABLEFREESAMPLEORDER, getStringSafe(object,"rcs_EnableFreeSampleOrder"));
//                values.put(RCS_ENFORECE_BUY_BACK_FREE, getStringSafe(object,"rcs_EnforceBuyBackFree"));
//                values.put(RCS_COUPON_PAYMODE, getStringSafe(object,"rcs_CouponPayMode"));
//                values.put(RCS_CURRENT_SECURITY_AMOUNT, getStringSafe(object,"rcs_CurrentSecurityDeposit"));
//                values.put(RCS_ENABLEFREESAMPLEORDERAPPROVAL, getStringSafe(object,"rcs_EnableFreeSampleOrderApproval"));
//                values.put(ENABLEINSTANTDELIVERY, getStringSafe(object,"EnableInstantDelivery"));
//                values.put(ENABLELPONUMBER, getStringSafe(object,"EnableLPONumber"));
//                values.put(LPONUMBERMAND, getStringSafe(object,"LPONumberMand"));
//                values.put(RCS_OPTION_FOR_FULL_DELIVERY, getStringSafe(object,"rcs_OptionForFullDelivery"));
//                values.put(RCS_RESTRICTEDRTNSINGLEITEMINVOICE, getStringSafe(object,"rcs_RestrictedRtnSingleItemInvoice"));
//                values.put(ENABLE_RETURN_REQUEST_BATCH, getStringSafe(object,"rcs_EnableReturnRequestBatch"));
//                values.put(ENABLE_CASH_DEPOSIT, getStringSafe(object,"rcs_EnableCashDeposit"));
//                values.put(RCS_SECURITYDEPOSITAPPROVAL, getStringSafe(object,"rcs_SecurityDepositApproval"));
//                values.put(RCS_MINSALEVALUE, getStringSafe(object,"rcs_MinSalesValue"));
//                values.put(RCS_ENABLERDCINVCOUNTHCAR, getStringSafe(object,"rcs_EnableRdcInvcountHCAR"));
//                values.put(CUS_CURRENCY_CODE, getStringSafe(object,"cus_CurrencyCode"));
//                values.put(IS_DELIVERY, getStringSafe(object,"IsDelivery"));
//                values.put(IS_RETURN, getStringSafe(object,"IsReturn"));
//                values.put(RCS_ENABLEMULTIPLECURRENCYAR, getStringSafe(object,"rcs_EnableMultipleCurrencyAR"));
//                values.put(RCS_ENABLEMULTIPLECURRENCYSL, getStringSafe(object,"rcs_EnableMultipleCurrencySL"));
//                values.put(CSH_DUEDATESETTINGS, getStringSafe(object,"csh_DueDateSettings"));
//                values.put(RCS_ENABLEASSET, getStringSafe(object,"rcs_EnableAsset"));
//                values.put(RCS_ASSETFEATURES, getStringSafe(object,"rcs_AssetFeatures"));
//                values.put(RCS_ENABLE_RET_REQ_PRICE_CHANGE, getStringSafe(object,"rcs_EnableRetPriceChange"));
//                values.put(RCS_ENABLE_RET_REQ_PRICE_CHANGE_APPROVAL, getStringSafe(object,"rcs_EnableRetPriceChangeApproval"));
//                values.put(RCS_SALES_INVOICE_OPTION, getStringSafe(object,"rcs_SalesInvoiceOptions"));
//                values.put(RCS_IS_EMPTYBOTTLE, getStringSafe(object,"rcs_IsEmptyBottle"));
//                values.put(RCS_AUTOALLCTNCOUPONREDEEM, getStringSafe(object,"rcs_AutoAllctnCouponRedeem"));
//
//                int updatedCount = db.update(TABLE_CUSTOMER, values, "customer_id = " + object.get("cus_ID")  + "", null);
//
//                if(updatedCount <= 0){
//                    values.put(TRANSACTION_COUNT, "0");
//                    db.insert(TABLE_CUSTOMER, null, values);
//                }
//
//            } else {
//                reader.skipValue();
//            }
//
//            if (counter++ % 1000 == 0) {
//                db.setTransactionSuccessful();
//                db.endTransaction();
//                db.beginTransaction();
//            }
//        }
//        reader.endArray();
//        db.setTransactionSuccessful();
//    } catch (IOException e) {
//        e.printStackTrace();
//    } finally {
//        db.endTransaction();
//    }
//    db.close();
//}
private static String makePlaceholders(int len) {
    if (len < 1) {
        throw new RuntimeException("No placeholders");
    } else {
        StringBuilder sb = new StringBuilder(len * 2 - 1);
        sb.append("?");
        for (int i = 1; i < len; i++) {
            sb.append(",?");
        }
        return sb.toString();
    }
}
//public static void insertData(String json) {
//    int counter = 0;
//    Gson gson = new Gson();
//    JsonReader reader = new JsonReader(new StringReader(json));
//    final SQLiteDatabase db = open();
//    String sql = "INSERT OR REPLACE INTO " + TABLE_CUSTOMER + " (" +
//            CUSTOMER_ID+","+CUSTOMER_NAME+","+CUSTOMER_CODE+","+CUSTOMER_EMAIL+","+CUSTOMER_PHONE+","+CUSTOMER_ADDRESS+","+
//            CUSTOMER_GEOCODE+","+CUSTOMER_TOTAL_CREDIT_LIMIT+","+CUSTOMER_USED_CREDIT_LIMIT+","+ROUTE_CUSTOMER+","+
//            ISINVOICING+","+RCS_ROT_ID+","+RCS_ISVAT+","+ISAR+","+ISSALESORDER+","+ISMERCHANDISING+","+ISINVOICINGSALES+","+ISINVOICING_GR+","+
//            ISINVOICING_BR+","+ISINVOICING_FG+","+RCS_VOIDENABLE+","+RCS_EDITENABLE+","+RCS_STOCKENABLE+","+RCS_PAYMENTTERMS+","+RCS_SIGNATURE+","+
//            RCS_ROUNDAMOUNT+","+RCS_ISINVOICEDRAFT+","+RCS_ISPRINTOUT+","+CUSTOMER_TYPE+","+CUSTOMER_AVAILABLE_CREDIT_LIMIT+","+CUSTOMER_CREDIT_DAYS+","+
//            CUSTOMER_SHORT_NAME+","+RCS_ISSIGNATURE_INVOICE+","+RCS_ISREMARK_INVOICE+","+RCS_ISREMARK_INVOICE+","+RCS_ISSIGNATURE_AR+","+RCS_ISREMARK_AR+","+
//            RCS_ISREMARK_ORDERREQ+","+IS_SCHEDULED+","+CBR_PATH+","+CUS_TYPE+","+CUS_AREA+","+CUS_RECAPTURE_GEO+","+RCS_SELECTION_TYPE+","+RCS_HOLD+","+
//            RCS_FENCING_RADIUS+","+RCS_ISORDERPROMO+","+VISIT_SEQ_NO+","+RCS_NOOFINVOICE+","+CUS_HOLD+","+RCS_ON_CALL_FEATURES+","+CUS_NAME_ARABIC+","+
//            CUS_ADDRESS_ARABIC+","+CUS_SHORT_NAME_ARABIC+","+CUS_ENFORCE_CUSTSELECTION+","+CUS_ENFORCE_VOID+","+CUS_TYPE_ARABIC+","+CUS_AREA_ARABIC+","+
//            FG_EXEMPTION+","+CASH_PAY_ENABLE+","+ENABLE_SUGGEST_ORD+","+ENABLE_SUGGEST_LOAD_REQ+","+MANDATORY+","+USEDSALESCREDITAMT+","+USEDORDERCREDITAMT+","+
//            CUSTCATEGORYTYPE+","+ISADVPAYMENT+","+RCS_MERCHFEATURES+","+RCS_ISSALESJOB+","+RCS_PAYMENTMODES+","+ENABLE_ORDER_SIGN+","+ENABLE_SALES_SIGN+","+
//                    INVOICE_MODE+","+GROUP_CODE+","+GROUP_NAME+","+ALTERNATE_GROUP_CODE+","+IS_ALT_INV_REQ+","+RCS_IS_PRICE_CHANGE+","+RCS_FGSEPERATE+","+
//                    GR_SETTINGS+"," + ","+BR_SETTINGS+","+IS_FS+","+RCS_FS_FEATURES+","+NEGATIVEINVOICEAMT+","+ENABLEINSIGHT+","+RCS_CUSPROFILESETTINGS+","+
//                    AR_MANUAL+","+MIN_INVOICE_VALUE+","+RCS_NO_MUST_SELL_ITM+","+ENABLE_INVOICE_APPROVAL+","+RCS_GRACE_AMOUNT+","+RCS_GRACE_PERIOD+","+
//                    RCS_ENABLE_PD_APPROVAL+","+RCS_ENABLE_PRICE_CHANGE+","+RCS_ENABLE_ORD_PRICE_CHANGE+","+RCS_ENABLE_DEL_PRICE_CHANGE+","+ORDER_MIN_VALUE+","+
//            ENABLE_CUS_DOC_EXPIRY_ALERT+","+ISACTIVITYMANAGEMENT+","+ISCUSTOMERSERVICE+","+ALERT_DAYS+","+INV_HC_RCPT_IMG_MAND+","+INV_POS_RCPT_IMG_MAND+","+
//                    INV_OP_RCPT_IMG_MAND+","+AR_HC_RCPT_IMG_MAND+","+AR_POS_RCPT_IMG_MAND+","+AR_OP_RCPT_IMG_MAND+","+AR_CH_RCPT_IMG_MAND+","+CUS_SERVICE_SEQ+","+
//                    ENABLE_QUOTATION+","+CSH_TRN+","+ENABLE_SUGGESTED_ORDER+","+ENABLE_SUGGESTED_SALES+","+RCS_ENABLE_ORDER+","+ENABLE_SUGGESTED_SALES+","+
//                    RCS_ENABLE_ORDER+","+RCS_ENABLE_SALES+","+RCS_VOIDENABLEINSIGHTCUSTOMER+","+EXIT_STATUS+","+RCS_ENFORCE_SCHEDULE_CUSTOMER+","+
//                    CREATED_DATE+","+CREATED_BY+","+MODIFIED_DATE+","+MODIFIED_BY+","+RCS_IS_COUPON+","+IS_MUST_SELL_APPROVAL+","+RCS_CUS_INSIGHT+","+RCS_IS_ATTACHAR+""+
//                    RCS_IS_ATTACHORDER+","+RCS_IS_ATTACHINVOICE+","+RCS_AR_PAYMODES+","+RCS_ENABLEFREESAMPLEORDER+","+RCS_ENFORECE_BUY_BACK_FREE+","+
//                    RCS_COUPON_PAYMODE+","+RCS_CURRENT_SECURITY_AMOUNT+","+RCS_ENABLEFREESAMPLEORDERAPPROVAL+","+ENABLEINSTANTDELIVERY+ENABLELPONUMBER+","+
//                    LPONUMBERMAND+","+RCS_OPTION_FOR_FULL_DELIVERY+","+RCS_RESTRICTEDRTNSINGLEITEMINVOICE+","+ENABLE_RETURN_REQUEST_BATCH+","+
//                    ENABLE_CASH_DEPOSIT+","+RCS_SECURITYDEPOSITAPPROVAL+","+RCS_MINSALEVALUE+","+RCS_ENABLERDCINVCOUNTHCAR+","+CUS_CURRENCY_CODE+","+
//                    IS_DELIVERY+","+IS_RETURN+","+RCS_ENABLEMULTIPLECURRENCYAR+","+RCS_ENABLEMULTIPLECURRENCYSL+","+CSH_DUEDATESETTINGS+","+RCS_ENABLEASSET+","+
//                    RCS_ASSETFEATURES+","+RCS_ENABLE_RET_REQ_PRICE_CHANGE+","+RCS_ENABLE_RET_REQ_PRICE_CHANGE_APPROVAL+","+RCS_SALES_INVOICE_OPTION+","+
//                    RCS_IS_EMPTYBOTTLE+","+RCS_AUTOALLCTNCOUPONREDEEM+
//
//            ") VALUES (" + makePlaceholders(156) + ")";  // 200 placeholders like ?,?,?,...
//
//    SQLiteStatement stmt = db.compileStatement(sql);
//
//    db.beginTransaction();
//    try {
//        reader.beginArray();
//        while (reader.hasNext()) {
//            JsonToken token = reader.peek();
//            if (token == JsonToken.BEGIN_OBJECT) {
//                JsonObject object = gson.fromJson(reader, JsonObject.class);
////                ContentValues values = new ContentValues();
//                stmt.clearBindings();
//                int i = 1;
//
//                stmt.bindString(i++, getStringSafe(object, "cus_ID"));
//                stmt.bindString(i++, getStringSafe(object, "cus_Name"));
//                stmt.bindString(i++, getStringSafe(object, "cus_Code"));
//                stmt.bindString(i++, getStringSafe(object, "cus_Email"));
//                stmt.bindString(i++, getStringSafe(object, "cus_Phone"));
//                stmt.bindString(i++, getStringSafe(object, "cus_Address"));
//                stmt.bindString(i++, getStringSafe(object, "cus_GeoCode"));
//                stmt.bindString(i++, getStringSafe(object, "rcs_TotalCreditLimit"));
//                stmt.bindString(i++, getStringSafe(object, "rcs_UsedCreditLimit"));
//                stmt.bindString(i++, getStringSafe(object, "RouteCustomer"));
//                stmt.bindString(i++, getStringSafe(object, "IsInvoicing"));
//                stmt.bindString(i++, getStringSafe(object, "rcs_rot_ID"));
//                stmt.bindString(i++, getStringSafe(object, "rcs_IsVAT"));
//                stmt.bindString(i++, getStringSafe(object, "IsAR"));
//                stmt.bindString(i++, getStringSafe(object, "IsSalesOrder"));
//                stmt.bindString(i++, getStringSafe(object, "IsMerchandising"));
//                stmt.bindString(i++, getStringSafe(object, "IsInvoicing_Sales"));
//                stmt.bindString(i++, getStringSafe(object, "IsInvoicing_GR"));
//                stmt.bindString(i++, getStringSafe(object, "IsInvoicing_BR"));
//                stmt.bindString(i++, getStringSafe(object, "IsInvoicing_FG"));
//                stmt.bindString(i++, getStringSafe(object, "rcs_VoidEnable"));
//                stmt.bindString(i++, getStringSafe(object, "rcs_EditEnable"));
//                stmt.bindString(i++, getStringSafe(object, "rcs_StockEnable"));
//                stmt.bindString(i++, getStringSafe(object, "rcs_PaymentTerms"));
//                stmt.bindString(i++, getStringSafe(object, "rcs_Signature"));
//                stmt.bindString(i++, getStringSafe(object, "rcs_RoundAmount"));
//                stmt.bindString(i++, getStringSafe(object, "rcs_IsInvoiceDraft"));
//                stmt.bindString(i++, getStringSafe(object, "rcs_IsPrintOut"));
//                stmt.bindString(i++, getStringSafe(object, "rcs_cusType"));
//                stmt.bindString(i++, getStringSafe(object, "rcs_AvailableCreditLimit"));
//                stmt.bindString(i++, getStringSafe(object, "rcs_CreditDays"));
//                stmt.bindString(i++, getStringSafe(object, "cus_ShortName"));
//                stmt.bindString(i++, getStringSafe(object, "rcs_IsSignatureInvoice"));
//                stmt.bindString(i++, getStringSafe(object, "rcs_IsRemarkInvoice"));
//                stmt.bindString(i++, getStringSafe(object, "rcs_IsSignatureAR"));
//                stmt.bindString(i++, getStringSafe(object, "rcs_IsRemarkAR"));
//                stmt.bindString(i++, getStringSafe(object, "rcs_IsRemarkOrderReq"));
//                stmt.bindString(i++, getStringSafe(object, "isScheduled"));
//                stmt.bindString(i++,  getStringSafe(object,"cbr_Path"));
//                stmt.bindString(i++, getStringSafe(object,"cus_Type"));
//                stmt.bindString(i++, getStringSafe(object,"cus_Area"));
//                stmt.bindString(i++, getStringSafe(object,"cus_RecaptureGeo"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_SelectionType"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_IsHold"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_FencingRadius"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_IsOrderPromo"));
//                stmt.bindString(i++, getStringSafe(object,"visit_seqNo"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_NoOfInvoice"));
//                stmt.bindString(i++, getStringSafe(object,"cus_hold"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_OnCallFeatures"));
//                stmt.bindString(i++, getStringSafe(object,"cus_NameArabic"));
//                stmt.bindString(i++, getStringSafe(object,"cus_AddressArabic"));
//                stmt.bindString(i++, getStringSafe(object,"cus_ShortNameArabic"));
//                stmt.bindString(i++, getStringSafe(object,"cus_EnforceCustSelection"));
//                stmt.bindString(i++, getStringSafe(object,"cus_EnforceVoid"));
//                stmt.bindString(i++, getStringSafe(object,"cus_TypeArabic"));
//                stmt.bindString(i++, getStringSafe(object,"cus_AreaArabic"));
//                stmt.bindString(i++, getStringSafe(object,"FGExemption"));
//                stmt.bindString(i++, getStringSafe(object,"CashPayEnable"));
//                stmt.bindString(i++, getStringSafe(object,"EnableSuggestedOrd"));
//                stmt.bindString(i++, getStringSafe(object,"EnableSuggestedLODReq"));
//                stmt.bindString(i++, getStringSafe(object,"Mandatory"));
//                stmt.bindString(i++, getStringSafe(object,"cus_UsedInvLimit"));
//                stmt.bindString(i++, getStringSafe(object,"cus_UsedOrdLimit"));
//                stmt.bindString(i++, getStringSafe(object,"CustCategoryType"));
//                stmt.bindString(i++, getStringSafe(object,"IsAdvPayment"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_MerchFeatures"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_IsSalesJob"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_PaymentModes"));
//                stmt.bindString(i++, getStringSafe(object,"EnableOrderSign"));
//                stmt.bindString(i++, getStringSafe(object,"EnableSalesSign"));
//                stmt.bindString(i++, getStringSafe(object,"InvoiceMode"));
//                stmt.bindString(i++, getStringSafe(object,"GroupCode"));
//                stmt.bindString(i++, getStringSafe(object,"GroupName"));
//                stmt.bindString(i++, getStringSafe(object,"AlternateGroupCode"));
//                stmt.bindString(i++, getStringSafe(object,"IsAltInvReq"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_IsPriceChange"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_FGSeperate"));
//                stmt.bindString(i++, getStringSafe(object,"GR_Settings"));
//                stmt.bindString(i++, getStringSafe(object,"BR_Settings"));
//                stmt.bindString(i++, getStringSafe(object,"IsFS"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_FSFeatures"));
//                stmt.bindString(i++, getStringSafe(object,"NegativeInvoiceAmt"));
//                stmt.bindString(i++, getStringSafe(object,"EnableInsight"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_CusProfileSettings"));
//                stmt.bindString(i++, getStringSafe(object,"ArManualAllocation"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_MinInvoiceValue"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_No_Must_Sell_Itm"));
//                stmt.bindString(i++, getStringSafe(object,"EnableInvoiceApproval"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_GraceAmount"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_GracePeriod"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_EnablePD"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_EnablePriceChange"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_EnableOrdPriceChange"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_EnableDelPriceChange"));
//                stmt.bindString(i++, getStringSafe(object,"OrderMinValue"));
//                stmt.bindString(i++, getStringSafe(object,"EnableCusDocExpiryAlert"));
//                stmt.bindString(i++, getStringSafe(object,"IsActivityManagement"));
//                stmt.bindString(i++, getStringSafe(object,"IsCustomerService"));
//                stmt.bindString(i++, getStringSafe(object,"AlertDays"));
//                stmt.bindString(i++, getStringSafe(object,"INV_HCRcpt_img_Mand"));
//                stmt.bindString(i++, getStringSafe(object,"INV_POSRcpt_img_Mand"));
//                stmt.bindString(i++, getStringSafe(object,"INV_OPRcpt_img_Mand"));
//                stmt.bindString(i++, getStringSafe(object,"AR_HCRcpt_img_Mand"));
//                stmt.bindString(i++, getStringSafe(object,"AR_POScpt_img_Mand"));
//                stmt.bindString(i++, getStringSafe(object,"AR_OPRcpt_img_Mand"));
//                stmt.bindString(i++, getStringSafe(object,"AR_CHRcpt_img_Mand"));
//                stmt.bindString(i++, getStringSafe(object,"cus_ServiceSeq"));
//                stmt.bindString(i++, getStringSafe(object,"EnableQuotation"));
//                stmt.bindString(i++, getStringSafe(object,"csh_TRN"));
//                stmt.bindString(i++, getStringSafe(object,"EnableSuggestedOrd"));
//                stmt.bindString(i++, getStringSafe(object,"EnableForecastSales"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_EnableRecentOrder"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_EnableRecentSales"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_VoidEnableInsightCustomer"));
//                stmt.bindString(i++, "N");
//                stmt.bindString(i++, "Y");
//                stmt.bindString(i++, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
//                stmt.bindString(i++, LoginSharedPref.getUsrId());
//                stmt.bindString(i++, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
//                stmt.bindString(i++, LoginSharedPref.getUsrId());
//                stmt.bindString(i++, getStringSafe(object,"rcs_IsCoupon"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_IsMustSellApproval"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_InsightCustomerSettings"));
//                stmt.bindString(i++, getStringSafe(object,"IsAttachmentsAR"));
//                stmt.bindString(i++, getStringSafe(object,"IsAttachmentsOrder"));
//                stmt.bindString(i++, getStringSafe(object,"IsAttachmentsInvoice"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_ArPaymodes"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_EnableFreeSampleOrder"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_EnforceBuyBackFree"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_CouponPayMode"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_CurrentSecurityDeposit"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_EnableFreeSampleOrderApproval"));
//                stmt.bindString(i++, getStringSafe(object,"EnableInstantDelivery"));
//                stmt.bindString(i++, getStringSafe(object,"EnableLPONumber"));
//                stmt.bindString(i++, getStringSafe(object,"LPONumberMand"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_OptionForFullDelivery"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_RestrictedRtnSingleItemInvoice"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_EnableReturnRequestBatch"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_EnableCashDeposit"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_SecurityDepositApproval"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_MinSalesValue"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_EnableRdcInvcountHCAR"));
//                stmt.bindString(i++, getStringSafe(object,"cus_CurrencyCode"));
//                stmt.bindString(i++, getStringSafe(object,"IsDelivery"));
//                stmt.bindString(i++, getStringSafe(object,"IsReturn"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_EnableMultipleCurrencyAR"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_EnableMultipleCurrencySL"));
//                stmt.bindString(i++, getStringSafe(object,"csh_DueDateSettings"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_EnableAsset"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_AssetFeatures"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_EnableRetPriceChange"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_EnableRetPriceChangeApproval"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_SalesInvoiceOptions"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_IsEmptyBottle"));
//                stmt.bindString(i++, getStringSafe(object,"rcs_AutoAllctnCouponRedeem"));
//
//                stmt.execute();
//
////                int updatedCount = db.update(TABLE_CUSTOMER, values, "customer_id = " + object.get("cus_ID")  + "", null);
////
////                if(updatedCount <= 0){
////                    values.put(TRANSACTION_COUNT, "0");
////                    db.insert(TABLE_CUSTOMER, null, values);
////                }
//
//            } else {
//                reader.skipValue();
//            }
//
//
//                db.setTransactionSuccessful();
//
//
//        }
//        reader.endArray();
//        db.setTransactionSuccessful();
//    } catch (IOException e) {
//        e.printStackTrace();
//    } finally {
//        db.endTransaction();
//    }
//    db.close();
//}
    /* -------------------
       Helper Methods
    ------------------- */
    private static String getStringSafe(JsonObject obj, String key) {
        if (obj.has(key) && !obj.get(key).isJsonNull()) {
            return obj.get(key).getAsString();
        }
        return "";
    }

    private static double getDoubleSafe(JsonObject obj, String key) {
        try {
            if (obj.has(key) && !obj.get(key).isJsonNull()) {
                return Double.parseDouble(obj.get(key).getAsString());
            }
        } catch (Exception ignored) {}
        return 0.0;
    }

    private static int getIntSafe(JsonObject obj, String key) {
        try {
            if (obj.has(key) && !obj.get(key).isJsonNull()) {
                return Integer.parseInt(obj.get(key).getAsString());
            }
        } catch (Exception ignored) {}
        return 0;
    }

    public static void insertAllRouteCustomers(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                int custId = IsCustomerExits(strings[0], db);
                if (custId == 0) {
                    values.put(CUSTOMER_ID, strings[0]);
                    values.put(TRANSACTION_COUNT, "0");
                    values.put(CUSTOMER_NAME, strings[1]);
                    values.put(CUSTOMER_CODE, strings[2]);
                    values.put(CUSTOMER_EMAIL, strings[3]);
                    values.put(CUSTOMER_PHONE, strings[4]);
                    values.put(CUSTOMER_ADDRESS, strings[5]);
                    values.put(CUSTOMER_GEOCODE, strings[6]);
                    values.put(CUSTOMER_TOTAL_CREDIT_LIMIT, strings[7]);
                    values.put(CUSTOMER_USED_CREDIT_LIMIT, strings[8]);
                    values.put(ROUTE_CUSTOMER, strings[9]);
                    values.put(ISINVOICING, strings[10]);
                    values.put(RCS_ROT_ID, strings[11]);
                    values.put(RCS_ISVAT, strings[12]);
                    values.put(ISAR, strings[13]);
                    values.put(ISSALESORDER, strings[14]);
                    values.put(ISMERCHANDISING, strings[15]);
                    values.put(ISINVOICINGSALES, strings[16]);
                    values.put(ISINVOICING_GR, strings[17]);
                    values.put(ISINVOICING_BR,strings[18]);
                    values.put(ISINVOICING_FG,strings[19]);
                    values.put(RCS_VOIDENABLE,strings[20]);
                    values.put(RCS_EDITENABLE,strings[21]);
                    values.put(RCS_STOCKENABLE,strings[22]);
                    values.put(RCS_PAYMENTTERMS, strings[23]);
                    values.put(RCS_SIGNATURE, strings[24]);
                    values.put(RCS_ROUNDAMOUNT, strings[25]);
                    values.put(RCS_ISINVOICEDRAFT, strings[26]);
                    values.put(RCS_ISPRINTOUT, strings[27]);
                    values.put(CUSTOMER_TYPE, strings[28]);
                    values.put(CUSTOMER_AVAILABLE_CREDIT_LIMIT, strings[29]);
                    values.put(CUSTOMER_CREDIT_DAYS, strings[30]);
                    values.put(CUSTOMER_SHORT_NAME, strings[31]);
                    values.put(RCS_ISSIGNATURE_INVOICE, strings[32]);
                    values.put(RCS_ISREMARK_INVOICE, strings[33]);
                    values.put(RCS_ISSIGNATURE_AR, strings[34]);
                    values.put(RCS_ISREMARK_AR, strings[35]);
                    values.put(RCS_ISREMARK_ORDERREQ, strings[36]);
                    values.put(IS_SCHEDULED, strings[37]);
                    values.put(CBR_PATH, strings[38]);
                    values.put(CUS_TYPE, strings[39]);
                    values.put(CUS_AREA, strings[40]);
                    values.put(CUS_RECAPTURE_GEO, strings[41]);
                    values.put(RCS_SELECTION_TYPE, strings[42]);
                    values.put(RCS_HOLD,strings[43]);
                    values.put(RCS_FENCING_RADIUS, strings[44]);
                    values.put(RCS_ISORDERPROMO, strings[45]);
                    values.put(VISIT_SEQ_NO, strings[46]);
                    values.put(RCS_NOOFINVOICE, strings[47]);
                    values.put(CUS_HOLD, strings[48]);
                    values.put(RCS_ON_CALL_FEATURES, strings[49]);
                    values.put(CUS_NAME_ARABIC, strings[50]);
                    values.put(CUS_ADDRESS_ARABIC, strings[51]);
                    values.put(CUS_SHORT_NAME_ARABIC, strings[52]);
                    values.put(CUS_ENFORCE_CUSTSELECTION, strings[53]);
                    values.put(CUS_ENFORCE_VOID, strings[54]);
                    values.put(CUS_TYPE_ARABIC, strings[55]);
                    values.put(CUS_AREA_ARABIC, strings[56]);
                    values.put(FG_EXEMPTION, strings[57]);
                    values.put(CASH_PAY_ENABLE, strings[58]);
                    values.put(ENABLE_SUGGEST_ORD, strings[59]);
                    values.put(ENABLE_SUGGEST_LOAD_REQ, strings[60]);
                    values.put(MANDATORY, strings[61]);
                    values.put(USEDSALESCREDITAMT, strings[62]);
                    values.put(USEDORDERCREDITAMT, strings[63]);
                    values.put(CUSTCATEGORYTYPE, strings[64]);
                    values.put(ISADVPAYMENT, strings[65]);
                    values.put(RCS_MERCHFEATURES, strings[66]);
                    values.put(RCS_ISSALESJOB, strings[67]);
                    values.put(RCS_PAYMENTMODES, strings[68]);
                    values.put(ENABLE_ORDER_SIGN, strings[69]);
                    values.put(ENABLE_SALES_SIGN, strings[70]);
                    values.put(INVOICE_MODE, strings[71]);
                    values.put(GROUP_CODE, strings[72]);
                    values.put(GROUP_NAME, strings[73]);
                    values.put(ALTERNATE_GROUP_CODE, strings[74]);
                    values.put(IS_ALT_INV_REQ, strings[75]);
                    values.put(RCS_IS_PRICE_CHANGE, strings[76]);
                    values.put(RCS_FGSEPERATE, strings[77]);
                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
                    values.put(EXIT_STATUS, "N");
                    values.put(RCS_IS_ATTACHAR,strings[107]);
                    values.put(RCS_IS_ATTACHORDER, strings[108]);
                    values.put(RCS_IS_ATTACHINVOICE, strings[109]);
                    values.put(RCS_AR_PAYMODES, strings[110]);
                    values.put(RCS_ENABLEFREESAMPLEORDER, strings[111]);
                    values.put(RCS_COUPON_PAYMODE, strings[113]);
                    values.put(RCS_ENABLEFREESAMPLEORDERAPPROVAL, strings[115]);
                    values.put(RCS_SECURITYDEPOSITAPPROVAL, strings[124]);
                    values.put(RCS_MINSALEVALUE, strings[128]);
                    values.put(RCS_ENABLERDCINVCOUNTHCAR, strings[132]);
                } else {

                    values.put(CUSTOMER_NAME, strings[1]);
                    values.put(CUSTOMER_CODE, strings[2]);
                    values.put(CUSTOMER_EMAIL, strings[3]);
                    values.put(CUSTOMER_PHONE, strings[4]);
                    values.put(CUSTOMER_ADDRESS, strings[5]);
                    values.put(CUSTOMER_GEOCODE, strings[6]);
                    values.put(CUSTOMER_TOTAL_CREDIT_LIMIT, strings[7]);
                    values.put(CUSTOMER_USED_CREDIT_LIMIT, strings[8]);
                    values.put(ROUTE_CUSTOMER, strings[9]);
                    values.put(ISINVOICING, strings[10]);
                    values.put(RCS_ROT_ID, strings[11]);
                    values.put(RCS_ISVAT, strings[12]);
                    values.put(ISAR, strings[13]);
                    values.put(ISSALESORDER, strings[14]);
                    values.put(ISMERCHANDISING, strings[15]);
                    values.put(ISINVOICINGSALES, strings[16]);
                    values.put(ISINVOICING_GR, strings[17]);
                    values.put(ISINVOICING_BR,strings[18]);
                    values.put(ISINVOICING_FG,strings[19]);
                    values.put(RCS_VOIDENABLE,strings[20]);
                    values.put(RCS_EDITENABLE,strings[21]);
                    values.put(RCS_STOCKENABLE,strings[22]);
                    values.put(RCS_PAYMENTTERMS, strings[23]);
                    values.put(RCS_SIGNATURE, strings[24]);
                    values.put(RCS_ROUNDAMOUNT, strings[25]);
                    values.put(RCS_ISINVOICEDRAFT, strings[26]);
                    values.put(RCS_ISPRINTOUT, strings[27]);
                    values.put(CUSTOMER_TYPE, strings[28]);
                    values.put(CUSTOMER_AVAILABLE_CREDIT_LIMIT, strings[29]);
                    values.put(CUSTOMER_CREDIT_DAYS, strings[30]);
                    values.put(CUSTOMER_SHORT_NAME, strings[31]);
                    values.put(RCS_ISSIGNATURE_INVOICE, strings[32]);
                    values.put(RCS_ISREMARK_INVOICE, strings[33]);
                    values.put(RCS_ISSIGNATURE_AR, strings[34]);
                    values.put(RCS_ISREMARK_AR, strings[35]);
                    values.put(RCS_ISREMARK_ORDERREQ, strings[36]);
                    values.put(IS_SCHEDULED, strings[37]);
                    values.put(CBR_PATH, strings[38]);
                    values.put(CUS_TYPE, strings[39]);
                    values.put(CUS_AREA, strings[40]);
                    values.put(CUS_RECAPTURE_GEO, strings[41]);
                    values.put(RCS_SELECTION_TYPE, strings[42]);
                    values.put(RCS_HOLD,strings[43]);
                    values.put(RCS_FENCING_RADIUS, strings[44]);
                    values.put(RCS_ISORDERPROMO, strings[45]);
                    values.put(VISIT_SEQ_NO, strings[46]);
                    values.put(RCS_NOOFINVOICE, strings[47]);
                    values.put(CUS_HOLD, strings[48]);
                    values.put(RCS_ON_CALL_FEATURES, strings[49]);
                    values.put(CUS_NAME_ARABIC, strings[50]);
                    values.put(CUS_ADDRESS_ARABIC, strings[51]);
                    values.put(CUS_SHORT_NAME_ARABIC, strings[52]);
                    values.put(CUS_ENFORCE_CUSTSELECTION, strings[53]);
                    values.put(CUS_ENFORCE_VOID, strings[54]);
                    values.put(CUS_TYPE_ARABIC, strings[55]);
                    values.put(CUS_AREA_ARABIC, strings[56]);
                    values.put(FG_EXEMPTION, strings[57]);
                    values.put(CASH_PAY_ENABLE, strings[58]);
                    values.put(ENABLE_SUGGEST_ORD, strings[59]);
                    values.put(ENABLE_SUGGEST_LOAD_REQ, strings[60]);
                    values.put(MANDATORY, strings[61]);
                    values.put(USEDSALESCREDITAMT, strings[62]);
                    values.put(USEDORDERCREDITAMT, strings[63]);
                    values.put(CUSTCATEGORYTYPE, strings[64]);
                    values.put(ISADVPAYMENT, strings[65]);
                    values.put(RCS_MERCHFEATURES, strings[66]);
                    values.put(RCS_ISSALESJOB, strings[67]);
                    values.put(RCS_PAYMENTMODES, strings[68]);
                    values.put(ENABLE_ORDER_SIGN, strings[69]);
                    values.put(ENABLE_SALES_SIGN, strings[70]);
                    values.put(INVOICE_MODE, strings[71]);
                    values.put(GROUP_CODE, strings[72]);
                    values.put(GROUP_NAME, strings[73]);
                    values.put(ALTERNATE_GROUP_CODE, strings[74]);
                    values.put(IS_ALT_INV_REQ, strings[75]);
                    values.put(RCS_IS_PRICE_CHANGE, strings[76]);
                    values.put(RCS_FGSEPERATE, strings[77]);
                    values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
                    values.put(EXIT_STATUS, "N");
                    values.put(RCS_IS_ATTACHAR,strings[107]);
                    values.put(RCS_IS_ATTACHORDER, strings[108]);
                    values.put(RCS_IS_ATTACHINVOICE, strings[109]);
                    values.put(RCS_AR_PAYMODES, strings[110]);
                    values.put(RCS_ENABLEFREESAMPLEORDER, strings[111]);
                    values.put(RCS_COUPON_PAYMODE, strings[113]);
                    values.put(RCS_ENABLEFREESAMPLEORDERAPPROVAL, strings[115]);
                    values.put(RCS_SECURITYDEPOSITAPPROVAL, strings[124]);
                    values.put(RCS_MINSALEVALUE, strings[128]);
                    values.put(RCS_ENABLERDCINVCOUNTHCAR, strings[132]);
                }
                if (custId == 0) {
                    db.insert(TABLE_CUSTOMER, null, values);
                } else {
                    // db.update(TABLE_CUSTOMER, values, CUSTOMER_ID + " = ?", new String[]{strings[0]});
                    db.update(TABLE_CUSTOMER, values, "customer_id = "+custId+"", null);

                }
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllRouteCustomers exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    @SuppressLint("Range")
    public static ArrayList<CustomerDataModel> getAllRouteCustomersPdfUrl() {

        ArrayList<CustomerDataModel> customerList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerDataModel data = new CustomerDataModel();
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(CUSTOMER_ID)));
                data.setCus_Name(cursor.getString(cursor.getColumnIndex(CUSTOMER_NAME)));
                data.setCus_Code(cursor.getString(cursor.getColumnIndex(CUSTOMER_CODE)));
                data.setCbr_Path(cursor.getString(cursor.getColumnIndex(CBR_PATH)));

                customerList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return customerList;
    }

    @SuppressLint("Range")
    public static ArrayList<CustomerDataModel> getAllRouteCustomers() {

        ArrayList<CustomerDataModel> customerList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " ORDER BY " + VISIT_SEQ_NO + " ASC";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerDataModel data = new CustomerDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(CUSTOMER_ID)));
                data.setCus_Name(cursor.getString(cursor.getColumnIndex(CUSTOMER_NAME)));
                data.setCus_Code(cursor.getString(cursor.getColumnIndex(CUSTOMER_CODE)));
                data.setCus_Email(cursor.getString(cursor.getColumnIndex(CUSTOMER_EMAIL)));
                data.setCus_Phone(cursor.getString(cursor.getColumnIndex(CUSTOMER_PHONE)));
                data.setCus_Address(cursor.getString(cursor.getColumnIndex(CUSTOMER_ADDRESS)));
                data.setCus_GeoCode(cursor.getString(cursor.getColumnIndex(CUSTOMER_GEOCODE)));
                data.setRcs_TotalCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_TOTAL_CREDIT_LIMIT)));
                data.setRcs_UsedCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_USED_CREDIT_LIMIT)));
                data.setRouteCustomer(cursor.getString(cursor.getColumnIndex(ROUTE_CUSTOMER)));
                data.setIsInvoicing(cursor.getString(cursor.getColumnIndex(ISINVOICING)));
                data.setRcs_IsVAT(cursor.getString(cursor.getColumnIndex(RCS_ISVAT)));
                data.setIsAR(cursor.getString(cursor.getColumnIndex(ISAR)));
                data.setIsSalesOrder(cursor.getString(cursor.getColumnIndex(ISSALESORDER)));
                data.setIsSalesJob(cursor.getString(cursor.getColumnIndex(RCS_ISSALESJOB)));
                data.setIsMerchandising(cursor.getString(cursor.getColumnIndex(ISMERCHANDISING)));
                data.setIsInvoicing_Sales(cursor.getString(cursor.getColumnIndex(ISINVOICINGSALES)));
                data.setIsInvoicing_GR(cursor.getString(cursor.getColumnIndex(ISINVOICING_GR)));
                data.setIsInvoicing_BR(cursor.getString(cursor.getColumnIndex(ISINVOICING_BR)));
                data.setIsInvoicing_FG(cursor.getString(cursor.getColumnIndex(ISINVOICING_FG)));
                data.setIsAdvPayment(cursor.getString(cursor.getColumnIndex(ISADVPAYMENT)));
                data.setRcs_MerchFeatures(cursor.getString(cursor.getColumnIndex(RCS_MERCHFEATURES)));
                data.setRcs_VoidEnable(cursor.getString(cursor.getColumnIndex(RCS_VOIDENABLE)));
                data.setRcs_EditEnable(cursor.getString(cursor.getColumnIndex(RCS_EDITENABLE)));
                data.setRcs_StockEnable(cursor.getString(cursor.getColumnIndex(RCS_STOCKENABLE)));
                data.setRcs_PaymentTerms(cursor.getString(cursor.getColumnIndex(RCS_PAYMENTTERMS)));
                data.setRcs_Signature(cursor.getString(cursor.getColumnIndex(RCS_SIGNATURE)));
                data.setRcs_RoundAmount(cursor.getString(cursor.getColumnIndex(RCS_ROUNDAMOUNT)));
                data.setRcs_IsInvoiceDraft(cursor.getString(cursor.getColumnIndex(RCS_ISINVOICEDRAFT)));
                data.setRcs_IsPrintOut(cursor.getString(cursor.getColumnIndex(RCS_ISPRINTOUT)));
                data.setTransaction_count(cursor.getString(cursor.getColumnIndex(TRANSACTION_COUNT)));
                data.setRcs_CusType(cursor.getString(cursor.getColumnIndex(CUSTOMER_TYPE)));
                data.setRcs_AvailableCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_AVAILABLE_CREDIT_LIMIT)));
                data.setRcs_CreditDays(cursor.getString(cursor.getColumnIndex(CUSTOMER_CREDIT_DAYS)));
                data.setRcs_CustomerShortName(cursor.getString(cursor.getColumnIndex(CUSTOMER_SHORT_NAME)));
                data.setRcs_IsSignatureInvoice(cursor.getString(cursor.getColumnIndex(RCS_ISSIGNATURE_INVOICE)));
                data.setRcs_IsRemarkInvoice(cursor.getString(cursor.getColumnIndex(RCS_ISREMARK_INVOICE)));
                data.setRcs_IsSignatureAR(cursor.getString(cursor.getColumnIndex(RCS_ISSIGNATURE_AR)));
                data.setRcs_IsRemarkAR(cursor.getString(cursor.getColumnIndex(RCS_ISREMARK_AR)));
                data.setRcs_IsRemarkOrderReq(cursor.getString(cursor.getColumnIndex(RCS_ISREMARK_ORDERREQ)));
                data.setIsScheduled(cursor.getString(cursor.getColumnIndex(IS_SCHEDULED)));
                data.setExitStatus(cursor.getString(cursor.getColumnIndex(EXIT_STATUS)));


                data.setCus_area(cursor.getString(cursor.getColumnIndex(CUS_AREA)));
                data.setCus_type(cursor.getString(cursor.getColumnIndex(CUS_TYPE)));
                data.setCus_RecaptureGeo(cursor.getString(cursor.getColumnIndex(CUS_RECAPTURE_GEO)));
                data.setRcs_FencingRadius(cursor.getString(cursor.getColumnIndex(RCS_FENCING_RADIUS)));
                data.setVisit_seqNo(cursor.getString(cursor.getColumnIndex(VISIT_SEQ_NO)));
                data.setIs_order_promo(cursor.getString(cursor.getColumnIndex(RCS_ISORDERPROMO)));
                data.setRcs_OnCallFeatures(cursor.getString(cursor.getColumnIndex(RCS_ON_CALL_FEATURES)));
                data.setCus_enforce_customerselection(cursor.getString(cursor.getColumnIndex(CUS_ENFORCE_CUSTSELECTION)));
                data.setCus_enforce_void(cursor.getString(cursor.getColumnIndex(CUS_ENFORCE_VOID)));
                data.setFg_exemption(cursor.getString(cursor.getColumnIndex(FG_EXEMPTION)));
                data.setCashPayEnable(cursor.getString(cursor.getColumnIndex(CASH_PAY_ENABLE)));
                data.setUsed_order_credit_amt(cursor.getString(cursor.getColumnIndex(USEDORDERCREDITAMT)));
                data.setUsed_sales_credit_amt(cursor.getString(cursor.getColumnIndex(USEDSALESCREDITAMT)));
                data.setCustCategoryType(cursor.getString(cursor.getColumnIndex(CUSTCATEGORYTYPE)));
                data.setEnableOrderSign(cursor.getString(cursor.getColumnIndex(ENABLE_ORDER_SIGN)));
                data.setEnableSalesSign(cursor.getString(cursor.getColumnIndex(ENABLE_SALES_SIGN)));
                data.setGroupCode(cursor.getString(cursor.getColumnIndex(GROUP_CODE)));
                data.setGroupName(cursor.getString(cursor.getColumnIndex(GROUP_NAME)));
                data.setAlternateGroupCode(cursor.getString(cursor.getColumnIndex(ALTERNATE_GROUP_CODE)));
                data.setIsaltinvreq(cursor.getString(cursor.getColumnIndex(IS_ALT_INV_REQ)));
                data.setFGSeperate(cursor.getString(cursor.getColumnIndex(RCS_FGSEPERATE)));
                data.setRcs_MinInvoiceValue(cursor.getString(cursor.getColumnIndex(MIN_INVOICE_VALUE)));
                data.setRcs_no_must_sell_itm(cursor.getString(cursor.getColumnIndex(RCS_NO_MUST_SELL_ITM)));
                data.setRcs_enable_pd_approval(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_PD_APPROVAL)));
                data.setRcs_VoidEnableInsightCustomer(cursor.getString(cursor.getColumnIndex(RCS_VOIDENABLEINSIGHTCUSTOMER)));
                data.setRCS_IsAttachmentsAR(cursor.getString(cursor.getColumnIndex(RCS_IS_ATTACHAR)));
                data.setRCS_IsAttachmentsOrder(cursor.getString(cursor.getColumnIndex(RCS_IS_ATTACHORDER)));
                data.setRCS_IsAttachmentsInvoice(cursor.getString(cursor.getColumnIndex(RCS_IS_ATTACHINVOICE)));
                data.setRcs_ArPaymodes(cursor.getString(cursor.getColumnIndex(RCS_AR_PAYMODES)));
                data.setRcs_EnableFreeSampleOrder(cursor.getString(cursor.getColumnIndex(RCS_ENABLEFREESAMPLEORDER)));
                data.setRcs_CouponPayMode(cursor.getString(cursor.getColumnIndex(RCS_COUPON_PAYMODE)));
                data.setRcs_EnableFreeSampleOrderApproval(cursor.getString(cursor.getColumnIndex(RCS_ENABLEFREESAMPLEORDERAPPROVAL)));
                data.setRcs_SecurityDepositApproval(cursor.getString(cursor.getColumnIndex(RCS_SECURITYDEPOSITAPPROVAL)));
                data.setRcs_MinSalesValue(cursor.getString(cursor.getColumnIndex(RCS_MINSALEVALUE)));
                data.setRcs_EnableRdcInvcountHCAR(cursor.getString(cursor.getColumnIndex(RCS_ENABLERDCINVCOUNTHCAR)));
                //data.setRcs_enable_price_change_approval(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_PRICE_CHANGE_APPROVAL)));
                customerList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerList;
    }


    @SuppressLint("Range")
    public static ArrayList<CustomerDataModel> getAllRouteCustomersforseq() {

        ArrayList<CustomerDataModel> customerList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + "  ORDER BY CAST(" + VISIT_SEQ_NO + " AS INT) ASC";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerDataModel data = new CustomerDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(CUSTOMER_ID)));
                data.setIsScheduled(cursor.getString(cursor.getColumnIndex(IS_SCHEDULED)));
                data.setVisit_seqNo(cursor.getString(cursor.getColumnIndex(VISIT_SEQ_NO)));
                customerList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerList;
    }



    public static ArrayList<CustomerDataModel> getAllRouteCustomersWithConditions(String sch, String area, String cusType,String type) {

        ArrayList<CustomerDataModel> customerList = new ArrayList<>();
        // Select All Query
        String dds = "(CASE WHEN  )";
        String selectQuery = "";
        if (sch.equals("0")) {
            sch = "";
        }
        if (area.equals("0")) {
            area = "";
        }
        if (cusType.equals("0")) {
            cusType = "";
        }

        if (type.equals("")){
            if (sch.length() > 0 && area.length() > 0 && cusType.length() > 0) {
                selectQuery = "SELECT c.*,s.seq_no,ifnull(AR1.ardata,'0') as ardata,ifnull(ORD1.orderdata,'0') as orderdata,ifnull(INV1.invdata,'0') as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status," +
                        " ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c inner join tb_customer_sequence s on s.cus_id=c.customer_id " +
                        " left outer join(select distinct 1 as 'ardata',Ar.cus_ID from tb_AR_Collection_Header Ar where Ar.void_flag='0' )AR1 on AR1.cus_ID=c.customer_id  "+
                        " left outer join(select distinct 1 as 'orderdata',Ord.cus_ID from tb_New_Collection_Header Ord where Ord.void_flag='0' and Ord.type='O' )ORD1 on ORD1.cus_ID=c.customer_id  "+
                        " left outer join(select distinct 1 as 'invdata',Inv.cus_ID from tb_InvoiceHeader Inv where Inv.void_flag='0' )INV1 on INV1.cus_ID=c.customer_id  "+
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE isScheduled  = '" + sch + "'" +
                        " AND  cus_Area  = '" + area + "' AND cus_Type = '" + cusType + "'" +
                        " ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            } else if (sch.length() > 0 && area.length() > 0 && cusType.length() == 0) {
                selectQuery = "SELECT c.*,s.seq_no,ifnull(AR1.ardata,'0') as ardata,ifnull(ORD1.orderdata,'0') as orderdata,ifnull(INV1.invdata,'0') as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status," +
                        "  ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c inner join tb_customer_sequence s on s.cus_id=c.customer_id " +
                        " left outer join(select distinct 1 as 'ardata',Ar.cus_ID from tb_AR_Collection_Header Ar where Ar.void_flag='0' )AR1 on AR1.cus_ID=c.customer_id  "+
                        " left outer join(select distinct 1 as 'orderdata',Ord.cus_ID from tb_New_Collection_Header Ord where Ord.void_flag='0' and Ord.type='O' )ORD1 on ORD1.cus_ID=c.customer_id  "+
                        " left outer join(select distinct 1 as 'invdata',Inv.cus_ID from tb_InvoiceHeader Inv where Inv.void_flag='0' )INV1 on INV1.cus_ID=c.customer_id  "+
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE isScheduled  = '" + sch + "'" +
                        " AND  cus_Area  = '" + area + "'" +
                        " ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            } else if (area.length() > 0 && cusType.length() > 0 && sch.length() == 0) {
                selectQuery = "SELECT c.*,s.seq_no,ifnull(AR1.ardata,'0') as ardata,ifnull(ORD1.orderdata,'0') as orderdata,ifnull(INV1.invdata,'0') as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status," +
                        " ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c inner join tb_customer_sequence s on s.cus_id=c.customer_id" +
                        " left outer join(select distinct 1 as 'ardata',Ar.cus_ID from tb_AR_Collection_Header Ar where Ar.void_flag='0' )AR1 on AR1.cus_ID=c.customer_id  "+
                        " left outer join(select distinct 1 as 'orderdata',Ord.cus_ID from tb_New_Collection_Header Ord where Ord.void_flag='0' and Ord.type='O' )ORD1 on ORD1.cus_ID=c.customer_id  "+
                        " left outer join(select distinct 1 as 'invdata',Inv.cus_ID from tb_InvoiceHeader Inv where Inv.void_flag='0' )INV1 on INV1.cus_ID=c.customer_id  "+
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        " WHERE cus_Area  = '" + area + "' " +
                        "AND cus_Type = '" + cusType + "'" +
                        " ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            } else if (sch.length() > 0 && cusType.length() > 0 && area.length() == 0) {
                selectQuery = "SELECT c.*,s.seq_no,ifnull(AR1.ardata,'0') as ardata,ifnull(ORD1.orderdata,'0') as orderdata,ifnull(INV1.invdata,'0') as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status," +
                        "  ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c inner join tb_customer_sequence s on s.cus_id=c.customer_id" +
                        " left outer join(select distinct 1 as 'ardata',Ar.cus_ID from tb_AR_Collection_Header Ar where Ar.void_flag='0' )AR1 on AR1.cus_ID=c.customer_id  "+
                        " left outer join(select distinct 1 as 'orderdata',Ord.cus_ID from tb_New_Collection_Header Ord where Ord.void_flag='0' and Ord.type='O' )ORD1 on ORD1.cus_ID=c.customer_id  "+
                        " left outer join(select distinct 1 as 'invdata',Inv.cus_ID from tb_InvoiceHeader Inv where Inv.void_flag='0' )INV1 on INV1.cus_ID=c.customer_id  "+
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        " WHERE isScheduled  = '" + sch + "'" +
                        " AND cus_Type = '" + cusType + "'" +
                        " ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            } else if (sch.length() > 0 && cusType.length() == 0 && area.length() == 0) {
                selectQuery = "SELECT c.*,s.seq_no,ifnull(AR1.ardata,'0') as ardata,ifnull(ORD1.orderdata,'0') as orderdata,ifnull(INV1.invdata,'0') as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status," +
                        "  ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c inner join tb_customer_sequence s on s.cus_id=c.customer_id " +
                        " left outer join(select distinct 1 as 'ardata',Ar.cus_ID from tb_AR_Collection_Header Ar where Ar.void_flag='0' )AR1 on AR1.cus_ID=c.customer_id  "+
                        " left outer join(select distinct 1 as 'orderdata',Ord.cus_ID from tb_New_Collection_Header Ord where Ord.void_flag='0' and Ord.type='O' )ORD1 on ORD1.cus_ID=c.customer_id  "+
                        " left outer join(select distinct 1 as 'invdata',Inv.cus_ID from tb_InvoiceHeader Inv where Inv.void_flag='0' )INV1 on INV1.cus_ID=c.customer_id  "+
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE isScheduled  = '" + sch + "' " +
                        "ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            } else if (sch.length() == 0 && cusType.length() > 0 && area.length() == 0) {
                selectQuery = "SELECT c.*,s.seq_no,ifnull(AR1.ardata,'0') as ardata,ifnull(ORD1.orderdata,'0') as orderdata,ifnull(INV1.invdata,'0') as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status," +
                        " ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c inner join tb_customer_sequence s on s.cus_id=c.customer_id" +
                        " left outer join(select distinct 1 as 'ardata',Ar.cus_ID from tb_AR_Collection_Header Ar where Ar.void_flag='0' )AR1 on AR1.cus_ID=c.customer_id  "+
                        " left outer join(select distinct 1 as 'orderdata',Ord.cus_ID from tb_New_Collection_Header Ord where Ord.void_flag='0' and Ord.type='O')ORD1 on ORD1.cus_ID=c.customer_id  "+
                        " left outer join(select distinct 1 as 'invdata',Inv.cus_ID from tb_InvoiceHeader Inv where Inv.void_flag='0' )INV1 on INV1.cus_ID=c.customer_id  "+
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        " WHERE  cus_Type = '" + cusType + "' " +
                        "ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            } else if (sch.length() == 0 && cusType.length() == 0 && area.length() > 0) {
                selectQuery = "SELECT c.*,s.seq_no,ifnull(AR1.ardata,'0') as ardata,ifnull(ORD1.orderdata,'0') as orderdata,ifnull(INV1.invdata,'0') as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status," +
                        " ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c inner join tb_customer_sequence s on s.cus_id=c.customer_id" +
                        " left outer join(select distinct 1 as 'ardata',Ar.cus_ID from tb_AR_Collection_Header Ar where Ar.void_flag='0' )AR1 on AR1.cus_ID=c.customer_id  "+
                        " left outer join(select distinct 1 as 'orderdata',Ord.cus_ID from tb_New_Collection_Header Ord where Ord.void_flag='0' and Ord.type='O' )ORD1 on ORD1.cus_ID=c.customer_id  "+
                        " left outer join(select distinct 1 as 'invdata',Inv.cus_ID from tb_InvoiceHeader Inv where Inv.void_flag='0' )INV1 on INV1.cus_ID=c.customer_id  "+
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        " WHERE cus_Area  = '" + area + "'" +
                        " ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            } else if (sch.length() == 0 && cusType.length() == 0 && area.length() == 0) {
                selectQuery = "SELECT c.*,s.seq_no,ifnull(AR1.ardata,'0') as ardata,ifnull(ORD1.orderdata,'0') as orderdata,ifnull(INV1.invdata,'0') as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status," +
                        " ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c inner join tb_customer_sequence s on s.cus_id=c.customer_id" +
                        " left outer join(select distinct 1 as 'orderdata',Ord.cus_ID from tb_New_Collection_Header Ord where Ord.void_flag='0' and Ord.type='O' )ORD1 on ORD1.cus_ID=c.customer_id  "+
                        " left outer join(select distinct 1 as 'invdata',Inv.cus_ID from tb_InvoiceHeader Inv where Inv.void_flag='0' )INV1 on INV1.cus_ID=c.customer_id  "+
                        " left outer join(select distinct 1 as 'ardata',Ar.cus_ID from tb_AR_Collection_Header Ar where Ar.void_flag='0' )AR1 on AR1.cus_ID=c.customer_id  "+
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        " ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
                ;
            }
        }else{
            if (sch.length() > 0 && area.length() > 0 && cusType.length() > 0) {
                selectQuery = "SELECT c.*,s.seq_no,ifnull(AR1.ardata,'0') as ardata,ifnull(ORD1.orderdata,'0') as orderdata,ifnull(INV1.invdata,'0') as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status," +
                        " ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c inner join tb_customer_sequence s on s.cus_id=c.customer_id" +
                        " left outer join(select distinct 1 as 'ardata',Ar.cus_ID from tb_AR_Collection_Header Ar where Ar.void_flag='0' )AR1 on AR1.cus_ID=c.customer_id  "+
                        " left outer join(select distinct 1 as 'orderdata',Ord.cus_ID from tb_New_Collection_Header Ord where Ord.void_flag='0' and Ord.type='O' )ORD1 on ORD1.cus_ID=c.customer_id  "+
                        " left outer join(select distinct 1 as 'invdata',Inv.cus_ID from tb_InvoiceHeader Inv where Inv.void_flag='0' )INV1 on INV1.cus_ID=c.customer_id  "+
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        " WHERE " + CUSTOMER_TYPE + "  In (" + type + ") " + " AND isScheduled = '" + sch + "'" +
                        " AND  cus_Area  = '" + area + "' AND cus_Type = '" + cusType + "'" +
                        " ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            } else if (sch.length() > 0 && area.length() > 0 && cusType.length() == 0) {
                selectQuery = "SELECT c.*,s.seq_no,ifnull(AR1.ardata,'0') as ardata,ifnull(ORD1.orderdata,'0') as orderdata,ifnull(INV1.invdata,'0') as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status," +
                        " ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c inner join tb_customer_sequence s on s.cus_id=c.customer_id" +
                        " left outer join(select distinct 1 as 'ardata',Ar.cus_ID from tb_AR_Collection_Header Ar where Ar.void_flag='0' )AR1 on AR1.cus_ID=c.customer_id  "+
                        " left outer join(select distinct 1 as 'orderdata',Ord.cus_ID from tb_New_Collection_Header Ord where Ord.void_flag='0' and Ord.type='O' )ORD1 on ORD1.cus_ID=c.customer_id  "+
                        " left outer join(select distinct 1 as 'invdata',Inv.cus_ID from tb_InvoiceHeader Inv where Inv.void_flag='0' )INV1 on INV1.cus_ID=c.customer_id  "+
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        " WHERE " + CUSTOMER_TYPE + "  In (" + type + ") " + " AND isScheduled  = '" + sch + "'" +
                        " AND  cus_Area  = '" + area + "' ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            } else if (area.length() > 0 && cusType.length() > 0 && sch.length() == 0) {
                selectQuery = "SELECT c.*,s.seq_no,ifnull(AR1.ardata,'0') as ardata,ifnull(ORD1.orderdata,'0') as orderdata,ifnull(INV1.invdata,'0') as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status," +
                        " ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c inner join tb_customer_sequence s on s.cus_id=c.customer_id " +
                        " left outer join(select distinct 1 as 'ardata',Ar.cus_ID from tb_AR_Collection_Header Ar where Ar.void_flag='0' )AR1 on AR1.cus_ID=c.customer_id  "+
                        " left outer join(select distinct 1 as 'orderdata',Ord.cus_ID from tb_New_Collection_Header Ord where Ord.void_flag='0' and Ord.type='O' )ORD1 on ORD1.cus_ID=c.customer_id  "+
                        " left outer join(select distinct 1 as 'invdata',Inv.cus_ID from tb_InvoiceHeader Inv where Inv.void_flag='0' )INV1 on INV1.cus_ID=c.customer_id  "+
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE "+ CUSTOMER_TYPE+" In (" + type + ") " + " AND cus_Area  = '" + area + "' " +
                        "AND cus_Type = '" + cusType + "' ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            } else if (sch.length() > 0 && cusType.length() > 0 && area.length() == 0) {
                selectQuery = "SELECT c.*,s.seq_no,ifnull(AR1.ardata,'0') as ardata,ifnull(ORD1.orderdata,'0') as orderdata,ifnull(INV1.invdata,'0') as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status," +
                        " ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c inner join tb_customer_sequence s on s.cus_id=c.customer_id " +
                        " left outer join(select distinct 1 as 'ardata',Ar.cus_ID from tb_AR_Collection_Header Ar where Ar.void_flag='0' )AR1 on AR1.cus_ID=c.customer_id  "+
                        " left outer join(select distinct 1 as 'orderdata',Ord.cus_ID from tb_New_Collection_Header Ord where Ord.void_flag='0' and Ord.type='O' )ORD1 on ORD1.cus_ID=c.customer_id  "+
                        " left outer join(select distinct 1 as 'invdata',Inv.cus_ID from tb_InvoiceHeader Inv where Inv.void_flag='0' )INV1 on INV1.cus_ID=c.customer_id  "+
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE  "+ CUSTOMER_TYPE+"In (" + type + ") " + " AND isScheduled  = '" + sch + "'" +
                        " AND cus_Type = '" + cusType + "' ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            } else if (sch.length() > 0 && cusType.length() == 0 && area.length() == 0) {
                selectQuery = "SELECT c.*,s.seq_no,ifnull(AR1.ardata,'0') as ardata,ifnull(ORD1.orderdata,'0') as orderdata,ifnull(INV1.invdata,'0') as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status," +
                        " ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + "  c inner join tb_customer_sequence s on s.cus_id=c.customer_id " +
                        " left outer join(select distinct 1 as 'ardata',Ar.cus_ID from tb_AR_Collection_Header Ar where Ar.void_flag='0' )AR1 on AR1.cus_ID=c.customer_id  "+
                        " left outer join(select distinct 1 as 'orderdata',Ord.cus_ID from tb_New_Collection_Header Ord where Ord.void_flag='0' and Ord.type='O' )ORD1 on ORD1.cus_ID=c.customer_id  "+
                        " left outer join(select distinct 1 as 'invdata',Inv.cus_ID from tb_InvoiceHeader Inv where Inv.void_flag='0' )INV1 on INV1.cus_ID=c.customer_id  "+
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE "+ CUSTOMER_TYPE+" In (" + type + ") " + " AND isScheduled  = '" + sch + "' " +
                        "ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            } else if (sch.length() == 0 && cusType.length() > 0 && area.length() == 0) {
                selectQuery = "SELECT c.*,s.seq_no,ifnull(AR1.ardata,'0') as ardata,ifnull(ORD1.orderdata,'0') as orderdata,ifnull(INV1.invdata,'0') as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status," +
                        " ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + "  c inner join tb_customer_sequence s on s.cus_id=c.customer_id" +
                        " left outer join(select distinct 1 as 'ardata',Ar.cus_ID from tb_AR_Collection_Header Ar where Ar.void_flag='0' )AR1 on AR1.cus_ID=c.customer_id  "+
                        " left outer join(select distinct 1 as 'orderdata',Ord.cus_ID from tb_New_Collection_Header Ord where Ord.void_flag='0' and Ord.type='O' )ORD1 on ORD1.cus_ID=c.customer_id  "+
                        " left outer join(select distinct 1 as 'invdata',Inv.cus_ID from tb_InvoiceHeader Inv where Inv.void_flag='0' )INV1 on INV1.cus_ID=c.customer_id  "+
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        " WHERE "+ CUSTOMER_TYPE+" In (" + type + ") " + " AND cus_Type = '" + cusType + "' " +
                        "ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            } else if (sch.length() == 0 && cusType.length() == 0 && area.length() > 0) {
                selectQuery = "SELECT c.*,s.seq_no,ifnull(AR1.ardata,'0') as ardata,ifnull(ORD1.orderdata,'0') as orderdata,ifnull(INV1.invdata,'0') as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status," +
                        " ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + "  c inner join tb_customer_sequence s on s.cus_id=c.customer_id" +
                        " left outer join(select distinct 1 as 'ardata',Ar.cus_ID from tb_AR_Collection_Header Ar where Ar.void_flag='0' )AR1 on AR1.cus_ID=c.customer_id  "+
                        " left outer join(select distinct 1 as 'orderdata',Ord.cus_ID from tb_New_Collection_Header Ord where Ord.void_flag='0' and Ord.type='O' )ORD1 on ORD1.cus_ID=c.customer_id  "+
                        " left outer join(select distinct 1 as 'invdata',Inv.cus_ID from tb_InvoiceHeader Inv where Inv.void_flag='0' )INV1 on INV1.cus_ID=c.customer_id  "+
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        " WHERE "+ CUSTOMER_TYPE+" In (" + type + ") " + " AND cus_Area  = '" + area + "'" +
                        " ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            } else if (sch.length() == 0 && cusType.length() == 0 && area.length() == 0) {
                selectQuery = "SELECT c.*,s.seq_no,ifnull(AR1.ardata,'0') as ardata,ifnull(ORD1.orderdata,'0') as orderdata,ifnull(INV1.invdata,'0') as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status," +
                        " ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + "  c inner join tb_customer_sequence s on s.cus_id=c.customer_id " +
                        " left outer join(select distinct 1 as 'ardata',Ar.cus_ID from tb_AR_Collection_Header Ar where Ar.void_flag='0' )AR1 on AR1.cus_ID=c.customer_id  "+
                        " left outer join(select distinct 1 as 'orderdata',Ord.cus_ID from tb_New_Collection_Header Ord where Ord.void_flag='0' and Ord.type='O' )ORD1 on ORD1.cus_ID=c.customer_id  "+
                        " left outer join(select distinct 1 as 'invdata',Inv.cus_ID from tb_InvoiceHeader Inv where Inv.void_flag='0' )INV1 on INV1.cus_ID=c.customer_id  "+
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE "+ CUSTOMER_TYPE+" In (" + type + ") " + " ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
                ;
            }
        }
//        if (sch.equals("")){
//            sch = "isScheduled";
//        }
//        if (area.equals("")) {
//            area = "cus_area";
//        }
//        if (cusType.equals("")) {
//            cusType = "cus_type";
//        }


//        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE isScheduled  = ? OR  cus_area  = ? OR cus_type = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Loggable.d("Select Qury: "+selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerDataModel data = new CustomerDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(CUSTOMER_ID)));
                data.setCus_Name(cursor.getString(cursor.getColumnIndex(CUSTOMER_NAME)));
                data.setCus_Code(cursor.getString(cursor.getColumnIndex(CUSTOMER_CODE)));
                data.setCus_Email(cursor.getString(cursor.getColumnIndex(CUSTOMER_EMAIL)));
                data.setCus_Phone(cursor.getString(cursor.getColumnIndex(CUSTOMER_PHONE)));
                data.setCus_Address(cursor.getString(cursor.getColumnIndex(CUSTOMER_ADDRESS)));
                data.setCus_GeoCode(cursor.getString(cursor.getColumnIndex(CUSTOMER_GEOCODE)));
                data.setRcs_TotalCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_TOTAL_CREDIT_LIMIT)));
                data.setRcs_UsedCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_USED_CREDIT_LIMIT)));
                data.setRouteCustomer(cursor.getString(cursor.getColumnIndex(ROUTE_CUSTOMER)));
                data.setIsInvoicing(cursor.getString(cursor.getColumnIndex(ISINVOICING)));
                data.setRcs_IsVAT(cursor.getString(cursor.getColumnIndex(RCS_ISVAT)));
                data.setIsAR(cursor.getString(cursor.getColumnIndex(ISAR)));
                data.setIsSalesJob(cursor.getString(cursor.getColumnIndex(RCS_ISSALESJOB)));
                data.setIsSalesOrder(cursor.getString(cursor.getColumnIndex(ISSALESORDER)));
                data.setIsSalesJob(cursor.getString(cursor.getColumnIndex(RCS_ISSALESJOB)));
                data.setIsMerchandising(cursor.getString(cursor.getColumnIndex(ISMERCHANDISING)));
                data.setIsInvoicing_Sales(cursor.getString(cursor.getColumnIndex(ISINVOICINGSALES)));
                data.setIsInvoicing_GR(cursor.getString(cursor.getColumnIndex(ISINVOICING_GR)));
                data.setIsInvoicing_BR(cursor.getString(cursor.getColumnIndex(ISINVOICING_BR)));
                data.setIsInvoicing_FG(cursor.getString(cursor.getColumnIndex(ISINVOICING_FG)));
                data.setIsAdvPayment(cursor.getString(cursor.getColumnIndex(ISADVPAYMENT)));
                data.setRcs_MerchFeatures(cursor.getString(cursor.getColumnIndex(RCS_MERCHFEATURES)));
                data.setRcs_VoidEnable(cursor.getString(cursor.getColumnIndex(RCS_VOIDENABLE)));
                data.setRcs_EditEnable(cursor.getString(cursor.getColumnIndex(RCS_EDITENABLE)));
                data.setRcs_StockEnable(cursor.getString(cursor.getColumnIndex(RCS_STOCKENABLE)));
                data.setRcs_PaymentTerms(cursor.getString(cursor.getColumnIndex(RCS_PAYMENTTERMS)));
                data.setRcs_Signature(cursor.getString(cursor.getColumnIndex(RCS_SIGNATURE)));
                data.setRcs_RoundAmount(cursor.getString(cursor.getColumnIndex(RCS_ROUNDAMOUNT)));
                data.setRcs_IsInvoiceDraft(cursor.getString(cursor.getColumnIndex(RCS_ISINVOICEDRAFT)));
                data.setRcs_IsPrintOut(cursor.getString(cursor.getColumnIndex(RCS_ISPRINTOUT)));
                data.setTransaction_count(cursor.getString(cursor.getColumnIndex(TRANSACTION_COUNT)));
                data.setRcs_CusType(cursor.getString(cursor.getColumnIndex(CUSTOMER_TYPE)));
                data.setRcs_AvailableCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_AVAILABLE_CREDIT_LIMIT)));
                data.setRcs_CreditDays(cursor.getString(cursor.getColumnIndex(CUSTOMER_CREDIT_DAYS)));
                data.setRcs_CustomerShortName(cursor.getString(cursor.getColumnIndex(CUSTOMER_SHORT_NAME)));
                data.setRcs_IsSignatureInvoice(cursor.getString(cursor.getColumnIndex(RCS_ISSIGNATURE_INVOICE)));
                data.setRcs_IsRemarkInvoice(cursor.getString(cursor.getColumnIndex(RCS_ISREMARK_INVOICE)));
                data.setRcs_IsSignatureAR(cursor.getString(cursor.getColumnIndex(RCS_ISSIGNATURE_AR)));
                data.setRcs_IsRemarkAR(cursor.getString(cursor.getColumnIndex(RCS_ISREMARK_AR)));
                data.setRcs_IsRemarkOrderReq(cursor.getString(cursor.getColumnIndex(RCS_ISREMARK_ORDERREQ)));
                data.setIsScheduled(cursor.getString(cursor.getColumnIndex(IS_SCHEDULED)));
                data.setCus_area(cursor.getString(cursor.getColumnIndex(CUS_AREA)));
                data.setCus_type(cursor.getString(cursor.getColumnIndex(CUS_TYPE)));

                data.setCus_RecaptureGeo(cursor.getString(cursor.getColumnIndex(CUS_RECAPTURE_GEO)));
                data.setRcs_SelectionType(cursor.getString(cursor.getColumnIndex(RCS_SELECTION_TYPE)));
                data.setRcs_FencingRadius(cursor.getString(cursor.getColumnIndex(RCS_FENCING_RADIUS)));
                data.setExitStatus(cursor.getString(cursor.getColumnIndex(EXIT_STATUS)));
                data.setVisit_seqNo(cursor.getString(cursor.getColumnIndex("seq_no")));
//                data.setVisit_seqNo(cursor.getString(cursor.getColumnIndex(VISIT_SEQ_NO)));
                data.setIs_order_promo(cursor.getString(cursor.getColumnIndex(RCS_ISORDERPROMO)));
                data.setRcs_OnCallFeatures(cursor.getString(cursor.getColumnIndex(RCS_ON_CALL_FEATURES)));
                data.setCus_enforce_customerselection(cursor.getString(cursor.getColumnIndex(CUS_ENFORCE_CUSTSELECTION)));
                data.setCus_enforce_void(cursor.getString(cursor.getColumnIndex(CUS_ENFORCE_VOID)));
                data.setCusNameArabic(cursor.getString(cursor.getColumnIndex(CUS_NAME_ARABIC)));
                data.setFg_exemption(cursor.getString(cursor.getColumnIndex(FG_EXEMPTION)));
                data.setCashPayEnable(cursor.getString(cursor.getColumnIndex(CASH_PAY_ENABLE)));
                data.setUsed_order_credit_amt(cursor.getString(cursor.getColumnIndex(USEDORDERCREDITAMT)));
                data.setUsed_sales_credit_amt(cursor.getString(cursor.getColumnIndex(USEDSALESCREDITAMT)));
                data.setCustCategoryType(cursor.getString(cursor.getColumnIndex(CUSTCATEGORYTYPE)));
                data.setEnableOrderSign(cursor.getString(cursor.getColumnIndex(ENABLE_ORDER_SIGN)));
                data.setEnableSalesSign(cursor.getString(cursor.getColumnIndex(ENABLE_SALES_SIGN)));
                data.setGroupCode(cursor.getString(cursor.getColumnIndex(GROUP_CODE)));
                data.setGroupName(cursor.getString(cursor.getColumnIndex(GROUP_NAME)));
                data.setAlternateGroupCode(cursor.getString(cursor.getColumnIndex(ALTERNATE_GROUP_CODE)));
                data.setIsaltinvreq(cursor.getString(cursor.getColumnIndex(IS_ALT_INV_REQ)));
                data.setFGSeperate(cursor.getString(cursor.getColumnIndex(RCS_FGSEPERATE)));
                data.setRcs_MinInvoiceValue(cursor.getString(cursor.getColumnIndex(MIN_INVOICE_VALUE)));
                data.setRcs_no_must_sell_itm(cursor.getString(cursor.getColumnIndex(RCS_NO_MUST_SELL_ITM)));
                data.setRcs_enable_pd_approval(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_PD_APPROVAL)));
                data.setOrddata(cursor.getString(cursor.getColumnIndex("orderdata")));
                data.setArdata(cursor.getString(cursor.getColumnIndex("ardata")));
                data.setInvdata(cursor.getString(cursor.getColumnIndex("invdata")));
                data.setCus_end_status(cursor.getString(cursor.getColumnIndex("cus_end_status")));
                data.setCus_area_name(cursor.getString(cursor.getColumnIndex("are_Name")));
                data.setCus_type_name(cursor.getString(cursor.getColumnIndex("Cls_Name")));
                data.setRcs_VoidEnableInsightCustomer(cursor.getString(cursor.getColumnIndex(RCS_VOIDENABLEINSIGHTCUSTOMER)));

                //data.setRcs_enable_price_change_approval(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_PRICE_CHANGE_APPROVAL)));

                customerList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerList;
    }




//    public static ArrayList<CustomerDataModel> getAllRouteCustomersWithConditionsForFS(String sch,String sign, String area, String cusType,String type) {
//
//        ArrayList<CustomerDataModel> customerList = new ArrayList<>();
//        // Select All Query
//        String dds = "(CASE WHEN  )";
//        String selectQuery = "";
//        if (sch.equals("0")) {
//            sch = "";
//        }
//        if (area.equals("0")) {
//            area = "";
//        }
//        if (cusType.equals("0")) {
//            cusType = "";
//        }
//        if (type.equals("")){
//            if (sch.length() > 0 && area.length() > 0 && cusType.length() > 0) {
////                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE  " +
////                        "   cus_area  = '" + area + "' AND cus_type = '" + cusType + "'" +
////                        " AND customer_id in(select distinct cus_ID from tb_service_job where ScheduledDate"+sign+"'" +sch+"')" +
////                        " ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
//
//
//
//                selectQuery = "SELECT distinct c.*,'0' as ardata,'0' as orderdata,'0' as invdata" +
//                        ",ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c inner join tb_service_job s on s.cus_ID=c.customer_id " +
//                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
//                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
//                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
//                        " WHERE  " +
//                        "   c.cus_Area  = '" + area + "' AND c.cus_Type = '" + cusType + "'" +
//                        " AND  s.ScheduledDateNew"+sign+"'" +sch+"'" +
//                        " ORDER BY EstimateStartTime  ASC,EstimateEndTime  ASC;";
//            } else if (sch.length() > 0 && area.length() > 0 && cusType.length() == 0) {
//                selectQuery = "SELECT distinct c.*,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c inner join tb_service_job s on s.cus_ID=c.customer_id " +
//                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
//                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
//                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
//                        " WHERE " +
//                        "   cus_Area  = '" + area + "' " +
//                        " AND  ScheduledDateNew"+sign+"'"+sch+"'" +
//                        " ORDER BY EstimateStartTime  ASC,EstimateEndTime  ASC";
//            } else if (area.length() > 0 && cusType.length() > 0 && sch.length() == 0) {
//                selectQuery = "SELECT distinct c.*,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c inner join tb_service_job s on s.cus_ID=c.customer_id " +
//                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
//                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
//                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
//                        "WHERE cus_Area  = '" + area + "' " +
//                        "AND cus_Type = '" + cusType + "' " +
//                        " AND  ScheduledDateNew"+sign+"'"+sch+"'" +
//                        " ORDER BY EstimateStartTime  ASC,EstimateEndTime  ASC";
//            } else if (sch.length() > 0 && cusType.length() > 0 && area.length() == 0) {
//                selectQuery = "SELECT distinct c.*,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c inner join tb_service_job s on s.cus_ID=c.customer_id " +
//                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
//                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
//                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
//                        "WHERE cus_Type = '" + cusType + "' " +
//                        " AND  ScheduledDateNew"+sign+"'"+sch+"'" +
//                        " ORDER BY EstimateStartTime  ASC,EstimateEndTime  ASC";
//            } else if (sch.length() > 0 && cusType.length() == 0 && area.length() == 0) {
//                selectQuery = "SELECT distinct c.*,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c inner join tb_service_job s on s.cus_ID=c.customer_id " +
//                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
//                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
//                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
//                        "WHERE  ScheduledDateNew"+sign+"'"+sch+"'" +
//                        " ORDER BY EstimateStartTime  ASC,EstimateEndTime  ASC";
//            } else if (sch.length() == 0 && cusType.length() > 0 && area.length() == 0) {
//                selectQuery = "SELECT distinct c.*,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c inner join tb_service_job s on s.cus_ID=c.customer_id " +
//                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
//                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
//                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
//                        "WHERE  cus_Type = '" + cusType + "' " +
//                        " ORDER BY EstimateStartTime  ASC,EstimateEndTime  ASC";
//            } else if (sch.length() == 0 && cusType.length() == 0 && area.length() > 0) {
//                selectQuery = "SELECT distinct c.*,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c inner join tb_service_job s on s.cus_ID=c.customer_id " +
//                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
//                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
//                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
//                        "WHERE cus_Area  = '" + area + "'" +
//                        " ORDER BY EstimateStartTime  ASC,EstimateEndTime  ASC";
//            } else if (sch.length() == 0 && cusType.length() == 0 && area.length() == 0) {
//                selectQuery = "SELECT distinct c.*,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + "  c inner join tb_service_job s on s.cus_ID=c.customer_id" +
//                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
//                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
//                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
//                        " ORDER BY EstimateStartTime  ASC,EstimateEndTime  ASC";
//                ;
//            }
//        }else{
//            if (sch.length() > 0 && area.length() > 0 && cusType.length() > 0) {
//                selectQuery = "SELECT distinct c.*,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c inner join tb_service_job s on s.cus_ID=c.customer_id " +
//                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
//                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
//                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
//                        "WHERE "+CUSTOMER_TYPE+" In (" + type + ") " + " " +
//                        " AND  cus_Area  = '" + area + "' AND cus_Type = '" + cusType + "'" +
//                        "  ScheduledDateNew"+sign+"'"+sch+"'" +
//                        " ORDER BY EstimateStartTime  ASC,EstimateEndTime  ASC";
//            } else if (sch.length() > 0 && area.length() > 0 && cusType.length() == 0) {
//                selectQuery = "SELECT distinct c.*,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c inner join tb_service_job s on s.cus_ID=c.customer_id " +
//                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
//                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
//                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
//                        "WHERE "+CUSTOMER_TYPE+" In (" + type + ") " + " " +
//                        " AND  cus_Area  = '" + area + "'" +
//                        " AND ScheduledDateNew"+sign+"'"+sch+"'" +
//                        " ORDER BY EstimateStartTime  ASC,EstimateEndTime  ASC";
//            } else if (area.length() > 0 && cusType.length() > 0 && sch.length() == 0) {
//                selectQuery = "SELECT distinct c.*,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c inner join tb_service_job s on s.cus_ID=c.customer_id " +
//                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
//                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
//                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
//                        "WHERE  "+CUSTOMER_TYPE+" In (" + type + ") " + " AND cus_Area  = '" + area + "' " +
//                        "AND cus_Type = '" + cusType + "' " +
//                        " ORDER BY EstimateStartTime  ASC,EstimateEndTime  ASC";
//            } else if (sch.length() > 0 && cusType.length() > 0 && area.length() == 0) {
//                selectQuery = "SELECT distinct c.*,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c inner join tb_service_job s on s.cus_ID=c.customer_id " +
//                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
//                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
//                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
//                        "WHERE "+CUSTOMER_TYPE+" In (" + type + ") " + " " +
//                        " AND cus_Type = '" + cusType + "' " +
//                        " AND  ScheduledDateNew"+sign+"'"+sch+"'" +
//                        " ORDER BY EstimateStartTime  ASC,EstimateEndTime  ASC";
//            } else if (sch.length() > 0 && cusType.length() == 0 && area.length() == 0) {
//                selectQuery = "SELECT distinct c.*,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c inner join tb_service_job s on s.cus_ID=c.customer_id " +
//                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
//                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
//                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
//                        "WHERE  "+CUSTOMER_TYPE+" In (" + type + ") " + "  " +
//                        " AND  ScheduledDateNew"+sign+"'"+sch+"'" +
//                        " ORDER BY EstimateStartTime  ASC,EstimateEndTime  ASC";
//            } else if (sch.length() == 0 && cusType.length() > 0 && area.length() == 0) {
//                selectQuery = "SELECT distinct c.*,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c inner join tb_service_job s on s.cus_ID=c.customer_id " +
//                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
//                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
//                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
//                        "WHERE  "+CUSTOMER_TYPE+" In (" + type + ") " + " AND cus_Type = '" + cusType + "' " +
//                        " ORDER BY EstimateStartTime  ASC,EstimateEndTime  ASC";
//            } else if (sch.length() == 0 && cusType.length() == 0 && area.length() > 0) {
//                selectQuery = "SELECT distinct c.*,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c inner join tb_service_job s on s.cus_ID=c.customer_id " +
//                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
//                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
//                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
//                        "WHERE "+CUSTOMER_TYPE+" In (" + type + ") " + " AND cus_Area  = '" + area + "'" +
//                        " ORDER BY EstimateStartTime  ASC,EstimateEndTime  ASC";
//            }
//            else if (sch.length() == 0 && cusType.length() == 0 && area.length() == 0) {
//                selectQuery = "SELECT distinct c.*,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c inner join tb_service_job s on s.cus_ID=c.customer_id " +
//                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
//                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
//                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
//                        "WHERE "+CUSTOMER_TYPE+" In (" + type + ") " + " " +
//                        " ORDER BY EstimateStartTime  ASC,EstimateEndTime  ASC";
//                ;
//            }
//        }
////        if (sch.equals("")){
////            sch = "isScheduled";
////        }
////        if (area.equals("")) {
////            area = "cus_area";
////        }
////        if (cusType.equals("")) {
////            cusType = "cus_type";
////        }
//
//
////        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE isScheduled  = ? OR  cus_area  = ? OR cus_type = ?";
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Loggable.d("Select Qury: "+selectQuery);
//        Cursor cursor = db.rawQuery(selectQuery, null);
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                CustomerDataModel data = new CustomerDataModel();
//                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
//                data.setCus_ID(cursor.getString(cursor.getColumnIndex(CUSTOMER_ID)));
//                data.setCus_Name(cursor.getString(cursor.getColumnIndex(CUSTOMER_NAME)));
//                data.setCus_Code(cursor.getString(cursor.getColumnIndex(CUSTOMER_CODE)));
//                data.setCus_Email(cursor.getString(cursor.getColumnIndex(CUSTOMER_EMAIL)));
//                data.setCus_Phone(cursor.getString(cursor.getColumnIndex(CUSTOMER_PHONE)));
//                data.setCus_Address(cursor.getString(cursor.getColumnIndex(CUSTOMER_ADDRESS)));
//                data.setCus_GeoCode(cursor.getString(cursor.getColumnIndex(CUSTOMER_GEOCODE)));
//                data.setRcs_TotalCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_TOTAL_CREDIT_LIMIT)));
//                data.setRcs_UsedCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_USED_CREDIT_LIMIT)));
//                data.setRouteCustomer(cursor.getString(cursor.getColumnIndex(ROUTE_CUSTOMER)));
//                data.setIsInvoicing(cursor.getString(cursor.getColumnIndex(ISINVOICING)));
//                data.setRcs_IsVAT(cursor.getString(cursor.getColumnIndex(RCS_ISVAT)));
//                data.setIsAR(cursor.getString(cursor.getColumnIndex(ISAR)));
//                data.setIsSalesJob(cursor.getString(cursor.getColumnIndex(RCS_ISSALESJOB)));
//                data.setIsSalesOrder(cursor.getString(cursor.getColumnIndex(ISSALESORDER)));
//                data.setIsSalesJob(cursor.getString(cursor.getColumnIndex(RCS_ISSALESJOB)));
//                data.setIsMerchandising(cursor.getString(cursor.getColumnIndex(ISMERCHANDISING)));
//                data.setIsInvoicing_Sales(cursor.getString(cursor.getColumnIndex(ISINVOICINGSALES)));
//                data.setIsInvoicing_GR(cursor.getString(cursor.getColumnIndex(ISINVOICING_GR)));
//                data.setIsInvoicing_BR(cursor.getString(cursor.getColumnIndex(ISINVOICING_BR)));
//                data.setIsInvoicing_FG(cursor.getString(cursor.getColumnIndex(ISINVOICING_FG)));
//                data.setIsAdvPayment(cursor.getString(cursor.getColumnIndex(ISADVPAYMENT)));
//                data.setRcs_MerchFeatures(cursor.getString(cursor.getColumnIndex(RCS_MERCHFEATURES)));
//                data.setRcs_VoidEnable(cursor.getString(cursor.getColumnIndex(RCS_VOIDENABLE)));
//                data.setRcs_EditEnable(cursor.getString(cursor.getColumnIndex(RCS_EDITENABLE)));
//                data.setRcs_StockEnable(cursor.getString(cursor.getColumnIndex(RCS_STOCKENABLE)));
//                data.setRcs_PaymentTerms(cursor.getString(cursor.getColumnIndex(RCS_PAYMENTTERMS)));
//                data.setRcs_Signature(cursor.getString(cursor.getColumnIndex(RCS_SIGNATURE)));
//                data.setRcs_RoundAmount(cursor.getString(cursor.getColumnIndex(RCS_ROUNDAMOUNT)));
//                data.setRcs_IsInvoiceDraft(cursor.getString(cursor.getColumnIndex(RCS_ISINVOICEDRAFT)));
//                data.setRcs_IsPrintOut(cursor.getString(cursor.getColumnIndex(RCS_ISPRINTOUT)));
//                data.setTransaction_count(cursor.getString(cursor.getColumnIndex(TRANSACTION_COUNT)));
//                data.setRcs_CusType(cursor.getString(cursor.getColumnIndex(CUSTOMER_TYPE)));
//                data.setRcs_AvailableCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_AVAILABLE_CREDIT_LIMIT)));
//                data.setRcs_CreditDays(cursor.getString(cursor.getColumnIndex(CUSTOMER_CREDIT_DAYS)));
//                data.setRcs_CustomerShortName(cursor.getString(cursor.getColumnIndex(CUSTOMER_SHORT_NAME)));
//                data.setRcs_IsSignatureInvoice(cursor.getString(cursor.getColumnIndex(RCS_ISSIGNATURE_INVOICE)));
//                data.setRcs_IsRemarkInvoice(cursor.getString(cursor.getColumnIndex(RCS_ISREMARK_INVOICE)));
//                data.setRcs_IsSignatureAR(cursor.getString(cursor.getColumnIndex(RCS_ISSIGNATURE_AR)));
//                data.setRcs_IsRemarkAR(cursor.getString(cursor.getColumnIndex(RCS_ISREMARK_AR)));
//                data.setRcs_IsRemarkOrderReq(cursor.getString(cursor.getColumnIndex(RCS_ISREMARK_ORDERREQ)));
//                data.setIsScheduled(cursor.getString(cursor.getColumnIndex(IS_SCHEDULED)));
//                data.setCus_area(cursor.getString(cursor.getColumnIndex(CUS_AREA)));
//                data.setCus_type(cursor.getString(cursor.getColumnIndex(CUS_TYPE)));
//                data.setCus_RecaptureGeo(cursor.getString(cursor.getColumnIndex(CUS_RECAPTURE_GEO)));
//                data.setRcs_SelectionType(cursor.getString(cursor.getColumnIndex(RCS_SELECTION_TYPE)));
//                data.setRcs_FencingRadius(cursor.getString(cursor.getColumnIndex(RCS_FENCING_RADIUS)));
//                data.setExitStatus(cursor.getString(cursor.getColumnIndex(EXIT_STATUS)));
//                data.setVisit_seqNo(cursor.getString(cursor.getColumnIndex(VISIT_SEQ_NO)));
//                data.setIs_order_promo(cursor.getString(cursor.getColumnIndex(RCS_ISORDERPROMO)));
//                data.setRcs_OnCallFeatures(cursor.getString(cursor.getColumnIndex(RCS_ON_CALL_FEATURES)));
//                data.setCus_enforce_customerselection(cursor.getString(cursor.getColumnIndex(CUS_ENFORCE_CUSTSELECTION)));
//                data.setCus_enforce_void(cursor.getString(cursor.getColumnIndex(CUS_ENFORCE_VOID)));
//                data.setCusNameArabic(cursor.getString(cursor.getColumnIndex(CUS_NAME_ARABIC)));
//                data.setFg_exemption(cursor.getString(cursor.getColumnIndex(FG_EXEMPTION)));
//                data.setCashPayEnable(cursor.getString(cursor.getColumnIndex(CASH_PAY_ENABLE)));
//                data.setUsed_order_credit_amt(cursor.getString(cursor.getColumnIndex(USEDORDERCREDITAMT)));
//                data.setUsed_sales_credit_amt(cursor.getString(cursor.getColumnIndex(USEDSALESCREDITAMT)));
//                data.setCustCategoryType(cursor.getString(cursor.getColumnIndex(CUSTCATEGORYTYPE)));
//                data.setEnableOrderSign(cursor.getString(cursor.getColumnIndex(ENABLE_ORDER_SIGN)));
//                data.setEnableSalesSign(cursor.getString(cursor.getColumnIndex(ENABLE_SALES_SIGN)));
//                data.setGroupCode(cursor.getString(cursor.getColumnIndex(GROUP_CODE)));
//                data.setGroupName(cursor.getString(cursor.getColumnIndex(GROUP_NAME)));
//                data.setAlternateGroupCode(cursor.getString(cursor.getColumnIndex(ALTERNATE_GROUP_CODE)));
//                data.setIsaltinvreq(cursor.getString(cursor.getColumnIndex(IS_ALT_INV_REQ)));
//                data.setFGSeperate(cursor.getString(cursor.getColumnIndex(RCS_FGSEPERATE)));
//                data.setRcs_MinInvoiceValue(cursor.getString(cursor.getColumnIndex(MIN_INVOICE_VALUE)));
//                data.setRcs_no_must_sell_itm(cursor.getString(cursor.getColumnIndex(RCS_NO_MUST_SELL_ITM)));
//                data.setRcs_enable_pd_approval(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_PD_APPROVAL)));
//                data.setOrddata(cursor.getString(cursor.getColumnIndex("orderdata")));
//                data.setArdata(cursor.getString(cursor.getColumnIndex("ardata")));
//                data.setInvdata(cursor.getString(cursor.getColumnIndex("invdata")));
//                data.setCus_end_status(cursor.getString(cursor.getColumnIndex("cus_end_status")));
//                data.setCus_area_name(cursor.getString(cursor.getColumnIndex("are_Name")));
//                data.setCus_type_name(cursor.getString(cursor.getColumnIndex("Cls_Name")));
//                data.setRcs_VoidEnableInsightCustomer(cursor.getString(cursor.getColumnIndex(RCS_VOIDENABLEINSIGHTCUSTOMER)));
//                // data.setRcs_enable_price_change_approval(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_PRICE_CHANGE_APPROVAL)));
//
//                customerList.add(data);
//
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return customerList;
//    }
//

    @SuppressLint("Range")
    public static ArrayList<CustomerDataModel> getAllRouteCustomersWithConditionsForFS(
            String sch, String sign, String area, String cusType, String type) {

        ArrayList<CustomerDataModel> customerList = new ArrayList<>();

        StringBuilder query = new StringBuilder();

        query.append("SELECT DISTINCT c.*, cs.seq_no, ")
                .append("'0' AS ardata,'0' AS orderdata,'0' AS invdata, ")
                .append("IFNULL(cvs.cus_end_status,'') AS cus_end_status, ")
                .append("IFNULL(type.Cls_Name,'') AS Cls_Name, ")
                .append("IFNULL(Area.are_Name,'') AS are_Name ")
                .append("FROM ").append(TABLE_CUSTOMER).append(" c ")
                .append("LEFT JOIN tb_service_job s ON s.cus_ID = c.customer_id ")
                .append("LEFT JOIN (SELECT DISTINCT cus_id, cus_end_status ")
                .append("           FROM tb_Customer_visit_status ")
                .append("           WHERE IFNULL(cus_end_status,'')='Y') cvs ")
                .append("       ON cvs.cus_id = c.customer_id ")
                .append("LEFT JOIN tb_Area Area ON Area.are_ID = c.cus_Area ")
                .append("LEFT JOIN tb_Type type ON type.cls_id = c.cus_Type ")
                .append("inner join tb_customer_sequence cs on cs.cus_id = c.customer_id " )
                .append("WHERE 1=1 ");

        // 🔹 Asset OR Service Job condition (MANDATORY)
        query.append("AND (s.cus_ID IS NOT NULL OR c.Is_AssetFlag = 'Y') ");

        // 🔹 Schedule condition (only when service job exists)
        if (sch != null && sch.length() > 0 && !sch.equals("0")) {
            query.append("AND (s.cus_ID IS NULL OR s.ScheduledDateNew ")
                    .append(sign).append(" '").append(sch).append("') ");
        }

        // 🔹 Area filter
        if (area != null && area.length() > 0 && !area.equals("0")) {
            query.append("AND c.cus_Area = '").append(area).append("' ");
        }

        // 🔹 Customer type filter
        if (cusType != null && cusType.length() > 0 && !cusType.equals("0")) {
            query.append("AND c.cus_Type = '").append(cusType).append("' ");
        }

        // 🔹 CUSTOMER_TYPE IN (...)
        if (type != null && type.length() > 0) {
            query.append("AND ").append(CUSTOMER_TYPE)
                    .append(" IN (").append(type).append(") ");
        }

        query.append("ORDER BY EstimateStartTime ASC, EstimateEndTime ASC");

        String selectQuery = query.toString();
        Loggable.d("Select Query : " + selectQuery);

        SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerDataModel data = new CustomerDataModel();

                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(CUSTOMER_ID)));
                data.setCus_Name(cursor.getString(cursor.getColumnIndex(CUSTOMER_NAME)));
                data.setCus_Code(cursor.getString(cursor.getColumnIndex(CUSTOMER_CODE)));
                data.setCus_Email(cursor.getString(cursor.getColumnIndex(CUSTOMER_EMAIL)));
                data.setCus_Phone(cursor.getString(cursor.getColumnIndex(CUSTOMER_PHONE)));
                data.setCus_Address(cursor.getString(cursor.getColumnIndex(CUSTOMER_ADDRESS)));
                data.setCus_GeoCode(cursor.getString(cursor.getColumnIndex(CUSTOMER_GEOCODE)));
                data.setRcs_TotalCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_TOTAL_CREDIT_LIMIT)));
                data.setRcs_UsedCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_USED_CREDIT_LIMIT)));
                data.setRouteCustomer(cursor.getString(cursor.getColumnIndex(ROUTE_CUSTOMER)));
                data.setIsInvoicing(cursor.getString(cursor.getColumnIndex(ISINVOICING)));
                data.setRcs_IsVAT(cursor.getString(cursor.getColumnIndex(RCS_ISVAT)));
                data.setIsAR(cursor.getString(cursor.getColumnIndex(ISAR)));
                data.setIsSalesJob(cursor.getString(cursor.getColumnIndex(RCS_ISSALESJOB)));
                data.setIsSalesOrder(cursor.getString(cursor.getColumnIndex(ISSALESORDER)));
                data.setIsSalesJob(cursor.getString(cursor.getColumnIndex(RCS_ISSALESJOB)));
                data.setIsMerchandising(cursor.getString(cursor.getColumnIndex(ISMERCHANDISING)));
                data.setIsInvoicing_Sales(cursor.getString(cursor.getColumnIndex(ISINVOICINGSALES)));
                data.setIsInvoicing_GR(cursor.getString(cursor.getColumnIndex(ISINVOICING_GR)));
                data.setIsInvoicing_BR(cursor.getString(cursor.getColumnIndex(ISINVOICING_BR)));
                data.setIsInvoicing_FG(cursor.getString(cursor.getColumnIndex(ISINVOICING_FG)));
                data.setIsAdvPayment(cursor.getString(cursor.getColumnIndex(ISADVPAYMENT)));
                data.setRcs_MerchFeatures(cursor.getString(cursor.getColumnIndex(RCS_MERCHFEATURES)));
                data.setRcs_VoidEnable(cursor.getString(cursor.getColumnIndex(RCS_VOIDENABLE)));
                data.setRcs_EditEnable(cursor.getString(cursor.getColumnIndex(RCS_EDITENABLE)));
                data.setRcs_StockEnable(cursor.getString(cursor.getColumnIndex(RCS_STOCKENABLE)));
                data.setRcs_PaymentTerms(cursor.getString(cursor.getColumnIndex(RCS_PAYMENTTERMS)));
                data.setRcs_Signature(cursor.getString(cursor.getColumnIndex(RCS_SIGNATURE)));
                data.setRcs_RoundAmount(cursor.getString(cursor.getColumnIndex(RCS_ROUNDAMOUNT)));
                data.setRcs_IsInvoiceDraft(cursor.getString(cursor.getColumnIndex(RCS_ISINVOICEDRAFT)));
                data.setRcs_IsPrintOut(cursor.getString(cursor.getColumnIndex(RCS_ISPRINTOUT)));
                data.setTransaction_count(cursor.getString(cursor.getColumnIndex(TRANSACTION_COUNT)));
                data.setRcs_CusType(cursor.getString(cursor.getColumnIndex(CUSTOMER_TYPE)));
                data.setRcs_AvailableCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_AVAILABLE_CREDIT_LIMIT)));
                data.setRcs_CreditDays(cursor.getString(cursor.getColumnIndex(CUSTOMER_CREDIT_DAYS)));
                data.setRcs_CustomerShortName(cursor.getString(cursor.getColumnIndex(CUSTOMER_SHORT_NAME)));
                data.setRcs_IsSignatureInvoice(cursor.getString(cursor.getColumnIndex(RCS_ISSIGNATURE_INVOICE)));
                data.setRcs_IsRemarkInvoice(cursor.getString(cursor.getColumnIndex(RCS_ISREMARK_INVOICE)));
                data.setRcs_IsSignatureAR(cursor.getString(cursor.getColumnIndex(RCS_ISSIGNATURE_AR)));
                data.setRcs_IsRemarkAR(cursor.getString(cursor.getColumnIndex(RCS_ISREMARK_AR)));
                data.setRcs_IsRemarkOrderReq(cursor.getString(cursor.getColumnIndex(RCS_ISREMARK_ORDERREQ)));
                data.setIsScheduled(cursor.getString(cursor.getColumnIndex(IS_SCHEDULED)));
                data.setCus_area(cursor.getString(cursor.getColumnIndex(CUS_AREA)));
                data.setCus_type(cursor.getString(cursor.getColumnIndex(CUS_TYPE)));
                data.setCus_RecaptureGeo(cursor.getString(cursor.getColumnIndex(CUS_RECAPTURE_GEO)));
                data.setRcs_SelectionType(cursor.getString(cursor.getColumnIndex(RCS_SELECTION_TYPE)));
                data.setRcs_FencingRadius(cursor.getString(cursor.getColumnIndex(RCS_FENCING_RADIUS)));
                data.setExitStatus(cursor.getString(cursor.getColumnIndex(EXIT_STATUS)));
//                data.setVisit_seqNo(cursor.getString(cursor.getColumnIndex(VISIT_SEQ_NO)));
                data.setVisit_seqNo(cursor.getString(cursor.getColumnIndex("seq_no")));
                data.setIs_order_promo(cursor.getString(cursor.getColumnIndex(RCS_ISORDERPROMO)));
                data.setRcs_OnCallFeatures(cursor.getString(cursor.getColumnIndex(RCS_ON_CALL_FEATURES)));
                data.setCus_enforce_customerselection(cursor.getString(cursor.getColumnIndex(CUS_ENFORCE_CUSTSELECTION)));
                data.setCus_enforce_void(cursor.getString(cursor.getColumnIndex(CUS_ENFORCE_VOID)));
                data.setCusNameArabic(cursor.getString(cursor.getColumnIndex(CUS_NAME_ARABIC)));
                data.setFg_exemption(cursor.getString(cursor.getColumnIndex(FG_EXEMPTION)));
                data.setCashPayEnable(cursor.getString(cursor.getColumnIndex(CASH_PAY_ENABLE)));
                data.setUsed_order_credit_amt(cursor.getString(cursor.getColumnIndex(USEDORDERCREDITAMT)));
                data.setUsed_sales_credit_amt(cursor.getString(cursor.getColumnIndex(USEDSALESCREDITAMT)));
                data.setCustCategoryType(cursor.getString(cursor.getColumnIndex(CUSTCATEGORYTYPE)));
                data.setEnableOrderSign(cursor.getString(cursor.getColumnIndex(ENABLE_ORDER_SIGN)));
                data.setEnableSalesSign(cursor.getString(cursor.getColumnIndex(ENABLE_SALES_SIGN)));
                data.setGroupCode(cursor.getString(cursor.getColumnIndex(GROUP_CODE)));
                data.setGroupName(cursor.getString(cursor.getColumnIndex(GROUP_NAME)));
                data.setAlternateGroupCode(cursor.getString(cursor.getColumnIndex(ALTERNATE_GROUP_CODE)));
                data.setIsaltinvreq(cursor.getString(cursor.getColumnIndex(IS_ALT_INV_REQ)));
                data.setFGSeperate(cursor.getString(cursor.getColumnIndex(RCS_FGSEPERATE)));
                data.setRcs_MinInvoiceValue(cursor.getString(cursor.getColumnIndex(MIN_INVOICE_VALUE)));
                data.setRcs_no_must_sell_itm(cursor.getString(cursor.getColumnIndex(RCS_NO_MUST_SELL_ITM)));
                data.setRcs_enable_pd_approval(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_PD_APPROVAL)));
                data.setOrddata(cursor.getString(cursor.getColumnIndex("orderdata")));
                data.setArdata(cursor.getString(cursor.getColumnIndex("ardata")));
                data.setInvdata(cursor.getString(cursor.getColumnIndex("invdata")));
                data.setCus_end_status(cursor.getString(cursor.getColumnIndex("cus_end_status")));
                data.setCus_area_name(cursor.getString(cursor.getColumnIndex("are_Name")));
                data.setCus_type_name(cursor.getString(cursor.getColumnIndex("Cls_Name")));
                data.setRcs_VoidEnableInsightCustomer(cursor.getString(cursor.getColumnIndex(RCS_VOIDENABLEINSIGHTCUSTOMER)));
                // data.setRcs_enable_price_change_approval(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_PRICE_CHANGE_APPROVAL)));


                customerList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerList;
    }

    public static ArrayList<CustomerDataModel> getAllRouteCustomersWithConditionsForDL(String sch,String sign, String area, String cusType,String type) {

        ArrayList<CustomerDataModel> customerList = new ArrayList<>();
        // Select All Query
        String dds = "(CASE WHEN  )";
        String selectQuery = "";
        if (sch.equals("0")) {
            sch = "";
        }
        if (area.equals("0")) {
            area = "";
        }
        if (cusType.equals("0")) {
            cusType = "";
        }
        if (type.equals("")){
            if (sch.length() > 0 && area.length() > 0 && cusType.length() > 0) {
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " C " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE  " +
                        "   cus_Area  = '" + area + "' AND cus_Type = '" + cusType + "'" +
                        " AND customer_id in(select distinct ord_cusID from tb_recent_order_delivery_header where ord_date_new"+sign+"'" +sch+"')" +
                        " ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            } else if (sch.length() > 0 && area.length() > 0 && cusType.length() == 0) {
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " C " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        " WHERE " +
                        "   cus_Area  = '" + area + "' " +
                        " AND customer_id in(select distinct ord_cusID from tb_recent_order_delivery_header where ord_date_new"+sign+"'"+sch+"')" +
                        "ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            } else if (area.length() > 0 && cusType.length() > 0 && sch.length() == 0) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE cus_area  = '" + area + "' " +
//                        "AND cus_type = '" + cusType + "' " +
//                        " AND customer_id in(select distinct ord_cusID from tb_recent_order_delivery_header where ord_date_new"+sign+"'"+sch+"')" +
//                        "ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " C " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE cus_Area  = '" + area + "' " +
                        "AND cus_Type = '" + cusType + "' ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            } else if (sch.length() > 0 && cusType.length() > 0 && area.length() == 0) {
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " C " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE cus_Type = '" + cusType + "' " +
                        " AND customer_id in(select distinct ord_cusID from tb_recent_order_delivery_header where ord_date_new"+sign+"'"+sch+"')" +
                        "ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            } else if (sch.length() > 0 && cusType.length() == 0 && area.length() == 0) {
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " C " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE customer_id in(select distinct ord_cusID from tb_recent_order_delivery_header where ord_date_new"+sign+"'"+sch+"')" +
                        "ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            } else if (sch.length() == 0 && cusType.length() > 0 && area.length() == 0) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE  cus_type = '" + cusType + "' " +
//                        " AND customer_id in(select distinct ord_cusID from tb_recent_order_delivery_header )" +
//                        "ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " C " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE  cus_Type = '" + cusType + "' " +
                        "ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            } else if (sch.length() == 0 && cusType.length() == 0 && area.length() > 0) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE cus_area  = '" + area + "'" +
//                        " AND customer_id in(select distinct ord_cusID from tb_recent_order_delivery_header )" +
//                        " ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " C " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE cus_Area  = '" + area + "'" +
                        " ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            } else if (sch.length() == 0 && cusType.length() == 0 && area.length() == 0) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + "" +
//                        " AND customer_id in(select distinct ord_cusID from tb_recent_order_delivery_header )" +
//                        " ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " C " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";

                ;
            }
        }else{
            if (sch.length() > 0 && area.length() > 0 && cusType.length() > 0) {
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE "+CUSTOMER_TYPE+" In (" + type + ") " + " " +
                        " AND  cus_Area  = '" + area + "' AND cus_Type = '" + cusType + "'" +
                        " AND customer_id in(select distinct ord_cusID from tb_recent_order_delivery_header where ord_date_new"+sign+"'"+sch+"')" +
                        " ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            } else if (sch.length() > 0 && area.length() > 0 && cusType.length() == 0) {
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE "+CUSTOMER_TYPE+" In (" + type + ") " + " " +
                        " AND  cus_Area  = '" + area + "'" +
                        " AND customer_id in(select distinct ord_cusID from tb_recent_order_delivery_header " +
                        " left outer join tb_Customer_visit_status cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "where ord_date_new"+sign+"'"+sch+"')" +
                        " ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            } else if (area.length() > 0 && cusType.length() > 0 && sch.length() == 0) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE  CUSTOMER_TYPE In (" + type + ") " + " AND cus_area  = '" + area + "' " +
//                        "AND cus_type = '" + cusType + "' " +
//                        " AND customer_id in(select distinct ord_cusID from tb_recent_order_delivery_header)" +
//                        "ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE "+CUSTOMER_TYPE+" In (" + type + ") " + " AND cus_Type = '" + cusType + "' " +
                        " AND  cus_Area  = '" + area + "'" +
                        " ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            } else if (sch.length() > 0 && cusType.length() > 0 && area.length() == 0) {
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE "+CUSTOMER_TYPE+" In (" + type + ") " + " " +
                        " AND cus_Type = '" + cusType + "' " +
                        " AND customer_id in(select distinct ord_cusID from tb_recent_order_delivery_header where ord_date_new"+sign+"'"+sch+"')" +
                        "ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            } else if (sch.length() > 0 && cusType.length() == 0 && area.length() == 0) {
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE  "+CUSTOMER_TYPE+" In (" + type + ") " + "  " +
                        " AND customer_id in(select distinct ord_cusID from tb_recent_order_delivery_header where ord_date_new"+sign+"'"+sch+"')" +
                        "ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            } else if (sch.length() == 0 && cusType.length() > 0 && area.length() == 0) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE  CUSTOMER_TYPE In (" + type + ") " + " AND cus_type = '" + cusType + "' " +
//                        " AND customer_id in(select distinct ord_cusID from tb_recent_order_delivery_header )" +
//                        "ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE  "+CUSTOMER_TYPE+" In (" + type + ") " + " AND cus_Type = '" + cusType + "' " +
                        "ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            } else if (sch.length() == 0 && cusType.length() == 0 && area.length() > 0) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE CUSTOMER_TYPE In (" + type + ") " + " AND cus_area  = '" + area + "'" +
//                        " AND customer_id in(select distinct ord_cusID from tb_recent_order_delivery_header )" +
//                        " ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE "+CUSTOMER_TYPE+" In (" + type + ") " + " AND cus_Area  = '" + area + "'" +
                        " ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            }
            else if (sch.length() == 0 && cusType.length() == 0 && area.length() == 0) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE CUSTOMER_TYPE In (" + type + ") " + " " +
//                        " AND customer_id in(select distinct ord_cusID from tb_recent_order_delivery_header )" +
//                        "ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE "+CUSTOMER_TYPE+" In (" + type + ") " + " ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";

            }
        }
//        if (sch.equals("")){
//            sch = "isScheduled";
//        }
//        if (area.equals("")) {
//            area = "cus_area";
//        }
//        if (cusType.equals("")) {
//            cusType = "cus_type";
//        }


//        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE isScheduled  = ? OR  cus_area  = ? OR cus_type = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Loggable.d("Select Qury: "+selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerDataModel data = new CustomerDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(CUSTOMER_ID)));
                data.setCus_Name(cursor.getString(cursor.getColumnIndex(CUSTOMER_NAME)));
                data.setCus_Code(cursor.getString(cursor.getColumnIndex(CUSTOMER_CODE)));
                data.setCus_Email(cursor.getString(cursor.getColumnIndex(CUSTOMER_EMAIL)));
                data.setCus_Phone(cursor.getString(cursor.getColumnIndex(CUSTOMER_PHONE)));
                data.setCus_Address(cursor.getString(cursor.getColumnIndex(CUSTOMER_ADDRESS)));
                data.setCus_GeoCode(cursor.getString(cursor.getColumnIndex(CUSTOMER_GEOCODE)));
                data.setRcs_TotalCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_TOTAL_CREDIT_LIMIT)));
                data.setRcs_UsedCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_USED_CREDIT_LIMIT)));
                data.setRouteCustomer(cursor.getString(cursor.getColumnIndex(ROUTE_CUSTOMER)));
                data.setIsInvoicing(cursor.getString(cursor.getColumnIndex(ISINVOICING)));
                data.setRcs_IsVAT(cursor.getString(cursor.getColumnIndex(RCS_ISVAT)));
                data.setIsAR(cursor.getString(cursor.getColumnIndex(ISAR)));
                data.setIsSalesJob(cursor.getString(cursor.getColumnIndex(RCS_ISSALESJOB)));
                data.setIsSalesOrder(cursor.getString(cursor.getColumnIndex(ISSALESORDER)));
                data.setIsSalesJob(cursor.getString(cursor.getColumnIndex(RCS_ISSALESJOB)));
                data.setIsMerchandising(cursor.getString(cursor.getColumnIndex(ISMERCHANDISING)));
                data.setIsInvoicing_Sales(cursor.getString(cursor.getColumnIndex(ISINVOICINGSALES)));
                data.setIsInvoicing_GR(cursor.getString(cursor.getColumnIndex(ISINVOICING_GR)));
                data.setIsInvoicing_BR(cursor.getString(cursor.getColumnIndex(ISINVOICING_BR)));
                data.setIsInvoicing_FG(cursor.getString(cursor.getColumnIndex(ISINVOICING_FG)));
                data.setIsAdvPayment(cursor.getString(cursor.getColumnIndex(ISADVPAYMENT)));
                data.setRcs_MerchFeatures(cursor.getString(cursor.getColumnIndex(RCS_MERCHFEATURES)));
                data.setRcs_VoidEnable(cursor.getString(cursor.getColumnIndex(RCS_VOIDENABLE)));
                data.setRcs_EditEnable(cursor.getString(cursor.getColumnIndex(RCS_EDITENABLE)));
                data.setRcs_StockEnable(cursor.getString(cursor.getColumnIndex(RCS_STOCKENABLE)));
                data.setRcs_PaymentTerms(cursor.getString(cursor.getColumnIndex(RCS_PAYMENTTERMS)));
                data.setRcs_Signature(cursor.getString(cursor.getColumnIndex(RCS_SIGNATURE)));
                data.setRcs_RoundAmount(cursor.getString(cursor.getColumnIndex(RCS_ROUNDAMOUNT)));
                data.setRcs_IsInvoiceDraft(cursor.getString(cursor.getColumnIndex(RCS_ISINVOICEDRAFT)));
                data.setRcs_IsPrintOut(cursor.getString(cursor.getColumnIndex(RCS_ISPRINTOUT)));
                data.setTransaction_count(cursor.getString(cursor.getColumnIndex(TRANSACTION_COUNT)));
                data.setRcs_CusType(cursor.getString(cursor.getColumnIndex(CUSTOMER_TYPE)));
                data.setRcs_AvailableCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_AVAILABLE_CREDIT_LIMIT)));
                data.setRcs_CreditDays(cursor.getString(cursor.getColumnIndex(CUSTOMER_CREDIT_DAYS)));
                data.setRcs_CustomerShortName(cursor.getString(cursor.getColumnIndex(CUSTOMER_SHORT_NAME)));
                data.setRcs_IsSignatureInvoice(cursor.getString(cursor.getColumnIndex(RCS_ISSIGNATURE_INVOICE)));
                data.setRcs_IsRemarkInvoice(cursor.getString(cursor.getColumnIndex(RCS_ISREMARK_INVOICE)));
                data.setRcs_IsSignatureAR(cursor.getString(cursor.getColumnIndex(RCS_ISSIGNATURE_AR)));
                data.setRcs_IsRemarkAR(cursor.getString(cursor.getColumnIndex(RCS_ISREMARK_AR)));
                data.setRcs_IsRemarkOrderReq(cursor.getString(cursor.getColumnIndex(RCS_ISREMARK_ORDERREQ)));
                data.setIsScheduled(cursor.getString(cursor.getColumnIndex(IS_SCHEDULED)));
                data.setCus_area(cursor.getString(cursor.getColumnIndex(CUS_AREA)));
                data.setCus_type(cursor.getString(cursor.getColumnIndex(CUS_TYPE)));
                data.setCus_RecaptureGeo(cursor.getString(cursor.getColumnIndex(CUS_RECAPTURE_GEO)));
                data.setRcs_SelectionType(cursor.getString(cursor.getColumnIndex(RCS_SELECTION_TYPE)));
                data.setRcs_FencingRadius(cursor.getString(cursor.getColumnIndex(RCS_FENCING_RADIUS)));
                data.setExitStatus(cursor.getString(cursor.getColumnIndex(EXIT_STATUS)));
                data.setVisit_seqNo(cursor.getString(cursor.getColumnIndex(VISIT_SEQ_NO)));
                data.setIs_order_promo(cursor.getString(cursor.getColumnIndex(RCS_ISORDERPROMO)));
                data.setRcs_OnCallFeatures(cursor.getString(cursor.getColumnIndex(RCS_ON_CALL_FEATURES)));
                data.setCus_enforce_customerselection(cursor.getString(cursor.getColumnIndex(CUS_ENFORCE_CUSTSELECTION)));
                data.setCus_enforce_void(cursor.getString(cursor.getColumnIndex(CUS_ENFORCE_VOID)));
                data.setCusNameArabic(cursor.getString(cursor.getColumnIndex(CUS_NAME_ARABIC)));
                data.setFg_exemption(cursor.getString(cursor.getColumnIndex(FG_EXEMPTION)));
                data.setCashPayEnable(cursor.getString(cursor.getColumnIndex(CASH_PAY_ENABLE)));
                data.setUsed_order_credit_amt(cursor.getString(cursor.getColumnIndex(USEDORDERCREDITAMT)));
                data.setUsed_sales_credit_amt(cursor.getString(cursor.getColumnIndex(USEDSALESCREDITAMT)));
                data.setCustCategoryType(cursor.getString(cursor.getColumnIndex(CUSTCATEGORYTYPE)));
                data.setEnableOrderSign(cursor.getString(cursor.getColumnIndex(ENABLE_ORDER_SIGN)));
                data.setEnableSalesSign(cursor.getString(cursor.getColumnIndex(ENABLE_SALES_SIGN)));
                data.setGroupCode(cursor.getString(cursor.getColumnIndex(GROUP_CODE)));
                data.setGroupName(cursor.getString(cursor.getColumnIndex(GROUP_NAME)));
                data.setAlternateGroupCode(cursor.getString(cursor.getColumnIndex(ALTERNATE_GROUP_CODE)));
                data.setIsaltinvreq(cursor.getString(cursor.getColumnIndex(IS_ALT_INV_REQ)));
                data.setFGSeperate(cursor.getString(cursor.getColumnIndex(RCS_FGSEPERATE)));
                data.setRcs_MinInvoiceValue(cursor.getString(cursor.getColumnIndex(MIN_INVOICE_VALUE)));
                data.setRcs_no_must_sell_itm(cursor.getString(cursor.getColumnIndex(RCS_NO_MUST_SELL_ITM)));
                data.setRcs_enable_pd_approval(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_PD_APPROVAL)));
                data.setOrddata(cursor.getString(cursor.getColumnIndex("orderdata")));
                data.setArdata(cursor.getString(cursor.getColumnIndex("ardata")));
                data.setInvdata(cursor.getString(cursor.getColumnIndex("invdata")));
                data.setCus_end_status(cursor.getString(cursor.getColumnIndex("cus_end_status")));
                data.setCus_area_name(cursor.getString(cursor.getColumnIndex("are_Name")));
                data.setCus_type_name(cursor.getString(cursor.getColumnIndex("Cls_Name")));
                data.setRcs_VoidEnableInsightCustomer(cursor.getString(cursor.getColumnIndex(RCS_VOIDENABLEINSIGHTCUSTOMER)));
                //  data.setRcs_enable_price_change_approval(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_PRICE_CHANGE_APPROVAL)));
                data.setRcs_DelNoteInvoiceType(cursor.getString(cursor.getColumnIndex(RCS_DELNOTEINVOICETYPE)));
                customerList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerList;
    }

    public static int IsCustomerExits(String cusID, SQLiteDatabase db) {

        int isCustomerExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        //   final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isCustomerExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(CUSTOMER_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        //  db.close();
        return isCustomerExits;
    }

    public static int updateTransactionCount(String customerID, String transactionCount) {

        int updated;
        // Open database for Read / Write
        final SQLiteDatabase db = open();

        ContentValues contentValues = new ContentValues();
        contentValues.put(TRANSACTION_COUNT, transactionCount);
        updated = db.update(TABLE_CUSTOMER, contentValues, CUSTOMER_ID + " = ?",
                new String[]{customerID});
        db.close();
        return updated;
    }

    public static int updateUsedCreditLimit(String customerID, String amount) {

        int updated;
        // Open database for Read / Write
        final SQLiteDatabase db = open();

        ContentValues contentValues = new ContentValues();
        contentValues.put(CUSTOMER_USED_CREDIT_LIMIT, amount);
        updated = db.update(TABLE_CUSTOMER, contentValues, CUSTOMER_ID + " = ?",
                new String[]{customerID});
        db.close();
        return updated;
    }

    public static int updateGeoCode(String customerID, String geoCode, String address) {

        int updated;
        // Open database for Read / Write
        final SQLiteDatabase db = open();

        ContentValues contentValues = new ContentValues();
        contentValues.put(CUSTOMER_GEOCODE, geoCode);
        contentValues.put(CUS_RECAPTURE_GEO, "N");
        //contentValues.put(CUSTOMER_ADDRESS, address);
        updated = db.update(TABLE_CUSTOMER, contentValues, CUSTOMER_ID + " = ?",
                new String[]{customerID});
        db.close();
        return updated;
    }

    /*

    public static ArrayList<CustomerDataModel> getAllLoadInCustomers() {

        ArrayList<CustomerDataModel> customerList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + IS_LOAD_IN + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"Y"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerDataModel data = new CustomerDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(CUSTOMER_ID)));
                data.setCus_Name(cursor.getString(cursor.getColumnIndex(CUSTOMER_NAME)));
                data.setCus_Code(cursor.getString(cursor.getColumnIndex(CUSTOMER_CODE)));
                data.setCus_ShortName(cursor.getString(cursor.getColumnIndex(CUSTOMER_SHORT_NAME)));
                data.setCus_ContactPerson(cursor.getString(cursor.getColumnIndex(CUSTOMER_CONTACT_PERSON)));
                data.setCus_ContactEmail(cursor.getString(cursor.getColumnIndex(CUSTOMER_EMAIL)));
                data.setCus_ContactNo(cursor.getString(cursor.getColumnIndex(CUSTOMER_MOBILE)));
                data.setCus_Whatsapp(cursor.getString(cursor.getColumnIndex(CUSTOMER_WHATSAPP)));
                data.setCus_Address(cursor.getString(cursor.getColumnIndex(CUSTOMER_ADDRESS)));
                data.setCus_GeoLoc(cursor.getString(cursor.getColumnIndex(CUSTOMER_GEO_LOC)));
                data.setCus_Type(cursor.getString(cursor.getColumnIndex(CUSTOMER_TYPE)));
                data.setCus_TotalCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_TOTAL_CREDIT_LIMIT)));
                data.setCus_UsedCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_USED_CREDIT_LIMIT)));
                data.setCus_AvailableCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_AVAILABLE_CREDIT_LIMIT)));
                data.setCus_CreditDays(cursor.getString(cursor.getColumnIndex(CUSTOMER_CREDIT_DAYS)));
                data.setIsLoadIn(cursor.getString(cursor.getColumnIndex(IS_LOAD_IN)));
                data.setCus_IsVatEnabled(cursor.getString(cursor.getColumnIndex(CUSTOMER_IS_VAT_ENABLE)));
                data.setTransaction_count(cursor.getString(cursor.getColumnIndex(TRANSACTION_COUNT)));
                customerList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerList;
    }

*/
    public static CustomerDataModel getSingleRouteCustomers(String cusID) {

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        CustomerDataModel data = new CustomerDataModel();
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(CUSTOMER_ID)));
                data.setCus_Name(cursor.getString(cursor.getColumnIndex(CUSTOMER_NAME)));
                data.setCus_Code(cursor.getString(cursor.getColumnIndex(CUSTOMER_CODE)));
                data.setRcs_CustomerShortName(cursor.getString(cursor.getColumnIndex(CUSTOMER_SHORT_NAME)));
//                data.setCus_ContactPerson(cursor.getString(cursor.getColumnIndex(CUSTOMER_CONTACT_PERSON)));
                data.setCus_Email(cursor.getString(cursor.getColumnIndex(CUSTOMER_EMAIL)));
                data.setCus_Phone(cursor.getString(cursor.getColumnIndex(CUSTOMER_PHONE)));
//                data.setCus_Whatsapp(cursor.getString(cursor.getColumnIndex(CUS_WHATSAPP)));
                data.setCus_Address(cursor.getString(cursor.getColumnIndex(CUSTOMER_ADDRESS)));
                data.setCus_GeoCode(cursor.getString(cursor.getColumnIndex(CUSTOMER_GEOCODE)));
                data.setRcs_CusType(cursor.getString(cursor.getColumnIndex(CUSTOMER_TYPE)));
                data.setRcs_TotalCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_TOTAL_CREDIT_LIMIT)));
                data.setRcs_UsedCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_USED_CREDIT_LIMIT)));
                data.setRcs_AvailableCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_AVAILABLE_CREDIT_LIMIT)));
                data.setRcs_CreditDays(cursor.getString(cursor.getColumnIndex(CUSTOMER_CREDIT_DAYS)));
//                data.setIsLoadIn(cursor.getString(cursor.getColumnIndex(IS_LOAD_IN)));
//                data.setCus_IsVatEnabled(cursor.getString(cursor.getColumnIndex(CUSTOMER_IS_VAT_ENABLE)));
//                data.setCus_IsInvoiceEnabled(cursor.getString(cursor.getColumnIndex(CUSTOMER_IS_INVOICE_ENABLE)));
                data.setTransaction_count(cursor.getString(cursor.getColumnIndex(TRANSACTION_COUNT)));
                data.setRcs_SelectionType(cursor.getString(cursor.getColumnIndex(RCS_SELECTION_TYPE)));
                data.setCus_RecaptureGeo(cursor.getString(cursor.getColumnIndex(CUS_RECAPTURE_GEO)));
                data.setRcs_FencingRadius(cursor.getString(cursor.getColumnIndex(RCS_FENCING_RADIUS)));
                data.setIsScheduled(cursor.getString(cursor.getColumnIndex(IS_SCHEDULED)));
                data.setRcs_FencingRadius(cursor.getString(cursor.getColumnIndex(RCS_FENCING_RADIUS)));
                data.setCus_type(cursor.getString(cursor.getColumnIndex(CUS_TYPE)));
                data.setRcs_NoOfInvoice(cursor.getString(cursor.getColumnIndex(RCS_NOOFINVOICE)));
                data.setCus_hold(cursor.getString(cursor.getColumnIndex(CUS_HOLD)));
                data.setRcs_OnCallFeatures(cursor.getString(cursor.getColumnIndex(RCS_ON_CALL_FEATURES)));
                data.setCus_enforce_customerselection(cursor.getString(cursor.getColumnIndex(CUS_ENFORCE_CUSTSELECTION)));
                data.setCus_enforce_void(cursor.getString(cursor.getColumnIndex(CUS_ENFORCE_VOID)));
                data.setCusNameArabic(cursor.getString(cursor.getColumnIndex(CUS_NAME_ARABIC)));
                data.setCusTypeArabic(cursor.getString(cursor.getColumnIndex(CUS_TYPE_ARABIC)));
                data.setFg_exemption(cursor.getString(cursor.getColumnIndex(FG_EXEMPTION)));
                data.setCashPayEnable(cursor.getString(cursor.getColumnIndex(CASH_PAY_ENABLE)));
                data.setUsed_order_credit_amt(cursor.getString(cursor.getColumnIndex(USEDORDERCREDITAMT)));
                data.setUsed_sales_credit_amt(cursor.getString(cursor.getColumnIndex(USEDSALESCREDITAMT)));
                data.setCustCategoryType(cursor.getString(cursor.getColumnIndex(CUSTCATEGORYTYPE)));
                data.setEnableOrderSign(cursor.getString(cursor.getColumnIndex(ENABLE_ORDER_SIGN)));
                data.setEnableSalesSign(cursor.getString(cursor.getColumnIndex(ENABLE_SALES_SIGN)));
                data.setGroupCode(cursor.getString(cursor.getColumnIndex(GROUP_CODE)));
                data.setGroupName(cursor.getString(cursor.getColumnIndex(GROUP_NAME)));
                data.setAlternateGroupCode(cursor.getString(cursor.getColumnIndex(ALTERNATE_GROUP_CODE)));
                data.setIsaltinvreq(cursor.getString(cursor.getColumnIndex(IS_ALT_INV_REQ)));
                data.setFGSeperate(cursor.getString(cursor.getColumnIndex(RCS_FGSEPERATE)));
                data.setNegativeInvoiceAmt(cursor.getString(cursor.getColumnIndex(NEGATIVEINVOICEAMT)));
                data.setEnableInsight(cursor.getString(cursor.getColumnIndex(ENABLEINSIGHT)));
                data.setRcs_MinInvoiceValue(cursor.getString(cursor.getColumnIndex(MIN_INVOICE_VALUE)));
                data.setRcs_no_must_sell_itm(cursor.getString(cursor.getColumnIndex(RCS_NO_MUST_SELL_ITM)));
                data.setRcs_enable_pd_approval(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_PD_APPROVAL)));
                //data.setRcs_enable_price_change_approval(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_PRICE_CHANGE_APPROVAL)));
                data.setRcs_Grace_days(cursor.getString(cursor.getColumnIndex(RCS_GRACE_PERIOD)));
                data.setRcs_Grace_Amount(cursor.getString(cursor.getColumnIndex(RCS_GRACE_AMOUNT)));
                data.setCsh_TRN(cursor.getString(cursor.getColumnIndex(CSH_TRN)));
                data.setCusAddressArabic(cursor.getString(cursor.getColumnIndex(CUS_ADDRESS_ARABIC)));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return data;
    }


    public static CustomerDataModel getSingleCustomerType(String cusID) {

        CustomerDataModel model = new CustomerDataModel();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                model.setRcs_CusType(cursor.getString(cursor.getColumnIndex(CUSTOMER_TYPE)));
                model.setRcs_CreditDays(cursor.getString(cursor.getColumnIndex(CUSTOMER_CREDIT_DAYS)));
                model.setRcs_TotalCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_TOTAL_CREDIT_LIMIT)));
                model.setRcs_AvailableCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_AVAILABLE_CREDIT_LIMIT)));
                model.setRcs_UsedCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_USED_CREDIT_LIMIT)));
                model.setCus_RecaptureGeo(cursor.getString(cursor.getColumnIndex(CUS_RECAPTURE_GEO)));
                model.setCus_GeoCode(cursor.getString(cursor.getColumnIndex(CUSTOMER_GEOCODE)));
                model.setCus_Code(cursor.getString(cursor.getColumnIndex(CUSTOMER_CODE)));
                model.setCus_Name(cursor.getString(cursor.getColumnIndex(CUSTOMER_NAME)));
                model.setRcs_SelectionType(cursor.getString(cursor.getColumnIndex(RCS_SELECTION_TYPE)));
                model.setRcs_FencingRadius(cursor.getString(cursor.getColumnIndex(RCS_FENCING_RADIUS)));
                model.setIsScheduled(cursor.getString(cursor.getColumnIndex(IS_SCHEDULED)));
                model.setIs_order_promo(cursor.getString(cursor.getColumnIndex(RCS_ISORDERPROMO)));
                model.setRcs_FencingRadius(cursor.getString(cursor.getColumnIndex(RCS_FENCING_RADIUS)));
                model.setRcs_OnCallFeatures(cursor.getString(cursor.getColumnIndex(RCS_ON_CALL_FEATURES)));
                model.setCus_enforce_customerselection(cursor.getString(cursor.getColumnIndex(CUS_ENFORCE_CUSTSELECTION)));
                model.setCus_enforce_void(cursor.getString(cursor.getColumnIndex(CUS_ENFORCE_VOID)));
                model.setCusNameArabic(cursor.getString(cursor.getColumnIndex(CUS_NAME_ARABIC)));
                model.setRcs_NoOfInvoice(cursor.getString(cursor.getColumnIndex(RCS_NOOFINVOICE)));
                model.setFg_exemption(cursor.getString(cursor.getColumnIndex(FG_EXEMPTION)));
                model.setCashPayEnable(cursor.getString(cursor.getColumnIndex(CASH_PAY_ENABLE)));
                model.setEnableSuggOrder(cursor.getString(cursor.getColumnIndex(ENABLE_SUGGEST_ORD)));
                model.setUsed_order_credit_amt(cursor.getString(cursor.getColumnIndex(USEDORDERCREDITAMT)));
                model.setUsed_sales_credit_amt(cursor.getString(cursor.getColumnIndex(USEDSALESCREDITAMT)));
                model.setCustCategoryType(cursor.getString(cursor.getColumnIndex(CUSTCATEGORYTYPE)));
//                model.setINVOICE_MODE(cursor.getString(cursor.getColumnIndex(INVOICE_MODE)));

                model.setIsAR(cursor.getString(cursor.getColumnIndex(ISAR)));
                model.setIsSalesOrder(cursor.getString(cursor.getColumnIndex(ISSALESORDER)));
                model.setIsSalesJob(cursor.getString(cursor.getColumnIndex(RCS_ISSALESJOB)));
                model.setIsMerchandising(cursor.getString(cursor.getColumnIndex(ISMERCHANDISING)));
                model.setIsInvoicing_Sales(cursor.getString(cursor.getColumnIndex(ISINVOICINGSALES)));
                model.setIsInvoicing_GR(cursor.getString(cursor.getColumnIndex(ISINVOICING_GR)));
                model.setIsInvoicing_BR(cursor.getString(cursor.getColumnIndex(ISINVOICING_BR)));
                model.setIsInvoicing_FG(cursor.getString(cursor.getColumnIndex(ISINVOICING_FG)));
                model.setIsAdvPayment(cursor.getString(cursor.getColumnIndex(ISADVPAYMENT)));
                model.setRcs_MerchFeatures(cursor.getString(cursor.getColumnIndex(RCS_MERCHFEATURES)));
                model.setIsAdvPayment(cursor.getString(cursor.getColumnIndex(ISADVPAYMENT)));
                model.setRcs_MerchFeatures(cursor.getString(cursor.getColumnIndex(RCS_MERCHFEATURES)));
                model.setEnableOrderSign(cursor.getString(cursor.getColumnIndex(ENABLE_ORDER_SIGN)));
                model.setEnableSalesSign(cursor.getString(cursor.getColumnIndex(ENABLE_SALES_SIGN)));
                model.setGroupCode(cursor.getString(cursor.getColumnIndex(GROUP_CODE)));
                model.setGroupName(cursor.getString(cursor.getColumnIndex(GROUP_NAME)));
                model.setAlternateGroupCode(cursor.getString(cursor.getColumnIndex(ALTERNATE_GROUP_CODE)));
                model.setIsaltinvreq(cursor.getString(cursor.getColumnIndex(IS_ALT_INV_REQ)));
                model.setPaymentModes(cursor.getString(cursor.getColumnIndex(RCS_PAYMENTMODES)));
                model.setFGSeperate(cursor.getString(cursor.getColumnIndex(RCS_FGSEPERATE)));
                model.setGRSettings(cursor.getString(cursor.getColumnIndex(GR_SETTINGS)));
                model.setBRSettings(cursor.getString(cursor.getColumnIndex(BR_SETTINGS)));
                model.setIsFS(cursor.getString(cursor.getColumnIndex(IS_FS)));
                model.setRcs_FSFeatures(cursor.getString(cursor.getColumnIndex(RCS_FS_FEATURES)));
                model.setNegativeInvoiceAmt(cursor.getString(cursor.getColumnIndex(NEGATIVEINVOICEAMT)));
                model.setEnableInsight(cursor.getString(cursor.getColumnIndex(ENABLEINSIGHT)));
                model.setRcs_CustomerProfileSettings(cursor.getString(cursor.getColumnIndex(RCS_CUSPROFILESETTINGS)));
                model.setRcs_MinInvoiceValue(cursor.getString(cursor.getColumnIndex(MIN_INVOICE_VALUE)));
                model.setRcs_no_must_sell_itm(cursor.getString(cursor.getColumnIndex(RCS_NO_MUST_SELL_ITM)));
                model.setRcs_IsVAT(cursor.getString(cursor.getColumnIndex(RCS_ISVAT)));
                model.setRcs_enable_pd_approval(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_PD_APPROVAL)));
                //model.setRcs_enable_price_change_approval(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_PRICE_CHANGE_APPROVAL)));

                model.setRcs_enable_price_change(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_PRICE_CHANGE)));
                model.setRcs_EnableOrdPriceChange(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_ORD_PRICE_CHANGE)));
                model.setRcs_EnableDelPriceChange(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_DEL_PRICE_CHANGE)));
                model.setOrderMinValue(cursor.getString(cursor.getColumnIndex(ORDER_MIN_VALUE)));
                model.setIsActivityManagement(cursor.getString(cursor.getColumnIndex(ISACTIVITYMANAGEMENT)));
                model.setIsCustomerService(cursor.getString(cursor.getColumnIndex(ISCUSTOMERSERVICE)));
                model.setAR_HC_Rcpt_imgMand(cursor.getString(cursor.getColumnIndex(AR_HC_RCPT_IMG_MAND)));
                model.setAR_CH_Rcpt_imgMand(cursor.getString(cursor.getColumnIndex(AR_CH_RCPT_IMG_MAND)));
                model.setAR_OP_Rcpt_imgMand(cursor.getString(cursor.getColumnIndex(AR_OP_RCPT_IMG_MAND)));
                model.setAR_POS_Rcpt_imgMand(cursor.getString(cursor.getColumnIndex(AR_POS_RCPT_IMG_MAND)));
                model.setINV_HCRcpt_img_Mand(cursor.getString(cursor.getColumnIndex(INV_HC_RCPT_IMG_MAND)));
                model.setINV_OPRcpt_img_Mand(cursor.getString(cursor.getColumnIndex(INV_OP_RCPT_IMG_MAND)));
                model.setINV_POSRcpt_img_Mand(cursor.getString(cursor.getColumnIndex(INV_POS_RCPT_IMG_MAND)));
                model.setEnableSuggestedOrd(cursor.getString(cursor.getColumnIndex(ENABLE_SUGGESTED_ORDER)));
                model.setEnableSuggestedSales(cursor.getString(cursor.getColumnIndex(ENABLE_SUGGESTED_SALES)));
                model.setEnableQuotation(cursor.getString(cursor.getColumnIndex(ENABLE_QUOTATION)));
                model.setRcs_EnableRecentOrder(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_ORDER)));
                model.setRcs_EnableRecentSales(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_SALES)));
                model.setRcs_VoidEnable(cursor.getString(cursor.getColumnIndex(RCS_VOIDENABLE)));
                model.setRcs_VoidEnableInsightCustomer(cursor.getString(cursor.getColumnIndex(RCS_VOIDENABLEINSIGHTCUSTOMER)));
                model.setIs_coupon(cursor.getString(cursor.getColumnIndex(RCS_IS_COUPON)));
                model.setRcs_IsMustSellApproval(cursor.getString(cursor.getColumnIndex(IS_MUST_SELL_APPROVAL)));
                model.setRcs_InsightCustomerSettings(cursor.getString(cursor.getColumnIndex(RCS_CUS_INSIGHT)));
                model.setRcs_EnableFreeSampleOrder(cursor.getString(cursor.getColumnIndex(RCS_ENABLEFREESAMPLEORDER)));
                model.setRcs_enforce_buy_back_free(cursor.getString(cursor.getColumnIndex(RCS_ENFORECE_BUY_BACK_FREE)));
                model.setEnable_instant_delivery(cursor.getString(cursor.getColumnIndex(ENABLEINSTANTDELIVERY)));
                model.setRcs_option_for_full_delivery(cursor.getString(cursor.getColumnIndex(RCS_OPTION_FOR_FULL_DELIVERY)));
                model.setRcs_Grace_Amount(cursor.getString(cursor.getColumnIndex(RCS_GRACE_AMOUNT)));
                model.setRcs_Grace_days(cursor.getString(cursor.getColumnIndex(RCS_GRACE_PERIOD)));
                model.setEnable_cash_deposit(cursor.getString(cursor.getColumnIndex(ENABLE_CASH_DEPOSIT)));
                model.setRcs_EnableFreeSampleOrderApproval(cursor.getString(cursor.getColumnIndex(RCS_ENABLEFREESAMPLEORDERAPPROVAL)));
                model.setRcs_SecurityDepositApproval(cursor.getString(cursor.getColumnIndex(RCS_SECURITYDEPOSITAPPROVAL)));
                model.setRcs_MinSalesValue(cursor.getString(cursor.getColumnIndex(RCS_MINSALEVALUE)));
             //   model.setRcs_EnableRdcInvcountHCAR(cursor.getString(cursor.getColumnIndex(RCS_ENABLERDCINVCOUNTHCAR)));
                model.setIsDelivery(cursor.getString(cursor.getColumnIndex(IS_DELIVERY)));
                model.setIsReturn(cursor.getString(cursor.getColumnIndex(IS_RETURN)));
                model.setRcs_IsSignatureInvoice(cursor.getString(cursor.getColumnIndex(RCS_ISSIGNATURE_INVOICE)));
                model.setRcs_IsRemarkInvoice(cursor.getString(cursor.getColumnIndex(RCS_ISREMARK_INVOICE)));
                model.setRCS_IsAttachmentsInvoice(cursor.getString(cursor.getColumnIndex(RCS_IS_ATTACHINVOICE)));
                model.setEnableLPONumber(cursor.getString(cursor.getColumnIndex(ENABLELPONUMBER)));
                model.setRcs_EnableMultipleCurrencyAR(cursor.getString(cursor.getColumnIndex(RCS_ENABLEMULTIPLECURRENCYAR)));
                model.setRcs_EnableMultipleCurrencySL(cursor.getString(cursor.getColumnIndex(RCS_ENABLEMULTIPLECURRENCYSL)));
                model.setCsh_DueDateSettings(cursor.getString(cursor.getColumnIndex(CSH_DUEDATESETTINGS)));
                model.setRcs_EnableAsset(cursor.getString(cursor.getColumnIndex(RCS_ENABLEASSET)));
                model.setRcs_AssetFeatures(cursor.getString(cursor.getColumnIndex(RCS_ASSETFEATURES)));
                model.setRcs_EnableRetPriceChange(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_RET_REQ_PRICE_CHANGE)));
                model.setRcs_EnableRetPriceChangeApproval(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_RET_REQ_PRICE_CHANGE_APPROVAL)));
                model.setRcs_AvailableCreditLimitPercentage(cursor.getString(cursor.getColumnIndex(RCS_AVAILABLE_CREDIT_LIMIT_PERCENTAGE)));
                model.setRcs_SalesInvoiceOptions(cursor.getString(cursor.getColumnIndex(RCS_SALES_INVOICE_OPTION)));
                model.setIs_BottleReturn(cursor.getString(cursor.getColumnIndex(RCS_IS_EMPTYBOTTLE)));
                model.setRcs_AutoAllctnCouponRedeem(cursor.getString(cursor.getColumnIndex(RCS_AUTOALLCTNCOUPONREDEEM)));
                model.setCsh_id(cursor.getString(cursor.getColumnIndex(CSH_ID)));
                model.setRcs_EnableOfflineActions(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_OFFLINE_ACTIONS)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static CustomerDataModel getSingleCustomerTypeDb(SQLiteDatabase dbOuter,String cusID) {

        CustomerDataModel model = new CustomerDataModel();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = dbOuter;
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                model.setRcs_CusType(cursor.getString(cursor.getColumnIndex(CUSTOMER_TYPE)));
                model.setRcs_CreditDays(cursor.getString(cursor.getColumnIndex(CUSTOMER_CREDIT_DAYS)));
                model.setRcs_TotalCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_TOTAL_CREDIT_LIMIT)));
                model.setRcs_AvailableCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_AVAILABLE_CREDIT_LIMIT)));
                model.setRcs_UsedCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_USED_CREDIT_LIMIT)));
                model.setCus_RecaptureGeo(cursor.getString(cursor.getColumnIndex(CUS_RECAPTURE_GEO)));
                model.setCus_GeoCode(cursor.getString(cursor.getColumnIndex(CUSTOMER_GEOCODE)));
                model.setCus_Code(cursor.getString(cursor.getColumnIndex(CUSTOMER_CODE)));
                model.setCus_Name(cursor.getString(cursor.getColumnIndex(CUSTOMER_NAME)));
                model.setRcs_SelectionType(cursor.getString(cursor.getColumnIndex(RCS_SELECTION_TYPE)));
                model.setRcs_FencingRadius(cursor.getString(cursor.getColumnIndex(RCS_FENCING_RADIUS)));
                model.setIsScheduled(cursor.getString(cursor.getColumnIndex(IS_SCHEDULED)));
                model.setIs_order_promo(cursor.getString(cursor.getColumnIndex(RCS_ISORDERPROMO)));
                model.setRcs_FencingRadius(cursor.getString(cursor.getColumnIndex(RCS_FENCING_RADIUS)));
                model.setRcs_OnCallFeatures(cursor.getString(cursor.getColumnIndex(RCS_ON_CALL_FEATURES)));
                model.setCus_enforce_customerselection(cursor.getString(cursor.getColumnIndex(CUS_ENFORCE_CUSTSELECTION)));
                model.setCus_enforce_void(cursor.getString(cursor.getColumnIndex(CUS_ENFORCE_VOID)));
                model.setCusNameArabic(cursor.getString(cursor.getColumnIndex(CUS_NAME_ARABIC)));
                model.setRcs_NoOfInvoice(cursor.getString(cursor.getColumnIndex(RCS_NOOFINVOICE)));
                model.setFg_exemption(cursor.getString(cursor.getColumnIndex(FG_EXEMPTION)));
                model.setCashPayEnable(cursor.getString(cursor.getColumnIndex(CASH_PAY_ENABLE)));
                model.setEnableSuggOrder(cursor.getString(cursor.getColumnIndex(ENABLE_SUGGEST_ORD)));
                model.setUsed_order_credit_amt(cursor.getString(cursor.getColumnIndex(USEDORDERCREDITAMT)));
                model.setUsed_sales_credit_amt(cursor.getString(cursor.getColumnIndex(USEDSALESCREDITAMT)));
                model.setCustCategoryType(cursor.getString(cursor.getColumnIndex(CUSTCATEGORYTYPE)));
//                model.setINVOICE_MODE(cursor.getString(cursor.getColumnIndex(INVOICE_MODE)));

                model.setIsAR(cursor.getString(cursor.getColumnIndex(ISAR)));
                model.setIsSalesOrder(cursor.getString(cursor.getColumnIndex(ISSALESORDER)));
                model.setIsSalesJob(cursor.getString(cursor.getColumnIndex(RCS_ISSALESJOB)));
                model.setIsMerchandising(cursor.getString(cursor.getColumnIndex(ISMERCHANDISING)));
                model.setIsInvoicing_Sales(cursor.getString(cursor.getColumnIndex(ISINVOICINGSALES)));
                model.setIsInvoicing_GR(cursor.getString(cursor.getColumnIndex(ISINVOICING_GR)));
                model.setIsInvoicing_BR(cursor.getString(cursor.getColumnIndex(ISINVOICING_BR)));
                model.setIsInvoicing_FG(cursor.getString(cursor.getColumnIndex(ISINVOICING_FG)));
                model.setIsAdvPayment(cursor.getString(cursor.getColumnIndex(ISADVPAYMENT)));
                model.setRcs_MerchFeatures(cursor.getString(cursor.getColumnIndex(RCS_MERCHFEATURES)));
                model.setIsAdvPayment(cursor.getString(cursor.getColumnIndex(ISADVPAYMENT)));
                model.setRcs_MerchFeatures(cursor.getString(cursor.getColumnIndex(RCS_MERCHFEATURES)));
                model.setEnableOrderSign(cursor.getString(cursor.getColumnIndex(ENABLE_ORDER_SIGN)));
                model.setEnableSalesSign(cursor.getString(cursor.getColumnIndex(ENABLE_SALES_SIGN)));
                model.setGroupCode(cursor.getString(cursor.getColumnIndex(GROUP_CODE)));
                model.setGroupName(cursor.getString(cursor.getColumnIndex(GROUP_NAME)));
                model.setAlternateGroupCode(cursor.getString(cursor.getColumnIndex(ALTERNATE_GROUP_CODE)));
                model.setIsaltinvreq(cursor.getString(cursor.getColumnIndex(IS_ALT_INV_REQ)));
                model.setPaymentModes(cursor.getString(cursor.getColumnIndex(RCS_PAYMENTMODES)));
                model.setFGSeperate(cursor.getString(cursor.getColumnIndex(RCS_FGSEPERATE)));
                model.setGRSettings(cursor.getString(cursor.getColumnIndex(GR_SETTINGS)));
                model.setBRSettings(cursor.getString(cursor.getColumnIndex(BR_SETTINGS)));
                model.setIsFS(cursor.getString(cursor.getColumnIndex(IS_FS)));
                model.setRcs_FSFeatures(cursor.getString(cursor.getColumnIndex(RCS_FS_FEATURES)));
                model.setNegativeInvoiceAmt(cursor.getString(cursor.getColumnIndex(NEGATIVEINVOICEAMT)));
                model.setEnableInsight(cursor.getString(cursor.getColumnIndex(ENABLEINSIGHT)));
                model.setRcs_CustomerProfileSettings(cursor.getString(cursor.getColumnIndex(RCS_CUSPROFILESETTINGS)));
                model.setRcs_MinInvoiceValue(cursor.getString(cursor.getColumnIndex(MIN_INVOICE_VALUE)));
                model.setRcs_no_must_sell_itm(cursor.getString(cursor.getColumnIndex(RCS_NO_MUST_SELL_ITM)));
                model.setRcs_IsVAT(cursor.getString(cursor.getColumnIndex(RCS_ISVAT)));
                model.setRcs_enable_pd_approval(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_PD_APPROVAL)));
                //model.setRcs_enable_price_change_approval(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_PRICE_CHANGE_APPROVAL)));

                model.setRcs_enable_price_change(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_PRICE_CHANGE)));
                model.setRcs_EnableOrdPriceChange(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_ORD_PRICE_CHANGE)));
                model.setRcs_EnableDelPriceChange(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_DEL_PRICE_CHANGE)));
                model.setOrderMinValue(cursor.getString(cursor.getColumnIndex(ORDER_MIN_VALUE)));
                model.setIsActivityManagement(cursor.getString(cursor.getColumnIndex(ISACTIVITYMANAGEMENT)));
                model.setIsCustomerService(cursor.getString(cursor.getColumnIndex(ISCUSTOMERSERVICE)));
                model.setAR_HC_Rcpt_imgMand(cursor.getString(cursor.getColumnIndex(AR_HC_RCPT_IMG_MAND)));
                model.setAR_CH_Rcpt_imgMand(cursor.getString(cursor.getColumnIndex(AR_CH_RCPT_IMG_MAND)));
                model.setAR_OP_Rcpt_imgMand(cursor.getString(cursor.getColumnIndex(AR_OP_RCPT_IMG_MAND)));
                model.setAR_POS_Rcpt_imgMand(cursor.getString(cursor.getColumnIndex(AR_POS_RCPT_IMG_MAND)));
                model.setINV_HCRcpt_img_Mand(cursor.getString(cursor.getColumnIndex(INV_HC_RCPT_IMG_MAND)));
                model.setINV_OPRcpt_img_Mand(cursor.getString(cursor.getColumnIndex(INV_OP_RCPT_IMG_MAND)));
                model.setINV_POSRcpt_img_Mand(cursor.getString(cursor.getColumnIndex(INV_POS_RCPT_IMG_MAND)));
                model.setEnableSuggestedOrd(cursor.getString(cursor.getColumnIndex(ENABLE_SUGGESTED_ORDER)));
                model.setEnableSuggestedSales(cursor.getString(cursor.getColumnIndex(ENABLE_SUGGESTED_SALES)));
                model.setEnableQuotation(cursor.getString(cursor.getColumnIndex(ENABLE_QUOTATION)));
                model.setRcs_EnableRecentOrder(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_ORDER)));
                model.setRcs_EnableRecentSales(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_SALES)));
                model.setRcs_VoidEnable(cursor.getString(cursor.getColumnIndex(RCS_VOIDENABLE)));
                model.setRcs_VoidEnableInsightCustomer(cursor.getString(cursor.getColumnIndex(RCS_VOIDENABLEINSIGHTCUSTOMER)));
                model.setIs_coupon(cursor.getString(cursor.getColumnIndex(RCS_IS_COUPON)));
                model.setRcs_IsMustSellApproval(cursor.getString(cursor.getColumnIndex(IS_MUST_SELL_APPROVAL)));
                model.setRcs_InsightCustomerSettings(cursor.getString(cursor.getColumnIndex(RCS_CUS_INSIGHT)));
                model.setRcs_EnableFreeSampleOrder(cursor.getString(cursor.getColumnIndex(RCS_ENABLEFREESAMPLEORDER)));
                model.setRcs_enforce_buy_back_free(cursor.getString(cursor.getColumnIndex(RCS_ENFORECE_BUY_BACK_FREE)));
                model.setEnable_instant_delivery(cursor.getString(cursor.getColumnIndex(ENABLEINSTANTDELIVERY)));
                model.setRcs_option_for_full_delivery(cursor.getString(cursor.getColumnIndex(RCS_OPTION_FOR_FULL_DELIVERY)));
                model.setRcs_Grace_Amount(cursor.getString(cursor.getColumnIndex(RCS_GRACE_AMOUNT)));
                model.setRcs_Grace_days(cursor.getString(cursor.getColumnIndex(RCS_GRACE_PERIOD)));
                model.setEnable_cash_deposit(cursor.getString(cursor.getColumnIndex(ENABLE_CASH_DEPOSIT)));
                model.setRcs_EnableFreeSampleOrderApproval(cursor.getString(cursor.getColumnIndex(RCS_ENABLEFREESAMPLEORDERAPPROVAL)));
                model.setRcs_SecurityDepositApproval(cursor.getString(cursor.getColumnIndex(RCS_SECURITYDEPOSITAPPROVAL)));
                model.setRcs_MinSalesValue(cursor.getString(cursor.getColumnIndex(RCS_MINSALEVALUE)));
                //   model.setRcs_EnableRdcInvcountHCAR(cursor.getString(cursor.getColumnIndex(RCS_ENABLERDCINVCOUNTHCAR)));
                model.setIsDelivery(cursor.getString(cursor.getColumnIndex(IS_DELIVERY)));
                model.setIsReturn(cursor.getString(cursor.getColumnIndex(IS_RETURN)));
                model.setRcs_IsSignatureInvoice(cursor.getString(cursor.getColumnIndex(RCS_ISSIGNATURE_INVOICE)));
                model.setRcs_IsRemarkInvoice(cursor.getString(cursor.getColumnIndex(RCS_ISREMARK_INVOICE)));
                model.setRCS_IsAttachmentsInvoice(cursor.getString(cursor.getColumnIndex(RCS_IS_ATTACHINVOICE)));
                model.setEnableLPONumber(cursor.getString(cursor.getColumnIndex(ENABLELPONUMBER)));
                model.setRcs_EnableMultipleCurrencyAR(cursor.getString(cursor.getColumnIndex(RCS_ENABLEMULTIPLECURRENCYAR)));
                model.setRcs_EnableMultipleCurrencySL(cursor.getString(cursor.getColumnIndex(RCS_ENABLEMULTIPLECURRENCYSL)));
                model.setCsh_DueDateSettings(cursor.getString(cursor.getColumnIndex(CSH_DUEDATESETTINGS)));
                model.setRcs_EnableAsset(cursor.getString(cursor.getColumnIndex(RCS_ENABLEASSET)));
                model.setRcs_AssetFeatures(cursor.getString(cursor.getColumnIndex(RCS_ASSETFEATURES)));
                model.setRcs_EnableRetPriceChange(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_RET_REQ_PRICE_CHANGE)));
                model.setRcs_EnableRetPriceChangeApproval(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_RET_REQ_PRICE_CHANGE_APPROVAL)));
                model.setRcs_AvailableCreditLimitPercentage(cursor.getString(cursor.getColumnIndex(RCS_AVAILABLE_CREDIT_LIMIT_PERCENTAGE)));
                model.setRcs_SalesInvoiceOptions(cursor.getString(cursor.getColumnIndex(RCS_SALES_INVOICE_OPTION)));
                model.setIs_BottleReturn(cursor.getString(cursor.getColumnIndex(RCS_IS_EMPTYBOTTLE)));
                model.setRcs_AutoAllctnCouponRedeem(cursor.getString(cursor.getColumnIndex(RCS_AUTOALLCTNCOUPONREDEEM)));
                model.setCsh_id(cursor.getString(cursor.getColumnIndex(CSH_ID)));
                model.setRcs_EnableOfflineActions(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_OFFLINE_ACTIONS)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return model;
    }
    @SuppressLint("Range")
    public static CustomerDataModel getSingleCustomerType(SQLiteDatabase db, String cusID) {

        CustomerDataModel model = new CustomerDataModel();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                model.setRcs_CusType(cursor.getString(cursor.getColumnIndex(CUSTOMER_TYPE)));
                model.setRcs_CreditDays(cursor.getString(cursor.getColumnIndex(CUSTOMER_CREDIT_DAYS)));
                model.setRcs_TotalCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_TOTAL_CREDIT_LIMIT)));
                model.setRcs_AvailableCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_AVAILABLE_CREDIT_LIMIT)));
                model.setRcs_UsedCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_USED_CREDIT_LIMIT)));
                model.setCus_RecaptureGeo(cursor.getString(cursor.getColumnIndex(CUS_RECAPTURE_GEO)));
                model.setCus_GeoCode(cursor.getString(cursor.getColumnIndex(CUSTOMER_GEOCODE)));
                model.setCus_Code(cursor.getString(cursor.getColumnIndex(CUSTOMER_CODE)));
                model.setCus_Name(cursor.getString(cursor.getColumnIndex(CUSTOMER_NAME)));
                model.setRcs_SelectionType(cursor.getString(cursor.getColumnIndex(RCS_SELECTION_TYPE)));
                model.setRcs_FencingRadius(cursor.getString(cursor.getColumnIndex(RCS_FENCING_RADIUS)));
                model.setIsScheduled(cursor.getString(cursor.getColumnIndex(IS_SCHEDULED)));
                model.setIs_order_promo(cursor.getString(cursor.getColumnIndex(RCS_ISORDERPROMO)));
                model.setRcs_FencingRadius(cursor.getString(cursor.getColumnIndex(RCS_FENCING_RADIUS)));
                model.setRcs_OnCallFeatures(cursor.getString(cursor.getColumnIndex(RCS_ON_CALL_FEATURES)));
                model.setCus_enforce_customerselection(cursor.getString(cursor.getColumnIndex(CUS_ENFORCE_CUSTSELECTION)));
                model.setCus_enforce_void(cursor.getString(cursor.getColumnIndex(CUS_ENFORCE_VOID)));
                model.setCusNameArabic(cursor.getString(cursor.getColumnIndex(CUS_NAME_ARABIC)));
                model.setRcs_NoOfInvoice(cursor.getString(cursor.getColumnIndex(RCS_NOOFINVOICE)));
                model.setFg_exemption(cursor.getString(cursor.getColumnIndex(FG_EXEMPTION)));
                model.setCashPayEnable(cursor.getString(cursor.getColumnIndex(CASH_PAY_ENABLE)));
                model.setEnableSuggOrder(cursor.getString(cursor.getColumnIndex(ENABLE_SUGGEST_ORD)));
                model.setUsed_order_credit_amt(cursor.getString(cursor.getColumnIndex(USEDORDERCREDITAMT)));
                model.setUsed_sales_credit_amt(cursor.getString(cursor.getColumnIndex(USEDSALESCREDITAMT)));
                model.setCustCategoryType(cursor.getString(cursor.getColumnIndex(CUSTCATEGORYTYPE)));
//                model.setINVOICE_MODE(cursor.getString(cursor.getColumnIndex(INVOICE_MODE)));

                model.setIsAR(cursor.getString(cursor.getColumnIndex(ISAR)));
                model.setIsSalesOrder(cursor.getString(cursor.getColumnIndex(ISSALESORDER)));
                model.setIsSalesJob(cursor.getString(cursor.getColumnIndex(RCS_ISSALESJOB)));
                model.setIsMerchandising(cursor.getString(cursor.getColumnIndex(ISMERCHANDISING)));
                model.setIsInvoicing_Sales(cursor.getString(cursor.getColumnIndex(ISINVOICINGSALES)));
                model.setIsInvoicing_GR(cursor.getString(cursor.getColumnIndex(ISINVOICING_GR)));
                model.setIsInvoicing_BR(cursor.getString(cursor.getColumnIndex(ISINVOICING_BR)));
                model.setIsInvoicing_FG(cursor.getString(cursor.getColumnIndex(ISINVOICING_FG)));
                model.setIsAdvPayment(cursor.getString(cursor.getColumnIndex(ISADVPAYMENT)));
                model.setRcs_MerchFeatures(cursor.getString(cursor.getColumnIndex(RCS_MERCHFEATURES)));
                model.setIsAdvPayment(cursor.getString(cursor.getColumnIndex(ISADVPAYMENT)));
                model.setRcs_MerchFeatures(cursor.getString(cursor.getColumnIndex(RCS_MERCHFEATURES)));
                model.setEnableOrderSign(cursor.getString(cursor.getColumnIndex(ENABLE_ORDER_SIGN)));
                model.setEnableSalesSign(cursor.getString(cursor.getColumnIndex(ENABLE_SALES_SIGN)));
                model.setGroupCode(cursor.getString(cursor.getColumnIndex(GROUP_CODE)));
                model.setGroupName(cursor.getString(cursor.getColumnIndex(GROUP_NAME)));
                model.setAlternateGroupCode(cursor.getString(cursor.getColumnIndex(ALTERNATE_GROUP_CODE)));
                model.setIsaltinvreq(cursor.getString(cursor.getColumnIndex(IS_ALT_INV_REQ)));
                model.setPaymentModes(cursor.getString(cursor.getColumnIndex(RCS_PAYMENTMODES)));
                model.setFGSeperate(cursor.getString(cursor.getColumnIndex(RCS_FGSEPERATE)));
                model.setGRSettings(cursor.getString(cursor.getColumnIndex(GR_SETTINGS)));
                model.setBRSettings(cursor.getString(cursor.getColumnIndex(BR_SETTINGS)));
                model.setIsFS(cursor.getString(cursor.getColumnIndex(IS_FS)));
                model.setRcs_FSFeatures(cursor.getString(cursor.getColumnIndex(RCS_FS_FEATURES)));
                model.setNegativeInvoiceAmt(cursor.getString(cursor.getColumnIndex(NEGATIVEINVOICEAMT)));
                model.setEnableInsight(cursor.getString(cursor.getColumnIndex(ENABLEINSIGHT)));
                model.setRcs_CustomerProfileSettings(cursor.getString(cursor.getColumnIndex(RCS_CUSPROFILESETTINGS)));
                model.setRcs_MinInvoiceValue(cursor.getString(cursor.getColumnIndex(MIN_INVOICE_VALUE)));
                model.setRcs_no_must_sell_itm(cursor.getString(cursor.getColumnIndex(RCS_NO_MUST_SELL_ITM)));
                model.setRcs_IsVAT(cursor.getString(cursor.getColumnIndex(RCS_ISVAT)));
                model.setRcs_enable_pd_approval(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_PD_APPROVAL)));
                //model.setRcs_enable_price_change_approval(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_PRICE_CHANGE_APPROVAL)));

                model.setRcs_enable_price_change(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_PRICE_CHANGE)));
                model.setRcs_EnableOrdPriceChange(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_ORD_PRICE_CHANGE)));
                model.setRcs_EnableDelPriceChange(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_DEL_PRICE_CHANGE)));
                model.setOrderMinValue(cursor.getString(cursor.getColumnIndex(ORDER_MIN_VALUE)));
                model.setIsActivityManagement(cursor.getString(cursor.getColumnIndex(ISACTIVITYMANAGEMENT)));
                model.setIsCustomerService(cursor.getString(cursor.getColumnIndex(ISCUSTOMERSERVICE)));
                model.setAR_HC_Rcpt_imgMand(cursor.getString(cursor.getColumnIndex(AR_HC_RCPT_IMG_MAND)));
                model.setAR_CH_Rcpt_imgMand(cursor.getString(cursor.getColumnIndex(AR_CH_RCPT_IMG_MAND)));
                model.setAR_OP_Rcpt_imgMand(cursor.getString(cursor.getColumnIndex(AR_OP_RCPT_IMG_MAND)));
                model.setAR_POS_Rcpt_imgMand(cursor.getString(cursor.getColumnIndex(AR_POS_RCPT_IMG_MAND)));
                model.setINV_HCRcpt_img_Mand(cursor.getString(cursor.getColumnIndex(INV_HC_RCPT_IMG_MAND)));
                model.setINV_OPRcpt_img_Mand(cursor.getString(cursor.getColumnIndex(INV_OP_RCPT_IMG_MAND)));
                model.setINV_POSRcpt_img_Mand(cursor.getString(cursor.getColumnIndex(INV_POS_RCPT_IMG_MAND)));
                model.setEnableSuggestedOrd(cursor.getString(cursor.getColumnIndex(ENABLE_SUGGESTED_ORDER)));
                model.setEnableSuggestedSales(cursor.getString(cursor.getColumnIndex(ENABLE_SUGGESTED_SALES)));
                model.setEnableQuotation(cursor.getString(cursor.getColumnIndex(ENABLE_QUOTATION)));
                model.setRcs_EnableRecentOrder(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_ORDER)));
                model.setRcs_EnableRecentSales(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_SALES)));
                model.setRcs_VoidEnable(cursor.getString(cursor.getColumnIndex(RCS_VOIDENABLE)));
                model.setRcs_VoidEnableInsightCustomer(cursor.getString(cursor.getColumnIndex(RCS_VOIDENABLEINSIGHTCUSTOMER)));
                model.setIs_coupon(cursor.getString(cursor.getColumnIndex(RCS_IS_COUPON)));
                model.setRcs_IsMustSellApproval(cursor.getString(cursor.getColumnIndex(IS_MUST_SELL_APPROVAL)));
                model.setRcs_InsightCustomerSettings(cursor.getString(cursor.getColumnIndex(RCS_CUS_INSIGHT)));
                model.setRcs_EnableFreeSampleOrder(cursor.getString(cursor.getColumnIndex(RCS_ENABLEFREESAMPLEORDER)));
                model.setRcs_enforce_buy_back_free(cursor.getString(cursor.getColumnIndex(RCS_ENFORECE_BUY_BACK_FREE)));
                model.setEnable_instant_delivery(cursor.getString(cursor.getColumnIndex(ENABLEINSTANTDELIVERY)));
                model.setRcs_option_for_full_delivery(cursor.getString(cursor.getColumnIndex(RCS_OPTION_FOR_FULL_DELIVERY)));
                model.setRcs_Grace_Amount(cursor.getString(cursor.getColumnIndex(RCS_GRACE_AMOUNT)));
                model.setRcs_Grace_days(cursor.getString(cursor.getColumnIndex(RCS_GRACE_PERIOD)));
                model.setEnable_cash_deposit(cursor.getString(cursor.getColumnIndex(ENABLE_CASH_DEPOSIT)));
                model.setRcs_EnableFreeSampleOrderApproval(cursor.getString(cursor.getColumnIndex(RCS_ENABLEFREESAMPLEORDERAPPROVAL)));
                model.setRcs_SecurityDepositApproval(cursor.getString(cursor.getColumnIndex(RCS_SECURITYDEPOSITAPPROVAL)));
                model.setRcs_MinSalesValue(cursor.getString(cursor.getColumnIndex(RCS_MINSALEVALUE)));
                //   model.setRcs_EnableRdcInvcountHCAR(cursor.getString(cursor.getColumnIndex(RCS_ENABLERDCINVCOUNTHCAR)));
                model.setIsDelivery(cursor.getString(cursor.getColumnIndex(IS_DELIVERY)));
                model.setIsReturn(cursor.getString(cursor.getColumnIndex(IS_RETURN)));
                model.setRcs_IsSignatureInvoice(cursor.getString(cursor.getColumnIndex(RCS_ISSIGNATURE_INVOICE)));
                model.setRcs_IsRemarkInvoice(cursor.getString(cursor.getColumnIndex(RCS_ISREMARK_INVOICE)));
                model.setRCS_IsAttachmentsInvoice(cursor.getString(cursor.getColumnIndex(RCS_IS_ATTACHINVOICE)));
                model.setEnableLPONumber(cursor.getString(cursor.getColumnIndex(ENABLELPONUMBER)));
                model.setRcs_EnableMultipleCurrencyAR(cursor.getString(cursor.getColumnIndex(RCS_ENABLEMULTIPLECURRENCYAR)));
                model.setRcs_EnableMultipleCurrencySL(cursor.getString(cursor.getColumnIndex(RCS_ENABLEMULTIPLECURRENCYSL)));
                model.setCsh_DueDateSettings(cursor.getString(cursor.getColumnIndex(CSH_DUEDATESETTINGS)));
                model.setRcs_EnableAsset(cursor.getString(cursor.getColumnIndex(RCS_ENABLEASSET)));
                model.setRcs_AssetFeatures(cursor.getString(cursor.getColumnIndex(RCS_ASSETFEATURES)));
                model.setRcs_EnableRetPriceChange(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_RET_REQ_PRICE_CHANGE)));
                model.setRcs_EnableRetPriceChangeApproval(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_RET_REQ_PRICE_CHANGE_APPROVAL)));
                model.setRcs_AvailableCreditLimitPercentage(cursor.getString(cursor.getColumnIndex(RCS_AVAILABLE_CREDIT_LIMIT_PERCENTAGE)));
                model.setRcs_SalesInvoiceOptions(cursor.getString(cursor.getColumnIndex(RCS_SALES_INVOICE_OPTION)));
                model.setIs_BottleReturn(cursor.getString(cursor.getColumnIndex(RCS_IS_EMPTYBOTTLE)));
                model.setRcs_AutoAllctnCouponRedeem(cursor.getString(cursor.getColumnIndex(RCS_AUTOALLCTNCOUPONREDEEM)));
                model.setCsh_id(cursor.getString(cursor.getColumnIndex(CSH_ID)));
                model.setRcs_EnableOfflineActions(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_OFFLINE_ACTIONS)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        return model;
    }


    public static String getRcs_CreditDays(SQLiteDatabase db,String cusID) {

        String deliveryNoteInvoice = "";

//        String selectQuery =
//                "SELECT " + RCS_ALLOW_PARTIAL_FREE_QTY_DELIVERY +
//                        " FROM " + TABLE_CUSTOMER +
//                        " WHERE " + CUSTOMER_ID + " = ?";
        String selectQuery =
                "SELECT " + CUSTOMER_CREDIT_DAYS +
                        " FROM " + TABLE_CUSTOMER +
                        " WHERE " + CUSTOMER_ID + " = ?";
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                deliveryNoteInvoice = cursor.getString(
                        cursor.getColumnIndexOrThrow(CUSTOMER_CREDIT_DAYS)
                );
            }
            cursor.close();
        }

        return deliveryNoteInvoice;
    }

    public static CustomerDataModel getInvoiceModeType(String cusID) {

        CustomerDataModel model = new CustomerDataModel();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                model.setRcs_CusType(cursor.getString(cursor.getColumnIndex(CUSTOMER_TYPE)));
                model.setRcs_CreditDays(cursor.getString(cursor.getColumnIndex(CUSTOMER_CREDIT_DAYS)));
                model.setRcs_TotalCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_TOTAL_CREDIT_LIMIT)));
                model.setRcs_AvailableCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_AVAILABLE_CREDIT_LIMIT)));
                model.setRcs_UsedCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_USED_CREDIT_LIMIT)));
                model.setCus_RecaptureGeo(cursor.getString(cursor.getColumnIndex(CUS_RECAPTURE_GEO)));
                model.setCus_GeoCode(cursor.getString(cursor.getColumnIndex(CUSTOMER_GEOCODE)));
                model.setCus_Code(cursor.getString(cursor.getColumnIndex(CUSTOMER_CODE)));
                model.setCus_Name(cursor.getString(cursor.getColumnIndex(CUSTOMER_NAME)));
                model.setRcs_SelectionType(cursor.getString(cursor.getColumnIndex(RCS_SELECTION_TYPE)));
                model.setRcs_FencingRadius(cursor.getString(cursor.getColumnIndex(RCS_FENCING_RADIUS)));
                model.setIsScheduled(cursor.getString(cursor.getColumnIndex(IS_SCHEDULED)));
                model.setIs_order_promo(cursor.getString(cursor.getColumnIndex(RCS_ISORDERPROMO)));
                model.setRcs_FencingRadius(cursor.getString(cursor.getColumnIndex(RCS_FENCING_RADIUS)));
                model.setRcs_OnCallFeatures(cursor.getString(cursor.getColumnIndex(RCS_ON_CALL_FEATURES)));
                model.setCus_enforce_customerselection(cursor.getString(cursor.getColumnIndex(CUS_ENFORCE_CUSTSELECTION)));
                model.setCus_enforce_void(cursor.getString(cursor.getColumnIndex(CUS_ENFORCE_VOID)));
                model.setCusNameArabic(cursor.getString(cursor.getColumnIndex(CUS_NAME_ARABIC)));
                model.setRcs_NoOfInvoice(cursor.getString(cursor.getColumnIndex(RCS_NOOFINVOICE)));
                model.setFg_exemption(cursor.getString(cursor.getColumnIndex(FG_EXEMPTION)));
                model.setCashPayEnable(cursor.getString(cursor.getColumnIndex(CASH_PAY_ENABLE)));
                model.setEnableSuggOrder(cursor.getString(cursor.getColumnIndex(ENABLE_SUGGEST_ORD)));
                model.setUsed_order_credit_amt(cursor.getString(cursor.getColumnIndex(USEDORDERCREDITAMT)));
                model.setUsed_sales_credit_amt(cursor.getString(cursor.getColumnIndex(USEDSALESCREDITAMT)));
                model.setCustCategoryType(cursor.getString(cursor.getColumnIndex(CUSTCATEGORYTYPE)));
                model.setINVOICE_MODE(cursor.getString(cursor.getColumnIndex(INVOICE_MODE)));

                model.setIsAR(cursor.getString(cursor.getColumnIndex(ISAR)));
                model.setIsSalesOrder(cursor.getString(cursor.getColumnIndex(ISSALESORDER)));
                model.setIsSalesJob(cursor.getString(cursor.getColumnIndex(RCS_ISSALESJOB)));
                model.setIsMerchandising(cursor.getString(cursor.getColumnIndex(ISMERCHANDISING)));
                model.setIsInvoicing_Sales(cursor.getString(cursor.getColumnIndex(ISINVOICINGSALES)));
                model.setIsInvoicing_GR(cursor.getString(cursor.getColumnIndex(ISINVOICING_GR)));
                model.setIsInvoicing_BR(cursor.getString(cursor.getColumnIndex(ISINVOICING_BR)));
                model.setIsInvoicing_FG(cursor.getString(cursor.getColumnIndex(ISINVOICING_FG)));
                model.setIsAdvPayment(cursor.getString(cursor.getColumnIndex(ISADVPAYMENT)));
                model.setRcs_MerchFeatures(cursor.getString(cursor.getColumnIndex(RCS_MERCHFEATURES)));
                model.setIsAdvPayment(cursor.getString(cursor.getColumnIndex(ISADVPAYMENT)));
                model.setRcs_MerchFeatures(cursor.getString(cursor.getColumnIndex(RCS_MERCHFEATURES)));
                model.setEnableOrderSign(cursor.getString(cursor.getColumnIndex(ENABLE_ORDER_SIGN)));
                model.setEnableSalesSign(cursor.getString(cursor.getColumnIndex(ENABLE_SALES_SIGN)));
                model.setGroupCode(cursor.getString(cursor.getColumnIndex(GROUP_CODE)));
                model.setGroupName(cursor.getString(cursor.getColumnIndex(GROUP_NAME)));
                model.setAlternateGroupCode(cursor.getString(cursor.getColumnIndex(ALTERNATE_GROUP_CODE)));
                model.setIsaltinvreq(cursor.getString(cursor.getColumnIndex(IS_ALT_INV_REQ)));
                model.setPaymentModes(cursor.getString(cursor.getColumnIndex(RCS_PAYMENTMODES)));
                model.setFGSeperate(cursor.getString(cursor.getColumnIndex(RCS_FGSEPERATE)));
                model.setGRSettings(cursor.getString(cursor.getColumnIndex(GR_SETTINGS)));
                model.setBRSettings(cursor.getString(cursor.getColumnIndex(BR_SETTINGS)));
                model.setIsFS(cursor.getString(cursor.getColumnIndex(IS_FS)));
                model.setRcs_FSFeatures(cursor.getString(cursor.getColumnIndex(RCS_FS_FEATURES)));
                model.setNegativeInvoiceAmt(cursor.getString(cursor.getColumnIndex(NEGATIVEINVOICEAMT)));
                model.setEnableInsight(cursor.getString(cursor.getColumnIndex(ENABLEINSIGHT)));
                model.setRcs_CustomerProfileSettings(cursor.getString(cursor.getColumnIndex(RCS_CUSPROFILESETTINGS)));
                model.setRcs_MinInvoiceValue(cursor.getString(cursor.getColumnIndex(MIN_INVOICE_VALUE)));
                model.setRcs_no_must_sell_itm(cursor.getString(cursor.getColumnIndex(RCS_NO_MUST_SELL_ITM)));
                model.setRcs_IsVAT(cursor.getString(cursor.getColumnIndex(RCS_ISVAT)));
                model.setRcs_enable_pd_approval(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_PD_APPROVAL)));
                //model.setRcs_enable_price_change_approval(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_PRICE_CHANGE_APPROVAL)));

                model.setRcs_enable_price_change(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_PRICE_CHANGE)));
                model.setRcs_EnableOrdPriceChange(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_ORD_PRICE_CHANGE)));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static String getFieldService(String cusID) {

        String name = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                name = cursor.getString(cursor.getColumnIndex(RCS_FS_FEATURES));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return name;
    }
    public static String getReturnRequestBatch(String cusID) {

        String value = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                value = cursor.getString(cursor.getColumnIndex(ENABLE_RETURN_REQUEST_BATCH));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return value;
    }
    public static String getReturnRequestBatchFromCode(String cusCode) {

        String value = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_CODE + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusCode});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                value = cursor.getString(cursor.getColumnIndex(ENABLE_RETURN_REQUEST_BATCH));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return value;
    }
    public static String getInvoiceCount(String cusID) {

        String name = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                name = cursor.getString(cursor.getColumnIndex(RCS_NOOFINVOICE));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return name;
    }
    public static String getInvoiceApprovalStatus(String cusID) {

        String is_approval = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                is_approval = cursor.getString(cursor.getColumnIndex(ENABLE_INVOICE_APPROVAL));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return is_approval;
    }


    public static double GetUsedOrderCreditAMOUNT( String cusID,SQLiteDatabase db) {

        double pdcamt = 0.0;


        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?" ;

        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                pdcamt = Double.parseDouble(cursor.getString(cursor.getColumnIndex(USEDORDERCREDITAMT)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return pdcamt;
    }



    public static void updateUsedOrderCreditAmt(String cusID, String orderamt){
        final SQLiteDatabase db = open();

        double usedordercreditamountold = GetUsedOrderCreditAMOUNT(cusID, db);

        ContentValues values = new ContentValues();
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());

        values.put(USEDORDERCREDITAMT,usedordercreditamountold+Double.parseDouble(orderamt));

        long rowId = db.update(
                TABLE_CUSTOMER,
                values,
                CUSTOMER_ID + " = ?",
                new String[]{
                        String.valueOf(cusID)
                }
        );

        db.close();
    }

    public static void updateUsedOrderCreditAmtvoid(String cusID, String orderamt){
        final SQLiteDatabase db = open();

        double usedordercreditamountold = GetUsedOrderCreditAMOUNT(cusID, db);

        ContentValues values = new ContentValues();
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());

        values.put(USEDORDERCREDITAMT,usedordercreditamountold-Double.parseDouble(orderamt));

        long rowId = db.update(
                TABLE_CUSTOMER,
                values,
                CUSTOMER_ID + " = ?",
                new String[]{
                        String.valueOf(cusID)
                }
        );

        db.close();
    }


    public static String getSingleCustomerName(String cusID) {

        String name = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                name = cursor.getString(cursor.getColumnIndex(CUSTOMER_NAME));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return name;
    }
    public static String getPaymentSubTypes(String cusID) {

        String paymentype = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                paymentype = cursor.getString(cursor.getColumnIndex(RCS_PAYMENTMODES));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return paymentype;
    }
    public static String getSingleCustomerNameArabic(String cusID) {

        String name = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                name = cursor.getString(cursor.getColumnIndex(CUS_NAME_ARABIC));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return name;
    }


    public static String getSingleCustomerCode(String cusID) {

        String code = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                code = cursor.getString(cursor.getColumnIndex(CUSTOMER_CODE));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return code;
    }


    @SuppressLint("Range")
    public static String getSingleCustomerShortName(String cusID) {

        String shortName = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {


                shortName = cursor.getString(cursor.getColumnIndex(CUSTOMER_NAME));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return shortName;
    }
    public static String getSingleCustomerShortNameArabic(String cusID) {

        String shortName = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {


                shortName = cursor.getString(cursor.getColumnIndex(CUS_NAME_ARABIC));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return shortName;
    }


    public static String getVatEnabled(String cusID) {

        String vatPercent = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                vatPercent = cursor.getString(cursor.getColumnIndex(RCS_ISVAT));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return vatPercent;
    }
    public static  String getCusIsScheduled(String cusId) {

        String isScheduled = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{cusId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                isScheduled = cursor.getString(cursor.getColumnIndex(IS_SCHEDULED));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return isScheduled;
    }
    public static int updateExitStatus(String cusId) {
        int noOfRowUpdate = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(EXIT_STATUS, "Y");
            noOfRowUpdate = db.update(TABLE_CUSTOMER, values, CUSTOMER_ID + " = " + cusId, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return noOfRowUpdate;
    }

    public static CustomerDataModel getPDFRouteCustomers(String cusID) {

        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        String selectQuery = "SELECT c.*,IFNULL(t.cls_Name,'') AS cls_Name  FROM tb_customer c left join tb_type t on t.cls_ID=c.cus_Type where customer_id="+cusID+"";
        CustomerDataModel data = new CustomerDataModel();
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                data.setCus_ID(cursor.getString(cursor.getColumnIndex(CUSTOMER_ID)));
                data.setCus_type(cursor.getString(cursor.getColumnIndex(CUSTOMER_TYPE)));
                data.setCus_Name(cursor.getString(cursor.getColumnIndex(CUSTOMER_NAME)));
                data.setCusNameArabic(cursor.getString(cursor.getColumnIndex(CUS_NAME_ARABIC)));
                data.setCus_Code(cursor.getString(cursor.getColumnIndex(CUSTOMER_CODE)));
                data.setCus_Address(cursor.getString(cursor.getColumnIndex(CUSTOMER_ADDRESS)));
                data.setCusAddressArabic(cursor.getString(cursor.getColumnIndex(CUS_ADDRESS_ARABIC)));
                data.setCat_NAME(cursor.getString(cursor.getColumnIndex("cls_Name")));
                data.setGroupCode(cursor.getString(cursor.getColumnIndex(GROUP_CODE)));
                data.setGroupName(cursor.getString(cursor.getColumnIndex(GROUP_NAME)));
                data.setAlternateGroupCode(cursor.getString(cursor.getColumnIndex(ALTERNATE_GROUP_CODE)));
                data.setIsaltinvreq(cursor.getString(cursor.getColumnIndex(IS_ALT_INV_REQ)));
                data.setCsh_TRN(cursor.getString(cursor.getColumnIndex(CSH_TRN)));
                data.setRcs_CreditDays(cursor.getString(cursor.getColumnIndex(CUSTOMER_CREDIT_DAYS)));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return data;
    }

    public static int getScheduledCustomerCount(){
        int count = 0;
        String sumQuery = "Select Count( distinct id) TOTAL from " + TABLE_CUSTOMER +
                " Where "+ IS_SCHEDULED + " = 'Y'";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count = cursor.getInt(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return count;
    }
    public static String getSingleScheduledCustomer(String cusID) {

        String status = "";
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                status = cursor.getString(cursor.getColumnIndex(IS_SCHEDULED));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return status;
    }

    public static String getSingleCustomerHoldStatus(String cusID) {

        String status = "";
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                status = cursor.getString(cursor.getColumnIndex(RCS_HOLD));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return status;
    }
    public static String getIsPriceChange(String cusID) {

        String status = "";
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                status = cursor.getString(cursor.getColumnIndex(RCS_IS_PRICE_CHANGE));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return status;
    }
    public static ArrayList<CustomerDataModel> getDistinctCusTypes() {
        ArrayList<CustomerDataModel> customerList = new ArrayList<>();
        // Select All Query
        //    String selectQuery = "SELECT DISTINCT(cus_type,cus_TypeArabic) FROM " + TABLE_CUSTOMER;
        String selectQuery = "SELECT DISTINCT cus_Type,cus_TypeArabic FROM  tb_Customer";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerDataModel data = new CustomerDataModel();
                data.setCus_type(cursor.getString(cursor.getColumnIndex(CUS_TYPE)));
                data.setCusTypeArabic(cursor.getString(cursor.getColumnIndex(CUS_TYPE_ARABIC)));
                customerList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerList;
    }

    public static ArrayList<CustomerDataModel> getDistinctCusAreas() {
        ArrayList<CustomerDataModel> customerList = new ArrayList<>();
        // Select All Query
        //   String selectQuery = "SELECT DISTINCT(" + CUS_AREA + ") FROM " + TABLE_CUSTOMER;
        String selectQuery = "SELECT DISTINCT cus_Area,cus_AreaArabic FROM  tb_Customer";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerDataModel data = new CustomerDataModel();

                data.setCus_area(cursor.getString(cursor.getColumnIndex(CUS_AREA)));
                data.setCusArabicArea(cursor.getString(cursor.getColumnIndex(CUS_AREA_ARABIC)));
                customerList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerList;
    }


    public static ArrayList<CustomerDataModel> getAllJourneyCustomersWithConditions( String area, String cusType) {

        ArrayList<CustomerDataModel> customerList = new ArrayList<>();
        // Select All Query
        String selectQuery = "";

        if (area.equals("0")) {
            area = "";
        }
        if (cusType.equals("0")) {
            cusType = "";
        }

        if ( area.length() > 0 && cusType.length() > 0) {
            selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " A INNER JOIN tb_journey_plan B " +
                    "ON A.customer_id = B.jp_cus_id WHERE " +
                    "  cus_Area  = '" + area + "' AND cus_Type = '" + cusType + "'" +
                    " ORDER BY cast( B.jp_visit_seq as INTEGER)  ASC";
        } else if ( area.length() > 0 && cusType.length() == 0) {
            selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " A INNER JOIN tb_journey_plan B " +
                    "ON A.customer_id = B.jp_cus_id WHERE" +
                    " cus_Area  = '" + area + "' ORDER BY cast( B.jp_visit_seq as INTEGER)  ASC";
        }  else if ( cusType.length() > 0 && area.length() == 0) {
            selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " A INNER JOIN tb_journey_plan B " +
                    "ON A.customer_id = B.jp_cus_id WHERE" +
                    " cus_Type = '" + cusType + "' ORDER BY  cast( B.jp_visit_seq as INTEGER)  ASC";
        } else if ( cusType.length() == 0 && area.length() == 0) {
            selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " A INNER JOIN tb_journey_plan B " +
                    "ON A.customer_id = B.jp_cus_id  ORDER BY cast( B.jp_visit_seq as INTEGER)  ASC";
        }
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Loggable.d("Select Qury: "+selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerDataModel data = new CustomerDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(CUSTOMER_ID)));
                data.setCus_Name(cursor.getString(cursor.getColumnIndex(CUSTOMER_NAME)));
                data.setCus_Code(cursor.getString(cursor.getColumnIndex(CUSTOMER_CODE)));
                data.setCus_Email(cursor.getString(cursor.getColumnIndex(CUSTOMER_EMAIL)));
                data.setCus_Phone(cursor.getString(cursor.getColumnIndex(CUSTOMER_PHONE)));
                data.setCus_Address(cursor.getString(cursor.getColumnIndex(CUSTOMER_ADDRESS)));
                data.setCus_GeoCode(cursor.getString(cursor.getColumnIndex(CUSTOMER_GEOCODE)));
                data.setRcs_TotalCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_TOTAL_CREDIT_LIMIT)));
                data.setRcs_UsedCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_USED_CREDIT_LIMIT)));
                data.setRouteCustomer(cursor.getString(cursor.getColumnIndex(ROUTE_CUSTOMER)));
                data.setIsInvoicing(cursor.getString(cursor.getColumnIndex(ISINVOICING)));
                data.setRcs_IsVAT(cursor.getString(cursor.getColumnIndex(RCS_ISVAT)));
                data.setIsAR(cursor.getString(cursor.getColumnIndex(ISAR)));
                data.setIsSalesOrder(cursor.getString(cursor.getColumnIndex(ISSALESORDER)));
                data.setIsSalesJob(cursor.getString(cursor.getColumnIndex(RCS_ISSALESJOB)));
                data.setIsMerchandising(cursor.getString(cursor.getColumnIndex(ISMERCHANDISING)));
                data.setIsInvoicing_Sales(cursor.getString(cursor.getColumnIndex(ISINVOICINGSALES)));
                data.setIsInvoicing_GR(cursor.getString(cursor.getColumnIndex(ISINVOICING_GR)));
                data.setIsInvoicing_BR(cursor.getString(cursor.getColumnIndex(ISINVOICING_BR)));
                data.setIsInvoicing_FG(cursor.getString(cursor.getColumnIndex(ISINVOICING_FG)));
                data.setIsAdvPayment(cursor.getString(cursor.getColumnIndex(ISADVPAYMENT)));
                data.setRcs_MerchFeatures(cursor.getString(cursor.getColumnIndex(RCS_MERCHFEATURES)));
                data.setRcs_VoidEnable(cursor.getString(cursor.getColumnIndex(RCS_VOIDENABLE)));
                data.setRcs_EditEnable(cursor.getString(cursor.getColumnIndex(RCS_EDITENABLE)));
                data.setRcs_StockEnable(cursor.getString(cursor.getColumnIndex(RCS_STOCKENABLE)));
                data.setRcs_PaymentTerms(cursor.getString(cursor.getColumnIndex(RCS_PAYMENTTERMS)));
                data.setRcs_Signature(cursor.getString(cursor.getColumnIndex(RCS_SIGNATURE)));
                data.setRcs_RoundAmount(cursor.getString(cursor.getColumnIndex(RCS_ROUNDAMOUNT)));
                data.setRcs_IsInvoiceDraft(cursor.getString(cursor.getColumnIndex(RCS_ISINVOICEDRAFT)));
                data.setRcs_IsPrintOut(cursor.getString(cursor.getColumnIndex(RCS_ISPRINTOUT)));
                data.setTransaction_count(cursor.getString(cursor.getColumnIndex(TRANSACTION_COUNT)));
                data.setRcs_CusType(cursor.getString(cursor.getColumnIndex(CUSTOMER_TYPE)));
                data.setRcs_AvailableCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_AVAILABLE_CREDIT_LIMIT)));
                data.setRcs_CreditDays(cursor.getString(cursor.getColumnIndex(CUSTOMER_CREDIT_DAYS)));
                data.setRcs_CustomerShortName(cursor.getString(cursor.getColumnIndex(CUSTOMER_SHORT_NAME)));
                data.setRcs_IsSignatureInvoice(cursor.getString(cursor.getColumnIndex(RCS_ISSIGNATURE_INVOICE)));
                data.setRcs_IsRemarkInvoice(cursor.getString(cursor.getColumnIndex(RCS_ISREMARK_INVOICE)));
                data.setRcs_IsSignatureAR(cursor.getString(cursor.getColumnIndex(RCS_ISSIGNATURE_AR)));
                data.setRcs_IsRemarkAR(cursor.getString(cursor.getColumnIndex(RCS_ISREMARK_AR)));
                data.setRcs_IsRemarkOrderReq(cursor.getString(cursor.getColumnIndex(RCS_ISREMARK_ORDERREQ)));
                data.setIsScheduled(cursor.getString(cursor.getColumnIndex(IS_SCHEDULED)));
                data.setCus_area(cursor.getString(cursor.getColumnIndex(CUS_AREA)));
                data.setCus_type(cursor.getString(cursor.getColumnIndex(CUS_TYPE)));
                data.setCus_RecaptureGeo(cursor.getString(cursor.getColumnIndex(CUS_RECAPTURE_GEO)));
                data.setRcs_SelectionType(cursor.getString(cursor.getColumnIndex(RCS_SELECTION_TYPE)));
                data.setRcs_FencingRadius(cursor.getString(cursor.getColumnIndex(RCS_FENCING_RADIUS)));
                data.setExitStatus(cursor.getString(cursor.getColumnIndex(EXIT_STATUS)));
                data.setVisit_seqNo(cursor.getString(cursor.getColumnIndex("jp_visit_seq")));
                data.setIs_order_promo(cursor.getString(cursor.getColumnIndex(RCS_ISORDERPROMO)));
                data.setCus_enforce_customerselection(cursor.getString(cursor.getColumnIndex(CUS_ENFORCE_CUSTSELECTION)));
                data.setCus_enforce_void(cursor.getString(cursor.getColumnIndex(CUS_ENFORCE_VOID)));
                data.setCusNameArabic(cursor.getString(cursor.getColumnIndex(CUS_NAME_ARABIC)));
                data.setFg_exemption(cursor.getString(cursor.getColumnIndex(FG_EXEMPTION)));
                data.setCashPayEnable(cursor.getString(cursor.getColumnIndex(CASH_PAY_ENABLE)));
                data.setUsed_order_credit_amt(cursor.getString(cursor.getColumnIndex(USEDORDERCREDITAMT)));
                data.setUsed_sales_credit_amt(cursor.getString(cursor.getColumnIndex(USEDSALESCREDITAMT)));
                data.setCustCategoryType(cursor.getString(cursor.getColumnIndex(CUSTCATEGORYTYPE)));
                data.setEnableOrderSign(cursor.getString(cursor.getColumnIndex(ENABLE_ORDER_SIGN)));
                data.setEnableSalesSign(cursor.getString(cursor.getColumnIndex(ENABLE_SALES_SIGN)));
                data.setGroupCode(cursor.getString(cursor.getColumnIndex(GROUP_CODE)));
                data.setGroupName(cursor.getString(cursor.getColumnIndex(GROUP_NAME)));
                data.setAlternateGroupCode(cursor.getString(cursor.getColumnIndex(ALTERNATE_GROUP_CODE)));
                data.setIsaltinvreq(cursor.getString(cursor.getColumnIndex(IS_ALT_INV_REQ)));
                data.setFGSeperate(cursor.getString(cursor.getColumnIndex(RCS_FGSEPERATE)));
                data.setRcs_enable_pd_approval(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_PD_APPROVAL)));
                data.setRcs_VoidEnableInsightCustomer(cursor.getString(cursor.getColumnIndex(RCS_VOIDENABLEINSIGHTCUSTOMER)));
                //data.setRcs_enable_price_change_approval(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_PRICE_CHANGE_APPROVAL)));

                customerList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerList;
    }
    public static ArrayList<CustomerDataModel> getAllJourneyCustomersForCalender(String area) {

        ArrayList<CustomerDataModel> customerList = new ArrayList<>();
        // Select All Query
        String
            selectQuery = "SELECT * FROM " + TABLE_CUSTOMER +  " WHERE " + CUSTOMER_ID + " = ?"
                    ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Loggable.d("Select Qury: "+selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{area});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerDataModel data = new CustomerDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(CUSTOMER_ID)));
                data.setCus_Name(cursor.getString(cursor.getColumnIndex(CUSTOMER_NAME)));
                data.setCus_Code(cursor.getString(cursor.getColumnIndex(CUSTOMER_CODE)));
                data.setCus_Email(cursor.getString(cursor.getColumnIndex(CUSTOMER_EMAIL)));
                data.setCus_Phone(cursor.getString(cursor.getColumnIndex(CUSTOMER_PHONE)));
                data.setCus_Address(cursor.getString(cursor.getColumnIndex(CUSTOMER_ADDRESS)));
                data.setCus_GeoCode(cursor.getString(cursor.getColumnIndex(CUSTOMER_GEOCODE)));
                data.setRcs_TotalCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_TOTAL_CREDIT_LIMIT)));
                data.setRcs_UsedCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_USED_CREDIT_LIMIT)));
                data.setRouteCustomer(cursor.getString(cursor.getColumnIndex(ROUTE_CUSTOMER)));
                data.setIsInvoicing(cursor.getString(cursor.getColumnIndex(ISINVOICING)));
                data.setRcs_IsVAT(cursor.getString(cursor.getColumnIndex(RCS_ISVAT)));
                data.setIsAR(cursor.getString(cursor.getColumnIndex(ISAR)));
                data.setIsSalesOrder(cursor.getString(cursor.getColumnIndex(ISSALESORDER)));
                data.setIsSalesJob(cursor.getString(cursor.getColumnIndex(RCS_ISSALESJOB)));
                data.setIsMerchandising(cursor.getString(cursor.getColumnIndex(ISMERCHANDISING)));
                data.setIsInvoicing_Sales(cursor.getString(cursor.getColumnIndex(ISINVOICINGSALES)));
                data.setIsInvoicing_GR(cursor.getString(cursor.getColumnIndex(ISINVOICING_GR)));
                data.setIsInvoicing_BR(cursor.getString(cursor.getColumnIndex(ISINVOICING_BR)));
                data.setIsInvoicing_FG(cursor.getString(cursor.getColumnIndex(ISINVOICING_FG)));
                data.setIsAdvPayment(cursor.getString(cursor.getColumnIndex(ISADVPAYMENT)));
                data.setRcs_MerchFeatures(cursor.getString(cursor.getColumnIndex(RCS_MERCHFEATURES)));
                data.setRcs_VoidEnable(cursor.getString(cursor.getColumnIndex(RCS_VOIDENABLE)));
                data.setRcs_EditEnable(cursor.getString(cursor.getColumnIndex(RCS_EDITENABLE)));
                data.setRcs_StockEnable(cursor.getString(cursor.getColumnIndex(RCS_STOCKENABLE)));
                data.setRcs_PaymentTerms(cursor.getString(cursor.getColumnIndex(RCS_PAYMENTTERMS)));
                data.setRcs_Signature(cursor.getString(cursor.getColumnIndex(RCS_SIGNATURE)));
                data.setRcs_RoundAmount(cursor.getString(cursor.getColumnIndex(RCS_ROUNDAMOUNT)));
                data.setRcs_IsInvoiceDraft(cursor.getString(cursor.getColumnIndex(RCS_ISINVOICEDRAFT)));
                data.setRcs_IsPrintOut(cursor.getString(cursor.getColumnIndex(RCS_ISPRINTOUT)));
                data.setTransaction_count(cursor.getString(cursor.getColumnIndex(TRANSACTION_COUNT)));
                data.setRcs_CusType(cursor.getString(cursor.getColumnIndex(CUSTOMER_TYPE)));
                data.setRcs_AvailableCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_AVAILABLE_CREDIT_LIMIT)));
                data.setRcs_CreditDays(cursor.getString(cursor.getColumnIndex(CUSTOMER_CREDIT_DAYS)));
                data.setRcs_CustomerShortName(cursor.getString(cursor.getColumnIndex(CUSTOMER_SHORT_NAME)));
                data.setRcs_IsSignatureInvoice(cursor.getString(cursor.getColumnIndex(RCS_ISSIGNATURE_INVOICE)));
                data.setRcs_IsRemarkInvoice(cursor.getString(cursor.getColumnIndex(RCS_ISREMARK_INVOICE)));
                data.setRcs_IsSignatureAR(cursor.getString(cursor.getColumnIndex(RCS_ISSIGNATURE_AR)));
                data.setRcs_IsRemarkAR(cursor.getString(cursor.getColumnIndex(RCS_ISREMARK_AR)));
                data.setRcs_IsRemarkOrderReq(cursor.getString(cursor.getColumnIndex(RCS_ISREMARK_ORDERREQ)));
                data.setIsScheduled(cursor.getString(cursor.getColumnIndex(IS_SCHEDULED)));
                data.setCus_area(cursor.getString(cursor.getColumnIndex(CUS_AREA)));
                data.setCus_type(cursor.getString(cursor.getColumnIndex(CUS_TYPE)));
                data.setCus_RecaptureGeo(cursor.getString(cursor.getColumnIndex(CUS_RECAPTURE_GEO)));
                data.setRcs_SelectionType(cursor.getString(cursor.getColumnIndex(RCS_SELECTION_TYPE)));
                data.setRcs_FencingRadius(cursor.getString(cursor.getColumnIndex(RCS_FENCING_RADIUS)));
                data.setExitStatus(cursor.getString(cursor.getColumnIndex(EXIT_STATUS)));
                //data.setVisit_seqNo(cursor.getString(cursor.getColumnIndex("jp_visit_seq")));
                data.setIs_order_promo(cursor.getString(cursor.getColumnIndex(RCS_ISORDERPROMO)));
                data.setCus_enforce_customerselection(cursor.getString(cursor.getColumnIndex(CUS_ENFORCE_CUSTSELECTION)));
                data.setCus_enforce_void(cursor.getString(cursor.getColumnIndex(CUS_ENFORCE_VOID)));
                data.setCusNameArabic(cursor.getString(cursor.getColumnIndex(CUS_NAME_ARABIC)));
                data.setFg_exemption(cursor.getString(cursor.getColumnIndex(FG_EXEMPTION)));
                data.setCashPayEnable(cursor.getString(cursor.getColumnIndex(CASH_PAY_ENABLE)));
                data.setUsed_order_credit_amt(cursor.getString(cursor.getColumnIndex(USEDORDERCREDITAMT)));
                data.setUsed_sales_credit_amt(cursor.getString(cursor.getColumnIndex(USEDSALESCREDITAMT)));
                data.setCustCategoryType(cursor.getString(cursor.getColumnIndex(CUSTCATEGORYTYPE)));
                data.setEnableOrderSign(cursor.getString(cursor.getColumnIndex(ENABLE_ORDER_SIGN)));
                data.setEnableSalesSign(cursor.getString(cursor.getColumnIndex(ENABLE_SALES_SIGN)));
                data.setGroupCode(cursor.getString(cursor.getColumnIndex(GROUP_CODE)));
                data.setGroupName(cursor.getString(cursor.getColumnIndex(GROUP_NAME)));
                data.setAlternateGroupCode(cursor.getString(cursor.getColumnIndex(ALTERNATE_GROUP_CODE)));
                data.setIsaltinvreq(cursor.getString(cursor.getColumnIndex(IS_ALT_INV_REQ)));
                data.setFGSeperate(cursor.getString(cursor.getColumnIndex(RCS_FGSEPERATE)));
                data.setRcs_enable_pd_approval(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_PD_APPROVAL)));
                data.setRcs_VoidEnableInsightCustomer(cursor.getString(cursor.getColumnIndex(RCS_VOIDENABLEINSIGHTCUSTOMER)));
                //data.setRcs_enable_price_change_approval(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_PRICE_CHANGE_APPROVAL)));

                customerList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerList;
    }
    public static String getCustomerNameFromID(String customerID) {
        String name = "";
        String selectQuery = "SELECT " + CUSTOMER_NAME + " FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{customerID});
        if (cursor != null) {
            cursor.moveToFirst();
            name = cursor.getString(cursor.getColumnIndex(CUSTOMER_NAME));
            cursor.close();
        }
        db.close();
        return name;
    }


    public static String getSingleCustomerMandatory(String cusID) {

        String name = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ? ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                name = cursor.getString(cursor.getColumnIndex(MANDATORY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return name;
    }

    public static ArrayList<CustomerVisitStatusDataModel> getTotalPlanned(){
        ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();
//,A.transaction_id,,A.cus_start_datetime ,A.cus_end_datetime
        //String selectQuery = "Select distinct A.cus_id  ,B.visit_seqNo,B.customer_name ,B.cus_NameArabic,B.customer_code from tb_Customer_visit_status A " +
        //        " inner join tb_Customer B on A.cus_id = B.customer_id " +
        //        " Where "+ IS_SCHEDULED + " = 'Y'";


        String selectQuery =  "Select P.*,ifnull(Q.count1,0) as CustVisitCount from(  "+
                "Select distinct B.customer_id as cus_id ,B.visit_seqNo ,B.customer_name ,B.cus_NameArabic,B.customer_code "+
                "from  tb_Customer B where B.IsScheduled='Y'  "+
                "         )P "+
                "left outer join (Select  A.cus_id ,count(*) as count1 from tb_Customer_visit_status A "+
                "inner join tb_Customer B on A.cus_id = B.customer_id  where B.IsScheduled='Y' "+
                "group by A.cus_id ) Q "+
                "on Q.cus_id=P.cus_id ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerVisitStatusDataModel data = new CustomerVisitStatusDataModel();
                data.setCusID(cursor.getString(cursor.getColumnIndex("cus_id")));
                //data.setTransactionID(cursor.getString(cursor.getColumnIndex("transaction_id")));
                //data.setCusStartDateTime(cursor.getString(cursor.getColumnIndex("cus_start_datetime")));
                //data.setCusExitDateTime(cursor.getString(cursor.getColumnIndex("cus_end_datetime")));
                data.setCustName(cursor.getString(cursor.getColumnIndex("customer_name")));
                data.setCusCode(cursor.getString(cursor.getColumnIndex("customer_code")));
                data.setCustNameArabic(cursor.getString(cursor.getColumnIndex("cus_NameArabic")));
                data.setSeqNo(cursor.getString(cursor.getColumnIndex("visit_seqNo")));
                data.setPageType("Totalplanned");
                data.setCustvisitcount(cursor.getString(cursor.getColumnIndex("CustVisitCount")));
                customerVisitStatusActivityList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerVisitStatusActivityList;
    }


    public static ArrayList<CustomerVisitStatusDataModel> getTotalPlannedVisit(){
        ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();
//,A.transaction_id,,A.cus_start_datetime ,A.cus_end_datetime
        //String selectQuery = "Select distinct A.cus_id  ,B.visit_seqNo,B.customer_name ,B.cus_NameArabic,B.customer_code from tb_Customer_visit_status A " +
        //        " inner join tb_Customer B on A.cus_id = B.customer_id " +
        //        " Where "+ IS_SCHEDULED + " = 'Y'";


        String selectQuery =  "Select P.*,Q.count1 as CustVisitCount from( "+
                "Select distinct A.cus_id ,B.visit_seqNo ,B.customer_name ,B.cus_NameArabic,B.customer_code " +
                " from tb_Customer_visit_status A "+
                "inner join tb_Customer B on A.cus_id = B.customer_id "+
                "Where isScheduled = 'Y')P "+
                "left outer join (Select  A.cus_id ,count(*) as count1 from tb_Customer_visit_status A "+
                "inner join tb_Customer B on A.cus_id = B.customer_id "+
                "Where isScheduled = 'Y' group by A.cus_id ) Q "+
                "on Q.cus_id=P.cus_id";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerVisitStatusDataModel data = new CustomerVisitStatusDataModel();
                data.setCusID(cursor.getString(cursor.getColumnIndex("cus_id")));
                //data.setTransactionID(cursor.getString(cursor.getColumnIndex("transaction_id")));
                //data.setCusStartDateTime(cursor.getString(cursor.getColumnIndex("cus_start_datetime")));
                //data.setCusExitDateTime(cursor.getString(cursor.getColumnIndex("cus_end_datetime")));
                data.setCustName(cursor.getString(cursor.getColumnIndex("customer_name")));
                data.setCusCode(cursor.getString(cursor.getColumnIndex("customer_code")));
                data.setCustNameArabic(cursor.getString(cursor.getColumnIndex("cus_NameArabic")));
                data.setSeqNo(cursor.getString(cursor.getColumnIndex("visit_seqNo")));
                data.setPageType("Plannedvisited");
                data.setCustvisitcount(cursor.getString(cursor.getColumnIndex("CustVisitCount")));
                customerVisitStatusActivityList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerVisitStatusActivityList;
    }

    public static ArrayList<CustomerVisitStatusDataModel> getTotalPlannedVisitCustomer(String cusId){
        ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();

        String selectQuery =  "Select  A.cus_id,A.transaction_id,A.cus_start_datetime ,ifnull(A.cus_end_datetime,'') as cus_end_datetime,B.visit_seqNo,B.customer_name ,B.cus_NameArabic,B.customer_code from tb_Customer_visit_status A " +
                " inner join tb_Customer B on A.cus_id = B.customer_id " +
                " Where "+ IS_SCHEDULED + " = 'Y'  AND " + CUSTOMER_ID + " = ?  order by cus_start_datetime desc ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusId});

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerVisitStatusDataModel data = new CustomerVisitStatusDataModel();
                data.setCusID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex("transaction_id")));
                data.setCusStartDateTime(cursor.getString(cursor.getColumnIndex("cus_start_datetime")));
                data.setCusExitDateTime(cursor.getString(cursor.getColumnIndex("cus_end_datetime")));
                data.setCustName(cursor.getString(cursor.getColumnIndex("customer_name")));
                data.setCusCode(cursor.getString(cursor.getColumnIndex("customer_code")));
                data.setCustNameArabic(cursor.getString(cursor.getColumnIndex("cus_NameArabic")));
                data.setSeqNo(cursor.getString(cursor.getColumnIndex("visit_seqNo")));
                customerVisitStatusActivityList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerVisitStatusActivityList;
    }

    public static ArrayList<CustomerVisitStatusDataModel> getTotalPlannedPendingVisit(){
        ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();
//,A.transaction_id,,A.cus_start_datetime ,A.cus_end_datetime
        //String selectQuery = "Select distinct A.cus_id  ,B.visit_seqNo,B.customer_name ,B.cus_NameArabic,B.customer_code from tb_Customer_visit_status A " +
        //        " inner join tb_Customer B on A.cus_id = B.customer_id " +
        //        " Where "+ IS_SCHEDULED + " = 'Y'";


//        String selectQuery =  "Select P.*,Q.count1 as CustVisitCount from(  "+
//        "Select distinct A.customer_id as cus_id  ,A.visit_seqNo ,A.customer_name ,A.cus_NameArabic,A.customer_code  from tb_Customer A "+
//        "where A.isScheduled = 'Y' and A.customer_id not in (select B.cus_id from tb_Customer_visit_status B ) "+
//				")P "+
//        "left outer join (Select  A. customer_id as cus_id ,count(*) as count1 from tb_Customer A "+
//        "where A.isScheduled = 'Y' and A.customer_id not in (select B.cus_id from tb_Customer_visit_status B ) " +
//                "group by A.customer_id ) Q "+
//        "on Q.cus_id=P.cus_id";

        String selectQuery = "Select distinct A.customer_id as cus_id  ,A.visit_seqNo ,A.customer_name ,A.cus_NameArabic,A.customer_code," +
                "0 as CustVisitCount   from tb_Customer A "+
                "where A.isScheduled = 'Y' and A.customer_id not in (select B.cus_id from tb_Customer_visit_status B)";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerVisitStatusDataModel data = new CustomerVisitStatusDataModel();
                data.setCusID(cursor.getString(cursor.getColumnIndex("cus_id")));
                //data.setTransactionID(cursor.getString(cursor.getColumnIndex("transaction_id")));
                //data.setCusStartDateTime(cursor.getString(cursor.getColumnIndex("cus_start_datetime")));
                //data.setCusExitDateTime(cursor.getString(cursor.getColumnIndex("cus_end_datetime")));
                data.setCustName(cursor.getString(cursor.getColumnIndex("customer_name")));
                data.setCusCode(cursor.getString(cursor.getColumnIndex("customer_code")));
                data.setCustNameArabic(cursor.getString(cursor.getColumnIndex("cus_NameArabic")));
                data.setSeqNo(cursor.getString(cursor.getColumnIndex("visit_seqNo")));
                data.setPageType("Plannedpending");
                data.setCustvisitcount(cursor.getString(cursor.getColumnIndex("CustVisitCount")));
                customerVisitStatusActivityList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerVisitStatusActivityList;
    }
    public static ArrayList<CustomerDataModel> isScheduledCustomers() {

        ArrayList<CustomerDataModel> customerList = new ArrayList<>();
        // Select All Query
        //    String selectQuery = "SELECT DISTINCT(cus_type,cus_TypeArabic) FROM " + TABLE_CUSTOMER;
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + IS_SCHEDULED + " = 'Y'";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerDataModel data = new CustomerDataModel();
                data.setCus_Name(cursor.getString(cursor.getColumnIndex(CUS_TYPE)));
                customerList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerList;

    }
    public static String getInvoiceMode(String cusID) {

        String invoiceMode = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                invoiceMode = cursor.getString(cursor.getColumnIndex(INVOICE_MODE));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return invoiceMode;
    }
    public static String isCustomerExits() {
        String customer = "0";

        String sumQuery = "SELECT 1 from  tb_Customer";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                customer = "1";
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return customer;
    }

    public static  String getRcsIsVat(String cusId) {

        String isScheduled = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{cusId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                isScheduled = cursor.getString(cursor.getColumnIndex(RCS_ISVAT));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return isScheduled;
    }
    public static  String getIsCashDeposit(String cusId) {

        String enableCashDeposit = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{cusId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                enableCashDeposit = cursor.getString(cursor.getColumnIndex(ENABLE_CASH_DEPOSIT));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return enableCashDeposit;
    }


    public static CustomerDataModel getSingleARManual(String cusID) {

        CustomerDataModel model = new CustomerDataModel();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                model.setARManual(cursor.getString(cursor.getColumnIndex(AR_MANUAL)));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static CustomerDataModel getSingleReturnType(String cusID) {

        CustomerDataModel model = new CustomerDataModel();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                model.setRcs_CusType(cursor.getString(cursor.getColumnIndex(GR_SETTINGS)));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static CustomerDataModel getSingleCustomerProfileSetting(String cusID) {

        CustomerDataModel model = new CustomerDataModel();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                model.setRcs_CusType(cursor.getString(cursor.getColumnIndex(CUSTOMER_TYPE)));
                model.setRcs_CreditDays(cursor.getString(cursor.getColumnIndex(CUSTOMER_CREDIT_DAYS)));
                model.setRcs_TotalCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_TOTAL_CREDIT_LIMIT)));
                model.setRcs_AvailableCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_AVAILABLE_CREDIT_LIMIT)));
                model.setRcs_UsedCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_USED_CREDIT_LIMIT)));
                model.setCus_RecaptureGeo(cursor.getString(cursor.getColumnIndex(CUS_RECAPTURE_GEO)));
                model.setCus_GeoCode(cursor.getString(cursor.getColumnIndex(CUSTOMER_GEOCODE)));
                model.setCus_Code(cursor.getString(cursor.getColumnIndex(CUSTOMER_CODE)));
                model.setCus_Name(cursor.getString(cursor.getColumnIndex(CUSTOMER_NAME)));
                model.setRcs_SelectionType(cursor.getString(cursor.getColumnIndex(RCS_SELECTION_TYPE)));
                model.setRcs_FencingRadius(cursor.getString(cursor.getColumnIndex(RCS_FENCING_RADIUS)));
                model.setIsScheduled(cursor.getString(cursor.getColumnIndex(IS_SCHEDULED)));
                model.setIs_order_promo(cursor.getString(cursor.getColumnIndex(RCS_ISORDERPROMO)));
                model.setRcs_FencingRadius(cursor.getString(cursor.getColumnIndex(RCS_FENCING_RADIUS)));
                model.setRcs_OnCallFeatures(cursor.getString(cursor.getColumnIndex(RCS_ON_CALL_FEATURES)));
                model.setCus_enforce_customerselection(cursor.getString(cursor.getColumnIndex(CUS_ENFORCE_CUSTSELECTION)));
                model.setCus_enforce_void(cursor.getString(cursor.getColumnIndex(CUS_ENFORCE_VOID)));
                model.setCusNameArabic(cursor.getString(cursor.getColumnIndex(CUS_NAME_ARABIC)));
                model.setRcs_NoOfInvoice(cursor.getString(cursor.getColumnIndex(RCS_NOOFINVOICE)));
                model.setFg_exemption(cursor.getString(cursor.getColumnIndex(FG_EXEMPTION)));
                model.setCashPayEnable(cursor.getString(cursor.getColumnIndex(CASH_PAY_ENABLE)));
                model.setEnableSuggOrder(cursor.getString(cursor.getColumnIndex(ENABLE_SUGGEST_ORD)));
                model.setUsed_order_credit_amt(cursor.getString(cursor.getColumnIndex(USEDORDERCREDITAMT)));
                model.setUsed_sales_credit_amt(cursor.getString(cursor.getColumnIndex(USEDSALESCREDITAMT)));
                model.setCustCategoryType(cursor.getString(cursor.getColumnIndex(CUSTCATEGORYTYPE)));

                model.setIsAR(cursor.getString(cursor.getColumnIndex(ISAR)));
                model.setIsSalesOrder(cursor.getString(cursor.getColumnIndex(ISSALESORDER)));
                model.setIsSalesJob(cursor.getString(cursor.getColumnIndex(RCS_ISSALESJOB)));
                model.setIsMerchandising(cursor.getString(cursor.getColumnIndex(ISMERCHANDISING)));
                model.setIsInvoicing_Sales(cursor.getString(cursor.getColumnIndex(ISINVOICINGSALES)));
                model.setIsInvoicing_GR(cursor.getString(cursor.getColumnIndex(ISINVOICING_GR)));
                model.setIsInvoicing_BR(cursor.getString(cursor.getColumnIndex(ISINVOICING_BR)));
                model.setIsInvoicing_FG(cursor.getString(cursor.getColumnIndex(ISINVOICING_FG)));
                model.setIsAdvPayment(cursor.getString(cursor.getColumnIndex(ISADVPAYMENT)));
                model.setRcs_MerchFeatures(cursor.getString(cursor.getColumnIndex(RCS_MERCHFEATURES)));
                model.setIsAdvPayment(cursor.getString(cursor.getColumnIndex(ISADVPAYMENT)));
                model.setRcs_MerchFeatures(cursor.getString(cursor.getColumnIndex(RCS_MERCHFEATURES)));
                model.setEnableOrderSign(cursor.getString(cursor.getColumnIndex(ENABLE_ORDER_SIGN)));
                model.setEnableSalesSign(cursor.getString(cursor.getColumnIndex(ENABLE_SALES_SIGN)));
                model.setGroupCode(cursor.getString(cursor.getColumnIndex(GROUP_CODE)));
                model.setGroupName(cursor.getString(cursor.getColumnIndex(GROUP_NAME)));
                model.setAlternateGroupCode(cursor.getString(cursor.getColumnIndex(ALTERNATE_GROUP_CODE)));
                model.setIsaltinvreq(cursor.getString(cursor.getColumnIndex(IS_ALT_INV_REQ)));
                model.setPaymentModes(cursor.getString(cursor.getColumnIndex(RCS_PAYMENTMODES)));
                model.setFGSeperate(cursor.getString(cursor.getColumnIndex(RCS_FGSEPERATE)));
                model.setGRSettings(cursor.getString(cursor.getColumnIndex(GR_SETTINGS)));
                model.setBRSettings(cursor.getString(cursor.getColumnIndex(BR_SETTINGS)));
                model.setIsFS(cursor.getString(cursor.getColumnIndex(IS_FS)));
                model.setRcs_FSFeatures(cursor.getString(cursor.getColumnIndex(RCS_FS_FEATURES)));
                model.setNegativeInvoiceAmt(cursor.getString(cursor.getColumnIndex(NEGATIVEINVOICEAMT)));
                model.setEnableInsight(cursor.getString(cursor.getColumnIndex(ENABLEINSIGHT)));
                model.setRcs_CustomerProfileSettings(cursor.getString(cursor.getColumnIndex(RCS_CUSPROFILESETTINGS)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<SpclPricingCustomerListDataModel> GetSpecialPricingCustomerList(String prhId,String paytype) {

        ArrayList<SpclPricingCustomerListDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT cm.customer_code,cm.customer_name,cm.cus_Area,cm.cus_Type,h.StartDate,h.EndDate,cm.cus_NameArabic" +
                " FROM tb_cus_secial_price_header h inner join tb_Customer cm on cm.customer_id=h.rcs_cus_ID where h.prh_id = '"+prhId+"' and h.prh_paymode='"+paytype+"' ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);
//        int key=0;
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpclPricingCustomerListDataModel data = new SpclPricingCustomerListDataModel();
//            data.setKeyID(String.valueOf(key));
                data.setCusCode(cursor.getString(cursor.getColumnIndex("customer_code")));
                data.setCusName(cursor.getString(cursor.getColumnIndex("customer_name")));
                data.setClassName(cursor.getString(cursor.getColumnIndex("cus_Type")));
                data.setCusNameArabic(cursor.getString(cursor.getColumnIndex("cus_NameArabic")));
                data.setRoute(cursor.getString(cursor.getColumnIndex("cus_Area")));
                data.setFromDate(cursor.getString(cursor.getColumnIndex("StartDate")));
                data.setToDate(cursor.getString(cursor.getColumnIndex("EndDate")));

//                data.setPrm_arabic_name(cursor.getString(cursor.getColumnIndex(PRM_ARABIC_NAME)));
//            key=key+1;
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static CustomerDataModel getOrderData(String cusID) {

        CustomerDataModel model = new CustomerDataModel();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                model.setRcs_IsRemarkOrderReq(cursor.getString(cursor.getColumnIndex(RCS_ISREMARK_ORDERREQ)));
                model.setEnableOrderSign(cursor.getString(cursor.getColumnIndex(ENABLE_ORDER_SIGN)));
                model.setRCS_IsAttachmentsOrder(cursor.getString(cursor.getColumnIndex(RCS_IS_ATTACHORDER)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static CustomerDataModel getArData(String cusID) {

        CustomerDataModel model = new CustomerDataModel();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                model.setRcs_IsRemarkAR(cursor.getString(cursor.getColumnIndex(RCS_ISREMARK_AR)));
                model.setRcs_IsSignatureAR(cursor.getString(cursor.getColumnIndex(RCS_ISSIGNATURE_AR)));
                model.setRCS_IsAttachmentsAR(cursor.getString(cursor.getColumnIndex(RCS_IS_ATTACHAR)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static CustomerDataModel getInvoiceData(String cusID) {

        CustomerDataModel model = new CustomerDataModel();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                model.setRcs_IsRemarkInvoice(cursor.getString(cursor.getColumnIndex(RCS_ISREMARK_INVOICE)));
                model.setRcs_IsSignatureInvoice(cursor.getString(cursor.getColumnIndex(RCS_ISSIGNATURE_INVOICE)));
                model.setRCS_IsAttachmentsInvoice(cursor.getString(cursor.getColumnIndex(RCS_IS_ATTACHINVOICE)));
                model.setRcs_CusType(cursor.getString(cursor.getColumnIndex(CUSTOMER_TYPE)));
                model.setEnableLPONumber(cursor.getString(cursor.getColumnIndex(ENABLELPONUMBER)));
                model.setLpoNumberMand(cursor.getString(cursor.getColumnIndex(LPONUMBERMAND)));
                model.setRcs_Grace_days(cursor.getString(cursor.getColumnIndex(RCS_GRACE_PERIOD)));
                model.setRcs_CreditDays(cursor.getString(cursor.getColumnIndex(CUSTOMER_CREDIT_DAYS)));
                model.setRcs_Grace_Amount(cursor.getString(cursor.getColumnIndex(RCS_GRACE_AMOUNT)));
                model.setRcs_TotalCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_TOTAL_CREDIT_LIMIT)));
                model.setCsh_id(cursor.getString(cursor.getColumnIndex(CSH_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static CustomerDataModel getCusExpiry(String cusID) {

        CustomerDataModel model = new CustomerDataModel();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                model.setEnableCusDocExpiryAlert(cursor.getString(cursor.getColumnIndex(ENABLE_CUS_DOC_EXPIRY_ALERT)));
                model.setAlertDays(cursor.getString(cursor.getColumnIndex(ALERT_DAYS)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    @SuppressLint("Range")
    public static String GetServiceReqSequence() {
        String ServiceReqSeq = "0";

        String sumQuery = "SELECT PRINTF('%06d',(select cus_ServiceSeq+1 from  tb_Customer)) as cus_ServiceSeq";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ServiceReqSeq = cursor.getString(cursor.getColumnIndex("cus_ServiceSeq"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return ServiceReqSeq;


    }

    public static String GetServiceReqSequenceByCusId(String customerId) {
        String serviceReqSeq = "0";

        String sumQuery = "SELECT PRINTF('%06d',(SELECT cus_ServiceSeq+1 FROM tb_Customer WHERE customer_id = ?)) AS cus_ServiceSeq";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{customerId});

        if (cursor != null && cursor.moveToFirst()) {
            serviceReqSeq = cursor.getString(cursor.getColumnIndex("cus_ServiceSeq"));
            cursor.close();
        }
        db.close();
        return serviceReqSeq;
    }

    public static void UpdateServiceReqSequence(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE tb_Customer SET  cus_ServiceSeq=cus_ServiceSeq+1");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateSer_ReqNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static String getCustomerName(String customerID) {
        String name = "";
        String selectQuery = "SELECT " + CUSTOMER_NAME + " FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{customerID});
        if (cursor != null) {
            cursor.moveToFirst();
            name = cursor.getString(cursor.getColumnIndex(CUSTOMER_NAME));
            cursor.close();
        }
        db.close();
        return name;
    }

    public static String getCustomerCode(String customerID) {
        String name = "";
        String selectQuery = "SELECT " + CUSTOMER_CODE + " FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{customerID});
        if (cursor != null) {
            cursor.moveToFirst();
            name = cursor.getString(cursor.getColumnIndex(CUSTOMER_CODE));
            cursor.close();
        }
        db.close();
        return name;
    }

    public static String getCurrentSecurityAmount(String customerID) {
        String name = "";
        String selectQuery = "SELECT " + RCS_CURRENT_SECURITY_AMOUNT + " FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{customerID});
        if (cursor != null) {
            cursor.moveToFirst();
            name = cursor.getString(cursor.getColumnIndex(RCS_CURRENT_SECURITY_AMOUNT));
            cursor.close();
        }
        db.close();
        return name;
    }
    public static String getPriceChangeFlagOrder(String cusID) {

        String name = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                name = cursor.getString(cursor.getColumnIndex(RCS_ENABLE_ORD_PRICE_CHANGE));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return name;
    }
    public static String getPriceChangeFlag(String cusID) {

        String name = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                name = cursor.getString(cursor.getColumnIndex(RCS_ENABLE_PRICE_CHANGE));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return name;
    }
    public static String getIsRetReqPriceChangeEnabled(String cusID) {

        String name = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                name = cursor.getString(cursor.getColumnIndex(RCS_ENABLE_RET_REQ_PRICE_CHANGE));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return name;
    }

    public static String getPriceChangeFlagDel(String cusID) {

        String name = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                name = cursor.getString(cursor.getColumnIndex(RCS_ENABLE_DEL_PRICE_CHANGE));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return name;
    }
    public static String getPaymentType(String cusID) {

        String paymentype = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                paymentype = cursor.getString(cursor.getColumnIndex(CUSTOMER_TYPE));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return paymentype;
    }
    public static String getARPaymentSubTypes(String cusID) {

        String paymentype = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                paymentype = cursor.getString(cursor.getColumnIndex(RCS_AR_PAYMODES));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return paymentype;
    }
    public static String getCouponPaymentSubTypes(String cusID) {

        String paymentype = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                paymentype = cursor.getString(cursor.getColumnIndex(RCS_COUPON_PAYMODE));
                Log.d("pauuuuiii",paymentype);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return paymentype;
    }

    public static String getResRetnInvoice(String cusID) {

        String resInvoice = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                resInvoice = cursor.getString(cursor.getColumnIndex(RCS_RESTRICTEDRTNSINGLEITEMINVOICE));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return resInvoice;
    }
    //lmd changes
    public static int IsCustomerExitsLoadin(String cusID) {

        int isCustomerExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isCustomerExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(CUSTOMER_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        //  db.close();
        return isCustomerExits;
    }


    public static String getCurrency(String customerID) {
        String name = "";
        String selectQuery = "SELECT " + CUS_CURRENCY_CODE + " FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{customerID});
        if (cursor != null) {
            cursor.moveToFirst();
            name = cursor.getString(cursor.getColumnIndex(CUS_CURRENCY_CODE));
            cursor.close();
        }
        db.close();
        return name;
    }

    public static String getAssetFeatures(String cusID) {

        String name = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                name = cursor.getString(cursor.getColumnIndex(RCS_ASSETFEATURES));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return name;
    }
    public static String getFrequentlyBoughtitems(String cusID) {

        String name = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                name = cursor.getString(cursor.getColumnIndex(RCS_ENABLE_FREQUENTLY_BOUGHTITEMS));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return name;
    }
    public static String getIsRetReqPriceChangeApprovalEnabled(String cusID) {

        String name = "";
        // Select All Query
        String selectQuery = "SELECT " + RCS_ENABLE_RET_REQ_PRICE_CHANGE_APPROVAL + " FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                name = cursor.getString(cursor.getColumnIndex(RCS_ENABLE_RET_REQ_PRICE_CHANGE_APPROVAL));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return name;
    }
    public static ArrayList<CustomerDataModel> getAllRouteCustomersWithConditionsForDO(String area, String cusType, String category,String type) {

        ArrayList<CustomerDataModel> customerList = new ArrayList<>();
        // Select All Query
        String sign="=";

        String selectQuery = "";

        if (area.equals("0")) {
            area = "";
        }
        if (cusType.equals("0")) {
            cusType = "";
        }

        if (type.equals("")){
            if (area.length() > 0 && cusType.length() > 0 && category.equals("0")) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " +
//                        " customer_type  = '" + area + "' AND cus_store_type = '" + cusStoreType + "'";
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " C " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE cus_Area  = '" + area + "' " +
                        "AND cus_Type = '" + cusType + "' ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";

            }
            else if (cusType.length() > 0 && area.length() == 0 && category.equals("0")) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " +
//                        " cus_store_type = '" + cusStoreType + "'";
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " C " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE  cus_Type = '" + cusType + "' " +
                        "ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            }
            else if (cusType.length() == 0 && area.length() > 0 && category.equals("0")) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE customer_type  = '" + area + "'";
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " C " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE cus_Area  = '" + area + "'" +
                        " ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";

            } else if (cusType.length() == 0 && area.length() == 0 && category.equals("0")) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER;
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " C " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";

            } else if (area.length() > 0 && cusType.length() > 0 && category.equals("D")) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER +
//                        " INNER JOIN tb_Delivery_Header ON " + TABLE_CUSTOMER + "." + CUSTOMER_ID
//                        + " = tb_Delivery_Header.cus_id " +
//                        " WHERE customer_type  = '" + area + "' AND cus_store_type = '" + cusStoreType + "' GROUP BY tb_Delivery_Header.cus_id";
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " C " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE  " +
                        "   cus_Area  = '" + area + "' AND cus_Type = '" + cusType + "'" +
                        " AND customer_id in(select distinct cus_id from tb_Delivery_Header )" +
                        " ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            } else if (cusType.length() > 0 && area.length() == 0 && category.equals("D")) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " INNER JOIN tb_Delivery_Header ON " +
//                        TABLE_CUSTOMER + "." + CUSTOMER_ID + " = tb_Delivery_Header.cus_id " +
//                        " WHERE cus_store_type = '" + cusStoreType + "' GROUP BY tb_Delivery_Header.cus_id";
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " C " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE cus_Type = '" + cusType + "' " +
                        " AND customer_id in(select distinct cus_id from tb_Delivery_Header )" +
                        "ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            } else if (cusType.length() == 0 && area.length() > 0 && category.equals("D")) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " INNER JOIN tb_Delivery_Header ON " +
//                        TABLE_CUSTOMER + "." + CUSTOMER_ID + " = tb_Delivery_Header.cus_id "
//                        + " WHERE customer_type  = '" + area + "' GROUP BY tb_Delivery_Header.cus_id";
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " C " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        " WHERE " +
                        "   cus_Area  = '" + area + "' " +
                        " AND customer_id in(select distinct cus_id from tb_Delivery_Header)" +
                        "ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            } else if (cusType.length() == 0 && area.length() == 0 && category.equals("D")) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " INNER JOIN tb_Delivery_Header ON " +
//                        TABLE_CUSTOMER + "." + CUSTOMER_ID + " = tb_Delivery_Header.cus_id GROUP BY tb_Delivery_Header.cus_id";
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " C " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE customer_id in(select distinct cus_id from tb_Delivery_Header )" +
                        "ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            }

            else if (area.length() > 0 && cusType.length() > 0 && category.equals("R")) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER +
//                        " INNER JOIN tb_scheduled_return ON " + TABLE_CUSTOMER + "." + CUSTOMER_ID
//                        + " = tb_scheduled_return.cus_id " +
//                        " WHERE customer_type  = '" + area + "' AND cus_store_type = '" + cusStoreType + "' GROUP BY tb_scheduled_return.cus_id";
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " C " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE  " +
                        "   cus_Area  = '" + area + "' AND cus_Type = '" + cusType + "'" +
                        " AND customer_id in(select distinct cus_ID from tb_scheduled_return )" +
                        " ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            } else if (cusType.length() > 0 && area.length() == 0 && category.equals("R")) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " INNER JOIN tb_scheduled_return ON " +
//                        TABLE_CUSTOMER + "." + CUSTOMER_ID + " = tb_scheduled_return.cus_id " +
//                        " WHERE cus_store_type = '" + cusStoreType + "' GROUP BY tb_scheduled_return.cus_id";
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " C " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE cus_Type = '" + cusType + "' " +
                        " AND customer_id in(select distinct cus_ID from tb_scheduled_return )" +
                        "ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            } else if (cusType.length() == 0 && area.length() > 0 && category.equals("R")) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " INNER JOIN tb_scheduled_return ON " +
//                        TABLE_CUSTOMER + "." + CUSTOMER_ID + " = tb_scheduled_return.cus_id "
//                        + " WHERE customer_type  = '" + area + "' GROUP BY tb_scheduled_return.cus_id";
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " C " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        " WHERE " +
                        "   cus_Area  = '" + area + "' " +
                        " AND customer_id in(select distinct cus_ID from tb_scheduled_return )" +
                        "ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            } else if (cusType.length() == 0 && area.length() == 0 && category.equals("R")) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " INNER JOIN tb_scheduled_return ON " +
//                        TABLE_CUSTOMER + "." + CUSTOMER_ID + " = tb_scheduled_return.cus_id GROUP BY tb_scheduled_return.cus_id";
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " C " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE customer_id in(select distinct cus_ID from tb_scheduled_return )" +
                        "ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            }
//            else if (area.length() > 0 && cusStoreType.length() > 0 && category.equals("Collection")) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " INNER JOIN tb_Collection_Header ON " +
//                        TABLE_CUSTOMER + "." + CUSTOMER_ID + " = tb_Collection_Header.cus_id " +
//                        " WHERE customer_type  = '" + area + "' AND cus_store_type = '" + cusStoreType + "' GROUP BY tb_Collection_Header.cus_id";
//            } else if (cusStoreType.length() > 0 && area.length() == 0 && category.equals("Collection")) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER +
//                        " INNER JOIN tb_Collection_Header ON " +
//                        TABLE_CUSTOMER + "." + CUSTOMER_ID + " = tb_Collection_Header.cus_id "
//                        + " WHERE cus_store_type = '" + cusStoreType + "' GROUP BY tb_Collection_Header.cus_id";
//            } else if (cusStoreType.length() == 0 && area.length() > 0 && category.equals("Collection")) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " INNER JOIN tb_Collection_Header ON " +
//                        TABLE_CUSTOMER + "." + CUSTOMER_ID + " = tb_Collection_Header.cus_id " +
//                        " WHERE customer_type  = '" + area + "' GROUP BY tb_Collection_Header.cus_id";
//            } else if (cusStoreType.length() == 0 && area.length() == 0 && category.equals("Collection")) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " INNER JOIN tb_Collection_Header ON " +
//                        TABLE_CUSTOMER + "." + CUSTOMER_ID + " = tb_Collection_Header.cus_id  GROUP BY tb_Collection_Header.cus_id";
//            }
        }
        else {
            if (area.length() > 0 && cusType.length() > 0 && category.equals("0")) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE CUSTOMER_TYPE In (" + type + ")  " +
//                        " AND customer_type  = '" + area + "' AND cus_store_type = '" + cusStoreType + "'";
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE "+CUSTOMER_TYPE+" In (" + type + ") " + " AND cus_Type = '" + cusType + "' " +
                        " AND  cus_Area  = '" + area + "'" +
                        " ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            } else if (cusType.length() > 0 && area.length() == 0 && category.equals("0")) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE CUSTOMER_TYPE In (" + type + ")  " +
//                        "AND cus_store_type = '" + cusStoreType + "'";
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE "+ CUSTOMER_TYPE+" In (" + type + ") " + " AND cus_Type = '" + cusType + "' " +
                        "ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            }
            else if (cusType.length() == 0 && area.length() > 0 && category.equals("0")) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE CUSTOMER_TYPE In (" + type + ")  AND cus_area  = '" + area + "'";
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE "+CUSTOMER_TYPE+" In (" + type + ") " + " AND cus_Area  = '" + area + "'" +
                        " ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            }
            else if (cusType.length() == 0 && area.length() == 0 && category.equals("0")) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER +" WHERE CUSTOMER_TYPE In (" + type + ")";
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE "+CUSTOMER_TYPE+" In (" + type + ") " + " ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            }
            else if (area.length() > 0 && cusType.length() > 0 && category.equals("D")) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER +
//                        " INNER JOIN tb_Delivery_Header ON " + TABLE_CUSTOMER + "." + CUSTOMER_ID
//                        + " = tb_Delivery_Header.cus_id " +
//                        " WHERE CUSTOMER_TYPE In (" + type + ")  AND customer_type  = '" + area + "' AND cus_store_type = '" + cusStoreType + "' GROUP BY tb_Delivery_Header.cus_id";
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE "+CUSTOMER_TYPE+" In (" + type + ") " + " " +
                        " AND  cus_Area  = '" + area + "' AND cus_Type = '" + cusType + "'" +
                        " AND customer_id in(select distinct cus_id from tb_Delivery_Header )" +
                        " ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            }
            else if (cusType.length() > 0 && area.length() == 0 && category.equals("D")) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " INNER JOIN tb_Delivery_Header ON " +
//                        TABLE_CUSTOMER + "." + CUSTOMER_ID + " = tb_Delivery_Header.cus_id " +
//                        " WHERE CUSTOMER_TYPE In (" + type + ")  AND cus_store_type = '" + cusStoreType + "' GROUP BY tb_Delivery_Header.cus_id";
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE "+CUSTOMER_TYPE+" In (" + type + ") " + " " +
                        " AND cus_Type = '" + cusType + "' " +
                        " AND customer_id in(select distinct cus_id from tb_Delivery_Header)" +
                        "ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            }
            else if (cusType.length() == 0 && area.length() > 0 && category.equals("D")) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " INNER JOIN tb_Delivery_Header ON " +
//                        TABLE_CUSTOMER + "." + CUSTOMER_ID + " = tb_Delivery_Header.cus_id "
//                        + " WHERE CUSTOMER_TYPE In (" + type + ")  AND  customer_type  = '" + area + "' GROUP BY tb_Delivery_Header.cus_id";
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE "+CUSTOMER_TYPE+" In (" + type + ") " + " " +
                        " AND  cus_Area  = '" + area + "'" +
                        " AND customer_id in(select distinct cus_id from tb_Delivery_Header " +
                        " left outer join tb_Customer_visit_status cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type )"+
//                        "where ord_date_new"+sign+"'"+category+"')" +
                        " ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            }
            else if (cusType.length() == 0 && area.length() == 0 && category.equals("D")) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " INNER JOIN tb_Delivery_Header ON " +
//                        TABLE_CUSTOMER + "." + CUSTOMER_ID + " = tb_Delivery_Header.cus_id WHERE CUSTOMER_TYPE In (" + type + ") GROUP BY tb_Delivery_Header.cus_id  ";
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE  "+CUSTOMER_TYPE+" In (" + type + ") " + "  " +
                        " AND customer_id in(select distinct cus_id from tb_Delivery_Header)" +
                        "ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            }

            else if (area.length() > 0 && cusType.length() > 0 && category.equals("R")) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER +
//                        " INNER JOIN tb_scheduled_return ON " + TABLE_CUSTOMER + "." + CUSTOMER_ID
//                        + " = tb_scheduled_return.cus_id " +
//                        " WHERE CUSTOMER_TYPE In (" + type + ")  AND customer_type  = '" + area + "' AND cus_store_type = '" + cusStoreType + "' GROUP BY tb_scheduled_return.cus_id";
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE "+CUSTOMER_TYPE+" In (" + type + ") " + " " +
                        " AND  cus_Area  = '" + area + "' AND cus_Type = '" + cusType + "'" +
                        " AND customer_id in(select distinct cus_ID from tb_scheduled_return )" +
                        " ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            }
            else if (cusType.length() > 0 && area.length() == 0 && category.equals("R")) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " INNER JOIN tb_scheduled_return ON " +
//                        TABLE_CUSTOMER + "." + CUSTOMER_ID + " = tb_scheduled_return.cus_id " +
//                        " WHERE CUSTOMER_TYPE In (" + type + ")  AND cus_store_type = '" + cusStoreType + "' GROUP BY tb_scheduled_return.cus_id";
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE "+CUSTOMER_TYPE+" In (" + type + ") " + " " +
                        " AND cus_Type = '" + cusType + "' " +
                        " AND customer_id in(select distinct cus_ID from tb_scheduled_return )" +
                        "ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            }
            else if (cusType.length() == 0 && area.length() > 0 && category.equals("R")) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " INNER JOIN tb_scheduled_return ON " +
//                        TABLE_CUSTOMER + "." + CUSTOMER_ID + " = tb_scheduled_return.cus_id "
//                        + " WHERE CUSTOMER_TYPE In (" + type + ")  AND  customer_type  = '" + area + "' GROUP BY tb_scheduled_return.cus_id";
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE "+CUSTOMER_TYPE+" In (" + type + ") " + " " +
                        " AND  cus_Area  = '" + area + "'" +
                        " AND customer_id in(select distinct cus_ID from tb_scheduled_return " +
                        " left outer join tb_Customer_visit_status cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type )"+
//                        "where ord_date_new"+sign+"'"+category+"')" +
                        " ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            }
            else if (cusType.length() == 0 && area.length() == 0 && category.equals("R")) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " INNER JOIN tb_scheduled_return ON " +
//                        TABLE_CUSTOMER + "." + CUSTOMER_ID + " = tb_scheduled_return.cus_id WHERE CUSTOMER_TYPE In (" + type + ") GROUP BY tb_scheduled_return.cus_id  ";
                selectQuery = "SELECT *,'0' as ardata,'0' as orderdata,'0' as invdata,ifnull(cvs.cus_end_status,'') as cus_end_status,ifnull(type.Cls_Name,'') as Cls_Name,ifnull(Area.are_Name,'') as are_Name FROM " + TABLE_CUSTOMER + " c " +
                        " left outer join (select distinct cus_id,cus_end_status from tb_Customer_visit_status where ifnull(cus_end_status,'')='Y') cvs on cvs.cus_id=c.customer_id "+
                        " left outer join tb_Area Area on Area.are_ID=c.cus_Area "+
                        " left outer join tb_Type type on type.cls_id=c.cus_Type "+
                        "WHERE  "+CUSTOMER_TYPE+" In (" + type + ") " + "  " +
                        " AND customer_id in(select distinct cus_ID from tb_scheduled_return )" +
                        "ORDER BY cast( " + VISIT_SEQ_NO + " as INTEGER)  ASC";
            }
//            else if (area.length() > 0 && cusStoreType.length() > 0 && category.equals("Collection")) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " INNER JOIN tb_Collection_Header ON " +
//                        TABLE_CUSTOMER + "." + CUSTOMER_ID + " = tb_Collection_Header.cus_id " +
//                        " WHERE  CUSTOMER_TYPE In (" + type + ")  AND customer_type  = '" + area + "' AND cus_store_type = '" + cusStoreType + "' GROUP BY tb_Collection_Header.cus_id";
//            }
//            else if (cusStoreType.length() > 0 && area.length() == 0 && category.equals("Collection")) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER +
//                        " INNER JOIN tb_Collection_Header ON " +
//                        TABLE_CUSTOMER + "." + CUSTOMER_ID + " = tb_Collection_Header.cus_id "
//                        + " WHERE CUSTOMER_TYPE In (" + type + ") AND cus_store_type = '" + cusStoreType + "' GROUP BY tb_Collection_Header.cus_id";
//            }
//            else if (cusStoreType.length() == 0 && area.length() > 0 && category.equals("Collection")) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " INNER JOIN tb_Collection_Header ON " +
//                        TABLE_CUSTOMER + "." + CUSTOMER_ID + " = tb_Collection_Header.cus_id " +
//                        " WHERE  CUSTOMER_TYPE In (" + type + ")  AND customer_type  = '" + area + "' GROUP BY tb_Collection_Header.cus_id ";
//            }
//            else if (cusStoreType.length() == 0 && area.length() == 0 && category.equals("Collection")) {
//                selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " INNER JOIN tb_Collection_Header ON " +
//                        TABLE_CUSTOMER + "." + CUSTOMER_ID + " = tb_Collection_Header.cus_id WHERE CUSTOMER_TYPE In (" + type + ")  GROUP BY tb_Collection_Header.cus_id";
//            }
        }


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Loggable.d("Select Qury: " + selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerDataModel data = new CustomerDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(CUSTOMER_ID)));
                data.setCus_Name(cursor.getString(cursor.getColumnIndex(CUSTOMER_NAME)));
                data.setCus_Code(cursor.getString(cursor.getColumnIndex(CUSTOMER_CODE)));
                data.setCus_Email(cursor.getString(cursor.getColumnIndex(CUSTOMER_EMAIL)));
                data.setCus_Phone(cursor.getString(cursor.getColumnIndex(CUSTOMER_PHONE)));
                data.setCus_Address(cursor.getString(cursor.getColumnIndex(CUSTOMER_ADDRESS)));
                data.setCus_GeoCode(cursor.getString(cursor.getColumnIndex(CUSTOMER_GEOCODE)));
                data.setRcs_TotalCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_TOTAL_CREDIT_LIMIT)));
                data.setRcs_UsedCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_USED_CREDIT_LIMIT)));
                data.setRouteCustomer(cursor.getString(cursor.getColumnIndex(ROUTE_CUSTOMER)));
                data.setIsInvoicing(cursor.getString(cursor.getColumnIndex(ISINVOICING)));
                data.setRcs_IsVAT(cursor.getString(cursor.getColumnIndex(RCS_ISVAT)));
                data.setIsAR(cursor.getString(cursor.getColumnIndex(ISAR)));
                data.setIsSalesJob(cursor.getString(cursor.getColumnIndex(RCS_ISSALESJOB)));
                data.setIsSalesOrder(cursor.getString(cursor.getColumnIndex(ISSALESORDER)));
                data.setIsSalesJob(cursor.getString(cursor.getColumnIndex(RCS_ISSALESJOB)));
                data.setIsMerchandising(cursor.getString(cursor.getColumnIndex(ISMERCHANDISING)));
                data.setIsInvoicing_Sales(cursor.getString(cursor.getColumnIndex(ISINVOICINGSALES)));
                data.setIsInvoicing_GR(cursor.getString(cursor.getColumnIndex(ISINVOICING_GR)));
                data.setIsInvoicing_BR(cursor.getString(cursor.getColumnIndex(ISINVOICING_BR)));
                data.setIsInvoicing_FG(cursor.getString(cursor.getColumnIndex(ISINVOICING_FG)));
                data.setIsAdvPayment(cursor.getString(cursor.getColumnIndex(ISADVPAYMENT)));
                data.setRcs_MerchFeatures(cursor.getString(cursor.getColumnIndex(RCS_MERCHFEATURES)));
                data.setRcs_VoidEnable(cursor.getString(cursor.getColumnIndex(RCS_VOIDENABLE)));
                data.setRcs_EditEnable(cursor.getString(cursor.getColumnIndex(RCS_EDITENABLE)));
                data.setRcs_StockEnable(cursor.getString(cursor.getColumnIndex(RCS_STOCKENABLE)));
                data.setRcs_PaymentTerms(cursor.getString(cursor.getColumnIndex(RCS_PAYMENTTERMS)));
                data.setRcs_Signature(cursor.getString(cursor.getColumnIndex(RCS_SIGNATURE)));
                data.setRcs_RoundAmount(cursor.getString(cursor.getColumnIndex(RCS_ROUNDAMOUNT)));
                data.setRcs_IsInvoiceDraft(cursor.getString(cursor.getColumnIndex(RCS_ISINVOICEDRAFT)));
                data.setRcs_IsPrintOut(cursor.getString(cursor.getColumnIndex(RCS_ISPRINTOUT)));
                data.setTransaction_count(cursor.getString(cursor.getColumnIndex(TRANSACTION_COUNT)));
                data.setRcs_CusType(cursor.getString(cursor.getColumnIndex("rcs_cusType")));
                data.setRcs_AvailableCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_AVAILABLE_CREDIT_LIMIT)));
                data.setRcs_CreditDays(cursor.getString(cursor.getColumnIndex(CUSTOMER_CREDIT_DAYS)));
                data.setRcs_CustomerShortName(cursor.getString(cursor.getColumnIndex(CUSTOMER_SHORT_NAME)));
                data.setRcs_IsSignatureInvoice(cursor.getString(cursor.getColumnIndex(RCS_ISSIGNATURE_INVOICE)));
                data.setRcs_IsRemarkInvoice(cursor.getString(cursor.getColumnIndex(RCS_ISREMARK_INVOICE)));
                data.setRcs_IsSignatureAR(cursor.getString(cursor.getColumnIndex(RCS_ISSIGNATURE_AR)));
                data.setRcs_IsRemarkAR(cursor.getString(cursor.getColumnIndex(RCS_ISREMARK_AR)));
                data.setRcs_IsRemarkOrderReq(cursor.getString(cursor.getColumnIndex(RCS_ISREMARK_ORDERREQ)));
                data.setIsScheduled(cursor.getString(cursor.getColumnIndex(IS_SCHEDULED)));
                data.setCus_area(cursor.getString(cursor.getColumnIndex(CUS_AREA)));
                data.setCus_type(cursor.getString(cursor.getColumnIndex(CUS_TYPE)));

                data.setCus_RecaptureGeo(cursor.getString(cursor.getColumnIndex(CUS_RECAPTURE_GEO)));
                data.setRcs_SelectionType(cursor.getString(cursor.getColumnIndex(RCS_SELECTION_TYPE)));
                data.setRcs_FencingRadius(cursor.getString(cursor.getColumnIndex(RCS_FENCING_RADIUS)));
                data.setExitStatus(cursor.getString(cursor.getColumnIndex(EXIT_STATUS)));
//                data.setVisit_seqNo(cursor.getString(cursor.getColumnIndex("seq_no")));
                data.setVisit_seqNo(cursor.getString(cursor.getColumnIndex(VISIT_SEQ_NO)));
                data.setIs_order_promo(cursor.getString(cursor.getColumnIndex(RCS_ISORDERPROMO)));
                data.setRcs_OnCallFeatures(cursor.getString(cursor.getColumnIndex(RCS_ON_CALL_FEATURES)));
                data.setCus_enforce_customerselection(cursor.getString(cursor.getColumnIndex(CUS_ENFORCE_CUSTSELECTION)));
                data.setCus_enforce_void(cursor.getString(cursor.getColumnIndex(CUS_ENFORCE_VOID)));
                data.setCusNameArabic(cursor.getString(cursor.getColumnIndex(CUS_NAME_ARABIC)));
                data.setFg_exemption(cursor.getString(cursor.getColumnIndex(FG_EXEMPTION)));
                data.setCashPayEnable(cursor.getString(cursor.getColumnIndex(CASH_PAY_ENABLE)));
                data.setUsed_order_credit_amt(cursor.getString(cursor.getColumnIndex(USEDORDERCREDITAMT)));
                data.setUsed_sales_credit_amt(cursor.getString(cursor.getColumnIndex(USEDSALESCREDITAMT)));
                data.setCustCategoryType(cursor.getString(cursor.getColumnIndex(CUSTCATEGORYTYPE)));
                data.setEnableOrderSign(cursor.getString(cursor.getColumnIndex(ENABLE_ORDER_SIGN)));
                data.setEnableSalesSign(cursor.getString(cursor.getColumnIndex(ENABLE_SALES_SIGN)));
                data.setGroupCode(cursor.getString(cursor.getColumnIndex(GROUP_CODE)));
                data.setGroupName(cursor.getString(cursor.getColumnIndex(GROUP_NAME)));
                data.setAlternateGroupCode(cursor.getString(cursor.getColumnIndex(ALTERNATE_GROUP_CODE)));
                data.setIsaltinvreq(cursor.getString(cursor.getColumnIndex(IS_ALT_INV_REQ)));
                data.setFGSeperate(cursor.getString(cursor.getColumnIndex(RCS_FGSEPERATE)));
                data.setRcs_MinInvoiceValue(cursor.getString(cursor.getColumnIndex(MIN_INVOICE_VALUE)));
                data.setRcs_no_must_sell_itm(cursor.getString(cursor.getColumnIndex(RCS_NO_MUST_SELL_ITM)));
                data.setRcs_enable_pd_approval(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_PD_APPROVAL)));
                data.setOrddata(cursor.getString(cursor.getColumnIndex("orderdata")));
                data.setArdata(cursor.getString(cursor.getColumnIndex("ardata")));
                data.setInvdata(cursor.getString(cursor.getColumnIndex("invdata")));
                data.setCus_end_status(cursor.getString(cursor.getColumnIndex("cus_end_status")));
                data.setCus_area_name(cursor.getString(cursor.getColumnIndex("are_Name")));
                data.setCus_type_name(cursor.getString(cursor.getColumnIndex("Cls_Name")));
                data.setRcs_VoidEnableInsightCustomer(cursor.getString(cursor.getColumnIndex(RCS_VOIDENABLEINSIGHTCUSTOMER)));

                data.setRcs_DelNoteInvoiceType(cursor.getString(cursor.getColumnIndex(RCS_DELNOTEINVOICETYPE))
                );

//                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
//                data.setCus_ID(cursor.getString(cursor.getColumnIndex(CUSTOMER_ID)));
//                data.setCus_Name(cursor.getString(cursor.getColumnIndex(CUSTOMER_NAME)));
//                data.setCus_Code(cursor.getString(cursor.getColumnIndex(CUSTOMER_CODE)));
//                data.setRcs_CustomerShortName(cursor.getString(cursor.getColumnIndex(CUSTOMER_SHORT_NAME)));
//                data.setCus_ContactPerson(cursor.getString(cursor.getColumnIndex(CUSTOMER_CONTACT_PERSON)));
//                data.setCus_Email(cursor.getString(cursor.getColumnIndex(CUSTOMER_EMAIL)));
//                data.setCus_ContactNo(cursor.getString(cursor.getColumnIndex(CUSTOMER_MOBILE)));
//                data.setCus_Whatsapp(cursor.getString(cursor.getColumnIndex(CUSTOMER_WHATSAPP)));
//                data.setCus_Address(cursor.getString(cursor.getColumnIndex(CUSTOMER_ADDRESS)));
//                data.setCus_GeoLoc(cursor.getString(cursor.getColumnIndex(CUSTOMER_GEO_LOC)));
//                data.setCus_Type(cursor.getString(cursor.getColumnIndex(CUSTOMER_TYPE)));
//                data.setCus_TotalCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_TOTAL_CREDIT_LIMIT)));
//                data.setCus_UsedCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_USED_CREDIT_LIMIT)));
//                data.setCus_AvailableCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_AVAILABLE_CREDIT_LIMIT)));
//                data.setCus_CreditDays(cursor.getString(cursor.getColumnIndex(CUSTOMER_CREDIT_DAYS)));
//                data.setIsLoadIn(cursor.getString(cursor.getColumnIndex(IS_LOAD_IN)));
//                data.setCus_IsVatEnabled(cursor.getString(cursor.getColumnIndex(CUSTOMER_IS_VAT_ENABLE)));
//                data.setCus_IsInvoiceEnabled(cursor.getString(cursor.getColumnIndex(CUSTOMER_IS_INVOICE_ENABLE)));
//                data.setCus_Is_Order_Promo(cursor.getString(cursor.getColumnIndex(CUS_IS_ORDER_PROMO)));
//                data.setTransaction_count(cursor.getString(cursor.getColumnIndex(TRANSACTION_COUNT)));
//                data.setRcs_OnCallFeatures(cursor.getString(cursor.getColumnIndex(RCS_ON_CALL_FEATURES)));
//                data.setCus_enforce_customerselection(cursor.getString(cursor.getColumnIndex(CUS_ENFORCE_CUSTSELECTION)));
//                data.setCus_enforce_void(cursor.getString(cursor.getColumnIndex(CUS_ENFORCE_VOID)));
//                data.setCus_area(cursor.getString(cursor.getColumnIndex(CUS_AREA)));
//                data.setCus_storetype(cursor.getString(cursor.getColumnIndex(CUS_STORE_TYPE)));
//                data.setCusNameArabic(cursor.getString(cursor.getColumnIndex(CUS_ARABIC_NAME)));
//                data.setFg_exemption(cursor.getString(cursor.getColumnIndex(FG_EXEMPTION)));
//                data.setInvoicemode(cursor.getString(cursor.getColumnIndex(INVOICEMODE)));
//                if(cursor.getString(cursor.getColumnIndex(CSH_OUTLETTYPE))==null || cursor.getString(cursor.getColumnIndex(CSH_OUTLETTYPE)).equals("")){
//                    data.setCsh_OutletType("P");
//                }
//                else {
//                    data.setCsh_OutletType(cursor.getString(cursor.getColumnIndex(CSH_OUTLETTYPE)));
//                }
//                // data.setCsh_OutletType(cursor.getString(cursor.getColumnIndex(CSH_OUTLETTYPE)));
//                data.setCus_DocType(cursor.getString(cursor.getColumnIndex(CUS_DOCTYPE)));
//                data.setCus_DocumentFormat(cursor.getString(cursor.getColumnIndex(CUS_DOCUMENTFORMAT)));
//                data.setInvoiceLocation(cursor.getString(cursor.getColumnIndex(INVOICE_LOCATION)));


                customerList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerList;
    }
    public static String getSettingValue(String columnName) {
        String value = null;
        SQLiteDatabase db = null;
        Cursor cursor = null;

        try {
            db = open();  // use your DBHelper
            cursor = db.query(
                    TABLE_CUSTOMER,            // Table name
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
    public static CustomerDataModel getCreditLimitPercentage(String cusID) {
        CustomerDataModel model = new CustomerDataModel();

        // Select only the required fields
        String selectQuery = "SELECT " + CUSTOMER_TOTAL_CREDIT_LIMIT + ", " +
                RCS_AVAILABLE_CREDIT_LIMIT_PERCENTAGE + ", " +
                CUSTOMER_TYPE +
                " FROM " + TABLE_CUSTOMER +
                " WHERE " + CUSTOMER_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                model.setRcs_TotalCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_TOTAL_CREDIT_LIMIT)));
                model.setRcs_AvailableCreditLimitPercentage(cursor.getString(cursor.getColumnIndex(RCS_AVAILABLE_CREDIT_LIMIT_PERCENTAGE)));
                model.setCus_type(cursor.getString(cursor.getColumnIndex(CUSTOMER_TYPE)));
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static String getFGSeperate(String cusID) {

        String name = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                name = cursor.getString(cursor.getColumnIndex(RCS_FGSEPERATE));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return name;
    }
    public static String getFGSeperate(SQLiteDatabase db, String cusID) {

        String name = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                name = cursor.getString(cursor.getColumnIndex(RCS_FGSEPERATE));

                cursor.moveToNext();
            }
            cursor.close();
        }

        // db.close();
        return name;
    }
    public static String getAltInvReqForInvoice(String cusID) {

        String name = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                name = cursor.getString(cursor.getColumnIndex(IS_ALT_INV_REQ));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return name;
    }
    public static String getAltInvReqForInvoice(SQLiteDatabase db, String cusID) {

        String name = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write

        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                name = cursor.getString(cursor.getColumnIndex(IS_ALT_INV_REQ));

                cursor.moveToNext();
            }
            cursor.close();
        }

        // db.close();
        return name;
    }

    public static String getAltInvReq(String cusID) {

        String name = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                name = cursor.getString(cursor.getColumnIndex(IS_ALT_INV_REQ));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return name;
    }
    public static String getCustomerType(String cusID) {

        String name = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                name = cursor.getString(cursor.getColumnIndex(CUSTOMER_TYPE));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return name;
    }
    public static String getCustomerType(SQLiteDatabase db, String cusID) {

        String name = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write

        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                name = cursor.getString(cursor.getColumnIndex(CUSTOMER_TYPE));

                cursor.moveToNext();
            }
            cursor.close();
        }

        // db.close();
        return name;
    }


    public static ArrayList<CustomerDataModel> getAllRouteCustomersNew() {

        ArrayList<CustomerDataModel> list = new ArrayList<>();
        SQLiteDatabase db = open();

        String query =

                "WITH started AS ( " +
                        "    SELECT cus_id " +
                        "    FROM tb_Customer_visit_status " +
                        "    WHERE cus_start_status = 'Y' " +
                        "), " +

                        "cust AS ( " +
                        "    SELECT " +
                        "        c.*, " +
                        "        COALESCE(seq.seq_no, 0) AS seq_no, " +
                        "        cvs.cus_end_status, " +
                        "        a.are_Name, " +
                        "        t.Cls_Name, " +
                        "        CASE WHEN COALESCE(seq.seq_no,0) > 0 THEN 1 ELSE 2 END AS grp " +
                        "    FROM tb_customer c " +
                        "    LEFT JOIN tb_customer_sequence seq ON seq.cus_id = c.customer_id " +
                        "    LEFT JOIN tb_Customer_visit_status cvs ON cvs.cus_id = c.customer_id " +
                        "    LEFT JOIN tb_Area a ON a.are_ID = c.cus_Area " +
                        "    LEFT JOIN tb_Type t ON t.cls_id = c.cus_Type " +
                        "    WHERE c.isScheduled = 'Y' " +
                        "), " +

                        "available AS ( " +
                        "    SELECT * FROM cust c " +
                        "    LEFT JOIN started s ON s.cus_id = c.customer_id " +
                        "    WHERE s.cus_id IS NULL " +   // remove started customers
                        ") " +

                        "SELECT * FROM available " +
                        "ORDER BY grp ASC, seq_no ASC, customer_id ASC " +
                        "LIMIT 2;";

        Cursor cursor = db.rawQuery(query, null);

        if (cursor != null && cursor.moveToFirst()) {

            do {
                CustomerDataModel data = new CustomerDataModel();

                // All fields from tb_customer (YOUR ORIGINAL FIELDS)
                data.setpKey(cursor.getInt(cursor.getColumnIndexOrThrow(ID)));
                data.setCus_ID(cursor.getString(cursor.getColumnIndexOrThrow(CUSTOMER_ID)));
                data.setCus_Name(cursor.getString(cursor.getColumnIndexOrThrow(CUSTOMER_NAME)));
                data.setCus_Code(cursor.getString(cursor.getColumnIndexOrThrow(CUSTOMER_CODE)));
                data.setCus_Email(cursor.getString(cursor.getColumnIndexOrThrow(CUSTOMER_EMAIL)));
                data.setCus_Phone(cursor.getString(cursor.getColumnIndexOrThrow(CUSTOMER_PHONE)));
                data.setCus_Address(cursor.getString(cursor.getColumnIndexOrThrow(CUSTOMER_ADDRESS)));
                data.setCus_GeoCode(cursor.getString(cursor.getColumnIndexOrThrow(CUSTOMER_GEOCODE)));
                data.setRcs_TotalCreditLimit(cursor.getString(cursor.getColumnIndexOrThrow(CUSTOMER_TOTAL_CREDIT_LIMIT)));
                data.setRcs_UsedCreditLimit(cursor.getString(cursor.getColumnIndexOrThrow(CUSTOMER_USED_CREDIT_LIMIT)));
                data.setRouteCustomer(cursor.getString(cursor.getColumnIndexOrThrow(ROUTE_CUSTOMER)));
                data.setIsInvoicing(cursor.getString(cursor.getColumnIndexOrThrow(ISINVOICING)));
                data.setRcs_IsVAT(cursor.getString(cursor.getColumnIndexOrThrow(RCS_ISVAT)));
                data.setIsAR(cursor.getString(cursor.getColumnIndexOrThrow(ISAR)));
                data.setIsSalesJob(cursor.getString(cursor.getColumnIndexOrThrow(RCS_ISSALESJOB)));
                data.setIsSalesOrder(cursor.getString(cursor.getColumnIndexOrThrow(ISSALESORDER)));
                data.setIsMerchandising(cursor.getString(cursor.getColumnIndexOrThrow(ISMERCHANDISING)));
                data.setIsInvoicing_Sales(cursor.getString(cursor.getColumnIndexOrThrow(ISINVOICINGSALES)));
                data.setIsInvoicing_GR(cursor.getString(cursor.getColumnIndexOrThrow(ISINVOICING_GR)));
                data.setIsInvoicing_BR(cursor.getString(cursor.getColumnIndexOrThrow(ISINVOICING_BR)));
                data.setIsInvoicing_FG(cursor.getString(cursor.getColumnIndexOrThrow(ISINVOICING_FG)));
                data.setIsAdvPayment(cursor.getString(cursor.getColumnIndexOrThrow(ISADVPAYMENT)));
                data.setRcs_MerchFeatures(cursor.getString(cursor.getColumnIndexOrThrow(RCS_MERCHFEATURES)));
                data.setRcs_VoidEnable(cursor.getString(cursor.getColumnIndexOrThrow(RCS_VOIDENABLE)));
                data.setRcs_EditEnable(cursor.getString(cursor.getColumnIndexOrThrow(RCS_EDITENABLE)));
                data.setRcs_StockEnable(cursor.getString(cursor.getColumnIndexOrThrow(RCS_STOCKENABLE)));
                data.setRcs_PaymentTerms(cursor.getString(cursor.getColumnIndexOrThrow(RCS_PAYMENTTERMS)));
                data.setRcs_Signature(cursor.getString(cursor.getColumnIndexOrThrow(RCS_SIGNATURE)));
                data.setRcs_RoundAmount(cursor.getString(cursor.getColumnIndexOrThrow(RCS_ROUNDAMOUNT)));
                data.setRcs_IsInvoiceDraft(cursor.getString(cursor.getColumnIndexOrThrow(RCS_ISINVOICEDRAFT)));
                data.setRcs_IsPrintOut(cursor.getString(cursor.getColumnIndexOrThrow(RCS_ISPRINTOUT)));
                data.setTransaction_count(cursor.getString(cursor.getColumnIndexOrThrow(TRANSACTION_COUNT)));
                data.setRcs_CusType(cursor.getString(cursor.getColumnIndexOrThrow(CUSTOMER_TYPE)));
                data.setRcs_AvailableCreditLimit(cursor.getString(cursor.getColumnIndexOrThrow(CUSTOMER_AVAILABLE_CREDIT_LIMIT)));
                data.setRcs_CreditDays(cursor.getString(cursor.getColumnIndexOrThrow(CUSTOMER_CREDIT_DAYS)));
                data.setRcs_CustomerShortName(cursor.getString(cursor.getColumnIndexOrThrow(CUSTOMER_SHORT_NAME)));
                data.setRcs_IsSignatureInvoice(cursor.getString(cursor.getColumnIndexOrThrow(RCS_ISSIGNATURE_INVOICE)));
                data.setRcs_IsRemarkInvoice(cursor.getString(cursor.getColumnIndexOrThrow(RCS_ISREMARK_INVOICE)));
                data.setRcs_IsSignatureAR(cursor.getString(cursor.getColumnIndexOrThrow(RCS_ISSIGNATURE_AR)));
                data.setRcs_IsRemarkAR(cursor.getString(cursor.getColumnIndexOrThrow(RCS_ISREMARK_AR)));
                data.setRcs_IsRemarkOrderReq(cursor.getString(cursor.getColumnIndexOrThrow(RCS_ISREMARK_ORDERREQ)));
                data.setIsScheduled(cursor.getString(cursor.getColumnIndexOrThrow(IS_SCHEDULED)));
                data.setCus_area(cursor.getString(cursor.getColumnIndexOrThrow(CUS_AREA)));
                data.setCus_type(cursor.getString(cursor.getColumnIndexOrThrow(CUS_TYPE)));
                data.setCus_RecaptureGeo(cursor.getString(cursor.getColumnIndexOrThrow(CUS_RECAPTURE_GEO)));
                data.setRcs_SelectionType(cursor.getString(cursor.getColumnIndexOrThrow(RCS_SELECTION_TYPE)));
                data.setRcs_FencingRadius(cursor.getString(cursor.getColumnIndexOrThrow(RCS_FENCING_RADIUS)));
                data.setExitStatus(cursor.getString(cursor.getColumnIndexOrThrow(EXIT_STATUS)));
//                data.setVisit_seqNo(cursor.getString(cursor.getColumnIndexOrThrow(VISIT_SEQ_NO)));
                data.setVisit_seqNo(cursor.getString(cursor.getColumnIndex("seq_no")));

                data.setIs_order_promo(cursor.getString(cursor.getColumnIndexOrThrow(RCS_ISORDERPROMO)));
                data.setRcs_OnCallFeatures(cursor.getString(cursor.getColumnIndexOrThrow(RCS_ON_CALL_FEATURES)));
                data.setCus_enforce_customerselection(cursor.getString(cursor.getColumnIndexOrThrow(CUS_ENFORCE_CUSTSELECTION)));
                data.setCus_enforce_void(cursor.getString(cursor.getColumnIndexOrThrow(CUS_ENFORCE_VOID)));
                data.setCusNameArabic(cursor.getString(cursor.getColumnIndexOrThrow(CUS_NAME_ARABIC)));
                data.setFg_exemption(cursor.getString(cursor.getColumnIndexOrThrow(FG_EXEMPTION)));
                data.setCashPayEnable(cursor.getString(cursor.getColumnIndexOrThrow(CASH_PAY_ENABLE)));
                data.setUsed_order_credit_amt(cursor.getString(cursor.getColumnIndexOrThrow(USEDORDERCREDITAMT)));
                data.setUsed_sales_credit_amt(cursor.getString(cursor.getColumnIndexOrThrow(USEDSALESCREDITAMT)));
                data.setCustCategoryType(cursor.getString(cursor.getColumnIndexOrThrow(CUSTCATEGORYTYPE)));
                data.setEnableOrderSign(cursor.getString(cursor.getColumnIndexOrThrow(ENABLE_ORDER_SIGN)));
                data.setEnableSalesSign(cursor.getString(cursor.getColumnIndexOrThrow(ENABLE_SALES_SIGN)));
                data.setGroupCode(cursor.getString(cursor.getColumnIndexOrThrow(GROUP_CODE)));
                data.setGroupName(cursor.getString(cursor.getColumnIndexOrThrow(GROUP_NAME)));
                data.setAlternateGroupCode(cursor.getString(cursor.getColumnIndexOrThrow(ALTERNATE_GROUP_CODE)));
                data.setIsaltinvreq(cursor.getString(cursor.getColumnIndexOrThrow(IS_ALT_INV_REQ)));
                data.setFGSeperate(cursor.getString(cursor.getColumnIndexOrThrow(RCS_FGSEPERATE)));
                data.setRcs_MinInvoiceValue(cursor.getString(cursor.getColumnIndexOrThrow(MIN_INVOICE_VALUE)));
                data.setRcs_no_must_sell_itm(cursor.getString(cursor.getColumnIndexOrThrow(RCS_NO_MUST_SELL_ITM)));
                data.setRcs_enable_pd_approval(cursor.getString(cursor.getColumnIndexOrThrow(RCS_ENABLE_PD_APPROVAL)));

                // NEW FIELDS
                data.setCus_end_status(cursor.getString(cursor.getColumnIndexOrThrow("cus_end_status")));
                data.setCus_area_name(cursor.getString(cursor.getColumnIndexOrThrow("are_Name")));
                data.setCus_type_name(cursor.getString(cursor.getColumnIndexOrThrow("Cls_Name")));

                list.add(data);

            } while (cursor.moveToNext());

            cursor.close();
        }

        db.close();
        return list;
    }



    public static int getCustomerCount() {
        int invSeq = 0; // Default value in case nothing is found
        SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery("SELECT " + CUSTOMER_ID + " FROM " + TABLE_CUSTOMER + " LIMIT 1", null);
            if (cursor.moveToFirst()) {
                invSeq = cursor.getInt(cursor.getColumnIndexOrThrow(CUSTOMER_ID));
            }
        } catch (Exception e) {
            Loggable.d(TAG, "getInvSeq exception: " + e.getMessage());
        } finally {
            if (cursor != null) cursor.close();
            db.close();
        }

        return invSeq;
    }

    public static ArrayList<CustomerDataModel> getAllRouteCustomersWithConditionsForDLNew(String sch,String sign) {

        ArrayList<CustomerDataModel> customerList = new ArrayList<>();

        String selectQuery =
                "WITH cust AS (\n" +
                        "    SELECT\n" +
                        "        c.*,\n" +
                        "        COALESCE(seq.seq_no, 0) AS seq_no,\n" +
                        "        cvs.cus_end_status,\n" +
                        "        cvs.cus_start_status,\n" +
                        "        a.are_Name,\n" +
                        "        t.Cls_Name,\n" +
                        "        CASE\n" +
                        "            WHEN COALESCE(seq.seq_no, 0) > 0 THEN 1\n" +
                        "            ELSE 2\n" +
                        "        END AS grp\n" +
                        "    FROM tb_Customer c\n" +
                        "    LEFT JOIN tb_customer_sequence seq\n" +
                        "        ON seq.cus_id = c.customer_id\n" +
                        "    LEFT JOIN tb_Customer_visit_status cvs\n" +
                        "        ON cvs.cus_id = c.customer_id\n" +
                        "    LEFT JOIN tb_Area a\n" +
                        "        ON a.are_ID = c.cus_Area\n" +
                        "    LEFT JOIN tb_Type t\n" +
                        "        ON t.cls_id = c.cus_Type\n" +
                        "    WHERE c.isScheduled = 'Y'\n" +
                        "      AND EXISTS (\n" +
                        "          SELECT 1\n" +
                        "          FROM tb_recent_order_delivery_header dh\n" +
                        "          WHERE dh.ord_cusID = c.customer_id\n" +
                        "            AND dh.ord_date_new "+ sign + " '" + sch + "' " +
                        "      )\n" +
                        "),\n" +
                        "started AS (\n" +
                        "    SELECT cus_id\n" +
                        "    FROM tb_Customer_visit_status\n" +
                        "    WHERE cus_start_status = 'Y'\n" +
                        "),\n" +
                        "available AS (\n" +
                        "    SELECT c.*\n" +
                        "    FROM cust c\n" +
                        "    LEFT JOIN started s\n" +
                        "        ON s.cus_id = c.customer_id\n" +
                        "    WHERE s.cus_id IS NULL\n" +
                        "),\n" +
                        "next_two AS (\n" +
                        "    SELECT *\n" +
                        "    FROM available\n" +
                        "    ORDER BY grp ASC, seq_no ASC, customer_id ASC\n" +
                        "    LIMIT 2\n" +
                        ")\n" +
                        "SELECT *,\n" +
                        "       seq_no AS visit_seq_no,\n" +
                        "       '0' AS ardata,\n" +
                        "       '0' AS orderdata,\n" +
                        "       '0' AS invdata\n" +
                        "FROM next_two;\n";
//
//                "WITH cust AS ( " +
//                        "    SELECT  " +
//                        "        c.*, " +
//                        "        COALESCE(seq.seq_no,0) AS seq_no, " +
//                        "        cvs.cus_end_status, " +
//                        "        cvs.cus_start_status, " +
//                        "        a.are_Name, " +
//                        "        t.Cls_Name, " +
//                        "        dh.ord_date_new, " +
//                        "        CASE WHEN COALESCE(seq.seq_no,0) > 0 THEN 1 ELSE 2 END AS grp " +
//                        "    FROM tb_Customer c " +
//                        "    LEFT JOIN tb_customer_sequence seq ON seq.cus_id = c.customer_id " +
//                        "    LEFT JOIN tb_Customer_visit_status cvs ON cvs.cus_id = c.customer_id " +
//                        "    LEFT JOIN tb_Area a ON a.are_ID = c.cus_Area " +
//                        "    LEFT JOIN tb_Type t ON t.cls_id = c.cus_Type " +
//                        "    INNER JOIN tb_recent_order_delivery_header dh ON dh.ord_cusID = c.customer_id " +
//                        "    WHERE c.isScheduled = 'Y' " +
//                        "      AND dh.ord_date_new " + sign + " '" + sch + "' " +
//                        "), " +
//
//                        "started AS ( " +
//                        "    SELECT cus_id FROM tb_Customer_visit_status WHERE cus_start_status = 'Y' " +
//                        "), " +
//
//                        "available AS ( " +
//                        "    SELECT * FROM cust c " +
//                        "    LEFT JOIN started s ON s.cus_id = c.customer_id " +
//                        "    WHERE s.cus_id IS NULL " +   // remove started customers
//                        "), " +
//
//                        "next_two AS ( " +
//                        "    SELECT * FROM available " +
//                        "    ORDER BY grp ASC, seq_no ASC, customer_id ASC " +
//                        "    LIMIT 2 " +
//                        ") " +
//
//                        "SELECT *, seq_no AS visit_seq_no, '0' AS ardata, '0' AS orderdata, '0' AS invdata " +
//                        "FROM next_two;";
        SQLiteDatabase db = open();
        Loggable.d("Select Query: " + selectQuery);

        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                CustomerDataModel data = new CustomerDataModel();

                // Your full field extraction
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(CUSTOMER_ID)));
                data.setCus_Name(cursor.getString(cursor.getColumnIndex(CUSTOMER_NAME)));
                data.setCus_Code(cursor.getString(cursor.getColumnIndex(CUSTOMER_CODE)));
                data.setCus_Email(cursor.getString(cursor.getColumnIndex(CUSTOMER_EMAIL)));
                data.setCus_Phone(cursor.getString(cursor.getColumnIndex(CUSTOMER_PHONE)));
                data.setCus_Address(cursor.getString(cursor.getColumnIndex(CUSTOMER_ADDRESS)));
                data.setCus_GeoCode(cursor.getString(cursor.getColumnIndex(CUSTOMER_GEOCODE)));
                data.setRcs_TotalCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_TOTAL_CREDIT_LIMIT)));
                data.setRcs_UsedCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_USED_CREDIT_LIMIT)));
                data.setRouteCustomer(cursor.getString(cursor.getColumnIndex(ROUTE_CUSTOMER)));
                data.setIsInvoicing(cursor.getString(cursor.getColumnIndex(ISINVOICING)));
                data.setRcs_IsVAT(cursor.getString(cursor.getColumnIndex(RCS_ISVAT)));
                data.setIsAR(cursor.getString(cursor.getColumnIndex(ISAR)));
                data.setIsSalesJob(cursor.getString(cursor.getColumnIndex(RCS_ISSALESJOB)));
                data.setIsSalesOrder(cursor.getString(cursor.getColumnIndex(ISSALESORDER)));
                data.setIsMerchandising(cursor.getString(cursor.getColumnIndex(ISMERCHANDISING)));
                data.setIsInvoicing_Sales(cursor.getString(cursor.getColumnIndex(ISINVOICINGSALES)));
                data.setIsInvoicing_GR(cursor.getString(cursor.getColumnIndex(ISINVOICING_GR)));
                data.setIsInvoicing_BR(cursor.getString(cursor.getColumnIndex(ISINVOICING_BR)));
                data.setIsInvoicing_FG(cursor.getString(cursor.getColumnIndex(ISINVOICING_FG)));
                data.setIsAdvPayment(cursor.getString(cursor.getColumnIndex(ISADVPAYMENT)));
                data.setRcs_MerchFeatures(cursor.getString(cursor.getColumnIndex(RCS_MERCHFEATURES)));
                data.setRcs_VoidEnable(cursor.getString(cursor.getColumnIndex(RCS_VOIDENABLE)));
                data.setRcs_EditEnable(cursor.getString(cursor.getColumnIndex(RCS_EDITENABLE)));
                data.setRcs_StockEnable(cursor.getString(cursor.getColumnIndex(RCS_STOCKENABLE)));
                data.setRcs_PaymentTerms(cursor.getString(cursor.getColumnIndex(RCS_PAYMENTTERMS)));
                data.setRcs_Signature(cursor.getString(cursor.getColumnIndex(RCS_SIGNATURE)));
                data.setRcs_RoundAmount(cursor.getString(cursor.getColumnIndex(RCS_ROUNDAMOUNT)));
                data.setRcs_IsInvoiceDraft(cursor.getString(cursor.getColumnIndex(RCS_ISINVOICEDRAFT)));
                data.setRcs_IsPrintOut(cursor.getString(cursor.getColumnIndex(RCS_ISPRINTOUT)));
                data.setTransaction_count(cursor.getString(cursor.getColumnIndex(TRANSACTION_COUNT)));
                data.setRcs_CusType(cursor.getString(cursor.getColumnIndex(CUSTOMER_TYPE)));
                data.setRcs_AvailableCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_AVAILABLE_CREDIT_LIMIT)));
                data.setRcs_CreditDays(cursor.getString(cursor.getColumnIndex(CUSTOMER_CREDIT_DAYS)));
                data.setRcs_CustomerShortName(cursor.getString(cursor.getColumnIndex(CUSTOMER_SHORT_NAME)));
                data.setRcs_IsSignatureInvoice(cursor.getString(cursor.getColumnIndex(RCS_ISSIGNATURE_INVOICE)));
                data.setRcs_IsRemarkInvoice(cursor.getString(cursor.getColumnIndex(RCS_ISREMARK_INVOICE)));
                data.setRcs_IsSignatureAR(cursor.getString(cursor.getColumnIndex(RCS_ISSIGNATURE_AR)));
                data.setRcs_IsRemarkAR(cursor.getString(cursor.getColumnIndex(RCS_ISREMARK_AR)));
                data.setRcs_IsRemarkOrderReq(cursor.getString(cursor.getColumnIndex(RCS_ISREMARK_ORDERREQ)));
                data.setIsScheduled(cursor.getString(cursor.getColumnIndex(IS_SCHEDULED)));
                data.setCus_area(cursor.getString(cursor.getColumnIndex(CUS_AREA)));
                data.setCus_type(cursor.getString(cursor.getColumnIndex(CUS_TYPE)));
                data.setCus_RecaptureGeo(cursor.getString(cursor.getColumnIndex(CUS_RECAPTURE_GEO)));
                data.setRcs_SelectionType(cursor.getString(cursor.getColumnIndex(RCS_SELECTION_TYPE)));
                data.setRcs_FencingRadius(cursor.getString(cursor.getColumnIndex(RCS_FENCING_RADIUS)));
                data.setExitStatus(cursor.getString(cursor.getColumnIndex(EXIT_STATUS)));
                data.setVisit_seqNo(cursor.getString(cursor.getColumnIndex("visit_seq_no")));
                data.setCus_end_status(cursor.getString(cursor.getColumnIndex("cus_end_status")));
                data.setCus_area_name(cursor.getString(cursor.getColumnIndex("are_Name")));
                data.setCus_type_name(cursor.getString(cursor.getColumnIndex("Cls_Name")));

                customerList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerList;
    }


    public static ArrayList<CustomerDataModel> getAllRouteCustomersWithConditionsForDONew() {

        ArrayList<CustomerDataModel> customerList = new ArrayList<>();
        // Select All Query
        String selectQuery =
                "WITH all_seq AS ( " +
                        "   SELECT CAST(seq_no AS INTEGER) AS seq_no, cus_id " +
                        "   FROM tb_customer_sequence " +
                        "), " +

                        "started AS ( " +
                        "   SELECT DISTINCT CAST(s.seq_no AS INTEGER) AS seq_no " +
                        "   FROM tb_customer_sequence s " +
                        "   INNER JOIN tb_Customer_visit_status v ON v.cus_id = s.cus_id " +
                        "   WHERE v.cus_start_status = 'Y' " +
                        "), " +

                        "max_started AS ( " +
                        "   SELECT IFNULL(MAX(seq_no), -1) AS max_seq FROM started " +
                        "), " +

                        "min_sched AS ( " +
                        "   SELECT MIN(CAST(seq_no AS INTEGER)) AS min_seq " +
                        "   FROM tb_customer_sequence " +
                        "   WHERE cus_id IN (SELECT DISTINCT cus_id FROM tb_Delivery_Header) " +
                        "), " +

                        "started_has_min AS ( " +
                        "   SELECT CASE WHEN EXISTS(SELECT 1 FROM started s WHERE s.seq_no = (SELECT min_seq FROM min_sched)) " +
                        "              THEN 1 ELSE 0 END AS has_min " +
                        "), " +

                        "next_forward AS ( " +
                        "   SELECT seq_no " +
                        "   FROM all_seq " +
                        "   WHERE seq_no > (SELECT max_seq FROM max_started) " +
                        "     AND cus_id IN (SELECT DISTINCT cus_id FROM tb_Delivery_Header) " +
                        "   ORDER BY seq_no ASC " +
                        "   LIMIT 2 " +
                        "), " +

                        "next_wrap AS ( " +
                        "   SELECT seq_no " +
                        "   FROM all_seq " +
                        "   WHERE seq_no NOT IN (SELECT seq_no FROM started) " +
                        "     AND cus_id IN (SELECT DISTINCT cus_id FROM tb_Delivery_Header) " +
                        "   ORDER BY seq_no ASC " +
                        "   LIMIT 2 " +
                        "), " +

                        "final_seq AS ( " +
                        "   SELECT seq_no FROM next_forward WHERE (SELECT has_min FROM started_has_min) = 1 " +
                        "   UNION " +
                        "   SELECT seq_no FROM next_wrap WHERE (SELECT has_min FROM started_has_min) = 0 " +
                        ") " +

                        "SELECT DISTINCT c.*, " +
                        "       '0' AS ardata, '0' AS orderdata, '0' AS invdata, " +
                        "       IFNULL(cvs.cus_end_status,'') AS cus_end_status, " +
                        "       IFNULL(cvs.cus_start_status,'') AS cus_start_status, " +
                        "       IFNULL(type.Cls_Name,'') AS Cls_Name, " +
                        "       IFNULL(Area.are_Name,'') AS are_Name, " +
                        "       s.seq_no AS visit_seq_no " +
                        "FROM final_seq fs " +
                        "INNER JOIN tb_customer_sequence s ON CAST(s.seq_no AS INTEGER) = fs.seq_no " +
                        "INNER JOIN tb_Customer c ON c.customer_id = s.cus_id " +
                        "LEFT JOIN tb_Customer_visit_status cvs ON cvs.cus_id = c.customer_id " +
                        "LEFT JOIN tb_Area Area ON Area.are_ID = c.cus_Area " +
                        "LEFT JOIN tb_Type type ON type.cls_id = c.cus_Type " +
                        "WHERE c.isScheduled = 'Y' " +
                        "AND c.customer_id IN (SELECT DISTINCT cus_id FROM tb_Delivery_Header) " +
                        "ORDER BY CAST(fs.seq_no AS INTEGER);";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Loggable.d("Select Qury: " + selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerDataModel data = new CustomerDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(CUSTOMER_ID)));
                data.setCus_Name(cursor.getString(cursor.getColumnIndex(CUSTOMER_NAME)));
                data.setCus_Code(cursor.getString(cursor.getColumnIndex(CUSTOMER_CODE)));
                data.setCus_Email(cursor.getString(cursor.getColumnIndex(CUSTOMER_EMAIL)));
                data.setCus_Phone(cursor.getString(cursor.getColumnIndex(CUSTOMER_PHONE)));
                data.setCus_Address(cursor.getString(cursor.getColumnIndex(CUSTOMER_ADDRESS)));
                data.setCus_GeoCode(cursor.getString(cursor.getColumnIndex(CUSTOMER_GEOCODE)));
                data.setRcs_TotalCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_TOTAL_CREDIT_LIMIT)));
                data.setRcs_UsedCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_USED_CREDIT_LIMIT)));
                data.setRouteCustomer(cursor.getString(cursor.getColumnIndex(ROUTE_CUSTOMER)));
                data.setIsInvoicing(cursor.getString(cursor.getColumnIndex(ISINVOICING)));
                data.setRcs_IsVAT(cursor.getString(cursor.getColumnIndex(RCS_ISVAT)));
                data.setIsAR(cursor.getString(cursor.getColumnIndex(ISAR)));
                data.setIsSalesJob(cursor.getString(cursor.getColumnIndex(RCS_ISSALESJOB)));
                data.setIsSalesOrder(cursor.getString(cursor.getColumnIndex(ISSALESORDER)));
                data.setIsSalesJob(cursor.getString(cursor.getColumnIndex(RCS_ISSALESJOB)));
                data.setIsMerchandising(cursor.getString(cursor.getColumnIndex(ISMERCHANDISING)));
                data.setIsInvoicing_Sales(cursor.getString(cursor.getColumnIndex(ISINVOICINGSALES)));
                data.setIsInvoicing_GR(cursor.getString(cursor.getColumnIndex(ISINVOICING_GR)));
                data.setIsInvoicing_BR(cursor.getString(cursor.getColumnIndex(ISINVOICING_BR)));
                data.setIsInvoicing_FG(cursor.getString(cursor.getColumnIndex(ISINVOICING_FG)));
                data.setIsAdvPayment(cursor.getString(cursor.getColumnIndex(ISADVPAYMENT)));
                data.setRcs_MerchFeatures(cursor.getString(cursor.getColumnIndex(RCS_MERCHFEATURES)));
                data.setRcs_VoidEnable(cursor.getString(cursor.getColumnIndex(RCS_VOIDENABLE)));
                data.setRcs_EditEnable(cursor.getString(cursor.getColumnIndex(RCS_EDITENABLE)));
                data.setRcs_StockEnable(cursor.getString(cursor.getColumnIndex(RCS_STOCKENABLE)));
                data.setRcs_PaymentTerms(cursor.getString(cursor.getColumnIndex(RCS_PAYMENTTERMS)));
                data.setRcs_Signature(cursor.getString(cursor.getColumnIndex(RCS_SIGNATURE)));
                data.setRcs_RoundAmount(cursor.getString(cursor.getColumnIndex(RCS_ROUNDAMOUNT)));
                data.setRcs_IsInvoiceDraft(cursor.getString(cursor.getColumnIndex(RCS_ISINVOICEDRAFT)));
                data.setRcs_IsPrintOut(cursor.getString(cursor.getColumnIndex(RCS_ISPRINTOUT)));
                data.setTransaction_count(cursor.getString(cursor.getColumnIndex(TRANSACTION_COUNT)));
                data.setRcs_CusType(cursor.getString(cursor.getColumnIndex(CUSTOMER_TYPE)));
                data.setRcs_AvailableCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_AVAILABLE_CREDIT_LIMIT)));
                data.setRcs_CreditDays(cursor.getString(cursor.getColumnIndex(CUSTOMER_CREDIT_DAYS)));
                data.setRcs_CustomerShortName(cursor.getString(cursor.getColumnIndex(CUSTOMER_SHORT_NAME)));
                data.setRcs_IsSignatureInvoice(cursor.getString(cursor.getColumnIndex(RCS_ISSIGNATURE_INVOICE)));
                data.setRcs_IsRemarkInvoice(cursor.getString(cursor.getColumnIndex(RCS_ISREMARK_INVOICE)));
                data.setRcs_IsSignatureAR(cursor.getString(cursor.getColumnIndex(RCS_ISSIGNATURE_AR)));
                data.setRcs_IsRemarkAR(cursor.getString(cursor.getColumnIndex(RCS_ISREMARK_AR)));
                data.setRcs_IsRemarkOrderReq(cursor.getString(cursor.getColumnIndex(RCS_ISREMARK_ORDERREQ)));
                data.setIsScheduled(cursor.getString(cursor.getColumnIndex(IS_SCHEDULED)));
                data.setCus_area(cursor.getString(cursor.getColumnIndex(CUS_AREA)));
                data.setCus_type(cursor.getString(cursor.getColumnIndex(CUS_TYPE)));

                data.setCus_RecaptureGeo(cursor.getString(cursor.getColumnIndex(CUS_RECAPTURE_GEO)));
                data.setRcs_SelectionType(cursor.getString(cursor.getColumnIndex(RCS_SELECTION_TYPE)));
                data.setRcs_FencingRadius(cursor.getString(cursor.getColumnIndex(RCS_FENCING_RADIUS)));
                data.setExitStatus(cursor.getString(cursor.getColumnIndex(EXIT_STATUS)));
//                data.setVisit_seqNo(cursor.getString(cursor.getColumnIndex("seq_no")));
                data.setVisit_seqNo(cursor.getString(cursor.getColumnIndex(VISIT_SEQ_NO)));
                data.setIs_order_promo(cursor.getString(cursor.getColumnIndex(RCS_ISORDERPROMO)));
                data.setRcs_OnCallFeatures(cursor.getString(cursor.getColumnIndex(RCS_ON_CALL_FEATURES)));
                data.setCus_enforce_customerselection(cursor.getString(cursor.getColumnIndex(CUS_ENFORCE_CUSTSELECTION)));
                data.setCus_enforce_void(cursor.getString(cursor.getColumnIndex(CUS_ENFORCE_VOID)));
                data.setCusNameArabic(cursor.getString(cursor.getColumnIndex(CUS_NAME_ARABIC)));
                data.setFg_exemption(cursor.getString(cursor.getColumnIndex(FG_EXEMPTION)));
                data.setCashPayEnable(cursor.getString(cursor.getColumnIndex(CASH_PAY_ENABLE)));
                data.setUsed_order_credit_amt(cursor.getString(cursor.getColumnIndex(USEDORDERCREDITAMT)));
                data.setUsed_sales_credit_amt(cursor.getString(cursor.getColumnIndex(USEDSALESCREDITAMT)));
                data.setCustCategoryType(cursor.getString(cursor.getColumnIndex(CUSTCATEGORYTYPE)));
                data.setEnableOrderSign(cursor.getString(cursor.getColumnIndex(ENABLE_ORDER_SIGN)));
                data.setEnableSalesSign(cursor.getString(cursor.getColumnIndex(ENABLE_SALES_SIGN)));
                data.setGroupCode(cursor.getString(cursor.getColumnIndex(GROUP_CODE)));
                data.setGroupName(cursor.getString(cursor.getColumnIndex(GROUP_NAME)));
                data.setAlternateGroupCode(cursor.getString(cursor.getColumnIndex(ALTERNATE_GROUP_CODE)));
                data.setIsaltinvreq(cursor.getString(cursor.getColumnIndex(IS_ALT_INV_REQ)));
                data.setFGSeperate(cursor.getString(cursor.getColumnIndex(RCS_FGSEPERATE)));
                data.setRcs_MinInvoiceValue(cursor.getString(cursor.getColumnIndex(MIN_INVOICE_VALUE)));
                data.setRcs_no_must_sell_itm(cursor.getString(cursor.getColumnIndex(RCS_NO_MUST_SELL_ITM)));
                data.setRcs_enable_pd_approval(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_PD_APPROVAL)));
                data.setCus_end_status(cursor.getString(cursor.getColumnIndex("cus_end_status")));
                data.setCus_area_name(cursor.getString(cursor.getColumnIndex("are_Name")));
                data.setCus_type_name(cursor.getString(cursor.getColumnIndex("Cls_Name")));
                data.setRcs_VoidEnableInsightCustomer(cursor.getString(cursor.getColumnIndex(RCS_VOIDENABLEINSIGHTCUSTOMER)));

                customerList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerList;
    }
    public static ArrayList<CustomerDataModel> getAllRouteCustomersWithConditionsForFSNew(String sch,String sign) {

        ArrayList<CustomerDataModel> customerList = new ArrayList<>();
        // Select All Query
        String selectQuery =
                "WITH started AS ( " +
                        "    SELECT DISTINCT CAST(c.visit_seqNo AS INTEGER) AS seq " +
                        "    FROM tb_Customer c " +
                        "    INNER JOIN tb_Customer_visit_status v ON v.cus_id = c.customer_id " +
                        "    WHERE IFNULL(v.cus_start_status,'') = 'Y' " +
                        "), " +

                        "max_started AS ( " +
                        "    SELECT IFNULL(MAX(seq), -1) AS max_seq FROM started " +
                        "), " +

                        "min_scheduled_seq AS ( " +
                        "    SELECT MIN(CAST(visit_seqNo AS INTEGER)) AS min_seq " +
                        "    FROM tb_Customer " +
                        "    WHERE isScheduled = 'Y' " +
                        "), " +

                        "started_has_min AS ( " +
                        "    SELECT CASE WHEN EXISTS(SELECT 1 FROM started s " +
                        "                  WHERE s.seq = (SELECT min_seq FROM min_scheduled_seq)) " +
                        "           THEN 1 ELSE 0 END AS has_min " +
                        "), " +

                        "next_seq AS ( " +
                        "    SELECT CAST(seq_no AS INTEGER) AS seq " +
                        "    FROM tb_customer_sequence " +
                        "    WHERE CAST(seq_no AS INTEGER) > (SELECT max_seq FROM max_started) " +
                        "      AND cus_id IN (SELECT customer_id FROM tb_Customer WHERE isScheduled='Y') " +
                        "    ORDER BY CAST(seq_no AS INTEGER) ASC " +
                        "    LIMIT 2 " +
                        "), " +

                        "smallest_non_started AS ( " +
                        "    SELECT CAST(seq_no AS INTEGER) AS seq " +
                        "    FROM tb_customer_sequence " +
                        "    WHERE cus_id IN (SELECT customer_id FROM tb_Customer WHERE isScheduled='Y') " +
                        "      AND CAST(seq_no AS INTEGER) NOT IN (SELECT seq FROM started) " +
                        "    ORDER BY CAST(seq_no AS INTEGER) ASC " +
                        "    LIMIT 2 " +
                        "), " +

                        "final_seq AS ( " +
                        "    SELECT seq FROM next_seq WHERE (SELECT has_min FROM started_has_min) = 1 " +
                        "    UNION " +
                        "    SELECT seq FROM smallest_non_started WHERE (SELECT has_min FROM started_has_min) = 0 " +
                        ") " +

                        "SELECT DISTINCT " +
                        "    c.*, " +
                        "    IFNULL(cvs.cus_end_status,'') AS cus_end_status, " +
                        "    IFNULL(type.Cls_Name,'') AS Cls_Name, " +
                        "    IFNULL(Area.are_Name,'') AS are_Name, " +
                        "    CAST(c.visit_seqNo AS INTEGER) AS visit_seq_no " +
                        "FROM tb_Customer c " +
                        "INNER JOIN tb_service_job s ON s.cus_ID = c.customer_id " +
                        "INNER JOIN final_seq fs ON fs.seq = CAST(c.visit_seqNo AS INTEGER) " +
                        "LEFT JOIN tb_Customer_visit_status cvs ON cvs.cus_id = c.customer_id " +
                        "LEFT JOIN tb_Area Area ON Area.are_ID = c.cus_Area " +
                        "LEFT JOIN tb_Type type ON type.cls_id = c.cus_Type " +
                        "WHERE c.isScheduled = 'Y' " +
                        "AND s.ScheduledDateNew " + sign + " '" + sch + "' " +
                        "ORDER BY fs.seq ASC;";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Loggable.d("Select Qury: "+selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerDataModel data = new CustomerDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(CUSTOMER_ID)));
                data.setCus_Name(cursor.getString(cursor.getColumnIndex(CUSTOMER_NAME)));
                data.setCus_Code(cursor.getString(cursor.getColumnIndex(CUSTOMER_CODE)));
                data.setCus_Email(cursor.getString(cursor.getColumnIndex(CUSTOMER_EMAIL)));
                data.setCus_Phone(cursor.getString(cursor.getColumnIndex(CUSTOMER_PHONE)));
                data.setCus_Address(cursor.getString(cursor.getColumnIndex(CUSTOMER_ADDRESS)));
                data.setCus_GeoCode(cursor.getString(cursor.getColumnIndex(CUSTOMER_GEOCODE)));
                data.setRcs_TotalCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_TOTAL_CREDIT_LIMIT)));
                data.setRcs_UsedCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_USED_CREDIT_LIMIT)));
                data.setRouteCustomer(cursor.getString(cursor.getColumnIndex(ROUTE_CUSTOMER)));
                data.setIsInvoicing(cursor.getString(cursor.getColumnIndex(ISINVOICING)));
                data.setRcs_IsVAT(cursor.getString(cursor.getColumnIndex(RCS_ISVAT)));
                data.setIsAR(cursor.getString(cursor.getColumnIndex(ISAR)));
                data.setIsSalesJob(cursor.getString(cursor.getColumnIndex(RCS_ISSALESJOB)));
                data.setIsSalesOrder(cursor.getString(cursor.getColumnIndex(ISSALESORDER)));
                data.setIsSalesJob(cursor.getString(cursor.getColumnIndex(RCS_ISSALESJOB)));
                data.setIsMerchandising(cursor.getString(cursor.getColumnIndex(ISMERCHANDISING)));
                data.setIsInvoicing_Sales(cursor.getString(cursor.getColumnIndex(ISINVOICINGSALES)));
                data.setIsInvoicing_GR(cursor.getString(cursor.getColumnIndex(ISINVOICING_GR)));
                data.setIsInvoicing_BR(cursor.getString(cursor.getColumnIndex(ISINVOICING_BR)));
                data.setIsInvoicing_FG(cursor.getString(cursor.getColumnIndex(ISINVOICING_FG)));
                data.setIsAdvPayment(cursor.getString(cursor.getColumnIndex(ISADVPAYMENT)));
                data.setRcs_MerchFeatures(cursor.getString(cursor.getColumnIndex(RCS_MERCHFEATURES)));
                data.setRcs_VoidEnable(cursor.getString(cursor.getColumnIndex(RCS_VOIDENABLE)));
                data.setRcs_EditEnable(cursor.getString(cursor.getColumnIndex(RCS_EDITENABLE)));
                data.setRcs_StockEnable(cursor.getString(cursor.getColumnIndex(RCS_STOCKENABLE)));
                data.setRcs_PaymentTerms(cursor.getString(cursor.getColumnIndex(RCS_PAYMENTTERMS)));
                data.setRcs_Signature(cursor.getString(cursor.getColumnIndex(RCS_SIGNATURE)));
                data.setRcs_RoundAmount(cursor.getString(cursor.getColumnIndex(RCS_ROUNDAMOUNT)));
                data.setRcs_IsInvoiceDraft(cursor.getString(cursor.getColumnIndex(RCS_ISINVOICEDRAFT)));
                data.setRcs_IsPrintOut(cursor.getString(cursor.getColumnIndex(RCS_ISPRINTOUT)));
                data.setTransaction_count(cursor.getString(cursor.getColumnIndex(TRANSACTION_COUNT)));
                data.setRcs_CusType(cursor.getString(cursor.getColumnIndex(CUSTOMER_TYPE)));
                data.setRcs_AvailableCreditLimit(cursor.getString(cursor.getColumnIndex(CUSTOMER_AVAILABLE_CREDIT_LIMIT)));
                data.setRcs_CreditDays(cursor.getString(cursor.getColumnIndex(CUSTOMER_CREDIT_DAYS)));
                data.setRcs_CustomerShortName(cursor.getString(cursor.getColumnIndex(CUSTOMER_SHORT_NAME)));
                data.setRcs_IsSignatureInvoice(cursor.getString(cursor.getColumnIndex(RCS_ISSIGNATURE_INVOICE)));
                data.setRcs_IsRemarkInvoice(cursor.getString(cursor.getColumnIndex(RCS_ISREMARK_INVOICE)));
                data.setRcs_IsSignatureAR(cursor.getString(cursor.getColumnIndex(RCS_ISSIGNATURE_AR)));
                data.setRcs_IsRemarkAR(cursor.getString(cursor.getColumnIndex(RCS_ISREMARK_AR)));
                data.setRcs_IsRemarkOrderReq(cursor.getString(cursor.getColumnIndex(RCS_ISREMARK_ORDERREQ)));
                data.setIsScheduled(cursor.getString(cursor.getColumnIndex(IS_SCHEDULED)));
                data.setCus_area(cursor.getString(cursor.getColumnIndex(CUS_AREA)));
                data.setCus_type(cursor.getString(cursor.getColumnIndex(CUS_TYPE)));
                data.setCus_RecaptureGeo(cursor.getString(cursor.getColumnIndex(CUS_RECAPTURE_GEO)));
                data.setRcs_SelectionType(cursor.getString(cursor.getColumnIndex(RCS_SELECTION_TYPE)));
                data.setRcs_FencingRadius(cursor.getString(cursor.getColumnIndex(RCS_FENCING_RADIUS)));
                data.setExitStatus(cursor.getString(cursor.getColumnIndex(EXIT_STATUS)));
                data.setVisit_seqNo(cursor.getString(cursor.getColumnIndex(VISIT_SEQ_NO)));
                data.setIs_order_promo(cursor.getString(cursor.getColumnIndex(RCS_ISORDERPROMO)));
                data.setRcs_OnCallFeatures(cursor.getString(cursor.getColumnIndex(RCS_ON_CALL_FEATURES)));
                data.setCus_enforce_customerselection(cursor.getString(cursor.getColumnIndex(CUS_ENFORCE_CUSTSELECTION)));
                data.setCus_enforce_void(cursor.getString(cursor.getColumnIndex(CUS_ENFORCE_VOID)));
                data.setCusNameArabic(cursor.getString(cursor.getColumnIndex(CUS_NAME_ARABIC)));
                data.setFg_exemption(cursor.getString(cursor.getColumnIndex(FG_EXEMPTION)));
                data.setCashPayEnable(cursor.getString(cursor.getColumnIndex(CASH_PAY_ENABLE)));
                data.setUsed_order_credit_amt(cursor.getString(cursor.getColumnIndex(USEDORDERCREDITAMT)));
                data.setUsed_sales_credit_amt(cursor.getString(cursor.getColumnIndex(USEDSALESCREDITAMT)));
                data.setCustCategoryType(cursor.getString(cursor.getColumnIndex(CUSTCATEGORYTYPE)));
                data.setEnableOrderSign(cursor.getString(cursor.getColumnIndex(ENABLE_ORDER_SIGN)));
                data.setEnableSalesSign(cursor.getString(cursor.getColumnIndex(ENABLE_SALES_SIGN)));
                data.setGroupCode(cursor.getString(cursor.getColumnIndex(GROUP_CODE)));
                data.setGroupName(cursor.getString(cursor.getColumnIndex(GROUP_NAME)));
                data.setAlternateGroupCode(cursor.getString(cursor.getColumnIndex(ALTERNATE_GROUP_CODE)));
                data.setIsaltinvreq(cursor.getString(cursor.getColumnIndex(IS_ALT_INV_REQ)));
                data.setFGSeperate(cursor.getString(cursor.getColumnIndex(RCS_FGSEPERATE)));
                data.setRcs_MinInvoiceValue(cursor.getString(cursor.getColumnIndex(MIN_INVOICE_VALUE)));
                data.setRcs_no_must_sell_itm(cursor.getString(cursor.getColumnIndex(RCS_NO_MUST_SELL_ITM)));
                data.setRcs_enable_pd_approval(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_PD_APPROVAL)));
                data.setCus_end_status(cursor.getString(cursor.getColumnIndex("cus_end_status")));
                data.setCus_area_name(cursor.getString(cursor.getColumnIndex("are_Name")));
                data.setCus_type_name(cursor.getString(cursor.getColumnIndex("Cls_Name")));
                data.setRcs_VoidEnableInsightCustomer(cursor.getString(cursor.getColumnIndex(RCS_VOIDENABLEINSIGHTCUSTOMER)));
                // data.setRcs_enable_price_change_approval(cursor.getString(cursor.getColumnIndex(RCS_ENABLE_PRICE_CHANGE_APPROVAL)));

                customerList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerList;
    }



    public static String getEnableCustomerFrequentlyBoughtItems(String cusID) {

        String name = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                name = cursor.getString(cursor.getColumnIndex(RCS_ENABLE_FREQUENTLY_BOUGHTITEMS));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return name;
    }
    public static ArrayList<CustomerDataModel> getAllCustomers() {
        ArrayList<CustomerDataModel> customerList = new ArrayList<>();
        final SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            String query = "SELECT " + CUSTOMER_ID + ", " + CUSTOMER_NAME + ", " + CUSTOMER_CODE + ", " + CUS_NAME_ARABIC +
                    " FROM " + TABLE_CUSTOMER;
            cursor = db.rawQuery(query, null);

            if (cursor != null && cursor.moveToFirst()) {
                do {
                    CustomerDataModel customer = new CustomerDataModel();
                    customer.setCus_ID(cursor.getString(cursor.getColumnIndexOrThrow(CUSTOMER_ID)));
                    customer.setCus_Name(cursor.getString(cursor.getColumnIndexOrThrow(CUSTOMER_NAME)));
                    customer.setCus_Code(cursor.getString(cursor.getColumnIndexOrThrow(CUSTOMER_CODE)));
                    customer.setCusNameArabic(cursor.getString(cursor.getColumnIndexOrThrow(CUS_NAME_ARABIC)));

                    customerList.add(customer);
                } while (cursor.moveToNext());
            }
        } catch (Exception e) {
            Log.e("DBAdapters", "getAllCustomers error: " + e.getMessage());
        } finally {
            if (cursor != null) cursor.close();
            db.close();
        }

        return customerList;
    }

    public static String getRcs_CusDetSettings(String cusID) {

        String name = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                name = cursor.getString(cursor.getColumnIndex(RCS_CUS_DET_SETTINGS));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return name;
    }
    public static String getcsh_ID(String cusID) {

        String name = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                name = cursor.getString(cursor.getColumnIndex(CSH_ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return name;
    }
    public static String getOrderRequestValues(String cusID) {

        String name = "";
        // Select All Query
        String selectQuery = "SELECT RCS_ORDERREQUEST FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                name = cursor.getString(cursor.getColumnIndex(RCS_ORDERREQUEST));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return name;
    }

    public static String getRCS_ENABLE_OFFLINE_FG_QTY(String cusID) {

        String name = "";
        // Select All Query
        String selectQuery = "SELECT "+ RCS_ENABLE_OFFLINE_FG_QTY +" FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                name = cursor.getString(cursor.getColumnIndex(RCS_ENABLE_OFFLINE_FG_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return name;
    }
    public static String getRCS_OFFLINE_FG_QTY(String cusID) {

        String name = "";
        // Select All Query
        String selectQuery = "SELECT "+ RCS_OFFLINE_FG_QTY +" FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                name = cursor.getString(cursor.getColumnIndex(RCS_OFFLINE_FG_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return name;
    }
    public static String getCancelApproval(String cusID) {

        String name = "";
        String selectQuery = "SELECT "+ RCS_ENABLE_CANCEL_APPROVAL +" FROM " + TABLE_CUSTOMER + " WHERE " + CUSTOMER_ID + " = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                name = cursor.getString(cursor.getColumnIndex(RCS_ENABLE_CANCEL_APPROVAL));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return name;
    }
    public static String getCusEnforcVoid(String cusID) {

        String enforceVoid = "";

        String selectQuery =
                "SELECT " + CUS_ENFORCE_VOID +
                        " FROM " + TABLE_CUSTOMER +
                        " WHERE " + CUSTOMER_ID + " = ?";

        SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                enforceVoid = cursor.getString(
                        cursor.getColumnIndexOrThrow(CUS_ENFORCE_VOID)
                );
            }
            cursor.close();
        }

        db.close();
        return enforceVoid;
    }

    public static String getCusVoidEnable(String cusID) {

        String enforceVoid = "";

        String selectQuery =
                "SELECT " + RCS_VOIDENABLE +
                        " FROM " + TABLE_CUSTOMER +
                        " WHERE " + CUSTOMER_ID + " = ?";

        SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                enforceVoid = cursor.getString(
                        cursor.getColumnIndexOrThrow(RCS_VOIDENABLE)
                );
            }
            cursor.close();
        }

        db.close();
        return enforceVoid;
    }
    public static String getDeliveryNoteInvoiceType(String cusID) {

        String deliveryNoteInvoice = "";

        String selectQuery =
                "SELECT " + RCS_DELNOTEINVOICETYPE +
                        " FROM " + TABLE_CUSTOMER +
                        " WHERE " + CUSTOMER_ID + " = ?";

        SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                deliveryNoteInvoice = cursor.getString(
                        cursor.getColumnIndexOrThrow(RCS_DELNOTEINVOICETYPE)
                );
            }
            cursor.close();
        }

        db.close();
        return deliveryNoteInvoice;
    }
    public static String getPartialFG_DelStatus(String cusID) {

        String deliveryNoteInvoice = "";

//        String selectQuery =
//                "SELECT " + RCS_ALLOW_PARTIAL_FREE_QTY_DELIVERY +
//                        " FROM " + TABLE_CUSTOMER +
//                        " WHERE " + CUSTOMER_ID + " = ?";
        String selectQuery =
                "SELECT " + FG_EXEMPTION +
                        " FROM " + TABLE_CUSTOMER +
                        " WHERE " + CUSTOMER_ID + " = ?";

        SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                deliveryNoteInvoice = cursor.getString(
                        cursor.getColumnIndexOrThrow(FG_EXEMPTION)
                );
            }
            cursor.close();
        }

        db.close();
        return deliveryNoteInvoice;
    }

}
