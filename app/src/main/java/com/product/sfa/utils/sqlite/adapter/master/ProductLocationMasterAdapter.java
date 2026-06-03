package com.product.sfa.utils.sqlite.adapter.master;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ProductLocationDataModel;


import java.util.ArrayList;

public class ProductLocationMasterAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_LOCATION = "tb_Product_Location";

    //Columns
    private static final String ID = "id";
    private static final String CIL_ID = "cil_ID";
    private static final String RCS_CUS_ID = "rcs_cus_ID";
    private static final String CIL_LOC_NAME = "cil_LocName";
    private static final String CIL_MAND = "cil_Mand";
    private static final String CIL_NAME_ARABIC = "cil_ArabicName";


    //Create table query
    private static final String CREATE_LOCATION_TABLE = "CREATE TABLE " + TABLE_LOCATION
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CIL_ID + " TEXT,"
            + RCS_CUS_ID + " TEXT,"
            + CIL_LOC_NAME + " TEXT,"
            + CIL_MAND + " TEXT,"
            + CIL_NAME_ARABIC + " TEXT"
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
        db.execSQL(CREATE_LOCATION_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_LOCATION);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_LOCATION + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_LOCATION);
    }

    public static void deleteLocationData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_LOCATION,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void insertAllLocation(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_LOCATION,null,null);
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                values.put(CIL_ID, strings[0]);
                values.put(RCS_CUS_ID, strings[1]);
                values.put(CIL_LOC_NAME, strings[2]);
                values.put(CIL_MAND, strings[3]);
                values.put(CIL_NAME_ARABIC, strings[4]);
                db.insert(TABLE_LOCATION, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllReason exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<SpinnerDataModel> getAllLocation(String cusId) {

        ArrayList<SpinnerDataModel> List = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_LOCATION + " WHERE " + RCS_CUS_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(cursor.getString(cursor.getColumnIndex(CIL_ID)));
                data.setName(cursor.getString(cursor.getColumnIndex(CIL_LOC_NAME)));
                List.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return List;
    }


    public static  String getSingleLocationName(String locId) {

        String reason = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_LOCATION + " WHERE " + CIL_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{locId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                reason = cursor.getString(cursor.getColumnIndex(CIL_LOC_NAME));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return reason;
    }

    public static  String getSingleLocationNameArabic(String locId) {

        String reason = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_LOCATION + " WHERE " + CIL_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{locId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                reason = cursor.getString(cursor.getColumnIndex(CIL_NAME_ARABIC));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return reason;
    }

    public static ArrayList<ProductLocationDataModel> getAllInvLocation(String cusId) {

        ArrayList<ProductLocationDataModel> DataModels = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT "+CIL_ID+", "+CIL_LOC_NAME+", " +CIL_MAND+"," +CIL_NAME_ARABIC+" FROM " + TABLE_LOCATION + " WHERE " + RCS_CUS_ID + " = ?";;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ProductLocationDataModel data = new ProductLocationDataModel();
                data.setCil_ID(cursor.getString(cursor.getColumnIndex(CIL_ID)));
                data.setCil_Name(cursor.getString(cursor.getColumnIndex(CIL_LOC_NAME)));
                data.setCil_Mand(cursor.getString(cursor.getColumnIndex(CIL_MAND)));
                data.setCil_name_arabic(cursor.getString(cursor.getColumnIndex(CIL_NAME_ARABIC)));
                DataModels.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return DataModels;
    }

    public static ArrayList<ProductLocationDataModel> getAllMandatoryInvLocation(String custID) {

        ArrayList<ProductLocationDataModel> DataModels = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT "+CIL_ID+ " FROM " + TABLE_LOCATION +
                " WHERE " + CIL_MAND + " = ? AND " + RCS_CUS_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"Y",custID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ProductLocationDataModel data = new ProductLocationDataModel();
                data.setCil_ID(cursor.getString(cursor.getColumnIndex(CIL_ID)));
                DataModels.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return DataModels;
    }
    public static ArrayList<ProductLocationDataModel> getAllInvLocationForAhHome() {

        ArrayList<ProductLocationDataModel> DataModels = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT cil_ID, cil_LocName,cil_Mand ,cil_ArabicName FROM tb_Product_Location " ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ProductLocationDataModel data = new ProductLocationDataModel();
                data.setCil_ID(cursor.getString(cursor.getColumnIndex("cil_ID")));
                data.setCil_Name(cursor.getString(cursor.getColumnIndex("cil_LocName")));
                data.setCil_Mand(cursor.getString(cursor.getColumnIndex("cil_Mand")));
                data.setCil_name_arabic(cursor.getString(cursor.getColumnIndex("cil_ArabicName")));
                DataModels.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return DataModels;
    }

}
