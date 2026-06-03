package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.PreviousReturnHeaderDataModel;

import java.util.ArrayList;

public class NewPreviousReturnHeaderTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_NEW_PREVIOUS_RETURN_HEADER = "tb_New_Previous_return_Header";

    //Columns
    private static final String ID = "id";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String RETURN_NUMBER = "return_number";
    private static final String CUS_ID = "cus_id";
    private static final String ROT_ID = "rot_id";
    private static final String OTY_ID = "oty_id";
    private static final String TYPE = "type";
    private static final String CREATED_DATE_TIME = "created_date_time";
    private static final String GEO_CODE  = "geo_code";
    private static final String GEO_NAME = "geo_name";
    private static final String MODE = "mode";
    private static final String REMARKS = "remarks";
    private static final String UDP_ID = "udp_ID";
    private static final String UPLOAD_STATUS = "upload_status";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "status";


    //Create table query
    private static final String CREATE_NEW_PREVIOUS_RETURN_HEADER_TABLE = "CREATE TABLE " + TABLE_NEW_PREVIOUS_RETURN_HEADER
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + TRANSACTION_ID + " TEXT,"
            + RETURN_NUMBER + " TEXT,"
            + CUS_ID + " TEXT,"
            + OTY_ID + " TEXT,"
            + TYPE + " TEXT,"
            + REMARKS + " TEXT,"
            + ROT_ID + " TEXT,"
            + UDP_ID + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
            + GEO_CODE + " TEXT,"
            + GEO_NAME + " TEXT,"
            + MODE + " TEXT,"
            + UPLOAD_STATUS + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + STATUS + " TEXT"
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

        db.execSQL(CREATE_NEW_PREVIOUS_RETURN_HEADER_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NEW_PREVIOUS_RETURN_HEADER);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_NEW_PREVIOUS_RETURN_HEADER + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static int insertNewPreviousReturnHeader(PreviousReturnHeaderDataModel model) {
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
            values.put(REMARKS, model.getRemarks());
            values.put(ROT_ID, LoginSharedPref.getRouteId());
            values.put(UDP_ID, StartEndDayProcessSharedPref.getUdpId());
            values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
            values.put(UPLOAD_STATUS, "N");
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            values.put(STATUS, "Y");
            pKey = (int) db.insert(TABLE_NEW_PREVIOUS_RETURN_HEADER, null, values);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertNewPreviousReturnHeader exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return pKey;
    }

    public static ArrayList<PreviousReturnHeaderDataModel> getAllPreviousReturnHeaderData(String transactionId) {

        ArrayList<PreviousReturnHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NEW_PREVIOUS_RETURN_HEADER + " WHERE " + TRANSACTION_ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                PreviousReturnHeaderDataModel data = new PreviousReturnHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setReturn_number(cursor.getString(cursor.getColumnIndex(RETURN_NUMBER)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setOty_id(cursor.getString(cursor.getColumnIndex(OTY_ID)));
                data.setType(cursor.getString(cursor.getColumnIndex(TYPE)));
                data.setRot_id(cursor.getString(cursor.getColumnIndex(ROT_ID)));
                data.setUdp_ID(cursor.getString(cursor.getColumnIndex(UDP_ID)));
                data.setCreate_date_time(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setGeo_code(cursor.getString(cursor.getColumnIndex(GEO_CODE)));
                data.setGeo_name(cursor.getString(cursor.getColumnIndex(GEO_NAME)));
                data.setMode(cursor.getString(cursor.getColumnIndex(MODE)));
                data.setUpload_status(cursor.getString(cursor.getColumnIndex(UPLOAD_STATUS)));
                data.setRemarks(cursor.getString(cursor.getColumnIndex(REMARKS)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<PreviousReturnHeaderDataModel> getNotUploadData() {

        ArrayList<PreviousReturnHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NEW_PREVIOUS_RETURN_HEADER + " WHERE " + UPLOAD_STATUS + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                PreviousReturnHeaderDataModel data = new PreviousReturnHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setReturn_number(cursor.getString(cursor.getColumnIndex(RETURN_NUMBER)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setOty_id(cursor.getString(cursor.getColumnIndex(OTY_ID)));
                data.setType(cursor.getString(cursor.getColumnIndex(TYPE)));
                data.setRemarks(cursor.getString(cursor.getColumnIndex(REMARKS)));
                data.setRot_id(cursor.getString(cursor.getColumnIndex(ROT_ID)));
                data.setUdp_ID(cursor.getString(cursor.getColumnIndex(UDP_ID)));
                data.setCreate_date_time(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setMode(cursor.getString(cursor.getColumnIndex(MODE)));
                data.setGeo_code(cursor.getString(cursor.getColumnIndex(GEO_CODE)));
                data.setGeo_name(cursor.getString(cursor.getColumnIndex(GEO_NAME)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static void updateUploadStatus(int pkey){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(UPLOAD_STATUS,"Y");
            db.update(TABLE_NEW_PREVIOUS_RETURN_HEADER,values,ID + " = "+ pkey,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus NewPrvRtnHeader exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static ArrayList<PreviousReturnHeaderDataModel> getReturnHeaderData(String transactionId,String type) {

        ArrayList<PreviousReturnHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NEW_PREVIOUS_RETURN_HEADER + " WHERE " + TRANSACTION_ID + " = ? AND " + TYPE + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionId,type});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                PreviousReturnHeaderDataModel data = new PreviousReturnHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setOty_id(cursor.getString(cursor.getColumnIndex(OTY_ID)));
                data.setType(cursor.getString(cursor.getColumnIndex(TYPE)));
                data.setRemarks(cursor.getString(cursor.getColumnIndex(REMARKS)));
                data.setRot_id(cursor.getString(cursor.getColumnIndex(ROT_ID)));
                data.setUdp_ID(cursor.getString(cursor.getColumnIndex(UDP_ID)));
                data.setCreate_date_time(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setMode(cursor.getString(cursor.getColumnIndex(MODE)));
                data.setReturn_number(cursor.getString(cursor.getColumnIndex(RETURN_NUMBER)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static void updateReturnNumber(int pkey,String returnNumber){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(RETURN_NUMBER,returnNumber);
            db.update(TABLE_NEW_PREVIOUS_RETURN_HEADER,values,ID + " = "+ pkey,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateReturnNumber NewPrvRtnHeader exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public  static boolean IsReturnHeader(String transactionID) {

        String selectQuery = "SELECT 1 FROM " + TABLE_NEW_PREVIOUS_RETURN_HEADER + " WHERE " + TRANSACTION_ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionID});
        boolean chk=false;
        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                chk=true;
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return chk;
    }

    public static void deletePreviousReturn(int pkey){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
         db.delete(TABLE_NEW_PREVIOUS_RETURN_HEADER,ID + " = "+ pkey,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus NewPrvRtnHeader exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
}
