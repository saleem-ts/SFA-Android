package com.product.sfa.utils.sqlite.adapter.master;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class OverRideDataTable {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_OVER_RIDE = "tb_OverRide";

    //Columns
    private static final String ID = "id";
    private static final String CUSTOMER_CODE = "customer_code";
    private static final String CUSTOMER_NAME = "customer_name";
    private static final String OVER_TYPE = "over_ride_type";
    private static final String KEY = "overKey";
    private static final String PASSWORD = "password";


    //Create table query
    private static final String CREATE_BRAND_TABLE = "CREATE TABLE " + TABLE_OVER_RIDE
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CUSTOMER_CODE + " TEXT,"
            + CUSTOMER_NAME + " TEXT,"
            + OVER_TYPE + " TEXT,"
            + KEY + " TEXT,"
            + PASSWORD + " TEXT"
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
        db.execSQL(CREATE_BRAND_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_OVER_RIDE);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_OVER_RIDE + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_OVER_RIDE);
    }

    public static void deleteReasonData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_OVER_RIDE,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void insertData(String cusCode,String cusName,String OverType,String overRidekey,String password) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_OVER_RIDE,null,null);
            //for (String[] strings : response) {
                ContentValues values = new ContentValues();
                values.put(CUSTOMER_CODE, cusCode);
                values.put(CUSTOMER_NAME, cusName);
                values.put(OVER_TYPE, OverType);
                values.put(KEY, overRidekey);
                values.put(PASSWORD, password);
                db.insert(TABLE_OVER_RIDE, null, values);
            //}
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllReason exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


}

