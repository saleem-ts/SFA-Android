package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.PreviousReturnHeaderDataModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;

import java.util.ArrayList;

public class InvoiceHeaderLMDTableAdapter {
    private static final String TAG = "DBInvoiceHeaderLmdAdapters";

    //Table Name
    private static final String TABLE_INVOICE_HEADER_LMD = "tb_InvoiceHeaderLmd";

    private static final String TRANSACTION_ID = "transaction_id";
    //Columns
    private static final String ID = "id";
    private static final String CUS_ID = "cus_id";
    private static final String USR_ID = "usr_id";
    private static final String SALES_NUMBER = "sales_number";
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
    private static final String IMG_CASH_RECEIPT_2 = "img_cash_receipt_2";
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
    private static final String SCHEDULE_RETURN_REQ_ID = "schedule_return_req_id";
    private static final String MUST_SELL_TRANS_ID = "must_sell_trans_id";
    private static final String LPO_NUMBER = "LPONumber";
    private static final String RETURN_TYPE = "return_Type";
    private static final String DSP_ID= "dsp_id";
    private static final String DSP_ORD_ID= "dsp_ord_id";
    private static final String DELIVERY_STATUS= "delivery_status";
    private static final String RRH_ID= "rrh_id";
    private static final String RETURN_NUMBER= "return_number";
    private static final String DELNOTE_INVOICETYPE = "delnote_invoicetype";


    //Create table query
    private static final String CREATE_INVOICE_HEADER = "CREATE TABLE " + TABLE_INVOICE_HEADER_LMD
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + TRANSACTION_ID + " TEXT NOT NULL,"
            + CUS_ID + " TEXT NOT NULL,"
            + USR_ID + " TEXT,"
            + SALES_NUMBER + " TEXT NOT NULL UNIQUE,"
            + SUB_TOTAL + " DOUBLE,"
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
            + IMG_CASH_RECEIPT +" BLOB,"
            + IMG_CASH_RECEIPT_2 +" BLOB,"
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
            + SCHEDULE_RETURN_REQ_ID + " TEXT,"
            + MUST_SELL_TRANS_ID + " TEXT,"
            + LPO_NUMBER + " TEXT,"
            + RETURN_TYPE + " TEXT,"
            + DSP_ID + " TEXT,"
            + DSP_ORD_ID + " TEXT,"
            + DELIVERY_STATUS + " TEXT,"
            + RRH_ID + " TEXT,"
            + DELNOTE_INVOICETYPE + " TEXT,"
            + RETURN_NUMBER + " TEXT"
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

        db.execSQL(CREATE_INVOICE_HEADER);
    }
    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_INVOICE_HEADER_LMD);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_INVOICE_HEADER_LMD + " ADD COLUMN " + columnName + " " + columnType + ";");
    }
    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_INVOICE_HEADER_LMD);
    }

//    public static void insertNewPreviousReturnHeader(PreviousReturnHeaderDataModel model) {
//        final SQLiteDatabase db = open();
//        int pKey = 0;
//        db.beginTransaction();
//        try {
//            ContentValues values = new ContentValues();
//            values.put(TRANSACTION_ID, model.getTransaction_id());
//            values.put(ALT_INV_NUMBER, model.getReturn_number());
//            values.put(CUS_ID, model.getCus_id());
//            //values.put(OTY_ID, model.getOty_id());
//            values.put(RETURN_TYPE, model.getType());
//            values.put(GEO_CODE, model.getGeo_code());
//            values.put(GEO_NAME, model.getGeo_name());
//            values.put(MODE, model.getMode());
//            values.put(REMARKS, model.getRemarks());
//            values.put(USR_ID, LoginSharedPref.getUsrId());
//            values.put(TRANSACTION_ID, StartEndDayProcessSharedPref.getUdpId());
//            values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
//            values.put(UPLOAD_STATUS, "N");
//            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
//            values.put(CREATED_BY, LoginSharedPref.getUsrId());
//            values.put(STATUS, "Y");
//            pKey = (int) db.insert(TABLE_INVOICE_HEADER_LMD, null, values);
//            db.setTransactionSuccessful();
//        } catch (Exception e) {
//            Loggable.d(TAG, "insertNewPreviousReturnHeader exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
//    }
public static void insertNewPreviousReturnHeader(PreviousReturnHeaderDataModel model) {
    final SQLiteDatabase db = open();
    int pKey = 0;
    String sal_id = model.getSalID();
    if (sal_id != null && sal_id.length() > 0 && !sal_id.equals("0")) {
        sal_id = model.getSalID();
    }else{
        sal_id = String.valueOf(0);
    }
    db.beginTransaction();
    try {
        ContentValues values = new ContentValues();
        values.put(TRANSACTION_ID, model.getTransaction_id());
        values.put(ALT_INV_NUMBER, model.getReturn_number());
        values.put(SALES_NUMBER, model.getReturn_number());
        values.put(VAT, model.getVatRtn());
        values.put(SUB_TOTAL, model.getSubTotalRtn());
        values.put(TOTAL_INVOICE_AMOUNT, "0");
        values.put(TOTAL_SALES_AMOUNT, "0");
        values.put(VOID_FLAG, "N");
        values.put(PAYMENT_TYPE, "offline");
        values.put(CUS_ID, model.getCus_id());
        values.put(RETURN_TYPE, model.getType());
        values.put(GEO_CODE, model.getGeo_code());
        values.put(GEO_NAME, model.getGeo_name());
        values.put(MODE, model.getMode());
        values.put(REMARKS, model.getRemarks());
        values.put(USR_ID, LoginSharedPref.getUsrId());
        values.put(TRANSACTION_ID, StartEndDayProcessSharedPref.getUdpId());
        values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
        values.put(UPLOAD_STATUS, "N");
        values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(CREATED_BY, LoginSharedPref.getUsrId());
        values.put(STATUS, "Y");
        values.put(DELIVERY_STATUS, "");
        values.put(ORD_ID, model.getRequestNumber());
        values.put(RRH_ID, model.getRequestNumber());
        values.put(DELNOTE_INVOICETYPE, model.getRetInvoiceType());
        values.put(RETURN_NUMBER, model.getReturnRequestNumber());

        Log.d("Inserting data: " , values.toString());

        pKey = (int) db.insert(TABLE_INVOICE_HEADER_LMD, null, values);
        if (pKey == -1) {
            Log.d("Insert" , values.toString());
        } else {
            Log.d("successful" , String.valueOf(pKey));
        }
        db.setTransactionSuccessful();
    } catch (Exception e) {
        Loggable.d(TAG, "insertNewCollectionHeader exception : " + e.getMessage());
    } finally {
        db.endTransaction();
        db.close();
    }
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
            values.put(ALT_INV_NUMBER, model.getAltinvnumber());
            values.put(FG_SEPERATE, model.getFgseperate());
            values.put(SCHEDULE_RETURN_REQ_ID, model.getScheduledRequestNumber());
            values.put(MUST_SELL_TRANS_ID, model.getMust_sell_transId());
            values.put(RETURN_TYPE, model.getRetType());
            values.put(DSP_ID, model.getDspId());
            values.put(DSP_ORD_ID, model.getDsp_ord_id());
            values.put(DELIVERY_STATUS, model.getDelivery_status());
            pKey = (int) db.insert(TABLE_INVOICE_HEADER_LMD, null, values);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertNewCollectionHeader exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return pKey;
    }

    public static void updateUploadStatus(int pkey) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(UPLOAD_STATUS, "Y");
            db.update(TABLE_INVOICE_HEADER_LMD, values, ID + " = " + pkey, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static ArrayList<SalesHeaderDataModel> getNotUploadData() {

        ArrayList<SalesHeaderDataModel> model = new ArrayList<>();
        final SQLiteDatabase db = open();
        String selectQuery = "SELECT * FROM " + TABLE_INVOICE_HEADER_LMD + " WHERE " + UPLOAD_STATUS + " = ?";
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesHeaderDataModel data = new SalesHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setReturnRequestNumber(cursor.getString(cursor.getColumnIndex(RETURN_NUMBER)));
                data.setUsrId(cursor.getString(cursor.getColumnIndex(USR_ID)));
                data.setSaleNumber(cursor.getString(cursor.getColumnIndex(SALES_NUMBER)));
                data.setOrd_ID(cursor.getString(cursor.getColumnIndex(ORD_ID)));
                data.setCreatedDateTime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setGeoCode(cursor.getString(cursor.getColumnIndex(GEO_CODE)));
                data.setGeoName(cursor.getString(cursor.getColumnIndex(GEO_NAME)));
               // data.setRrhID(cursor.getString(cursor.getColumnIndex(ORD_ID)));
                data.setRrhID(cursor.getString(cursor.getColumnIndex(RRH_ID)));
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
                data.setImgCashReceipt(cursor.getString(cursor.getColumnIndex(IMG_CASH_RECEIPT)));
                data.setImgCashReceipt2(cursor.getString(cursor.getColumnIndex(IMG_CASH_RECEIPT_2)));
                data.setKey(cursor.getString(cursor.getColumnIndex(KEY1)));
                data.setPass(cursor.getString(cursor.getColumnIndex(PASS)));
                data.setOverridetype(cursor.getString(cursor.getColumnIndex(OVERRIDETYPE)));
                data.setCreditlimitkey(cursor.getString(cursor.getColumnIndex(CREDITLIMITKEY1)));
                data.setCreditlimitpass(cursor.getString(cursor.getColumnIndex(CREDITLIMITPASS)));
                data.setVoidkey(cursor.getString(cursor.getColumnIndex(VOIDKEY1)));
                data.setVoidpass(cursor.getString(cursor.getColumnIndex(VOIDPASS)));
                data.setAltinvnumber(cursor.getString(cursor.getColumnIndex(ALT_INV_NUMBER)));
                data.setFgseperate(cursor.getString(cursor.getColumnIndex(FG_SEPERATE)));
                data.setScheduledRequestNumber(cursor.getString(cursor.getColumnIndex(SCHEDULE_RETURN_REQ_ID)));
                data.setMust_sell_transId(cursor.getString(cursor.getColumnIndex(MUST_SELL_TRANS_ID)));
                data.setLPO_NUMBER(cursor.getString(cursor.getColumnIndex(LPO_NUMBER)));
                data.setRetType(cursor.getString(cursor.getColumnIndex(RETURN_TYPE)));
                data.setCreatedDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setDsp_ord_id(cursor.getString(cursor.getColumnIndex(DSP_ORD_ID)));
                data.setDelivery_status(cursor.getString(cursor.getColumnIndex(DELIVERY_STATUS)));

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
                    String datevoid = cursor.getString(cursor.getColumnIndex(CREATED_DATE));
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

    public static void updateTotDsicount(int pkey, Double totdisc) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE " + TABLE_INVOICE_HEADER_LMD + " SET TOTAL_DISCOUNT_AMOUNT = TOTAL_DISCOUNT_AMOUNT+  " + totdisc + "  WHERE ID = " + pkey + "");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static String getSingleDspId(String pKey) {

        String name = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INVOICE_HEADER_LMD + " WHERE " + ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pKey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                name = cursor.getString(cursor.getColumnIndex(DSP_ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return name;
    }

    public static void updateBadReturnAmountReduce(Double amt) {
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {


            db.execSQL("UPDATE " + TABLE_INVOICE_HEADER_LMD + " SET SUB_TOTAL = SUB_TOTAL+" + amt + " ");

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
            db.close();
        }
    }

    public static void deleteByReqNumber(String returnNumber) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_INVOICE_HEADER_LMD, SALES_NUMBER + " = ?  " ,
                new String[]{returnNumber});

        db.close();
    }
    public static float getInvoiceCount(String transactionId) {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_INVOICE_HEADER_LMD + " WHERE " + TRANSACTION_ID + " = ?";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{transactionId});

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







}
