package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.lmd.Inventory.lmdloadout.badreturn.LoadInHeaderDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class LoadOutHeaderTableLMDAdapter {
    private static final String TAG = "DBLoadHeaderAdapters";

    //Table Name
    private static final String TABLE_LOADOUT_HEADER = "tb_LoadOut_Header";

    //Columns
    private static final String ID = "id";
    private static final String DELIVERED_ID = "delivered_id";
    private static final String DATE = "date";
    private static final String TIME = "time";
    private static final String CUS_ID = "cus_Id";
    private static final String LOAD_TYPE = "load_Type";
    private static final String COMMENTS = "comments";
    private static final String SIGNATURE_IMG = "signature_img";
    private static final String CREATED_DATE_TIME = "created_date_time";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";

    //Create table query
    private static final String CREATE_LOADOUT_HEADER_TABLE = "CREATE TABLE " + TABLE_LOADOUT_HEADER
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + DELIVERED_ID + " TEXT,"
            + DATE + " TEXT,"
            + TIME + " TEXT,"
            + CUS_ID + " TEXT,"
            + LOAD_TYPE + " TEXT,"
            + COMMENTS + " TEXT,"
            + SIGNATURE_IMG + " BLOB,"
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
        db.execSQL(CREATE_LOADOUT_HEADER_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_LOADOUT_HEADER);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_LOADOUT_HEADER + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_LOADOUT_HEADER);
    }
    public static void deleteStockItemsData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_LOADOUT_HEADER,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static int insertAllLoadOutHeaderDetails(LoadInHeaderDataModel model, String type, String customerId) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            ContentValues values = new ContentValues();
            values.put(DELIVERED_ID, model.getDelId());
            values.put(DATE, model.getDate());
            values.put(TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM));
            values.put(CUS_ID, customerId);
            values.put(LOAD_TYPE, type);
            values.put(COMMENTS, model.getComment());
            values.put(SIGNATURE_IMG, model.getSignature());
            values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            insertNo = (int) db.insert(TABLE_LOADOUT_HEADER, null, values);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllStockItems exception : " + e.getMessage());
        }
        finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }
    public static ArrayList<LoadInHeaderDataModel> getAllLoadHeaderData() {

        ArrayList<LoadInHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_LOADOUT_HEADER + " ORDER BY " + CREATED_DATE + " DESC";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                LoadInHeaderDataModel data = new LoadInHeaderDataModel();
                data.setDelId(cursor.getString(cursor.getColumnIndex(DELIVERED_ID)));
                data.setPkey(cursor.getString(cursor.getColumnIndex(ID)));
                data.setTime(cursor.getString(cursor.getColumnIndex(TIME)));
                data.setDate(cursor.getString(cursor.getColumnIndex(DATE)));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setLoadType(cursor.getString(cursor.getColumnIndex(LOAD_TYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

}
