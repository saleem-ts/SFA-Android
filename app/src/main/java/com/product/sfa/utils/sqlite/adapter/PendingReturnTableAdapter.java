package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.customer.customeroperation.salesjob.ReturnDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.PreviousReturnHeaderDataModel;

import java.util.ArrayList;

public class PendingReturnTableAdapter {
    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_PENDING_RETURN_HEADER = "tb_pending_return_Header";

    //Columns
    private static final String ID = "id";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String RETURN_NUMBER = "return_number";
    private static final String CUS_ID = "cus_id";
    private static final String ROT_ID = "rot_id";
    private static final String OTY_ID = "oty_id";
    private static final String TYPE = "type";
    private static final String INVOICE_NUMBER = "invoice_number";
    private static final String CREATED_DATE_TIME = "created_date_time";
    private static final String GEO_CODE  = "geo_code";
    private static final String GEO_NAME = "geo_name";
    private static final String VOID_FLAG = "void_flag";
    private static final String VOID_DATE = "void_date";
    private static final String MODE = "mode";
    private static final String RETURN_ID = "return_id";
    private static final String PAYMENT_SUBTYPE = "payment_subType";
    private static final String REMARKS = "remarks";
    private static final String UDP_ID = "udp_ID";
    private static final String SIGNATURE_IMG = "signature_img";
    private static final String TOTAL_AMOUNT = "total_amount";
    private static final String REQUEST_NUMBER = "req_number";
    private static final String ACTION_DONE_STATUS = "action_done_status";
    private static final String UPLOAD_STATUS = "upload_status";
    private static final String TRANSACTION_DATE = "transaction_date";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "status";
    private static final String APPROVAL_TRANSID = "approval_transId";
    private static final String RETURN_TYPE = "return_type";



    //Create table query
    private static final String CREATE_NEW_PENDING_RETURN_HEADER_TABLE = "CREATE TABLE " + TABLE_PENDING_RETURN_HEADER
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + TRANSACTION_ID + " TEXT,"
            + RETURN_NUMBER + " TEXT,"
            + INVOICE_NUMBER + " TEXT,"
            + CUS_ID + " TEXT,"
            + OTY_ID + " TEXT,"
            + TYPE + " TEXT,"
            + REMARKS + " TEXT,"
            + ROT_ID + " TEXT,"
            + UDP_ID + " TEXT,"
            + VOID_FLAG + " TEXT,"
            + VOID_DATE + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
            + GEO_CODE + " TEXT,"
            + GEO_NAME + " TEXT,"
            + MODE + " TEXT,"
            + PAYMENT_SUBTYPE + " TEXT,"
            + SIGNATURE_IMG + " BLOB,"
            + TOTAL_AMOUNT + " TEXT,"
            + UPLOAD_STATUS + " TEXT,"
            + ACTION_DONE_STATUS + " TEXT,"
            + TRANSACTION_DATE + " TEXT,"
            + REQUEST_NUMBER + " TEXT,"
            + RETURN_ID + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + STATUS + " TEXT,"
            + APPROVAL_TRANSID + " TEXT,"
            + RETURN_TYPE + " TEXT"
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


    public static  void deletetrxnhdr(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_PENDING_RETURN_HEADER,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void deleteTempTable(String returnNo) {
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
//            db.delete(TABLE_PRICE_CHANGE_TEMP,null,null);
            db.delete(TABLE_PENDING_RETURN_HEADER, RETURN_NUMBER + " = '" + returnNo + "'", null);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void onCreate(SQLiteDatabase db) {

        db.execSQL(CREATE_NEW_PENDING_RETURN_HEADER_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PENDING_RETURN_HEADER);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_PENDING_RETURN_HEADER + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static int insertNewPreviousReturnHeader(PreviousReturnHeaderDataModel model,String approvedTransId) {
        final SQLiteDatabase db = open();
        int pKey = 0;
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            values.put(TRANSACTION_ID, model.getTransaction_id());
            values.put(RETURN_NUMBER, model.getReturn_number());
            values.put(CUS_ID, model.getCus_id());
            //values.put(OTY_ID, model.getOty_id());
            values.put(TYPE, model.getType());
            values.put(GEO_CODE, model.getGeo_code());
            values.put(GEO_NAME, model.getGeo_name());
            values.put(MODE, model.getMode());
            values.put(INVOICE_NUMBER, model.getInvoiceId());
            values.put(VOID_FLAG, "0");
            values.put(REMARKS, model.getRemarks());
            values.put(ROT_ID, LoginSharedPref.getRouteId());
            values.put(UDP_ID, StartEndDayProcessSharedPref.getUdpId());
            values.put(SIGNATURE_IMG, model.getSignature());
            values.put(TOTAL_AMOUNT, model.getTotal_AmountRtn());
            values.put(PAYMENT_SUBTYPE, model.getPayment_type());
            values.put(REQUEST_NUMBER, model.getRequestNumber());
            values.put(RETURN_ID, model.getRtnId());
            values.put(ACTION_DONE_STATUS, "N");
            values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
            values.put(TRANSACTION_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_1));
            values.put(UPLOAD_STATUS, "N");
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            values.put(STATUS, "Y");
            values.put(APPROVAL_TRANSID, approvedTransId);
            values.put(RETURN_TYPE, model.getReturnType());
            pKey = (int) db.insert(TABLE_PENDING_RETURN_HEADER, null, values);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertNewPreviousReturnHeader exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return pKey;
    }
    public static void updateReturnNumber(int pkey,String returnNumber){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(RETURN_NUMBER,returnNumber);
            db.update(TABLE_PENDING_RETURN_HEADER,values,ID + " = "+ pkey,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateReturnNumber NewPrvRtnHeader exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static ArrayList<ReturnDataModel> getAllReturnHeaderData(String pagename) {

        ArrayList<ReturnDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_PENDING_RETURN_HEADER + " WHERE type='"+pagename+"'  and " + UPLOAD_STATUS + " = 'N' and "+ACTION_DONE_STATUS + " = 'N'";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ReturnDataModel data = new ReturnDataModel();
                data.setReturnNumber(cursor.getString(cursor.getColumnIndex(RETURN_NUMBER)));
                data.setDate(cursor.getString(cursor.getColumnIndex(TRANSACTION_DATE)));
//                data.setStatus(cursor.getString(cursor.getColumnIndex(RETURN_STATUS)));
                data.setInvoiceNumber(cursor.getString(cursor.getColumnIndex(INVOICE_NUMBER)));
                data.setReturnId(cursor.getString(cursor.getColumnIndex(RETURN_ID)));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setApprovalTransId(cursor.getString(cursor.getColumnIndex(APPROVAL_TRANSID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static int IsItemExistsInDb(String dspId) {

        int isExits = 0;
        String selectQuery = "SELECT * FROM " + TABLE_PENDING_RETURN_HEADER + " WHERE " + REQUEST_NUMBER+ " = ?" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{dspId});


        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }
    public static int IsReturn_numberExistsInDb(String dspId) {

        int isExits = 0;
        String selectQuery = "SELECT * FROM " + TABLE_PENDING_RETURN_HEADER + " WHERE " + RETURN_NUMBER+ " = ?" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{dspId});


        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }
    public static int updateActionDoneStatus(String rtnNumber,String status) {

        int updated;
        // Open database for Read / Write
        final SQLiteDatabase db = open();

        ContentValues contentValues = new ContentValues();
        contentValues.put(ACTION_DONE_STATUS, status);
        updated = db.update(TABLE_PENDING_RETURN_HEADER, contentValues, RETURN_NUMBER + " = ?",
                new String[]{rtnNumber});
        db.close();
        return updated;
    }

    public static void deleteRejectedReturn(String ret_number){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_PENDING_RETURN_HEADER,RETURN_NUMBER + " = '"+ ret_number+"'",null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateDeliveryOrderID exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static int isApproval(String cusId) {
        int id = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_PENDING_RETURN_HEADER + " WHERE " + CUS_ID + " = ? and " + ACTION_DONE_STATUS + " = 'N'";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{cusId});

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                id = cursor.getInt(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return id;
    }
    //LMD Changes
    public static ArrayList<ReturnDataModel> getAllReturnHeaderDataLMD() {

        ArrayList<ReturnDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_PENDING_RETURN_HEADER + " WHERE " + UPLOAD_STATUS + " = 'N' and "+ACTION_DONE_STATUS + " = 'N'";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ReturnDataModel data = new ReturnDataModel();
                data.setReturnNumber(cursor.getString(cursor.getColumnIndex(RETURN_NUMBER)));
                data.setRequestNumber(cursor.getString(cursor.getColumnIndex(REQUEST_NUMBER)));
                data.setReturnType(cursor.getString(cursor.getColumnIndex(RETURN_TYPE)));
                data.setDate(cursor.getString(cursor.getColumnIndex(TRANSACTION_DATE)));
//                data.setStatus(cursor.getString(cursor.getColumnIndex(RETURN_STATUS)));
                data.setInvoiceNumber(cursor.getString(cursor.getColumnIndex(INVOICE_NUMBER)));
                data.setReturnId(cursor.getString(cursor.getColumnIndex(RETURN_ID)));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setApprovalTransId(cursor.getString(cursor.getColumnIndex(APPROVAL_TRANSID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
}
