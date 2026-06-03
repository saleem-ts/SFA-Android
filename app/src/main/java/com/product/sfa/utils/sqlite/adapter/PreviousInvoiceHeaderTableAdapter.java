package com.product.sfa.utils.sqlite.adapter;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;

import java.io.IOException;
import java.io.StringReader;

public class PreviousInvoiceHeaderTableAdapter {
    private static final String TAG = "DBInvoiceHeaderAdapters";

    //Table Name
    private static final String TABLE_PREVIOUS_INVOICE_HEADER = "tb_Previous_InvoiceHeader";

    private static final String TRANSACTION_ID = "transaction_id";
    //Columns
    private static final String ID = "id";
    private static final String CUS_ID = "cus_id";
    private static final String CUSTOMER_NAME = "customer_name";
    private static final String CUSTOMER_CODE = "customer_code";
    private static final String CUSTOMER_ADDRESS = "cus_Address";
    private static final String CUSTOMER_SHORT_NAME = "customer_short_name";
    private static final String CUS_NAME_ARABIC = "cus_NameArabic";
    private static final String CUS_ADDRESS_ARABIC = "cus_AddressArabic";
    private static final String CUS_SHORT_NAME_ARABIC = "cus_ShortNameArabic";
    private static final String USR_ID = "usr_id";
    private static final String SALES_NUMBER = "sales_number";
    private static final String SAL_ID = "sal_Id";
    private static final String TRANSACTION_DATE = "transaction_date";
    private static final String TRANSACTION_TIME = "transaction_time";
    private static final String SUB_TOTAL = "sub_total";
    private static final String VAT = "vat";
    private static final String VOID_FLAG = "void_flag";
    private static final String VOID_DATE = "void_date";
    private static final String TOTAL_INVOICE_AMOUNT = "total_invoice_amount";
    private static final String TOTAL_SALES_AMOUNT = "total_sales_amount";
    private static final String TOTAL_RETURN_AMOUNT = "total_return_amount";
    private static final String TOTAL_GOOD_RETURN_AMOUNT = "total_good_return_amount";
    private static final String TOTAL_BAD_RETURN_AMOUNT = "total_bad_return_amount";
    private static final String TOTAL_SALES_VAT_AMOUNT = "total_sales_vat_amount";
    private static final String TOTAL_GOOD_RETURN_VAT_AMOUNT = "total_good_return_vat_amount";
    private static final String TOTAL_BAD_RETURN_VAT_AMOUNT = "total_bad_return_vat_amount";
    private static final String TOTAL_FREE_SAMPLE_AMOUNT = "total_free_sample_amount";
    private static final String TOTAL_INVOICE_BALANCE = "total_invoice_balance";
    private static final String TOTAL_AMOUNT_PAID = "total_amount_paid";
    private static final String TOTAL_DISCOUNT_AMOUNT = "total_discount_amount";
    private static final String REMARKS = "remarks";
    private static final String PAYMENT_TYPE = "payment_type";
    private static final String CREATED_DATE_TIME = "created_date_time";
    private static final String UPLOAD_STATUS = "upload_status";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "status";
    private static final String SIGNATURE_IMG = "signature_img";
    private static final String GEO_CODE = "geo_code";
    private static final String GEO_NAME = "geo_name";
    private static final String MODE = "mode";
    private static final String ORD_ID = "ord_ID";
    private static final String IMG_CASH_RECEIPT = "img_cash_receipt";
    private static final String KEY1 = "GenKey";
    private static final String PASS = "Pass";
    private static final String OVERRIDETYPE = "overridetype";
    private static final String CREDITLIMITKEY1 = "creditlimitGenkey";
    private static final String CREDITLIMITPASS = "creditlimitpass";
    private static final String VOIDKEY1 = "voidGenkey";
    private static final String VOIDPASS = "voidpass";
    private static final String DUPL_STATUS = "dupl_status";
    private static final String ALT_INV_NUMBER = "altinvnumber";
    private static final String FG_SEPERATE = "fg_seperate";
    private static final String RET_KFH_REF_NO = "ret_kfh_ref_no";
    private static final String IMG_CASH_RECEIPT_2 = "img_cash_receipt_2";
    private static final String SCHEDULE_RETURN_REQ_ID = "schedule_return_req_id";
    private static final String MUST_SELL_TRANS_ID = "must_sell_trans_id";
    private static final String LPO_NUMBER = "LPONumber";
    private static final String RETURN_TYPE = "return_Type";
    private static final String CCT_CODE = "cct_Code";
    private static final String CCT_NAME = "cct_Name";
    private static final String CCT_NAMEARABIC = "cct_NameArabic";
    private static final String GROUP_CODE = "GroupCode";
    private static final String GROUP_NAME = "GroupName";
    private static final String GROUP_NAME_ARABIC = "GroupNameArabic";
    private static final String DOCUMENT_TYPE = "document_type";
    private static final String CSE_STARTTIME = "cse_StartTime";
    private static final String CSE_ENDTIME = "cse_EndTime";
    private static final String ALTERNATEGRPCODE = "AlternateGrpCode";
    private static final String SALMAN_CODE = "Salman_code";
    private static final String SALMAN_NAME = "Salman_Name";
    private static final String ROT_CODE = "rot_Code";
    private static final String ROT_NAME = "rot_Name";
    private static final String ROT_ARABICNAME = "rot_ArabicName";
    private static final String SUPERVISORNAME = "SupervisorName";
    private static final String SUPERVISORNUMBER = "SupervisorNumber";

    private static final String SALESVALE = "SalesValue";








    //Create table query
    private static final String CREATE_PREVIOUS_INVOICE_HEADER = "CREATE TABLE " + TABLE_PREVIOUS_INVOICE_HEADER
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + TRANSACTION_ID + " TEXT,"
            + CUS_ID + " TEXT,"
            + CUSTOMER_NAME + " TEXT,"
            + CUSTOMER_CODE + " TEXT,"
            + CUSTOMER_ADDRESS + " TEXT,"
            + CUSTOMER_SHORT_NAME + " TEXT,"
            + CUS_NAME_ARABIC + " TEXT,"
            + CUS_ADDRESS_ARABIC + " TEXT,"
            + CUS_SHORT_NAME_ARABIC + " TEXT,"
            + USR_ID + " TEXT,"
            + SALES_NUMBER + " TEXT,"
            + SAL_ID + " TEXT,"
            + SUB_TOTAL + " TEXT,"
            + VAT + " TEXT,"
            + TOTAL_INVOICE_AMOUNT + " TEXT,"
            + TOTAL_SALES_AMOUNT + " TEXT,"
            + TOTAL_RETURN_AMOUNT + " TEXT,"
            + VOID_FLAG + " TEXT,"
            + VOID_DATE + " TEXT ,"
            + TOTAL_GOOD_RETURN_AMOUNT + " TEXT ,"
            + TOTAL_BAD_RETURN_AMOUNT + " TEXT ,"
            + TOTAL_SALES_VAT_AMOUNT + " TEXT ,"
            + TOTAL_GOOD_RETURN_VAT_AMOUNT + " TEXT,"
            + TOTAL_BAD_RETURN_VAT_AMOUNT + " TEXT,"
            + TOTAL_FREE_SAMPLE_AMOUNT + " TEXT,"
            + TOTAL_INVOICE_BALANCE + " TEXT,"
            + TOTAL_AMOUNT_PAID + " TEXT,"
            + TOTAL_DISCOUNT_AMOUNT + " TEXT,"
            + REMARKS + " TEXT,"
            + PAYMENT_TYPE + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
            + TRANSACTION_DATE + " TEXT,"
            + TRANSACTION_TIME + " TEXT,"
            + UPLOAD_STATUS + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + STATUS + " TEXT,"
            + SIGNATURE_IMG + " BLOB,"
            + GEO_CODE + " TEXT,"
            + GEO_NAME + " TEXT,"
            + ORD_ID + " TEXT,"
            + MODE + " TEXT,"
            + IMG_CASH_RECEIPT +" BLOB,"
            + KEY1 + " TEXT,"
            + PASS + " TEXT,"
            + OVERRIDETYPE + " TEXT,"
            + CREDITLIMITKEY1 + " TEXT,"
            + CREDITLIMITPASS + " TEXT,"
            + VOIDKEY1 + " TEXT,"
            + VOIDPASS + " TEXT,"
            + DUPL_STATUS + " TEXT,"
            + ALT_INV_NUMBER + " TEXT,"
            + FG_SEPERATE + " TEXT,"
            + CCT_CODE + " TEXT,"
            + CCT_NAME + " TEXT,"
            + CCT_NAMEARABIC + " TEXT,"
            + IMG_CASH_RECEIPT_2 +" BLOB,"
            + SCHEDULE_RETURN_REQ_ID + " TEXT,"

            + MUST_SELL_TRANS_ID + " TEXT,"

            + LPO_NUMBER + " TEXT,"

            + RETURN_TYPE + " TEXT,"
            + GROUP_CODE + " TEXT,"
            + GROUP_NAME + " TEXT,"
            + GROUP_NAME_ARABIC + " TEXT,"
            + DOCUMENT_TYPE + " TEXT,"
            + RET_KFH_REF_NO + " TEXT,"
            + CSE_STARTTIME + " TEXT,"
            + CSE_ENDTIME + " TEXT,"
            + ALTERNATEGRPCODE + " TEXT,"
            + SALMAN_CODE + " TEXT,"
            + SALMAN_NAME + " TEXT,"
            + ROT_CODE + " TEXT,"
            + ROT_NAME + " TEXT,"
            + ROT_ARABICNAME + " TEXT,"
            + SUPERVISORNAME + " TEXT,"
            + SUPERVISORNUMBER + " TEXT,"
            + SALESVALE + " TEXT"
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

        db.execSQL(CREATE_PREVIOUS_INVOICE_HEADER);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PREVIOUS_INVOICE_HEADER);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_PREVIOUS_INVOICE_HEADER + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_PREVIOUS_INVOICE_HEADER);
    }

    public static int insertInvoiceHeader(SalesHeaderDataModel model) {
        final SQLiteDatabase db = open();
        int pKey = 0;
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();

            values.put(TRANSACTION_ID, model.getTransactionID());
            values.put(CUS_ID, model.getCusId());
            values.put(USR_ID, model.getUsrId());

            values.put(SALES_NUMBER, model.getSaleNumber());
            values.put(SUB_TOTAL, model.getSubTotal());
            values.put(VAT, model.getVat());
            values.put(PAYMENT_TYPE, model.getPayment_type());
            values.put(VOID_FLAG, "0");
            values.put(TOTAL_INVOICE_AMOUNT, model.getTotalInvoiceAmt());
            values.put(TOTAL_SALES_AMOUNT, model.getTotalSalesAmt());
            values.put(TOTAL_SALES_VAT_AMOUNT, model.getTotalSalesVatAmt());
            values.put(TOTAL_RETURN_AMOUNT, model.getTotalReturnAmt());
            values.put(TOTAL_GOOD_RETURN_AMOUNT, model.getTotalGoodReturnAmt());
            values.put(TOTAL_GOOD_RETURN_VAT_AMOUNT, model.getTotalGoodReturnVatAmt());
            values.put(TOTAL_BAD_RETURN_AMOUNT, model.getTotalBadReturnAmt());
            values.put(TOTAL_BAD_RETURN_VAT_AMOUNT, model.getTotalBadReturnVatAmt());
            values.put(TOTAL_FREE_SAMPLE_AMOUNT, model.getTotalFreeSampleAmt());
            values.put(TOTAL_INVOICE_BALANCE, model.getTotalInvoiceBalance());
            values.put(TOTAL_AMOUNT_PAID, model.getTotalPaidAmt());
            values.put(TOTAL_DISCOUNT_AMOUNT,0.00);
            values.put(REMARKS, model.getRemarks());
            values.put(LPO_NUMBER, model.getLPO_NUMBER());


            values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
            values.put(TRANSACTION_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_1));
            values.put(TRANSACTION_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM));
            values.put(UPLOAD_STATUS, "N");
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            values.put(STATUS, "Y");
            values.put(SIGNATURE_IMG, model.getSignature());
            values.put(MODE, model.getMode());
            values.put(GEO_CODE, model.getGeoCode());
            values.put(GEO_NAME, model.getGeoName());
            values.put(ORD_ID, model.getOrd_ID());
            values.put(IMG_CASH_RECEIPT, model.getImgCashReceipt());
            values.put(IMG_CASH_RECEIPT_2, model.getImgCashReceipt2());
//            byte [] decodedByte3 = Base64.decode(model.getImgCashReceipt(),0);
//            values.put(IMG_CASH_RECEIPT, decodedByte3);
            values.put(KEY1, model.getKey());
            values.put(PASS, model.getPass());
            values.put(CREDITLIMITKEY1, model.getCreditlimitkey());
            values.put(CREDITLIMITPASS, model.getCreditlimitpass());
            values.put(VOIDKEY1, "");
            values.put(VOIDPASS, "");
            values.put(OVERRIDETYPE, model.getOverridetype());
            values.put(DUPL_STATUS,"N");
            //values.put(ALT_INV_NUMBER, model.getAltinvnumber());
            values.put(FG_SEPERATE, model.getFgseperate());
            values.put(SCHEDULE_RETURN_REQ_ID, model.getScheduledRequestNumber());
            values.put(MUST_SELL_TRANS_ID, model.getMust_sell_transId());
            values.put(RETURN_TYPE, model.getRetType());
            //values.put(RET_KFH_REF_NO, model.getRetkfhrefnumber());
            pKey = (int) db.insert(TABLE_PREVIOUS_INVOICE_HEADER, null, values);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertNewCollectionHeader exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return pKey;
    }
    public static void deleteData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_PREVIOUS_INVOICE_HEADER,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void insertData(String json ) {

        int counter = 0;
        Gson gson = new Gson();
        JsonReader reader = new JsonReader(new StringReader(json));
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            reader.beginArray();
            db.delete("tb_Previous_InvoiceHeader",null,null);
            db.delete("tb_Previous_InvoiceDetail",null,null);
            while (reader.hasNext()) {
                JsonToken token = reader.peek();
                if (token == JsonToken.BEGIN_OBJECT) {
                    JsonObject object = gson.fromJson(reader, JsonObject.class);
                    ContentValues values = new ContentValues();

                    values.put(SAL_ID, object.get("sal_ID") == null || object.get("sal_ID").isJsonNull() ? "" : object.get("sal_ID").getAsString());
                    values.put(SALES_NUMBER, object.get("sal_txn_ID") == null || object.get("sal_txn_ID").isJsonNull() ? "" : object.get("sal_txn_ID").getAsString());
                    values.put(CUS_ID, object.get("sal_cus_ID") == null || object.get("sal_cus_ID").isJsonNull() ? "" : object.get("sal_cus_ID").getAsString());
                    values.put(CUSTOMER_CODE, object.get("cus_Code") == null || object.get("cus_Code").isJsonNull() ? "" : object.get("cus_Code").getAsString());
                    values.put(CUSTOMER_NAME, object.get("cus_Name") == null || object.get("cus_Name").isJsonNull() ? "" : object.get("cus_Name").getAsString());
                    values.put(CUS_NAME_ARABIC, object.get("cus_NameArabic") == null || object.get("cus_NameArabic").isJsonNull() ? "" : object.get("cus_NameArabic").getAsString());
                    values.put(CUSTOMER_ADDRESS, object.get("cus_Address") == null || object.get("cus_Address").isJsonNull() ? "" : object.get("cus_Address").getAsString());
                    values.put(CUS_ADDRESS_ARABIC, object.get("cus_AddressArabic") == null || object.get("cus_AddressArabic").isJsonNull() ? "" : object.get("cus_AddressArabic").getAsString());
                    values.put(TRANSACTION_DATE, object.get("CDate") == null || object.get("CDate").isJsonNull() ? "" : object.get("CDate").getAsString());
                    values.put(TRANSACTION_TIME, object.get("CTime") == null || object.get("CTime").isJsonNull() ? "" : object.get("CTime").getAsString());
                    values.put(PAYMENT_TYPE, object.get("inv_PayMode") == null || object.get("inv_PayMode").isJsonNull() ? "" : object.get("inv_PayMode").getAsString());
                    values.put(SUB_TOTAL, object.get("SalesValue") == null || object.get("SalesValue").isJsonNull() ? "" : object.get("SalesValue").getAsString());
                    values.put(VAT, object.get("SalesVAT") == null || object.get("SalesVAT").isJsonNull() ? "" : object.get("SalesVAT").getAsString());
                    values.put(TOTAL_INVOICE_AMOUNT, object.get("inv_GrandTotal") == null || object.get("inv_GrandTotal").isJsonNull() ? "" : object.get("inv_GrandTotal").getAsString());
                    values.put(TOTAL_AMOUNT_PAID, object.get("inv_TotalPaidAmount") == null || object.get("inv_TotalPaidAmount").isJsonNull() ? "" : object.get("inv_TotalPaidAmount").getAsString());
                    values.put(TOTAL_INVOICE_BALANCE, object.get("Balance") == null || object.get("Balance").isJsonNull() ? "" : object.get("Balance").getAsString());
                    values.put(TOTAL_DISCOUNT_AMOUNT, object.get("SalesDiscount") == null || object.get("SalesDiscount").isJsonNull() ? "" : object.get("SalesDiscount").getAsString());
                    values.put(TOTAL_SALES_AMOUNT, object.get("SalesTotal") == null || object.get("SalesTotal").isJsonNull() ? "" : object.get("SalesTotal").getAsString());
                    values.put(TOTAL_SALES_VAT_AMOUNT, object.get("SalesVAT") == null || object.get("SalesVAT").isJsonNull() ? "" : object.get("SalesVAT").getAsString());
                    values.put(TOTAL_RETURN_AMOUNT, object.get("GRTotal") == null || object.get("GRTotal").isJsonNull() ? "" : object.get("GRTotal").getAsString());
                    values.put(TOTAL_GOOD_RETURN_AMOUNT, object.get("GRValue") == null || object.get("GRValue").isJsonNull() ? "" : object.get("GRValue").getAsString());
                    values.put(TOTAL_GOOD_RETURN_VAT_AMOUNT, object.get("GRVAT") == null || object.get("GRVAT").isJsonNull() ? "" : object.get("GRVAT").getAsString());
                    values.put(TOTAL_BAD_RETURN_AMOUNT, object.get("BRTotal") == null || object.get("BRTotal").isJsonNull() ? "" : object.get("BRTotal").getAsString());
                    values.put(TOTAL_BAD_RETURN_VAT_AMOUNT, object.get("BRVAT") == null || object.get("BRVAT").isJsonNull() ? "" : object.get("BRVAT").getAsString());
                    values.put(ALT_INV_NUMBER, object.get("inv_AltInvNo") == null || object.get("inv_AltInvNo").isJsonNull() ? "" : object.get("inv_AltInvNo").getAsString());
                    values.put(RET_KFH_REF_NO, object.get("inv_RtnKFHRefNo") == null || object.get("inv_RtnKFHRefNo").isJsonNull() ? "" : object.get("inv_RtnKFHRefNo").getAsString());
                    values.put(GROUP_CODE, object.get("GropCode") == null || object.get("GropCode").isJsonNull() ? "" : object.get("GropCode").getAsString());
                    values.put(GROUP_NAME, object.get("GroupName") == null || object.get("GroupName").isJsonNull() ? "" : object.get("GroupName").getAsString());
                    values.put(GROUP_NAME_ARABIC, object.get("GroupNameArabic") == null || object.get("GroupNameArabic").isJsonNull() ? "" : object.get("GroupNameArabic").getAsString());
                    values.put(DOCUMENT_TYPE, object.get("document_type") == null || object.get("document_type").isJsonNull() ? "I" : object.get("document_type").getAsString());
                    values.put(FG_SEPERATE, object.get("rcs_FGSeperate") == null || object.get("rcs_FGSeperate").isJsonNull() ? "" : object.get("rcs_FGSeperate").getAsString());
                    values.put(CSE_STARTTIME, object.get("cse_StartTime") == null || object.get("cse_StartTime").isJsonNull() ? "" : object.get("cse_StartTime").getAsString());
                    values.put(CSE_ENDTIME, object.get("cse_EndTime") == null || object.get("cse_EndTime").isJsonNull() ? "" : object.get("cse_EndTime").getAsString());
                    values.put(ALTERNATEGRPCODE, object.get("AlternateGrpCode") == null || object.get("AlternateGrpCode").isJsonNull() ? "" : object.get("AlternateGrpCode").getAsString());
                    values.put(SALMAN_CODE, object.get("Salman_code") == null || object.get("Salman_code").isJsonNull() ? "" : object.get("Salman_code").getAsString());
                    values.put(SALMAN_NAME, object.get("Salman_Name") == null || object.get("Salman_Name").isJsonNull() ? "" : object.get("Salman_Name").getAsString());
                    values.put(ROT_CODE, object.get("rot_Code") == null || object.get("rot_Code").isJsonNull() ? "" : object.get("rot_Code").getAsString());
                    values.put(ROT_NAME, object.get("rot_Name") == null || object.get("rot_Name").isJsonNull() ? "" : object.get("rot_Name").getAsString());
                    values.put(ROT_ARABICNAME, object.get("rot_ArabicName") == null || object.get("rot_ArabicName").isJsonNull() ? "" : object.get("rot_ArabicName").getAsString());
                    values.put(SUPERVISORNAME, object.get("SupervisorName") == null || object.get("SupervisorName").isJsonNull() ? "" : object.get("SupervisorName").getAsString());
                    values.put(SUPERVISORNUMBER, object.get("SupervisorNumber") == null || object.get("SupervisorNumber").isJsonNull() ? "" : object.get("SupervisorNumber").getAsString());
                    values.put(SALESVALE, object.get("SalesValue") == null || object.get("SalesValue").isJsonNull() ? "" : object.get("SalesValue").getAsString());
                    values.put(CCT_CODE, object.get("cct_Code") == null || object.get("cct_Code").isJsonNull() ? "" : object.get("cct_Code").getAsString());
                    values.put(CCT_NAME, object.get("cct_Name") == null || object.get("cct_Name").isJsonNull() ? "" : object.get("cct_Name").getAsString());
                    values.put(CCT_NAMEARABIC, object.get("cct_NameArabic") == null || object.get("cct_NameArabic").isJsonNull() ? "" : object.get("cct_NameArabic").getAsString());

                    values.put(VOID_FLAG, "0");
                    values.put(MODE, "online");

                    db.insert(TABLE_PREVIOUS_INVOICE_HEADER, null, values);

                    if (object.get("detail") != null && !object.get("detail").isJsonNull()) {
                        JsonArray batchSerialJsonDetail = object.get("detail").getAsJsonArray();
                        JsonReader readerBSDetail = new JsonReader(new StringReader(String.valueOf(batchSerialJsonDetail)));
                        readerBSDetail.beginArray();
                        while (readerBSDetail.hasNext()) {
                            JsonToken tokenBSDetail = readerBSDetail.peek();
                            if (tokenBSDetail == JsonToken.BEGIN_OBJECT) {
                                JsonObject objectBSDetail = gson.fromJson(readerBSDetail, JsonObject.class);
                                ContentValues contentValuesNew = new ContentValues();
                                contentValuesNew.put("cld_clr_id", object.get("sal_ID") == null || object.get("sal_ID").isJsonNull() ? "" : object.get("sal_ID").getAsString());
                                contentValuesNew.put("trans_type", objectBSDetail.get("transcationtype") == null || objectBSDetail.get("transcationtype").isJsonNull() ? "" : objectBSDetail.get("transcationtype").getAsString());
                                contentValuesNew.put("cld_itm_id", objectBSDetail.get("prd_ID") == null || objectBSDetail.get("prd_ID").isJsonNull() ? "" : objectBSDetail.get("prd_ID").getAsString());
                                contentValuesNew.put("prd_code", objectBSDetail.get("prd_Code") == null || objectBSDetail.get("prd_Code").isJsonNull() ? "" : objectBSDetail.get("prd_Code").getAsString());
                                contentValuesNew.put("prd_name", objectBSDetail.get("prd_Name") == null || objectBSDetail.get("prd_Name").isJsonNull() ? "" : objectBSDetail.get("prd_Name").getAsString());
                                contentValuesNew.put("prd_NameArabic", objectBSDetail.get("prd_ArabicName") == null || objectBSDetail.get("prd_ArabicName").isJsonNull() ? "" : objectBSDetail.get("prd_ArabicName").getAsString());
                                contentValuesNew.put("case_qty", objectBSDetail.get("HigherQty") == null || objectBSDetail.get("HigherQty").isJsonNull() ? "" : objectBSDetail.get("HigherQty").getAsString());
                                contentValuesNew.put("piece_qty", objectBSDetail.get("LowerQty") == null || objectBSDetail.get("LowerQty").isJsonNull() ? "" : objectBSDetail.get("LowerQty").getAsString());
                                contentValuesNew.put("case_price", objectBSDetail.get("huomPrice") == null || objectBSDetail.get("huomPrice").isJsonNull() ? "" : objectBSDetail.get("huomPrice").getAsString());
                                contentValuesNew.put("piece_price", objectBSDetail.get("luomPrice") == null || objectBSDetail.get("luomPrice").isJsonNull() ? "" : objectBSDetail.get("luomPrice").getAsString());
                                contentValuesNew.put("h_uom_name", objectBSDetail.get("HigherUOM") == null || objectBSDetail.get("HigherUOM").isJsonNull() ? "" : objectBSDetail.get("HigherUOM").getAsString());
                                contentValuesNew.put("l_uom_name", objectBSDetail.get("LowerUOM") == null || objectBSDetail.get("LowerUOM").isJsonNull() ? "" : objectBSDetail.get("LowerUOM").getAsString());
                                contentValuesNew.put("line_total", objectBSDetail.get("Amount") == null || objectBSDetail.get("Amount").isJsonNull() ? "" : objectBSDetail.get("Amount").getAsString());
                                contentValuesNew.put("h_uom_id", objectBSDetail.get("HUomId") == null || objectBSDetail.get("HUomId").isJsonNull() ? "" : objectBSDetail.get("HUomId").getAsString());
                                contentValuesNew.put("l_uom_id", objectBSDetail.get("LUomId") == null || objectBSDetail.get("LUomId").isJsonNull() ? "" : objectBSDetail.get("LUomId").getAsString());
                                contentValuesNew.put("h_uom_upc", objectBSDetail.get("HUpc") == null || objectBSDetail.get("HUpc").isJsonNull() ? "" : objectBSDetail.get("HUpc").getAsString());
                                contentValuesNew.put("l_uom_upc", objectBSDetail.get("LUpc") == null || objectBSDetail.get("LUpc").isJsonNull() ? "" : objectBSDetail.get("LUpc").getAsString());
                                contentValuesNew.put("h_uom_rtn_price", objectBSDetail.get("HigherReturnPrice") == null || objectBSDetail.get("HigherReturnPrice").isJsonNull() ? "" : objectBSDetail.get("HigherReturnPrice").getAsString());
                                contentValuesNew.put("l_uom_rtn_price", objectBSDetail.get("LowerReturnPrice") == null || objectBSDetail.get("LowerReturnPrice").isJsonNull() ? "" : objectBSDetail.get("LowerReturnPrice").getAsString());
                                contentValuesNew.put("std_case_price", objectBSDetail.get("StandardHprice") == null || objectBSDetail.get("StandardHprice").isJsonNull() ? "" : objectBSDetail.get("StandardHprice").getAsString());
                                contentValuesNew.put("std_piece_price", objectBSDetail.get("StandardLPrice") == null || objectBSDetail.get("StandardLPrice").isJsonNull() ? "" : objectBSDetail.get("StandardLPrice").getAsString());
                                contentValuesNew.put("selling_case_price", objectBSDetail.get("SellingHigherPrice") == null || objectBSDetail.get("SellingHigherPrice").isJsonNull() ? "" : objectBSDetail.get("SellingHigherPrice").getAsString());
                                contentValuesNew.put("selling_piece_price", objectBSDetail.get("SellingLowerPrice") == null || objectBSDetail.get("SellingLowerPrice").isJsonNull() ? "" : objectBSDetail.get("SellingLowerPrice").getAsString());
                                contentValuesNew.put("vat_amt", objectBSDetail.get("VatAmt") == null || objectBSDetail.get("VatAmt").isJsonNull() ? "" : objectBSDetail.get("VatAmt").getAsString());
                                contentValuesNew.put("total_qty", objectBSDetail.get("TotalQty") == null || objectBSDetail.get("TotalQty").isJsonNull() ? "" : objectBSDetail.get("TotalQty").getAsString());
                                contentValuesNew.put("vat_percent", objectBSDetail.get("vatPercent") == null || objectBSDetail.get("vatPercent").isJsonNull() ? "" : objectBSDetail.get("vatPercent").getAsString());
                                contentValuesNew.put("discount", objectBSDetail.get("Discount") == null || objectBSDetail.get("Discount").isJsonNull() ? "" : objectBSDetail.get("Discount").getAsString());
                                contentValuesNew.put("prd_item_long_desc", objectBSDetail.get("prdNameLondDec") == null || objectBSDetail.get("prdNameLondDec").isJsonNull() ? "" : objectBSDetail.get("prdNameLondDec").getAsString());
                                contentValuesNew.put("prd_NameArabic_Long_Description", objectBSDetail.get("prdNameArabicLondDec") == null || objectBSDetail.get("prdNameArabicLondDec").isJsonNull() ? "" : objectBSDetail.get("prdNameArabicLondDec").getAsString());
                                contentValuesNew.put("sort_id", objectBSDetail.get("rop_SortID") == null || objectBSDetail.get("rop_SortID").isJsonNull() ? "N" : objectBSDetail.get("rop_SortID").getAsString());
                                contentValuesNew.put("created_date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                                contentValuesNew.put("CusItmCode", objectBSDetail.get("CusItmCode") == null || objectBSDetail.get("CusItmCode").isJsonNull() ? "" : objectBSDetail.get("CusItmCode").getAsString());
                                contentValuesNew.put("upc", objectBSDetail.get("upc") == null || objectBSDetail.get("upc").isJsonNull() ? "" : objectBSDetail.get("upc").getAsString());

                                db.insert("tb_Previous_InvoiceDetail", null, contentValuesNew);
                            }
                            else {
                                readerBSDetail.skipValue();
                            }

                        }
                        readerBSDetail.endArray();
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
    @SuppressLint("Range")
    public static SalesHeaderDataModel getPDFSingleSalesHeaderData() {

        SalesHeaderDataModel data = new SalesHeaderDataModel();
        String selectQuery = "SELECT * FROM " + TABLE_PREVIOUS_INVOICE_HEADER + " ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                data.setSaleNumber(cursor.getString(cursor.getColumnIndex(SALES_NUMBER)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                DateTimeModel model = new DateTimeModel();
//                model.setValue(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
//                model.setFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
//                model.setToFormat(DateTimeModel.DD_MM_YYYY_2);
//                data.setCreatedDateTime(DateTimeUtils.parseTwoDateFormats(model));
                String datec=cursor.getString(cursor.getColumnIndex(TRANSACTION_DATE));
                String timec=cursor.getString(cursor.getColumnIndex(TRANSACTION_TIME));
                //data.setCreatedDateTime(cursor.getString(cursor.getColumnIndex(TRANSACTION_DATE)));
                data.setCreatedDateTime(datec+" "+timec);
                data.setTransactionTime(cursor.getString(cursor.getColumnIndex(TRANSACTION_TIME)));
                //data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                //data.setMode(cursor.getString(cursor.getColumnIndex(MODE)));
                data.setTotalSalesAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_SALES_AMOUNT)));
                data.setTotalAmoutPaid(cursor.getDouble(cursor.getColumnIndex(TOTAL_AMOUNT_PAID)));
                data.setTotalSalesVatAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_SALES_VAT_AMOUNT)));
                data.setTotalGoodReturnVatAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_GOOD_RETURN_VAT_AMOUNT)));
                data.setTotalGoodReturnAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_GOOD_RETURN_AMOUNT)));
                data.setTotalBadReturnVatAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_BAD_RETURN_VAT_AMOUNT)));
                data.setTotalBadReturnAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_BAD_RETURN_AMOUNT)));
                data.setTotalInvoiceAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_INVOICE_AMOUNT)));
                data.setTotalDiscountAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_DISCOUNT_AMOUNT)));

                data.setPayment_type(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));
                data.setSaleNumber(cursor.getString(cursor.getColumnIndex(SALES_NUMBER)));
                data.setAltinvnumber(cursor.getString(cursor.getColumnIndex(ALT_INV_NUMBER)));
                data.setFgseperate(cursor.getString(cursor.getColumnIndex(FG_SEPERATE)));
               // data.setRetkfhrefnumber(cursor.getString(cursor.getColumnIndex(RET_KFH_REF_NO)));
               // data.setDoc_type(cursor.getString(cursor.getColumnIndex(DOCUMENT_TYPE)));
                //data.setGroupcode(cursor.getString(cursor.getColumnIndex(GROUP_CODE)));
                //data.setGroupname(cursor.getString(cursor.getColumnIndex(GROUP_NAME)));
                //data.setGroupnamearabic(cursor.getString(cursor.getColumnIndex(GROUP_NAME_ARABIC)));
                //data.setCusaddress(cursor.getString(cursor.getColumnIndex(CUSTOMER_ADDRESS)));
                //data.setCusaddressarabic(cursor.getString(cursor.getColumnIndex(CUS_ADDRESS_ARABIC)));
                data.setCusCode(cursor.getString(cursor.getColumnIndex(CUSTOMER_CODE)));
                data.setCusName(cursor.getString(cursor.getColumnIndex(CUSTOMER_NAME)));
                data.setCusNameArabic(cursor.getString(cursor.getColumnIndex(CUS_NAME_ARABIC)));

                //data.setCse_StartTime(cursor.getString(cursor.getColumnIndex(CSE_STARTTIME)));
                //data.setCse_EndTime(cursor.getString(cursor.getColumnIndex(CSE_ENDTIME)));
                //data.setAlternateGrpCode(cursor.getString(cursor.getColumnIndex(ALTERNATEGRPCODE)));
                //data.setSalman_code(cursor.getString(cursor.getColumnIndex(SALMAN_CODE)));
                //data.setSalman_Name(cursor.getString(cursor.getColumnIndex(SALMAN_NAME)));
                //data.setRot_Code(cursor.getString(cursor.getColumnIndex(ROT_CODE)));
                //data.setRot_Name(cursor.getString(cursor.getColumnIndex(ROT_NAME)));
                //data.setRot_ArabicName(cursor.getString(cursor.getColumnIndex(ROT_ARABICNAME)));
                //data.setSupervisorName(cursor.getString(cursor.getColumnIndex(SUPERVISORNAME)));
                //data.setSupervisorNumber(cursor.getString(cursor.getColumnIndex(SUPERVISORNUMBER)));
                //data.setSalesvale(cursor.getString(cursor.getColumnIndex(SALESVALE)));

                //data.setCct_Code(cursor.getString(cursor.getColumnIndex(CCT_CODE)));
                //data.setCct_Name(cursor.getString(cursor.getColumnIndex(CCT_NAME)));
                //data.setCct_NameArabic(cursor.getString(cursor.getColumnIndex(CCT_NAMEARABIC)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return data;
    }

//    public static String getDocumenttype() {
//        String count = "I";
//
//
//        String sumQuery = "Select ifnull(document_type,'I') as document_type from tb_Previous_InvoiceHeader ";
//
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(sumQuery, null);
//
//        if (cursor != null && cursor.getColumnCount() != 0) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                count = cursor.getString(cursor.getColumnIndex("document_type"));
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//        db.close();
//        return count;
//    }



}
