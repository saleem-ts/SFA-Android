package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.QualificationQtyDataModel;

import java.util.ArrayList;


public class SlabRangeTableAdapter {

    private static final String TAG = "DBSlabRangeTableAdapters";

    //Table Name
    private static final String TABLE_TEMP_ASSIGNMENT = "tb_temp_SlabRange";

    //Columns
    private static final String ID = "id";
    private static final String PRM_ID = "prm_ID";
    private static final String CLD_CLR_ID = "Cld_clr_id";
    private static final String MIN_RANGE = "min_range";
    private static final String MAX_RANGE = "max_range";

    //Create table query
    private static final String CREATE_PROMO_DETAIL_QUALIFICATION_TABLE = "CREATE TABLE " + TABLE_TEMP_ASSIGNMENT
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + PRM_ID + " TEXT,"
            + MIN_RANGE + " TEXT,"
            + MAX_RANGE + " TEXT"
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
        db.execSQL(CREATE_PROMO_DETAIL_QUALIFICATION_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TEMP_ASSIGNMENT);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_TEMP_ASSIGNMENT + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_TEMP_ASSIGNMENT);
    }
    public static void deletetempAssignmentData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_TEMP_ASSIGNMENT,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void deleteData(String prmID){

        final SQLiteDatabase db = open();
        db.delete(TABLE_TEMP_ASSIGNMENT, PRM_ID + " = " + prmID, null);
        db.close();
    }

    public static int insertAllQualificationItems(String prm_id,String min,String max) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            //for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(PRM_ID, prm_id);
                values.put(MIN_RANGE,min);
                values.put(MAX_RANGE, max);;
                insertNo=(int)db.insert(TABLE_TEMP_ASSIGNMENT, null, values);

            //}
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllQualificationItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }

    public static ArrayList<QualificationQtyDataModel> getAllQualDetails() {

        ArrayList<QualificationQtyDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_ASSIGNMENT + "";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                QualificationQtyDataModel data = new QualificationQtyDataModel();
                data.setPrm_ID(cursor.getString(cursor.getColumnIndex(PRM_ID)));
                data.setMin_range(cursor.getString(cursor.getColumnIndex(MIN_RANGE)));
                data.setMax_range(cursor.getString(cursor.getColumnIndex(MAX_RANGE)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<QualificationQtyDataModel> getAllQualDetails(SQLiteDatabase db) {

        ArrayList<QualificationQtyDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_ASSIGNMENT + "";
        // Open database for Read / Write

        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                QualificationQtyDataModel data = new QualificationQtyDataModel();
                data.setPrm_ID(cursor.getString(cursor.getColumnIndex(PRM_ID)));
                data.setMin_range(cursor.getString(cursor.getColumnIndex(MIN_RANGE)));
                data.setMax_range(cursor.getString(cursor.getColumnIndex(MAX_RANGE)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        // db.close();
        return model;
    }



    public static ArrayList<QualificationQtyDataModel> getQualificationDetails(String clrid) {

        ArrayList<QualificationQtyDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_ASSIGNMENT + " WHERE " + CLD_CLR_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{clrid});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                QualificationQtyDataModel data = new QualificationQtyDataModel();
                data.setPrm_ID(cursor.getString(cursor.getColumnIndex(PRM_ID)));
                data.setMin_range(cursor.getString(cursor.getColumnIndex(MIN_RANGE)));
                data.setMax_range(cursor.getString(cursor.getColumnIndex(MAX_RANGE)));

                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


}
