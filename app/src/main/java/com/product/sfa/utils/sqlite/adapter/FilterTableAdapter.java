package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class FilterTableAdapter {
    private static final String TAG = "FilterTableAdapter";

    // Table Name
    private static final String TABLE_FILTER = "tb_filter";

    private static final String ID = "id";
    private static final String FLT_ID = "flt_id";
    private static final String FLT_NAME = "flt_name";
    private static final String FLT_TYPE = "flt_type";
    private static final String FLT_PAGE = "flt_page";


    private static final String CREATE_FILTER_TABLE = "CREATE TABLE " + TABLE_FILTER + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
            + FLT_ID + " TEXT,"
            + FLT_NAME + " TEXT,"
            + FLT_TYPE + " TEXT,"
            + FLT_PAGE + " TEXT"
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
        db.execSQL(CREATE_FILTER_TABLE);
    }


    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, " onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_FILTER);
        onCreate(db);
    }
    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_FILTER);
    }
    public static void dropAndCreate(){
        final SQLiteDatabase db = open();
        Loggable.d(TAG, " onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_FILTER);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_FILTER + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

//    public static void insertFilter(String fltID, String fltName, String fltPage, String fltType) {
//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//        try {
//            ContentValues values = new ContentValues();
//            values.put(FLT_ID, fltID);
//            values.put(FLT_NAME, fltName);
//            values.put(FLT_PAGE, fltPage);
//            values.put(FLT_TYPE, fltType);
//            db.insert(TABLE_FILTER, null, values);
//            db.setTransactionSuccessful();
//        } catch (Exception e) {
//            Loggable.d(TAG, " exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
//    }
public static void insertFilter(String fltID, String fltName, String fltPage, String fltType) {
    final SQLiteDatabase db = open();
    db.beginTransaction();
    try {
        String selectQuery = "SELECT * FROM " + TABLE_FILTER + " WHERE " + FLT_TYPE + " = ? AND " + FLT_PAGE + " = ? AND " + FLT_ID + " = ?";
        Cursor cursor = db.rawQuery(selectQuery, new String[]{fltType, fltPage, fltID});
        if (cursor.getCount() == 0) {
            ContentValues values = new ContentValues();
            values.put(FLT_ID, fltID);
            values.put(FLT_NAME, fltName);
            values.put(FLT_PAGE, fltPage);
            values.put(FLT_TYPE, fltType);
            db.insert(TABLE_FILTER, null, values);
        } else {
            Loggable.d(TAG, ":::: FltID: " + fltID + ", FltName: " + fltName + ", in Page: " + fltPage + " Already Exits");
        }
        db.setTransactionSuccessful();
    } catch (Exception e) {
        Loggable.d(TAG, " exception : " + e.getMessage());
    } finally {
        db.endTransaction();
    }
    db.close();
}
    public static ArrayList<FilterDataModel> getAllFiltersForPage(String fltPage, String type) {
        ArrayList<FilterDataModel> filterList = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_FILTER + " WHERE "+ FLT_TYPE  + " = ? AND "+ FLT_PAGE + " = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{type,fltPage});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                FilterDataModel data = new FilterDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setFltID(cursor.getString(cursor.getColumnIndex(FLT_ID)));
                data.setFltName(cursor.getString(cursor.getColumnIndex(FLT_NAME)));
                data.setFltType(cursor.getString(cursor.getColumnIndex(FLT_TYPE)));
                data.setFltPage(cursor.getString(cursor.getColumnIndex(FLT_PAGE)));
                filterList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return filterList;
    }

    public static long deleteAFilter(String fltPage, String fltID) {
        final SQLiteDatabase db = open();
        long row = 0;
        row = db.delete(TABLE_FILTER, FLT_PAGE + " = ? AND " + FLT_ID + " = ?",
                new String[]{fltPage, fltID});
        db.close();
        return row;
    }

    public static long deleteAFilterWithType(String fltPage, String type, String id) {
        final SQLiteDatabase db = open();
        long row = 0;
        row = db.delete(TABLE_FILTER, FLT_PAGE + " = ? AND "+ FLT_TYPE+ " = ? AND "+ FLT_ID + " = ?",
                new String[]{fltPage,type,id});
        db.close();
        return row;
    }
    public static long deleteAllFilterWithType(String fltPage, String type) {
        final SQLiteDatabase db = open();
        long row = 0;
        row = db.delete(TABLE_FILTER, FLT_PAGE + " = ? AND "+ FLT_TYPE+ " = ? ",
                new String[]{fltPage,type});
        db.close();
        return row;
    }

    public static long clearAllFiltersForPage(String fltPage) {
        long row = 0;
        final SQLiteDatabase db = open();
        row = db.delete(TABLE_FILTER, FLT_PAGE + " = ?", new String[]{fltPage});
        db.close();
        return row;
    }



}
