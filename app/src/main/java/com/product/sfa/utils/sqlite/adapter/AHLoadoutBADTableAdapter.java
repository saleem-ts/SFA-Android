package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.inventory.loadout.batch.BatchArrayList;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class AHLoadoutBADTableAdapter {
    private static final String TAG = "DBAHLoadoutBadBatchDetailsTableAdapters";

    //Table Name
    private static final String TABLE_AH_LOAD_OUT_BAD_BATCH_DETAILS = "tb_AH_Loadout_Bad_Batch_Details";
    //Columns

    private static final String ID = "id";
    private static final String LBB_ID = "lbb_ID";
    private static final String LGB_CODE = "lbb_Code";
    private static final String LBB_LOH_ID = "lbb_loh_ID";
    private static final String LBB_LOD_ID = "lbb_lod_ID";
    private static final String LLB_QTY = "llb_Qty";
    private static final String LBB_PRD_ID = "lbb_prd_ID";
    private static final String BATCHDATE = "BatchDate";


    //Create table query
    private static final String CREATE_BOOK_DETAILS_TABLE = "CREATE TABLE " + TABLE_AH_LOAD_OUT_BAD_BATCH_DETAILS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + LBB_ID + " TEXT,"
            + LGB_CODE + " TEXT,"
            + LBB_LOH_ID + " TEXT,"
            + LBB_LOD_ID + " TEXT,"
            + LLB_QTY + " TEXT,"
            + LBB_PRD_ID + " TEXT,"
            + BATCHDATE + " TEXT"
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
        db.execSQL(CREATE_BOOK_DETAILS_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_AH_LOAD_OUT_BAD_BATCH_DETAILS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_AH_LOAD_OUT_BAD_BATCH_DETAILS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_AH_LOAD_OUT_BAD_BATCH_DETAILS);
    }
    public static void deleteStockItemsData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_AH_LOAD_OUT_BAD_BATCH_DETAILS,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static int insertAllBatchData(ArrayList<BatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_AH_LOAD_OUT_GD_BATCH_DETAILS +" where dsp_serial_id = " + model.get(i).getDspSerialId() + " and lih_id = "+model.get(i).getLih_id());
//                db.execSQL("delete from "+ TABLE_AH_LOAD_OUT_GD_BATCH_DETAILS +" where   lgb_prd_ID = " + model.get(i).getLgb_prd_ID()+ " and lgb_Code = "+model.get(i).getLgb_Code());
                values.put(LBB_ID, model.get(i).getLgb_ID());
                values.put(LGB_CODE, model.get(i).getLgb_Code());
                values.put(LBB_LOH_ID, model.get(i).getLgb_loh_ID());
                values.put(LBB_LOD_ID, model.get(i).getLgb_lod_ID());
                values.put(LBB_PRD_ID, model.get(i).getLgb_prd_ID());
                values.put(BATCHDATE, model.get(i).getBatchDate());
                values.put(LLB_QTY, model.get(i).getLgb_Qty());
                insertNo = (int) db.insert(TABLE_AH_LOAD_OUT_BAD_BATCH_DETAILS, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadoutbatchDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }
    public static  void deleteTempTable(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_AH_LOAD_OUT_BAD_BATCH_DETAILS,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static ArrayList<BatchArrayList> getAllBatchDetailsDataByID(String itemid,String lodid) {
        ArrayList<BatchArrayList> model = new ArrayList<>();

        String query = "SELECT * FROM " + TABLE_AH_LOAD_OUT_BAD_BATCH_DETAILS +
                " WHERE " + LBB_PRD_ID + " = ? AND " + LBB_LOD_ID + "= ? ";
//        String selectQuery = "SELECT * FROM " + TABLE_AH_LOAD_OUT_GD_BATCH_DETAILS + " Where  lgb_prd_ID="+crhID+ " and lgb_loh_ID="+crhID+ " ";

        final SQLiteDatabase db = open();

        Cursor cursor = db.rawQuery(query, new String[]{itemid,lodid});
//        Cursor cursor = db.rawQuery(selectQuery, null);


        if (cursor != null ){
            cursor.moveToFirst();
            while(!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();

                data.setLgb_Code(cursor.getString(cursor.getColumnIndex(LGB_CODE)));
                data.setLgb_Qty(cursor.getString(cursor.getColumnIndex(LLB_QTY)));
                data.setBatchDate(cursor.getString(cursor.getColumnIndex(BATCHDATE)));


                model.add(data);
                cursor.moveToNext();
            }

            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayList> getAllSerialDetailsDataByID(String itemid,String lodid,int count) {
        ArrayList<BatchArrayList> model = new ArrayList<>();

        String query = "SELECT * FROM " + TABLE_AH_LOAD_OUT_BAD_BATCH_DETAILS +
                " WHERE " + LBB_PRD_ID + " = ? AND " + LBB_LOD_ID + "= ? LIMIT 200 OFFSET ("+count+" - 1) * 200 ";
//        String selectQuery = "SELECT * FROM " + TABLE_AH_LOAD_OUT_GD_BATCH_DETAILS + " Where  lgb_prd_ID="+crhID+ " and lgb_loh_ID="+crhID+ " ";

        final SQLiteDatabase db = open();

        Cursor cursor = db.rawQuery(query, new String[]{itemid,lodid});
//        Cursor cursor = db.rawQuery(selectQuery, null);


        if (cursor != null ){
            cursor.moveToFirst();
            while(!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();

                data.setLgb_Code(cursor.getString(cursor.getColumnIndex(LGB_CODE)));
                data.setLgb_Qty(cursor.getString(cursor.getColumnIndex(LLB_QTY)));
                data.setBatchDate(cursor.getString(cursor.getColumnIndex(BATCHDATE)));


                model.add(data);
                cursor.moveToNext();
            }

            cursor.close();
        }
        db.close();
        return model;
    }


}
