package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;

import java.util.ArrayList;

public class InvoiceHeaderServiceJobTableAdapter {

    private static final String TAG = "DBInvoiceHeaderAdapters";

    //Table Name
    private static final String TABLE_INVOICE_HEADER_SERVICE_JOB = "tb_InvoiceHeader_service_job";

    private static final String TRANSACTION_ID = "transaction_id";
    //Columns
    private static final String ID = "id";
    private static final String CUS_ID = "cus_id";
    private static final String USR_ID = "usr_id";
    private static final String JOB_ID = "job_id";
    private static final String SALES_NUMBER = "sales_number";
    private static final String TRANSACTION_DATE = "transaction_date";
    private static final String TRANSACTION_TIME = "transaction_time";
    private static final String SUB_TOTAL = "sub_total";
    private static final String SUB_TOTAL_WITHOUT_DISC= "sub_total_without_disc";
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
    private static final String PAYMENT_TYPE_SUB = "PaymentTypeSub";
    private static final String APPROVAL_HEAD_ID = "approval_head_id";
    //"CreditAmntOverrideKey",
    //"CreditAmntOverridePass",
    //"CreditDayOverrideKey",
    //"CreditDayOverridePass",
    //"VoidOverrideKey",
    //"VoidOverridePass",

    //Create table query
    private static final String CREATE_INVOICE_HEADER_SERVICE_JOB = "CREATE TABLE " + TABLE_INVOICE_HEADER_SERVICE_JOB
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + TRANSACTION_ID + " TEXT NOT NULL,"
            + CUS_ID + " TEXT NOT NULL,"
            + USR_ID + " TEXT,"
            + JOB_ID + " TEXT,"
            + SALES_NUMBER + " TEXT NOT NULL UNIQUE,"
            + SUB_TOTAL + " DOUBLE,"
            + SUB_TOTAL_WITHOUT_DISC + " DOUBLE,"
            + VAT + " DOUBLE NOT NULL,"
            + TOTAL_INVOICE_AMOUNT + " DOUBLE NOT NULL,"
            + TOTAL_SALES_AMOUNT + " DOUBLE NOT NULL,"
            + TOTAL_RETURN_AMOUNT + " DOUBLE,"
            + VOID_FLAG + " TEXT NOT NULL,"
            + VOID_DATE + " TEXT ,"
            + TOTAL_GOOD_RETURN_AMOUNT + " DOUBLE ,"
            + TOTAL_BAD_RETURN_AMOUNT + " DOUBLE ,"
            + TOTAL_SALES_VAT_AMOUNT + " DOUBLE ,"
            + TOTAL_GOOD_RETURN_VAT_AMOUNT + " DOUBLE,"
            + TOTAL_BAD_RETURN_VAT_AMOUNT + " DOUBLE,"
            + TOTAL_FREE_SAMPLE_AMOUNT + " DOUBLE,"
            + TOTAL_INVOICE_BALANCE + " DOUBLE,"
            + TOTAL_AMOUNT_PAID + " DOUBLE,"
            + TOTAL_DISCOUNT_AMOUNT + " DOUBLE,"
            + REMARKS + " TEXT,"
            + PAYMENT_TYPE + " TEXT NOT NULL,"
            + CREATED_DATE_TIME + " TEXT,"
            + TRANSACTION_DATE + " TEXT,"
            + TRANSACTION_TIME + " TEXT,"
            + UPLOAD_STATUS + " TEXT,"
            + CREATED_DATE + " TEXT NOT NULL,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + STATUS + " TEXT,"
            + SIGNATURE_IMG + " BLOB,"
            + GEO_CODE + " TEXT,"
            + GEO_NAME + " TEXT,"
            + ORD_ID + " TEXT,"
            + MODE + " TEXT,"
            + IMG_CASH_RECEIPT + " BLOB,"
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
            + PAYMENT_TYPE_SUB + " TEXT,"
            + APPROVAL_HEAD_ID + " TEXT"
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

        db.execSQL(CREATE_INVOICE_HEADER_SERVICE_JOB);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_INVOICE_HEADER_SERVICE_JOB);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_INVOICE_HEADER_SERVICE_JOB + " ADD COLUMN " + columnName + " " + columnType + ";");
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
            values.put(JOB_ID, model.getJobId());

            values.put(SALES_NUMBER, model.getSaleNumber());
            values.put(SUB_TOTAL, model.getSubTotal());
            values.put(SUB_TOTAL_WITHOUT_DISC, model.getSubTotalWithoutDisc());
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
            values.put(TOTAL_DISCOUNT_AMOUNT, model.getInvoice_discount());
            values.put(REMARKS, model.getRemarks());
            values.put(PAYMENT_TYPE_SUB, model.getPayment_typeSub());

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
//            byte [] decodedByte3 = Base64.decode(model.getImgCashReceipt(),0);
//            values.put(IMG_CASH_RECEIPT, decodedByte3);
            values.put(KEY1, model.getKey());
            values.put(PASS, model.getPass());
            values.put(CREDITLIMITKEY1, model.getCreditlimitkey());
            values.put(CREDITLIMITPASS, model.getCreditlimitpass());
            values.put(VOIDKEY1, "");
            values.put(VOIDPASS, "");
            values.put(OVERRIDETYPE, model.getOverridetype());
            values.put(DUPL_STATUS, "N");
            values.put(ALT_INV_NUMBER, model.getAltinvnumber());
            values.put(FG_SEPERATE, model.getFgseperate());
            values.put(APPROVAL_HEAD_ID, model.getApprovalHeadId());
            pKey = (int) db.insert(TABLE_INVOICE_HEADER_SERVICE_JOB, null, values);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertNewCollectionHeader exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return pKey;
    }
    public static int insertServiceJobInvoiceHeader(SalesHeaderDataModel model) {
        final SQLiteDatabase db = open();
        int pKey = 0;
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();

            values.put(TRANSACTION_ID, model.getTransactionID());
            values.put(CUS_ID, model.getCusId());
            values.put(USR_ID, model.getUsrId());
            values.put(JOB_ID, model.getJobId());

            values.put(SALES_NUMBER, model.getSaleNumber());
//            values.put(SUB_TOTAL, model.getSubTotal());
//            values.put(SUB_TOTAL_WITHOUT_DISC, model.getSubTotalWithoutDisc());
            values.put(VAT, "0");
            values.put(PAYMENT_TYPE,"0" );
            values.put(VOID_FLAG, "0");
            values.put(TOTAL_INVOICE_AMOUNT, "0");
            values.put(TOTAL_SALES_AMOUNT, "0");
//            values.put(TOTAL_SALES_VAT_AMOUNT, model.getTotalSalesVatAmt());
//            values.put(TOTAL_RETURN_AMOUNT, model.getTotalReturnAmt());
//            values.put(TOTAL_GOOD_RETURN_AMOUNT, model.getTotalGoodReturnAmt());
//            values.put(TOTAL_GOOD_RETURN_VAT_AMOUNT, model.getTotalGoodReturnVatAmt());
//            values.put(TOTAL_BAD_RETURN_AMOUNT, model.getTotalBadReturnAmt());
//            values.put(TOTAL_BAD_RETURN_VAT_AMOUNT, model.getTotalBadReturnVatAmt());
//            values.put(TOTAL_FREE_SAMPLE_AMOUNT, model.getTotalFreeSampleAmt());
//            values.put(TOTAL_INVOICE_BALANCE, model.getTotalInvoiceBalance());
//            values.put(TOTAL_AMOUNT_PAID, model.getTotalPaidAmt());
//            values.put(TOTAL_DISCOUNT_AMOUNT, model.getInvoice_discount());
            values.put(REMARKS, model.getRemarks());
            values.put(PAYMENT_TYPE_SUB,"");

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
//            values.put(ORD_ID, model.getOrd_ID());
//            values.put(IMG_CASH_RECEIPT, model.getImgCashReceipt());
//            values.put(KEY1, model.getKey());
//            values.put(PASS, model.getPass());
//            values.put(CREDITLIMITKEY1, model.getCreditlimitkey());
//            values.put(CREDITLIMITPASS, model.getCreditlimitpass());
            values.put(VOIDKEY1, "");
            values.put(VOIDPASS, "");
//            values.put(OVERRIDETYPE, model.getOverridetype());
            values.put(DUPL_STATUS, "N");
//            values.put(ALT_INV_NUMBER, model.getAltinvnumber());
//            values.put(FG_SEPERATE, model.getFgseperate());
            pKey = (int) db.insert(TABLE_INVOICE_HEADER_SERVICE_JOB, null, values);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertNewCollectionHeader exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return pKey;
    }
    public static ArrayList<SalesHeaderDataModel> getNotUploadData() {

        ArrayList<SalesHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_INVOICE_HEADER_SERVICE_JOB + " WHERE " + UPLOAD_STATUS + " = ?" + "";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesHeaderDataModel data = new SalesHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setUsrId(cursor.getString(cursor.getColumnIndex(USR_ID)));
                data.setSaleNumber(cursor.getString(cursor.getColumnIndex(SALES_NUMBER)));
                data.setCreatedDateTime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setGeoCode(cursor.getString(cursor.getColumnIndex(GEO_CODE)));
                data.setGeoName(cursor.getString(cursor.getColumnIndex(GEO_NAME)));
                data.setOrd_ID(cursor.getString(cursor.getColumnIndex(ORD_ID)));
                data.setRemarks(cursor.getString(cursor.getColumnIndex(REMARKS)));
                data.setSubTotal(cursor.getDouble(cursor.getColumnIndex(SUB_TOTAL)));
                data.setVat(cursor.getDouble(cursor.getColumnIndex(VAT)));
                data.setTotalSalesAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_SALES_AMOUNT)));
                data.setTotalFreeSampleAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_FREE_SAMPLE_AMOUNT)));
                data.setTotalBadReturnAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_BAD_RETURN_AMOUNT)));
                data.setTotalGoodReturnAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_GOOD_RETURN_AMOUNT)));
                data.setTotalInvoiceAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_INVOICE_AMOUNT)));
                data.setTotalDiscountAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_DISCOUNT_AMOUNT)));
                data.setTotalPaidAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_AMOUNT_PAID)));
                data.setMode(cursor.getString(cursor.getColumnIndex(MODE)));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setSignature(cursor.getString(cursor.getColumnIndex(SIGNATURE_IMG)));
                data.setPayment_type(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));
                data.setPayment_typeSub(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE_SUB)));
                data.setImgCashReceipt(cursor.getString(cursor.getColumnIndex(IMG_CASH_RECEIPT)));
                data.setKey(cursor.getString(cursor.getColumnIndex(KEY1)));
                data.setPass(cursor.getString(cursor.getColumnIndex(PASS)));
                data.setOverridetype(cursor.getString(cursor.getColumnIndex(OVERRIDETYPE)));
                data.setCreditlimitkey(cursor.getString(cursor.getColumnIndex(CREDITLIMITKEY1)));
                data.setCreditlimitpass(cursor.getString(cursor.getColumnIndex(CREDITLIMITPASS)));
                data.setVoidkey(cursor.getString(cursor.getColumnIndex(VOIDKEY1)));
                data.setVoidpass(cursor.getString(cursor.getColumnIndex(VOIDPASS)));
                data.setAltinvnumber(cursor.getString(cursor.getColumnIndex(ALT_INV_NUMBER)));
                data.setFgseperate(cursor.getString(cursor.getColumnIndex(FG_SEPERATE)));
                data.setSubTotalWithoutDisc(cursor.getDouble(cursor.getColumnIndex(SUB_TOTAL_WITHOUT_DISC)));
                data.setJobId(cursor.getString(cursor.getColumnIndex(JOB_ID)));
                data.setApprovalHeadId(cursor.getString(cursor.getColumnIndex(APPROVAL_HEAD_ID)));

                if(cursor.getString(cursor.getColumnIndex(VOID_FLAG)).equals("0")) {
                    //data.setVoidFlag(null);
                    //data.setVoidDate(null);
                    data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                    DateTimeModel dateModel = new DateTimeModel();
                    String datevoid = cursor.getString(cursor.getColumnIndex(CREATED_DATE));
                    dateModel.setValue(datevoid);
                    dateModel.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
                    dateModel.setToFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
                    String datevoidNewFormat = DateTimeUtils.parseTwoDateFormats(dateModel);
                    data.setVoidDate(datevoidNewFormat);
                }
                else
                {
                    data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                    DateTimeModel dateModel = new DateTimeModel();
                    String datevoid = cursor.getString(cursor.getColumnIndex(VOID_DATE));
                    dateModel.setValue(datevoid);
                    dateModel.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
                    dateModel.setToFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
                    String datevoidNewFormat = DateTimeUtils.parseTwoDateFormats(dateModel);
                    data.setVoidDate(datevoidNewFormat);
                }
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<SalesHeaderDataModel> getInvoiceDataById(String JobId) {

        ArrayList<SalesHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_INVOICE_HEADER_SERVICE_JOB + " WHERE " + JOB_ID + " = ?" + "";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{JobId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesHeaderDataModel data = new SalesHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setUsrId(cursor.getString(cursor.getColumnIndex(USR_ID)));
                data.setSaleNumber(cursor.getString(cursor.getColumnIndex(SALES_NUMBER)));
                data.setCreatedDateTime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setGeoCode(cursor.getString(cursor.getColumnIndex(GEO_CODE)));
                data.setGeoName(cursor.getString(cursor.getColumnIndex(GEO_NAME)));
                data.setOrd_ID(cursor.getString(cursor.getColumnIndex(ORD_ID)));
                data.setRemarks(cursor.getString(cursor.getColumnIndex(REMARKS)));
                data.setSubTotal(cursor.getDouble(cursor.getColumnIndex(SUB_TOTAL)));
                data.setVat(cursor.getDouble(cursor.getColumnIndex(VAT)));
                data.setTotalSalesAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_SALES_AMOUNT)));
                data.setTotalFreeSampleAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_FREE_SAMPLE_AMOUNT)));
                data.setTotalBadReturnAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_BAD_RETURN_AMOUNT)));
                data.setTotalGoodReturnAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_GOOD_RETURN_AMOUNT)));
                data.setTotalInvoiceAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_INVOICE_AMOUNT)));
                data.setTotalDiscountAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_DISCOUNT_AMOUNT)));
                data.setTotalPaidAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_AMOUNT_PAID)));
                data.setMode(cursor.getString(cursor.getColumnIndex(MODE)));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setSignature(cursor.getString(cursor.getColumnIndex(SIGNATURE_IMG)));
                data.setPayment_type(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));
                data.setPayment_typeSub(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE_SUB)));
                data.setImgCashReceipt(cursor.getString(cursor.getColumnIndex(IMG_CASH_RECEIPT)));
                data.setKey(cursor.getString(cursor.getColumnIndex(KEY1)));
                data.setPass(cursor.getString(cursor.getColumnIndex(PASS)));
                data.setOverridetype(cursor.getString(cursor.getColumnIndex(OVERRIDETYPE)));
                data.setCreditlimitkey(cursor.getString(cursor.getColumnIndex(CREDITLIMITKEY1)));
                data.setCreditlimitpass(cursor.getString(cursor.getColumnIndex(CREDITLIMITPASS)));
                data.setVoidkey(cursor.getString(cursor.getColumnIndex(VOIDKEY1)));
                data.setVoidpass(cursor.getString(cursor.getColumnIndex(VOIDPASS)));
                data.setAltinvnumber(cursor.getString(cursor.getColumnIndex(ALT_INV_NUMBER)));
                data.setFgseperate(cursor.getString(cursor.getColumnIndex(FG_SEPERATE)));
                data.setSubTotalWithoutDisc(cursor.getDouble(cursor.getColumnIndex(SUB_TOTAL_WITHOUT_DISC)));
                data.setJobId(cursor.getString(cursor.getColumnIndex(JOB_ID)));

                if(cursor.getString(cursor.getColumnIndex(VOID_FLAG)).equals("0")) {
                    //data.setVoidFlag(null);
                    //data.setVoidDate(null);
                    data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                    DateTimeModel dateModel = new DateTimeModel();
                    String datevoid = cursor.getString(cursor.getColumnIndex(CREATED_DATE));
                    dateModel.setValue(datevoid);
                    dateModel.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
                    dateModel.setToFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
                    String datevoidNewFormat = DateTimeUtils.parseTwoDateFormats(dateModel);
                    data.setVoidDate(datevoidNewFormat);
                }
                else
                {
                    data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                    DateTimeModel dateModel = new DateTimeModel();
                    String datevoid = cursor.getString(cursor.getColumnIndex(VOID_DATE));
                    dateModel.setValue(datevoid);
                    dateModel.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
                    dateModel.setToFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
                    String datevoidNewFormat = DateTimeUtils.parseTwoDateFormats(dateModel);
                    data.setVoidDate(datevoidNewFormat);
                }
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static void updateUploadStatus(int pkey) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(UPLOAD_STATUS, "Y");
            db.update(TABLE_INVOICE_HEADER_SERVICE_JOB, values, ID + " = " + pkey, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static float getInvoiceTotalAmount() {
        float amount = 0;

        String sumQuery = "SELECT SUM(" + TOTAL_INVOICE_AMOUNT + ") TOTAL" + " FROM " + TABLE_INVOICE_HEADER_SERVICE_JOB +" where void_flag=0";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getFloat(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amount;


    }
    public static int getPaymentTypeCount(String type) {
        int count = 0;


        String sumQuery = "Select Count( distinct id) TOTAL from " + TABLE_INVOICE_HEADER_SERVICE_JOB +
                " Where " + PAYMENT_TYPE_SUB + " = ? and void_flag=0";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{type});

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
    public static float getInvoiceTotalAmountwithType(String paymentType) {
        float amount = 0;

        String sumQuery = "SELECT SUM(" + TOTAL_INVOICE_AMOUNT + ") TOTAL" + " FROM " + TABLE_INVOICE_HEADER_SERVICE_JOB + " WHERE " + PAYMENT_TYPE_SUB + " = ? and void_flag=0";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{paymentType});

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getFloat(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amount;
    }
    public static int getTotalInvoiceCount() {
        int count = 0;


        String sumQuery = "Select Count( distinct id) TOTAL from " + TABLE_INVOICE_HEADER_SERVICE_JOB;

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
    public static ArrayList<SalesHeaderDataModel> getInvoicePaymentDataKpi(String paymentType) {
        // Select All Query
        ArrayList<SalesHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT DISTINCT A.id,transaction_id,cus_id,usr_id,sales_number,sub_total," +
                "vat,total_invoice_amount,total_sales_amount,total_good_return_amount," +
                "total_bad_return_amount,total_sales_vat_amount,total_good_return_vat_amount," +
                "total_bad_return_vat_amount,total_free_sample_amount," +
                "total_invoice_balance,total_amount_paid,A.created_date_time,transaction_date,A.payment_type," +
                "transaction_time,upload_status,void_flag,A.created_date,A.PaymentTypeSub, cast(sub_total_without_disc as string)from tb_InvoiceHeader_service_job A WHERE  A.PaymentTypeSub IN (" + paymentType + ") ORDER BY A.created_date_time desc";
        // Open database for Read / Write
        Log.d("selectQuery",selectQuery);
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesHeaderDataModel data = new SalesHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex("id")));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex("transaction_id")));
                data.setCusId(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setUsrId(cursor.getString(cursor.getColumnIndex("usr_id")));
                data.setSaleNumber(cursor.getString(cursor.getColumnIndex("sales_number")));
                data.setSubTotal(cursor.getDouble(cursor.getColumnIndex("sub_total")));
                data.setVat(cursor.getDouble(cursor.getColumnIndex("vat")));
                data.setTotalInvoiceAmt(cursor.getDouble(cursor.getColumnIndex("total_invoice_amount")));
                data.setTotalSalesAmt(cursor.getDouble(cursor.getColumnIndex("total_sales_amount")));
                data.setTotalGoodReturnAmt(cursor.getDouble(cursor.getColumnIndex("total_good_return_amount")));
                data.setTotalBadReturnAmt(cursor.getDouble(cursor.getColumnIndex("total_bad_return_amount")));
                data.setTotalSalesVatAmt(cursor.getDouble(cursor.getColumnIndex("total_sales_vat_amount")));
                data.setTotalGoodReturnVatAmt(cursor.getDouble(cursor.getColumnIndex("total_good_return_vat_amount")));
                data.setTotalBadReturnVatAmt(cursor.getDouble(cursor.getColumnIndex("total_bad_return_vat_amount")));
                data.setTotalFreeSampleAmt(cursor.getDouble(cursor.getColumnIndex("total_free_sample_amount")));
                data.setTotalInvoiceBalance(cursor.getDouble(cursor.getColumnIndex("total_invoice_balance")));
                data.setTotalAmoutPaid(cursor.getDouble(cursor.getColumnIndex("total_amount_paid")));
//                data.setTotalDiscountAmt(cursor.getDouble(cursor.getColumnIndex("total_discount_amount")));
                data.setCreatedDateTime(cursor.getString(cursor.getColumnIndex("created_date_time")));
                data.setTransactiobDate(cursor.getString(cursor.getColumnIndex("transaction_date")));
                data.setTransactionTime(cursor.getString(cursor.getColumnIndex("transaction_time")));
                data.setUploadStatus(cursor.getString(cursor.getColumnIndex("upload_status")));
                data.setCreatedDate(cursor.getString(cursor.getColumnIndex("created_date")));
                data.setVoidFlag(cursor.getString(cursor.getColumnIndex("void_flag")));
                data.setPayment_type(cursor.getString(cursor.getColumnIndex("payment_type")));
                data.setPayment_typeSub(cursor.getString(cursor.getColumnIndex("PaymentTypeSub")));
              //  data.setSubTotalWithoutDisc(cursor.getString(cursor.getColumnIndex("sub_total_without_disc")));
                data.setTotalAmoutPaid(cursor.getDouble(cursor.getColumnIndex("total_amount_paid")));
//                data.setKey(cursor.getString(cursor.getColumnIndex(KEY1)));
//                data.setPass(cursor.getString(cursor.getColumnIndex(PASS)));
//                data.setOverridetype(cursor.getString(cursor.getColumnIndex(OVERRIDETYPE)));
//                data.setCreditlimitkey(cursor.getString(cursor.getColumnIndex(CREDITLIMITKEY1)));
//                data.setCreditlimitpass(cursor.getString(cursor.getColumnIndex(CREDITLIMITPASS)));
//                data.setVoidkey(cursor.getString(cursor.getColumnIndex(VOIDKEY1)));
//                data.setVoidpass(cursor.getString(cursor.getColumnIndex(VOIDPASS)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<SalesHeaderDataModel> getAllSalesHeaderData(String transactionId,String cusId) {

        ArrayList<SalesHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_INVOICE_HEADER_SERVICE_JOB+ " WHERE " + TRANSACTION_ID + " = ? and "+CUS_ID + " = ? ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionId,cusId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesHeaderDataModel data = new SalesHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setOrd_ID(cursor.getString(cursor.getColumnIndex(ORD_ID)));
                data.setUsrId(cursor.getString(cursor.getColumnIndex(USR_ID)));
                data.setSaleNumber(cursor.getString(cursor.getColumnIndex(SALES_NUMBER)));
                data.setTotalInvoiceAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_INVOICE_AMOUNT)));
                data.setTotalSalesAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_SALES_AMOUNT)));
                data.setSubTotal(cursor.getDouble(cursor.getColumnIndex(SUB_TOTAL)));
                data.setVat(cursor.getDouble(cursor.getColumnIndex(VAT)));
                //data.setTotalReturnAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_RETURN_AMOUNT)));
                data.setTotalGoodReturnAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_GOOD_RETURN_AMOUNT)));
                data.setTotalBadReturnAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_BAD_RETURN_AMOUNT)));
                data.setTotalSalesVatAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_SALES_VAT_AMOUNT)));
                data.setTotalGoodReturnVatAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_GOOD_RETURN_VAT_AMOUNT)));
                data.setTotalBadReturnVatAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_BAD_RETURN_VAT_AMOUNT)));
                data.setTotalFreeSampleAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_FREE_SAMPLE_AMOUNT)));
                data.setTotalInvoiceBalance(cursor.getDouble(cursor.getColumnIndex(TOTAL_INVOICE_BALANCE)));
                data.setTotalAmoutPaid(cursor.getDouble(cursor.getColumnIndex(TOTAL_AMOUNT_PAID)));
                data.setTotalDiscountAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_DISCOUNT_AMOUNT)));
                data.setCreatedDateTime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setTransactiobDate(cursor.getString(cursor.getColumnIndex(TRANSACTION_DATE)));
                data.setTransactionTime(cursor.getString(cursor.getColumnIndex(TRANSACTION_TIME)));
                data.setUploadStatus(cursor.getString(cursor.getColumnIndex(UPLOAD_STATUS)));
                data.setPayment_type(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));
                data.setKey(cursor.getString(cursor.getColumnIndex(KEY1)));
                data.setPass(cursor.getString(cursor.getColumnIndex(PASS)));
                data.setCreditlimitkey(cursor.getString(cursor.getColumnIndex(CREDITLIMITKEY1)));
                data.setCreditlimitpass(cursor.getString(cursor.getColumnIndex(CREDITLIMITPASS)));
                data.setOverridetype(cursor.getString(cursor.getColumnIndex(OVERRIDETYPE)));
                data.setAltinvnumber(cursor.getString(cursor.getColumnIndex(ALT_INV_NUMBER)));
                data.setSubTotalWithoutDisc(cursor.getDouble(cursor.getColumnIndex(SUB_TOTAL_WITHOUT_DISC)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


}
