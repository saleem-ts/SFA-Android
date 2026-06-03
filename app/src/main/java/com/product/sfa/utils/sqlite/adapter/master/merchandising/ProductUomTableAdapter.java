package com.product.sfa.utils.sqlite.adapter.master.merchandising;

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

import java.util.ArrayList;

public class ProductUomTableAdapter {
    private static final String TAG = "ProductUomTableAdapter";

    //Table Name
    private static final String TABLE_UOM = "tb_Uom";

    //Columns
    private static final String ID = "id";
    private static final String UOM_ID = "uom_id";
    private static final String UOM_NAME = "uom_name";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "status";
    private static final String UOMNAME_AR = "uomname_ar";


    //Create table query
    private static final String CREATE_COOLER_CLEANLINESS_TABLE = "CREATE TABLE " + TABLE_UOM
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + UOM_ID + " TEXT,"
            + UOM_NAME + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + STATUS + " TEXT,"
            + UOMNAME_AR + " TEXT"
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
        Loggable.d(TAG, " onCreate: ");
        db.execSQL(CREATE_COOLER_CLEANLINESS_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, " onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_UOM);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_UOM + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertProductUomMaster(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_UOM, null, null);
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                values.put(UOM_NAME, strings[0]);
                values.put(UOM_ID, strings[1]);
                values.put(UOMNAME_AR, strings[2]);
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat
                        (DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                values.put(STATUS, "Y");
                db.insert(TABLE_UOM, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertUOM exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static  ArrayList<String> getAllUomData() {

        ArrayList<String> uomList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_UOM;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                String data = cursor.getString(cursor.getColumnIndex(UOM_ID));
                uomList.add(data);


                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return uomList;
    }

    public static String getUomNameFromID(String uomID){
        String uomName = "";
        // Select All Query
        String selectQuery = "SELECT "+ UOM_NAME  +" FROM " + TABLE_UOM + " WHERE " + UOM_ID + " = ? ";
        ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{uomID});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                uomName = (cursor.getString(cursor.getColumnIndex(UOM_NAME)));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return uomName;
    }
    public static String getUomIDFromName(String uomName){
        String uomID = "";
        // Select All Query
        String selectQuery = "SELECT "+ UOM_ID +" FROM " + TABLE_UOM + " WHERE " + UOM_NAME + " = ?";
        ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{uomName});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                uomID = (cursor.getString(cursor.getColumnIndex(UOM_ID)));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return uomID;
    }
    public static String getArabicUomNameFromID(String uomID){
        String uomName = "";
        // Select All Query
        String selectQuery = "SELECT "+ UOMNAME_AR  +" FROM " + TABLE_UOM + " WHERE " + UOM_ID + " = ? ";
        ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{uomID});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                uomName = (cursor.getString(cursor.getColumnIndex(UOMNAME_AR)));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return uomName;
    }
}
