package com.product.sfa.lmd.Inventory.lmdloadout;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.inventory.loadout.batch.BatchArrayList;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;


public class TempSerialLoadOutTableAdapter {

    private static final String TAG = "DBTempSerialAdjustAdapters";

    //Table Name
    private static final String TABLE_TEMP_SERIAL_LOAD_OUT = "tb_Temp_Serial_LoadOut";

    //Columns
    private static final String ID = "id";
    private static final String ITEM_ID = "item_id";
    private static final String BATCH_NO = "batch_no";
    private static final String LIH_ID = "lih_id";
    private static final String DSP_SERIAL_ID = "dsp_serial_id";
    private static final String LI_QTY = "liqty";
    private static final String ADJ_QTY = "adjqty";
    private static final String CHECKED = "checked";
    private static final String SPEC = "spec";
    private static final String IS_CHECKED = "is_checked";
    private static final String VANSTK_QTY = "vanstk_qty";
    private static final String NEWLY_ADDED = "newly_added";
    private static final String BATCH_UOM = "batch_uom";
    private static final String TRANS_TYPE = "trans_type";
    //Create table query
    private static final String CREATE_TEMP_LOADIN_DETAILS_TABLE = "CREATE TABLE " + TABLE_TEMP_SERIAL_LOAD_OUT
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITEM_ID + " TEXT,"
            + BATCH_NO + " TEXT,"
            + LIH_ID + " TEXT,"
            + DSP_SERIAL_ID + " TEXT,"
            + LI_QTY + " TEXT,"
            + ADJ_QTY + " TEXT,"
            + CHECKED + " TEXT,"
            + SPEC + " TEXT,"
            + IS_CHECKED + " TEXT,"
            + VANSTK_QTY + " TEXT,"
            + NEWLY_ADDED + " TEXT,"
            +  BATCH_UOM+ " TEXT,"
            +  TRANS_TYPE+ " TEXT"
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
        db.execSQL(CREATE_TEMP_LOADIN_DETAILS_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TEMP_SERIAL_LOAD_OUT);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_TEMP_SERIAL_LOAD_OUT + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_TEMP_SERIAL_LOAD_OUT);
    }
    public static  void deleteDetail(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_TEMP_SERIAL_LOAD_OUT,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static int insertAllBatchDataUpdatedND(ArrayList<BatchArrayList> model, String isChecked,String transType) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();

                db.execSQL("delete from " + TABLE_TEMP_SERIAL_LOAD_OUT + " where batch_no = '" + model.get(i).getBatch_Code() + "'");
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(BATCH_UOM, model.get(i).getBatch_Uom());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(IS_CHECKED, isChecked);
                values.put(LI_QTY, model.get(i).getLiQty());
                values.put(ADJ_QTY, model.get(i).getAdjQty());
                values.put(TRANS_TYPE, transType);
                insertNo = (int) db.insert(TABLE_TEMP_SERIAL_LOAD_OUT, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }
    public static int insertAllBatchDataUpdatedND(ArrayList<BatchArrayList> model, String isChecked) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();

                db.execSQL("delete from " + TABLE_TEMP_SERIAL_LOAD_OUT + " where batch_no = '" + model.get(i).getBatch_Code() + "'");
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(BATCH_UOM, model.get(i).getBatch_Uom());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(IS_CHECKED, isChecked);
                values.put(LI_QTY, model.get(i).getLiQty());
                values.put(ADJ_QTY, model.get(i).getAdjQty());
                insertNo = (int) db.insert(TABLE_TEMP_SERIAL_LOAD_OUT, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }
    public static int insertAllBatchDataDelivery(String itemid,String batchno,String serialid,String liqty,String adjqty,String ischecked,String lih_id) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            ContentValues values = new ContentValues();

            db.execSQL("delete from "+ TABLE_TEMP_SERIAL_LOAD_OUT +" where batch_no = '" + batchno + "' and dsp_serial_id = '" + serialid + "' ");
            values.put(ITEM_ID,itemid);
            values.put(BATCH_NO, batchno);
            values.put(DSP_SERIAL_ID, serialid);
            values.put(LI_QTY,liqty);
            values.put(ADJ_QTY,adjqty);
            values.put(IS_CHECKED,ischecked);
            values.put(LIH_ID,lih_id);
            insertNo = (int) db.insert(TABLE_TEMP_SERIAL_LOAD_OUT, null, values);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }

    public static int insertAllBatchDataDelivery(String itemid,String batchno,String serialid,String liqty,String adjqty,String ischecked,String lih_id,String transType) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            ContentValues values = new ContentValues();

            db.execSQL("delete from "+ TABLE_TEMP_SERIAL_LOAD_OUT +" where batch_no = '" + batchno + "' and dsp_serial_id = '" + serialid + "' and trans_type = '" + transType + "' ");
            values.put(ITEM_ID,itemid);
            values.put(BATCH_NO, batchno);
            values.put(DSP_SERIAL_ID, serialid);
            values.put(LI_QTY,liqty);
            values.put(ADJ_QTY,adjqty);
            values.put(IS_CHECKED,ischecked);
            values.put(LIH_ID,lih_id);
            values.put(TRANS_TYPE,transType);
            insertNo = (int) db.insert(TABLE_TEMP_SERIAL_LOAD_OUT, null, values);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }
    public static void deleteDetaildata(String itemid,String batchno,String serialid) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            ContentValues values = new ContentValues();

            db.execSQL("delete from "+ TABLE_TEMP_SERIAL_LOAD_OUT +" where batch_no = '" + batchno + "' and dsp_serial_id = '" + serialid + "' ");

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    @SuppressLint("Range")
    public static int getCount(String itemId) {
        int isdataexist = 0;

        // Select All Query
        String selectQuery = "SELECT count(*) as 'count1' FROM " + TABLE_TEMP_SERIAL_LOAD_OUT +" WHERE " +  ITEM_ID + "= ? ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null && cursor.moveToFirst()) {
            isdataexist = cursor.getInt(cursor.getColumnIndex("count1"));
            cursor.close();
        }

        db.close();
        return isdataexist;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchData(String itemId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_SERIAL_LOAD_OUT +" WHERE " +  ITEM_ID + "= ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static ArrayList<BatchArrayList>getAllBatchData(String itemId,String transType) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_SERIAL_LOAD_OUT +" WHERE " +  ITEM_ID + "= ? AND TRANS_TYPE = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,transType});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setTransType(cursor.getString(cursor.getColumnIndex(TRANS_TYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static int getCountNew(String itemId) {
        int isdataexist = 0;

        // Select All Query
        String selectQuery = "SELECT count(*) as 'count1' FROM " + TABLE_TEMP_SERIAL_LOAD_OUT +" WHERE IS_CHECKED='N' and " +  ITEM_ID + "= ? ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null && cursor.moveToFirst()) {
            isdataexist = cursor.getInt(cursor.getColumnIndex("count1"));
            cursor.close();
        }

        db.close();
        return isdataexist;
    }
    public static int getCountNew(String itemId,String TransType) {
        int isdataexist = 0;

        // Select All Query
        String selectQuery = "SELECT count(*) as 'count1' FROM " + TABLE_TEMP_SERIAL_LOAD_OUT +" WHERE IS_CHECKED='N' and " +  ITEM_ID + "= ? and " + TRANS_TYPE + " = ? ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,TransType});

        if (cursor != null && cursor.moveToFirst()) {
            isdataexist = cursor.getInt(cursor.getColumnIndex("count1"));
            cursor.close();
        }

        db.close();
        return isdataexist;
    }




}
