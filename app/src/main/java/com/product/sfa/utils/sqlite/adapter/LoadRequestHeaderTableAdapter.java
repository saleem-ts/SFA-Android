package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.inventory.loadRequest.LoadRequestHeaderDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class LoadRequestHeaderTableAdapter {
    private static final String TAG = "DBLoadHeaderAdapters";

    //Table Name
    private static final String TABLE_LOADREQUEST_HEADER = "tb_LoadRequest_Header";

    //Columns
    private static final String ID = "id";
    private static final String HEADER_ID = "header_ID";
    private static final String DATE = "date";
    private static final String TIME = "time";
    private static final String STATUS = "status";
    private static final String REQDATE = "reqdate";
    private static final String REMARK = "reamrk";
    private static final String CREATED_DATE_TIME = "created_date_time";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";

    //Create table query
    private static final String CREATE_LOADREQUEST_HEADER_TABLE = "CREATE TABLE " + TABLE_LOADREQUEST_HEADER
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + HEADER_ID + " TEXT,"
            + DATE + " TEXT,"
            + TIME + " TEXT,"
            + STATUS + " TEXT,"
            + REMARK + " TEXT,"
            + REQDATE + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT"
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
        db.execSQL(CREATE_LOADREQUEST_HEADER_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_LOADREQUEST_HEADER);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_LOADREQUEST_HEADER + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_LOADREQUEST_HEADER);
    }
    public static void deleteStockItemsData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_LOADREQUEST_HEADER,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }



    public static int insertAllLoadRequestHeader(String Status) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            ContentValues values = new ContentValues();
            values.put(DATE,DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_1));
            values.put(TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM));
            values.put(STATUS,Status);
            values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_1));
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            insertNo = (int) db.insert(TABLE_LOADREQUEST_HEADER, null, values);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllStockItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }

    public static int insertAllLoadRequestHeader(SQLiteDatabase db, String Status) {
        int insertNo = 0;

            ContentValues values = new ContentValues();
            values.put(DATE,DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_1));
            values.put(TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM));
            values.put(STATUS,Status);
            values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_1));
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            insertNo = (int) db.insert(TABLE_LOADREQUEST_HEADER, null, values);

        return insertNo;
    }

    public static void updateHeaderId(String headerId,String pkey,String reqdate,String remark){
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(HEADER_ID,headerId);
        values.put(REQDATE,reqdate);
        values.put(REMARK,remark);
        db.update(TABLE_LOADREQUEST_HEADER,values,ID +" = ?",new String[]{pkey});
        db.close();
    }

    public static void updateHeaderId(SQLiteDatabase db, String headerId,String pkey,String reqdate,String remark){
        ContentValues values = new ContentValues();
        values.put(HEADER_ID,headerId);
        values.put(REQDATE,reqdate);
        values.put(REMARK,remark);
        db.update(TABLE_LOADREQUEST_HEADER,values,ID +" = ?",new String[]{pkey});
    }
    public static ArrayList<LoadRequestHeaderDataModel> getAllLoadRequestHeaderData() {

        ArrayList<LoadRequestHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_LOADREQUEST_HEADER;

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                LoadRequestHeaderDataModel data = new LoadRequestHeaderDataModel();
                data.setId(cursor.getString(cursor.getColumnIndex(ID)));
                data.setTime(cursor.getString(cursor.getColumnIndex(TIME)));
                data.setDate(cursor.getString(cursor.getColumnIndex(DATE)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setHeaderid(cursor.getString(cursor.getColumnIndex(HEADER_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static void updateStatus(String status,String pkey){
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(STATUS,status);
        db.update(TABLE_LOADREQUEST_HEADER,values,ID +" = ?",new String[]{pkey});
            db.close();
    }

    public static void updateStatus(SQLiteDatabase db, String status,String pkey){
        ContentValues values = new ContentValues();
        values.put(STATUS,status);
        db.update(TABLE_LOADREQUEST_HEADER,values,ID +" = ?",new String[]{pkey});
    }
    public static int getDraftCount(String status) {
        int count = 0;
        String selectQuery = "SELECT * FROM " + TABLE_LOADREQUEST_HEADER +" WHERE " + STATUS +" = ?" ;

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,new String[]{status});

            count = cursor.getCount();
            cursor.close();

        db.close();
        return count;
    }

    public static ArrayList<LoadRequestHeaderDataModel> getAllLoadRequestHeaderHistoryData(String status) {

        ArrayList<LoadRequestHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_LOADREQUEST_HEADER  +" WHERE " + STATUS +" = ? ORDER BY " + CREATED_DATE + " DESC";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{status});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                LoadRequestHeaderDataModel data = new LoadRequestHeaderDataModel();
                data.setId(cursor.getString(cursor.getColumnIndex(ID)));
                data.setTime(cursor.getString(cursor.getColumnIndex(TIME)));
                data.setDate(cursor.getString(cursor.getColumnIndex(DATE)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setHeaderid(cursor.getString(cursor.getColumnIndex(HEADER_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static void deleteRecordById(String id,String headerId) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_LOADREQUEST_HEADER,STATUS + " = ?" +
                        " AND " + ID + " = ? AND " + HEADER_ID + " = ?",
                new String[]{"d",id,headerId});

        db.close();

    }
}
