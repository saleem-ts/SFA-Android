package com.product.sfa.fieldservice.servicejob.itemparts;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;

import java.util.ArrayList;

public class SalesTransactionHeaderServiceJobTableAdapter {
    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_SALES_TRANSACTION_HEADER_SERVICE_JOB = "tb_trxnhdr_service_job";

    private static final String TRANSACTION_ID = "transaction_id";
    //Columns
    private static final String ID = "id";
    private static final String CUS_ID = "cus_id";
    private static final String USR_ID = "usr_id";
    private static final String SALES_NUMBER = "sales_number";
    private static final String TRANSACTION_DATE = "transaction_date";
    private static final String TRANSACTION_TIME = "transaction_time";
    private static final String SUB_TOTAL = "sub_total";
    private static final String SUB_TOTAL_WITHOUT_DISC = "sub_total_without_disc";
    private static final String VAT = "vat";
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
    private static final String GEO_CODE  = "geo_code";
    private static final String GEO_NAME = "geo_name";
    private static final String MODE = "mode";
    private static final String ORD_ID = "ord_ID";
    private static final String KEY1 = "Genkey";
    private static final String PASS = "pass";
    private static final String IS_APPROVAL = "is_approval";
    private static final String OVERRIDETYPE = "overridetype";
    private static final String CREDITLIMITKEY1 = "creditlimitGenkey";
    private static final String CREDITLIMITPASS = "creditlimitpass";
   private static final String INVOICE_DISCOUNT = "invoice_discount";
   private static final String APPROVAL_HEAD_ID = "approval_head_id";

    private static final String ALT_INV_NUMBER = "altinvnumber";
    private static final String REQ_ID = "req_id";

    //Create table query
    private static final String CREATE_SALES_TRANSACTION_SERVICE_JOB_HEADER = "CREATE TABLE " + TABLE_SALES_TRANSACTION_HEADER_SERVICE_JOB
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + TRANSACTION_ID + " TEXT,"
            + CUS_ID + " TEXT,"
            + USR_ID + " TEXT,"
            + SALES_NUMBER + " TEXT,"
            + SUB_TOTAL + " DOUBLE,"
            + SUB_TOTAL_WITHOUT_DISC+ " DOUBLE,"
            + VAT + " DOUBLE,"
            + TOTAL_INVOICE_AMOUNT + " DOUBLE,"
            + TOTAL_SALES_AMOUNT + " DOUBLE,"
            + TOTAL_RETURN_AMOUNT + " DOUBLE,"
            + TOTAL_GOOD_RETURN_AMOUNT + " DOUBLE,"
            + TOTAL_BAD_RETURN_AMOUNT + " DOUBLE,"
            + TOTAL_SALES_VAT_AMOUNT + " DOUBLE,"
            + TOTAL_GOOD_RETURN_VAT_AMOUNT + " DOUBLE,"
            + TOTAL_BAD_RETURN_VAT_AMOUNT + " DOUBLE,"
            + TOTAL_FREE_SAMPLE_AMOUNT + " DOUBLE,"
            + TOTAL_INVOICE_BALANCE + " DOUBLE,"
            + TOTAL_AMOUNT_PAID + " DOUBLE,"
            + TOTAL_DISCOUNT_AMOUNT + " DOUBLE,"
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
            + GEO_CODE + " TEXT,"
            + GEO_NAME + " TEXT,"
            + ORD_ID + " TEXT,"
            + MODE + " TEXT,"
            + KEY1 + " TEXT,"
            + PASS + " TEXT,"
            + IS_APPROVAL + " TEXT,"
            + CREDITLIMITKEY1 + " TEXT,"
            + CREDITLIMITPASS + " TEXT,"
            + OVERRIDETYPE + " TEXT,"
            + ALT_INV_NUMBER + " TEXT,"
            + REQ_ID + " TEXT,"
            + INVOICE_DISCOUNT + " TEXT,"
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

        db.execSQL(CREATE_SALES_TRANSACTION_SERVICE_JOB_HEADER);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SALES_TRANSACTION_HEADER_SERVICE_JOB);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_SALES_TRANSACTION_HEADER_SERVICE_JOB + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static long insertNewSalesHeader(SalesHeaderDataModel model) {
        final SQLiteDatabase db = open();
        long pKey = 0;
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            long tranid = IsSalesHeaderExits(model.getTransactionID(), db);
            if (tranid == 0) {
                values.put(TRANSACTION_ID, model.getTransactionID());
                values.put(CUS_ID, model.getCusId());
                values.put(USR_ID, model.getUsrId());
                values.put(PAYMENT_TYPE, model.getPayment_type());

                values.put(VAT, "0");
                values.put(TOTAL_INVOICE_AMOUNT, "0");
                values.put(TOTAL_SALES_AMOUNT, "0");
                values.put(TOTAL_RETURN_AMOUNT, "0");
                values.put(TOTAL_GOOD_RETURN_AMOUNT, "0");
                values.put(TOTAL_BAD_RETURN_AMOUNT, "0");
                values.put(TOTAL_SALES_VAT_AMOUNT, "0");
                values.put(TOTAL_GOOD_RETURN_VAT_AMOUNT, "0");
                values.put(TOTAL_BAD_RETURN_VAT_AMOUNT, "0");
                values.put(TOTAL_FREE_SAMPLE_AMOUNT, "0");
                values.put(TOTAL_INVOICE_BALANCE, "0");
                values.put(TOTAL_AMOUNT_PAID, "0");
                values.put(TOTAL_DISCOUNT_AMOUNT, "0");
                values.put(KEY1, "");
                values.put(PASS, "");
                values.put(CREDITLIMITKEY1, "");
                values.put(CREDITLIMITPASS, "");
                values.put(OVERRIDETYPE, "");
                values.put(APPROVAL_HEAD_ID, "0");

            }
            else {
                //values.put(SALES_NUMBER, model.getSaleNumber());
                // values.put(SUB_TOTAL, model.getSubTotal());
                //values.put(VAT, model.getVat());
                // values.put(TOTAL_INVOICE_AMOUNT, model.getTotalInvoiceAmt());
                //values.put(TOTAL_SALES_AMOUNT, model.getTotalSalesAmt());
                //values.put(TOTAL_RETURN_AMOUNT, model.getTotalReturnAmt());
                //values.put(TOTAL_GOOD_RETURN_AMOUNT, model.getTotalGoodReturnAmt());
                //values.put(TOTAL_BAD_RETURN_AMOUNT, model.getTotalGoodReturnAmt());
                // values.put(TOTAL_FREE_SAMPLE_AMOUNT, model.getTotalFreeSampleAmt());
                // values.put(TOTAL_INVOICE_BALANCE, model.getTotalInvoiceBalance());
                // values.put(TOTAL_AMOUNT_PAID, model.getTotalAmoutPaid());
                // values.put(TOTAL_DISCOUNT_AMOUNT, model.getTotalDiscountAmt());
                //values.put(REMARKS, model.getRemarks());

                //db.update(TABLE_SALES_TRANSACTION_HEADER, values, ITM_ID + " = ?", new String[]{model.get(i).getItem_id()});
                //String SQL= "UPDATE "+TABLE_SALES_TRANSACTION_HEADER+" SET SA = QUANTITY+ " + qty  + "  WHERE ITM_ID = '"+model.get(i).getItem_id()+"'";
                //db.execSQL("UPDATE "+TABLE_SALES_TRANSACTION_HEADER+" SET TOTAL_SALES_AMOUNT =  " + model.getTotalSalesAmt()  + "  WHERE ID = '"+tranid+"'");
                //db.execSQL("UPDATE "+TABLE_SALES_TRANSACTION_HEADER+" SET TOTAL_GOOD_RETURN_AMOUNT = " + model.getTotalGoodReturnAmt()  + "  WHERE ID = '"+tranid+"'");
                //db.execSQL("UPDATE "+TABLE_SALES_TRANSACTION_HEADER+" SET TOTAL_BAD_RETURN_AMOUNT = " + model.getTotalBadReturnAmt()  + "  WHERE ID = '"+tranid+"'");
            }
            values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
            values.put(TRANSACTION_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_1));
            values.put(TRANSACTION_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_2));
            values.put(UPLOAD_STATUS, "N");
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            values.put(STATUS, "Y");
            values.put(MODE, model.getMode());
            values.put(GEO_CODE,model.getGeoCode());
            values.put(GEO_NAME,model.getGeoName());
            values.put(IS_APPROVAL,model.getIsApproval());
            values.put(SUB_TOTAL,model.getSubTotal());
            values.put(VAT,model.getVat());
            values.put(INVOICE_DISCOUNT,model.getInvoice_discount());
            values.put(SUB_TOTAL_WITHOUT_DISC,model.getSubTotalWithoutDisc());
            if (model.getOrd_ID() != null && !model.getOrd_ID().isEmpty() && !model.getOrd_ID().equals("null"))
            {
                values.put(ORD_ID, model.getOrd_ID());
            }
            else
            {
                values.put(ORD_ID,"0");
            }
            values.put(PAYMENT_TYPE, model.getPayment_type());

            if (tranid == 0) {

                pKey = (long) db.insert(TABLE_SALES_TRANSACTION_HEADER_SERVICE_JOB, null, values);
            } else {
                db.update(TABLE_SALES_TRANSACTION_HEADER_SERVICE_JOB, values, TRANSACTION_ID + " = ?", new String[]{model.getTransactionID()});
                pKey= Long.parseLong(model.getTransactionID());
            }
            db.setTransactionSuccessful();
        } catch(Exception e){
            Loggable.d(TAG, "insertNewCollectionHeader exception : " + e.getMessage());
        } finally{
            db.endTransaction();
        }
        db.close();
        return pKey;
    }
    public static long IsSalesHeaderExits(String tranID, SQLiteDatabase db) {

        long isTranExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_HEADER_SERVICE_JOB + " WHERE " + TRANSACTION_ID + " = ?";
        // Open database for Read / Write
        //   final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{tranID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isTranExits = Long.parseLong(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        //db.close();
        return isTranExits;
    }
    public static long GetSalesHeaderID(String tranID) {

        long isTranExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_HEADER_SERVICE_JOB + " WHERE " + TRANSACTION_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{tranID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isTranExits = Long.parseLong(cursor.getString(cursor.getColumnIndex(ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return isTranExits;
    }
    public static void updateSalesAmount(long pkey,Double salesamt){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_SALES_TRANSACTION_HEADER_SERVICE_JOB+" SET TOTAL_SALES_AMOUNT =  " + salesamt  + "  WHERE ID = '"+pkey+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateSalesVatAmount(long pkey,Double vatamt){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_SALES_TRANSACTION_HEADER_SERVICE_JOB+" SET TOTAL_SALES_VAT_AMOUNT =   " + vatamt  + "  WHERE ID = '"+pkey+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static String getSingleIdServiceJob(String transID,String cusId) {

        String SalesID = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_HEADER_SERVICE_JOB + " WHERE " + TRANSACTION_ID
                + " = ? and "+CUS_ID+"=?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transID,cusId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                SalesID = cursor.getString(cursor.getColumnIndex(ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return SalesID;
    }
    public static String getDiscountAmt(String transID,String cusID) {

        String SalesID = "0";
        // Select All Query
        String selectQuery = "SELECT ifnull(invoice_discount,0) as invoice_discount FROM " + TABLE_SALES_TRANSACTION_HEADER_SERVICE_JOB + " WHERE " + TRANSACTION_ID
                + " = ? and "+CUS_ID + "=?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transID,cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                SalesID = cursor.getString(cursor.getColumnIndex(INVOICE_DISCOUNT));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return SalesID;
    }
    public static String getSingleIdServiceJobApproval(String transID,String approvalStatus) {

        String SalesID = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_HEADER_SERVICE_JOB + " WHERE " + TRANSACTION_ID
                + " = ? and " + IS_APPROVAL + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transID,approvalStatus});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                SalesID = cursor.getString(cursor.getColumnIndex(ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return SalesID;
    }
    public static void updateApprovalStatus(String headId){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_SALES_TRANSACTION_HEADER_SERVICE_JOB+" SET is_approval='N'," + APPROVAL_HEAD_ID + " = "+headId);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static  void deletetrxndetail(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_SALES_TRANSACTION_HEADER_SERVICE_JOB,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static ArrayList<SalesHeaderDataModel> getAllSalesHeaderData(String transactionId,String cusId) {

        ArrayList<SalesHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_HEADER_SERVICE_JOB+ " WHERE " + TRANSACTION_ID + " = ? and "+CUS_ID + " = ? ";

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
                data.setApprovalHeadId(cursor.getString(cursor.getColumnIndex(APPROVAL_HEAD_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }



}
