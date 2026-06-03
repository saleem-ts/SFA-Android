package com.product.sfa.utils.sqlite.adapter.master;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.TypeModel;

import java.util.ArrayList;

public class TypeListTableAdapter {
    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_TYPE = "tb_Type";

    //Columns
    private static final String ID = "id";
    private static final String CLS_ID = "cls_ID";
    private static final String CLS_NAME = "cls_Name";
    private static final String CLS_NAME_ARABIC = "cls_Name_Arabic";


    //Create table query
    private static final String CREATE_TYPE_TABLE = "CREATE TABLE " + TABLE_TYPE
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CLS_ID + " TEXT,"
            + CLS_NAME + " TEXT,"
            + CLS_NAME_ARABIC + " TEXT"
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
        db.execSQL(CREATE_TYPE_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TYPE);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_TYPE + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_TYPE);
    }

    public static void deleteReasonData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_TYPE,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void insertAllType(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_TYPE,null,null);
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                values.put(CLS_ID, strings[0]);
                values.put(CLS_NAME, strings[1]);
                values.put(CLS_NAME_ARABIC, strings[2]);
                db.insert(TABLE_TYPE, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllType exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

   public static  ArrayList<TypeModel> getAllType() {

        ArrayList<TypeModel> List = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TYPE;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                TypeModel data = new TypeModel();
                data.setId(cursor.getString(cursor.getColumnIndex(CLS_ID)));
                data.setClsName(cursor.getString(cursor.getColumnIndex(CLS_NAME)));
                data.setClsArabicName(cursor.getString(cursor.getColumnIndex(CLS_NAME_ARABIC)));
                List.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return List;
    }

    public static  String getCusType(String id) {

        String type = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TYPE + " WHERE " + CLS_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                type = cursor.getString(cursor.getColumnIndex(CLS_NAME));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return type;
    }
    public static  String getCusTypeArabic(String id) {

        String type = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TYPE + " WHERE " + CLS_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                type = cursor.getString(cursor.getColumnIndex(CLS_NAME_ARABIC));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return type;
    }
}
