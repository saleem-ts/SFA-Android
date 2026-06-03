package com.product.sfa.utils.sqlite.adapter.master;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class NewRequestTypeAdapter {
    private static final String TAG = "DBRequestTypeAdapters";
    //Table Name
    private static final String TABLE_NEW_REQUEST_TYPE = "tb_New_Request_Type";

    //Columns
    private static final String ID = "id";
    private static final String REQ_ID = "rqt_ID";
    private static final String REQ_NAME = "rqt_Name";
    private static final String REQ_NAME_ARABIC= "rqt_ArabicName";


    //Create table query
    private static final String CREATE_REQ_TYPE_TABLE = "CREATE TABLE " + TABLE_NEW_REQUEST_TYPE
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + REQ_ID + " TEXT,"
            + REQ_NAME + " TEXT,"
            + REQ_NAME_ARABIC + " TEXT"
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
        Loggable.d(TAG, "NewRequestTypeAdapter onCreate: ");
        db.execSQL(CREATE_REQ_TYPE_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, "NewRequestTableAdapter onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NEW_REQUEST_TYPE);
        onCreate(db);
    }


    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_NEW_REQUEST_TYPE + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_NEW_REQUEST_TYPE);
    }
    public static void insertAllReqTypeData(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_NEW_REQUEST_TYPE, null, null);
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                values.put(REQ_ID, strings[0]);
                values.put(REQ_NAME, strings[1]);
                values.put(REQ_NAME_ARABIC, strings[2]);
                db.insert(TABLE_NEW_REQUEST_TYPE, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insert Request type exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<CaptureImageAssetTrackingArrayList> getAllReqTypes() {

        ArrayList<CaptureImageAssetTrackingArrayList> reqTypeDataModels = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NEW_REQUEST_TYPE;
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CaptureImageAssetTrackingArrayList data = new CaptureImageAssetTrackingArrayList();
                data.setID(cursor.getString(cursor.getColumnIndex(REQ_ID)));
                data.setName(cursor.getString(cursor.getColumnIndex(REQ_NAME)));
                data.setReqTypeArabic(cursor.getString(cursor.getColumnIndex(REQ_NAME_ARABIC)));
                reqTypeDataModels.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return reqTypeDataModels;
    }
    public static  String getSingleReqTypeName(String id) {

        String reason = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_NEW_REQUEST_TYPE + " WHERE " + REQ_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                reason = cursor.getString(cursor.getColumnIndex(REQ_NAME));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return reason;
    }

    public static String getSingleReqNameArabic(String reqID) {

        String name = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_NEW_REQUEST_TYPE + " WHERE " + REQ_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{reqID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                name = cursor.getString(cursor.getColumnIndex(REQ_NAME_ARABIC));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return name;
    }

}
