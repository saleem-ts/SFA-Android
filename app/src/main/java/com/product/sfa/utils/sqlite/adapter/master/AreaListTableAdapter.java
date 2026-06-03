package com.product.sfa.utils.sqlite.adapter.master;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.AreaModel;

import java.util.ArrayList;

public class AreaListTableAdapter {
    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_AREA = "tb_Area";

    //Columns
    private static final String ID = "id";
    private static final String ARE_ID = "are_ID";
    private static final String ARE_NAME = "are_Name";
    private static final String ARE_NAME_ARABIC = "are_NameArabic";


    //Create table query
    private static final String CREATE_AREA_TABLE = "CREATE TABLE " + TABLE_AREA
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ARE_ID + " TEXT,"
            + ARE_NAME + " TEXT,"
            + ARE_NAME_ARABIC + " TEXT"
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
        db.execSQL(CREATE_AREA_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_AREA);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_AREA + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_AREA);
    }

    public static void deleteReasonData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_AREA,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void insertAllArea(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_AREA,null,null);
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                values.put(ARE_ID, strings[0]);
                values.put(ARE_NAME, strings[1]);
                values.put(ARE_NAME_ARABIC, strings[2]);
                db.insert(TABLE_AREA, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllArea exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static  ArrayList<AreaModel> getAllArea() {

        ArrayList<AreaModel> List = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_AREA;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                AreaModel data = new AreaModel();
                data.setId(cursor.getString(cursor.getColumnIndex(ARE_ID)));
                data.setAreaName(cursor.getString(cursor.getColumnIndex(ARE_NAME)));
                data.setAreaArabicName(cursor.getString(cursor.getColumnIndex(ARE_NAME_ARABIC)));
                List.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return List;
    }
    public static  String getCusArea(String id) {

        String type = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_AREA + " WHERE " + ARE_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                type = cursor.getString(cursor.getColumnIndex(ARE_NAME));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return type;
    }
    public static  String getCusAreaArabic(String id) {

        String type = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_AREA + " WHERE " + ARE_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                type = cursor.getString(cursor.getColumnIndex(ARE_NAME_ARABIC));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return type;
    }
}
