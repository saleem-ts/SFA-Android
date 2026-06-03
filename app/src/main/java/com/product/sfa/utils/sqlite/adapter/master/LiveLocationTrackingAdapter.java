package com.product.sfa.utils.sqlite.adapter.master;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.LocationDBModel;

import java.util.ArrayList;

public class LiveLocationTrackingAdapter {
    private static final String TAG = "CategoryAdapter";

    //Table Name
    private static final String TABLE_LIVE_LOCATION_TRACKING = "tb_live_location_tracking";

    //Columns
    private static final String ID = "id";
    private static final String ULT_USR_ID = "ult_usr_ID";
    private static final String ULT_UDP_ID = "ult_udp_ID";
    private static final String ULT_GEOCODE = "ult_GeoCode";
    private static final String CREATED_DATE = "created_date";

    private static final String CREATE_LIVE_LOCATION_TRACKING_TABLE = "CREATE TABLE " + TABLE_LIVE_LOCATION_TRACKING
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ULT_USR_ID + " TEXT,"
            + ULT_UDP_ID + " TEXT,"
            + ULT_GEOCODE + " TEXT,"
            + CREATED_DATE + " TEXT"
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

        db.execSQL(CREATE_LIVE_LOCATION_TRACKING_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_LIVE_LOCATION_TRACKING);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_LIVE_LOCATION_TRACKING + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_LIVE_LOCATION_TRACKING);
    }

    public static void deleteLocationData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_LIVE_LOCATION_TRACKING,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

//
   public static long insertGeoCode(LocationDBModel data) {
    final SQLiteDatabase db = open();
    db.beginTransaction();
    long row = 0;
    try {
        ContentValues values = new ContentValues();
        values.put(ULT_USR_ID, data.getUsrID());
        values.put(ULT_GEOCODE, data.getGeoCode());
        values.put(ULT_UDP_ID, data.getUdpId());
        values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));

        row = db.insert(TABLE_LIVE_LOCATION_TRACKING, null, values);
        Loggable.d(TAG, "Insert Success : " + row);
        //  }
        db.setTransactionSuccessful();
    } catch (Exception e) {
        Loggable.d(TAG, "Insert exception : " + e.getMessage());
    } finally {
        db.endTransaction();
    }
    db.close();
    return row;
}
    public static ArrayList<LocationDBModel> getNotUploadData() {

        ArrayList<LocationDBModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_LIVE_LOCATION_TRACKING;

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                LocationDBModel data = new LocationDBModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setUsrID(cursor.getString(cursor.getColumnIndex(ULT_USR_ID)));
                data.setUdpId(cursor.getString(cursor.getColumnIndex(ULT_UDP_ID)));
                data.setGeoCode(cursor.getString(cursor.getColumnIndex(ULT_GEOCODE)));
                data.setDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

}
