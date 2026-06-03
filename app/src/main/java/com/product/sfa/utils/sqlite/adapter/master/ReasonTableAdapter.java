package com.product.sfa.utils.sqlite.adapter.master;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;


public class ReasonTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_REASON = "tb_Reason";

    //Columns
    private static final String ID = "id";
    private static final String REASON_ID = "reason_id";
    private static final String REASON_NAME = "reason_name";
    private static final String REASON_TYPE = "reason_type";
    private static final String REASON_NAME_ARABIC = "rsn_NameArabic";


    //Create table query
    private static final String CREATE_REASON_TABLE = "CREATE TABLE " + TABLE_REASON
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + REASON_ID + " TEXT,"
            + REASON_NAME + " TEXT,"
            + REASON_TYPE + " TEXT,"
            + REASON_NAME_ARABIC + " TEXT"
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
        db.execSQL(CREATE_REASON_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_REASON);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_REASON + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_REASON);
    }

    public static void deleteReasonData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_REASON,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void insertAllReason(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_REASON,null,null);
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                values.put(REASON_ID, strings[0]);
                values.put(REASON_NAME, strings[1]);
                values.put(REASON_TYPE, strings[2]);
                values.put(REASON_NAME_ARABIC, strings[3]);
                db.insert(TABLE_REASON, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllReason exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static  ArrayList<SpinnerDataModel> getAllReasonExit() {

        ArrayList<SpinnerDataModel> List = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_REASON + " WHERE "+ REASON_TYPE + " = ''";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(cursor.getString(cursor.getColumnIndex(REASON_ID)));
                data.setName(cursor.getString(cursor.getColumnIndex(REASON_NAME)));
                List.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return List;
    }
    public static  ArrayList<SpinnerDataModel> getAllReason() {

        ArrayList<SpinnerDataModel> List = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_REASON;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(cursor.getString(cursor.getColumnIndex(REASON_ID)));
                data.setName(cursor.getString(cursor.getColumnIndex(REASON_NAME)));
                data.setArabic_name(cursor.getString(cursor.getColumnIndex(REASON_NAME_ARABIC)));
                List.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return List;
    }

    public static  ArrayList<SpinnerDataModel> getAllReasonNew(String lan,String type) {

        ArrayList<SpinnerDataModel> List = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_REASON +" WHERE " + REASON_TYPE + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,new String[]{type} );

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(cursor.getString(cursor.getColumnIndex(REASON_ID)));
                if(lan.equals("en")) {
                    data.setName(cursor.getString(cursor.getColumnIndex(REASON_NAME)));
                }else {
                    data.setName(cursor.getString(cursor.getColumnIndex(REASON_NAME_ARABIC)));
                }
                List.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return List;
    }

    public static  ArrayList<ReasonModel> getAllReason(String type) {

        ArrayList<ReasonModel> List = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_REASON + " WHERE "+ REASON_TYPE + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{type});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ReasonModel data = new ReasonModel();
                data.setId(cursor.getString(cursor.getColumnIndex(REASON_ID)));
                data.setReason(cursor.getString(cursor.getColumnIndex(REASON_NAME)));
                data.setType(cursor.getString(cursor.getColumnIndex(REASON_TYPE)));
                data.setArabicReason(cursor.getString(cursor.getColumnIndex(REASON_NAME_ARABIC)));
                List.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return List;
    }


    public static  ArrayList<SpinnerDataModel> getAllReasonMerch(String type) {

        ArrayList<SpinnerDataModel> List = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_REASON + " WHERE " + REASON_TYPE + "= ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{type});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(cursor.getString(cursor.getColumnIndex(REASON_ID)));
                data.setName(cursor.getString(cursor.getColumnIndex(REASON_NAME)));
                data.setArabic_name(cursor.getString(cursor.getColumnIndex(REASON_NAME_ARABIC)));
                List.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return List;
    }


        public static  String getSingleReasonName(String id) {

      String reason = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_REASON + " WHERE " + REASON_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
              reason = cursor.getString(cursor.getColumnIndex(REASON_NAME));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return reason;
    }
    public static  String getSingleArabicReasonName(String id) {

        String reason = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_REASON + " WHERE " + REASON_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                reason = cursor.getString(cursor.getColumnIndex(REASON_NAME_ARABIC));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return reason;
    }


    public static  ArrayList<SpinnerDataModel> getAllReasonForLoadInBatch(String type) {

        ArrayList<SpinnerDataModel> List = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_REASON +" WHERE " + REASON_TYPE + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{type});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(cursor.getString(cursor.getColumnIndex(REASON_ID)));
                data.setName(cursor.getString(cursor.getColumnIndex(REASON_NAME)));
                List.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return List;
    }

}
