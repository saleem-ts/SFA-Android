package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.FGValueDataModel;
import com.product.sfa.utils.sqlite.model.LineItemDiscDataModel;

import java.util.ArrayList;


public class FGValueTableAdapter {

    private static final String TAG = "DBFGValueAdapters";

    //Table Name
    private static final String TABLE_LINE_ITEM_DISC = "tb_FGValue";



    //Columns
    private static final String ID = "id";
    private static final String PRM_ID = "prm_ID";
    private static final String CUS_ID = "cus_ID";
    private static final String SAL_ID = "sal_ID";
    private static final String TOTAL_VALUE = "total_value";
    private static final String REMAINING_VALUE = "remaining_value";


    //Create table query
    private static final String CREATE_LINE_ITEM_DISC_TABLE = "CREATE TABLE " + TABLE_LINE_ITEM_DISC
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + PRM_ID + " TEXT,"
            + CUS_ID + " TEXT,"
            + SAL_ID + " TEXT,"
            + TOTAL_VALUE + " TEXT,"
            + REMAINING_VALUE + " TEXT"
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
        db.execSQL(CREATE_LINE_ITEM_DISC_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_LINE_ITEM_DISC);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_LINE_ITEM_DISC + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_LINE_ITEM_DISC);
    }
    public static void deletePromoRangeData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_LINE_ITEM_DISC,null,null);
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
        db.delete(TABLE_LINE_ITEM_DISC, PRM_ID + " = " + prmID, null);
        db.close();
    }

    public static int insertLineItemDisc(ArrayList<FGValueDataModel> model) {
        final SQLiteDatabase db = open();
        int insertNo = 0;
        db.beginTransaction();
        try {

            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(PRM_ID, model.get(i).getPrm_ID());
                values.put(CUS_ID, model.get(i).getCus_ID());
                values.put(SAL_ID, Integer.parseInt(model.get(i).getSal_ID()));

                values.put(TOTAL_VALUE, model.get(i).getTotal_value());
                values.put(REMAINING_VALUE, model.get(i).getRemaining_value());

                insertNo=(int)db.insert(TABLE_LINE_ITEM_DISC, null, values);

            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllReturnItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }
    public static int insertLineItemDisc(SQLiteDatabase db, ArrayList<FGValueDataModel> model) {

        int insertNo = 0;



            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(PRM_ID, model.get(i).getPrm_ID());
                values.put(CUS_ID, model.get(i).getCus_ID());
                values.put(SAL_ID, Integer.parseInt(model.get(i).getSal_ID()));

                values.put(TOTAL_VALUE, model.get(i).getTotal_value());
                values.put(REMAINING_VALUE, model.get(i).getRemaining_value());

                insertNo=(int)db.insert(TABLE_LINE_ITEM_DISC, null, values);

            }


        // db.close();
        return insertNo;
    }


public static int insertLineItemDiscDb(SQLiteDatabase dbOuter, ArrayList<FGValueDataModel> model) {
        final SQLiteDatabase db = dbOuter;
        int insertNo = 0;

            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(PRM_ID, model.get(i).getPrm_ID());
                values.put(CUS_ID, model.get(i).getCus_ID());
                values.put(SAL_ID, Integer.parseInt(model.get(i).getSal_ID()));

                values.put(TOTAL_VALUE, model.get(i).getTotal_value());
                values.put(REMAINING_VALUE, model.get(i).getRemaining_value());

                insertNo=(int)db.insert(TABLE_LINE_ITEM_DISC, null, values);

            }
        
        return insertNo;
    }



    public static ArrayList<FGValueDataModel> getAllAssignDetails() {

        ArrayList<FGValueDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_LINE_ITEM_DISC + "";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                FGValueDataModel data = new FGValueDataModel();
                data.setPrm_ID(cursor.getString(cursor.getColumnIndex(PRM_ID)));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setSal_ID(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setTotal_value(cursor.getString(cursor.getColumnIndex(TOTAL_VALUE)));
                data.setRemaining_value(cursor.getString(cursor.getColumnIndex(REMAINING_VALUE)));

                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<FGValueDataModel> getAllAssignDetailsByid(String id) {

        ArrayList<FGValueDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_LINE_ITEM_DISC + " where SAL_ID='"+id+"'";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                FGValueDataModel data = new FGValueDataModel();
                data.setPrm_ID(cursor.getString(cursor.getColumnIndex(PRM_ID)));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setSal_ID(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setTotal_value(cursor.getString(cursor.getColumnIndex(TOTAL_VALUE)));
                data.setRemaining_value(cursor.getString(cursor.getColumnIndex(REMAINING_VALUE)));

                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


}
