package com.product.sfa.utils.sqlite.adapter;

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
import com.product.sfa.utils.sqlite.model.LoadOutHeaderDataModel;

import java.util.ArrayList;

public class LoaoutCouponHeaderTable {
    private static final String TAG = "DBLoadHeaderAdapters";

    //Table Name
    private static final String TABLE_LOAD_OUT_COUPON_HEADER = "tb_loadout_coupon_header";

    //Columns
    private static final String ID = "id";
    private static final String DATE = "date";
    private static final String TIME = "time";
    private static final String CREATED_DATE_TIME = "created_date_time";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String FLAG = "flag";
    private static final String LOAD_TYPE = "load_type";
    private static final String HEADER_ID = "header_id";
    private static final String COMMENTS = "comments";
    private static final String SIGNATURE_IMG = "signature_img";
    //Create table query
    private static final String CREATE_LOAD_OUT_BAD_HEADER_TABLE = "CREATE TABLE " + TABLE_LOAD_OUT_COUPON_HEADER
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + DATE + " TEXT,"
            + TIME + " TEXT,"
            + HEADER_ID + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + FLAG + " TEXT,"
            + LOAD_TYPE + " TEXT,"
            + SIGNATURE_IMG + " TEXT,"
            + COMMENTS + " TEXT"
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
        db.execSQL(CREATE_LOAD_OUT_BAD_HEADER_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_LOAD_OUT_COUPON_HEADER);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_LOAD_OUT_COUPON_HEADER + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_LOAD_OUT_COUPON_HEADER);
    }

    public static void deleteStockItemsData() {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_LOAD_OUT_COUPON_HEADER, null, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static int insertAllLoadOutHeaderDetails(String headerId) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            ContentValues values = new ContentValues();
            values.put(HEADER_ID,headerId);
//            values.put(COMMENTS, comm);
//            values.put(SIGNATURE_IMG, sig);
            values.put(DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DDMMMYYYY));
            values.put(TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM));
            values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
//            values.put(FLAG, flag);
//            values.put(LOAD_TYPE, type);
            insertNo = (int) db.insert(TABLE_LOAD_OUT_COUPON_HEADER, null, values);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllStockItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }

    public static ArrayList<LoadOutHeaderDataModel> getAllLoadTransferGoodHeaderData() {

        ArrayList<LoadOutHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_OUT_COUPON_HEADER ;

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                LoadOutHeaderDataModel data = new LoadOutHeaderDataModel();
                data.setHeaderId(cursor.getString(cursor.getColumnIndex(HEADER_ID)));
                data.setId(cursor.getString(cursor.getColumnIndex(ID)));
                data.setTime(cursor.getString(cursor.getColumnIndex(TIME)));
                data.setDate(cursor.getString(cursor.getColumnIndex(DATE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static int getGoodTransferCount() {
        int count = 0;

        String selectQuery = "SELECT COUNT(*) TOTAL FROM " + TABLE_LOAD_OUT_COUPON_HEADER;

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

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
}
