package com.product.sfa.utils.sqlite.adapter;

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

public class LocationTableAdapter {
    private static final String TAG = "ARCollectionHeaderDBAdapter";

    //Table Name
    private static final String TABLE_GEO_LOCATION = "tb_Geo_Location";

    //Columns
    private static final String ID = "id";
    private static final String USR_ID = "usr_ID";
    private static final String GEO_CODE = "geo_code";
    private static final String GEO_CODE_LAT = "geo_code_lat";
    private static final String GEO_CODE_LONG = "geo_code_long";
    private static final String GEO_LOCATION = "geo_location";
    private static final String GEO_LOCATION_ACCURACY = "geo_location_accuracy";
    private static final String GEO_IS_MOCK = "geo_is_mock";
    private static final String GEO_CREATED_DATE = "geo_created_date";
    private static final String GEO_MODIFIED_DATE = "geo_modified_date";

    private static final String CREATE_GEO_LOCATION_TABLE = "CREATE TABLE " + TABLE_GEO_LOCATION
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + USR_ID + " TEXT,"
            + GEO_CODE + " TEXT,"
            + GEO_CODE_LAT + " TEXT,"
            + GEO_CODE_LONG + " TEXT,"
            + GEO_LOCATION + " TEXT,"
            + GEO_IS_MOCK + " BOOLEAN,"
            + GEO_CREATED_DATE + " TEXT,"
            + GEO_MODIFIED_DATE + " TEXT,"
            + GEO_LOCATION_ACCURACY + " TEXT"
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

        db.execSQL(CREATE_GEO_LOCATION_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_GEO_LOCATION);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + CREATE_GEO_LOCATION_TABLE + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static long insertGeoData(LocationDBModel data) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        long row = 0;
        try {
            // for (String[] strings : response) {
            ContentValues values = new ContentValues();
            values.put(USR_ID, data.getUsrID());
            values.put(GEO_CODE, data.getLatLong());
            values.put(GEO_LOCATION_ACCURACY, data.getLocacuracy());
            values.put(GEO_LOCATION, data.getAddress());
            values.put(GEO_IS_MOCK, data.getIsMock());
            values.put(GEO_CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            //  values.put(GEO_MODIFIED_DATE, data.getBankName());
            row = db.insert(TABLE_GEO_LOCATION, null, values);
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


    public static long insertGeoCode(LocationDBModel data) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        long row = 0;
        try {
            // for (String[] strings : response) {
            ContentValues values = new ContentValues();
            values.put(USR_ID, data.getUsrID());
            values.put(GEO_CODE, data.getLatLong());
            values.put(GEO_LOCATION_ACCURACY, data.getLocacuracy());
            values.put(GEO_CODE_LAT, data.getLatitude());
            values.put(GEO_CODE_LONG, data.getLongitude());
            values.put(GEO_CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            //values.put(GEO_MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            //  values.put(GEO_MODIFIED_DATE, data.getBankName());
            row = db.insert(TABLE_GEO_LOCATION, null, values);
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

    public static long updateGeoCode(LocationDBModel data) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        //values.put(GEO_CODE, data.getLatLong());
        values.put(GEO_CODE_LAT, data.getLatitude());
        values.put(GEO_CODE_LONG, data.getLongitude());
        values.put(GEO_LOCATION_ACCURACY, data.getLocacuracy());
        values.put(GEO_CODE, data.getLatLong());  //ADDED BR HRISHI ON  02NOV22
        values.put(GEO_MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
//        long rowId = db.update(
//                TABLE_GEO_LOCATION,
//                values,
//                ID + " = ? ",
//                new String[]{
//                        data.getUsrID()
//                }
//        );

        long rowId = db.update(
                TABLE_GEO_LOCATION,
                values,
                "usr_ID  = "+data.getUsrID()+"",
               null
        );
        db.close();

        return rowId;
    }

    public static long updateGeoLocation(LocationDBModel data) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(GEO_LOCATION, data.getAddress());
        values.put(GEO_LOCATION_ACCURACY, data.getLocacuracy());
        values.put(GEO_MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
//        long rowId = db.update(
//                TABLE_GEO_LOCATION,
//                values,
//                ID + " = ? ",
//                new String[]{
//                        data.getUsrID()
//                }
//        );
        long rowId = db.update(
                TABLE_GEO_LOCATION,
                values,
                "usr_ID  = "+data.getUsrID()+"",
                null
        );
        db.close();

        return rowId;
    }

    public static long updateIsMockLoc(String userID, boolean isMockLoc) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(GEO_IS_MOCK, isMockLoc);
        values.put(GEO_MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));

        long rowId = db.update(TABLE_GEO_LOCATION, values, ID + " = ?", new String[]{userID});
        db.close();

        return rowId;
    }

    public static LocationDBModel getLocationData(String usrID) {
        LocationDBModel model = new LocationDBModel();
        String selectQuery = "SELECT * FROM " + TABLE_GEO_LOCATION + " WHERE " + USR_ID + " = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{usrID});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                LocationDBModel data = new LocationDBModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setUsrID(cursor.getString(cursor.getColumnIndex(USR_ID)));
                data.setAddress(cursor.getString(cursor.getColumnIndex(GEO_LOCATION)));
                data.setLatitude(cursor.getString(cursor.getColumnIndex(GEO_CODE_LAT)));
                data.setLongitude(cursor.getString(cursor.getColumnIndex(GEO_CODE_LONG)));
                data.setGeoCode(cursor.getString(cursor.getColumnIndex(GEO_CODE)));
                data.setLocacuracy(cursor.getString(cursor.getColumnIndex(GEO_LOCATION_ACCURACY)));
               // data.setIsMock(cursor.get(cursor.getColumnIndex(GEO_IS_MOCK)));
                model = data;
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static LocationDBModel getLocationData(SQLiteDatabase db,String usrID) {
        LocationDBModel model = new LocationDBModel();
        String selectQuery = "SELECT * FROM " + TABLE_GEO_LOCATION + " WHERE " + USR_ID + " = ?";

        Cursor cursor = db.rawQuery(selectQuery, new String[]{usrID});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                LocationDBModel data = new LocationDBModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setUsrID(cursor.getString(cursor.getColumnIndex(USR_ID)));
                data.setAddress(cursor.getString(cursor.getColumnIndex(GEO_LOCATION)));
                data.setLatitude(cursor.getString(cursor.getColumnIndex(GEO_CODE_LAT)));
                data.setLongitude(cursor.getString(cursor.getColumnIndex(GEO_CODE_LONG)));
                data.setGeoCode(cursor.getString(cursor.getColumnIndex(GEO_CODE)));
                data.setLocacuracy(cursor.getString(cursor.getColumnIndex(GEO_LOCATION_ACCURACY)));
               // data.setIsMock(cursor.get(cursor.getColumnIndex(GEO_IS_MOCK)));
                model = data;
                cursor.moveToNext();
            }
            cursor.close();
        }
        return model;
    }
    public static boolean isTableEmpty() {
        SQLiteDatabase db = open(); // however you open DB in your adapter
        Cursor cursor = db.rawQuery("SELECT 1 FROM tb_Geo_Location LIMIT 1", null);
        boolean isEmpty = !cursor.moveToFirst();
        cursor.close();
        return isEmpty;
    }

}
