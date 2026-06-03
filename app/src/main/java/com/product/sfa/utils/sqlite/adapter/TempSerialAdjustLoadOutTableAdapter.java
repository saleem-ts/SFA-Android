package com.product.sfa.utils.sqlite.adapter;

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

public class TempSerialAdjustLoadOutTableAdapter {

    private static final String TAG = "DBTempSerialAdjustLoadoutAdapters";

    //Table Name
    private static final String TABLE_TEMP_LOADOUT_SERIAL_IN_DETAILS = "tb_Temp_Serial_Adjust_loadout";

    //Columns
    private static final String ID = "id";
    private static final String ITEM_ID = "item_id";
    private static final String BATCH_NO = "batch_no";
    private static final String LIH_ID = "lih_id";
    private static final String DSP_SERIAL_ID = "dsp_serial_id";
    private static final String LI_QTY = "liqty";
    private static final String CHECKED = "checked";
    private static final String SPEC = "spec";
    private static final String IS_CHECKED = "is_checked";
    //Create table query
    private static final String CREATE_TEMP_LOADIN_DETAILS_TABLE = "CREATE TABLE " + TABLE_TEMP_LOADOUT_SERIAL_IN_DETAILS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITEM_ID + " TEXT,"
            + BATCH_NO + " TEXT,"
            + LIH_ID + " TEXT,"
            + DSP_SERIAL_ID + " TEXT,"
            + LI_QTY + " TEXT,"
            + CHECKED + " TEXT,"
            + SPEC + " TEXT,"
            + IS_CHECKED + " TEXT"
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
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TEMP_LOADOUT_SERIAL_IN_DETAILS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_TEMP_LOADOUT_SERIAL_IN_DETAILS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_TEMP_LOADOUT_SERIAL_IN_DETAILS);
    }
    public static  void deleteDetail(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            int index= db.delete(TABLE_TEMP_LOADOUT_SERIAL_IN_DETAILS,null,null);
            Log.d("indexxxxx", String.valueOf(index));
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static int insertAllBatchDataUpdatedLoadout(ArrayList<BatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();

                db.execSQL("delete from " + TABLE_TEMP_LOADOUT_SERIAL_IN_DETAILS + " where batch_no = '" + model.get(i).getBatch_Code() + "'");



                //db.execSQL("delete from "+ TABLE_TEMP_LOADOUT_SERIAL_IN_DETAILS +" where dsp_serial_id = " + model.get(i).getDspSerialId());
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(CHECKED, model.get(i).getChecked());
                values.put(SPEC, model.get(i).getSpec());

                insertNo = (int) db.insert(TABLE_TEMP_LOADOUT_SERIAL_IN_DETAILS, null, values);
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

    public static int insertAllBatchDataUpdatedLoadoutAll(ArrayList<BatchArrayList> model,String Checked) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();

                db.execSQL("delete from " + TABLE_TEMP_LOADOUT_SERIAL_IN_DETAILS + " where batch_no = '" + model.get(i).getBatch_Code() + "'");



                //db.execSQL("delete from "+ TABLE_TEMP_LOADOUT_SERIAL_IN_DETAILS +" where dsp_serial_id = " + model.get(i).getDspSerialId());
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(CHECKED, Checked);
                values.put(SPEC, model.get(i).getSpec());

                insertNo = (int) db.insert(TABLE_TEMP_LOADOUT_SERIAL_IN_DETAILS, null, values);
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



    public static  void deleteTempTable(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_TEMP_LOADOUT_SERIAL_IN_DETAILS,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    @SuppressLint("Range")
    public static int getCount(String itemId) {
        int isdataexist = 0;

        // Select All Query
        String selectQuery = "SELECT count(*) as 'count1' FROM " + TABLE_TEMP_LOADOUT_SERIAL_IN_DETAILS +" WHERE " +  ITEM_ID + "= ? ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null && cursor.moveToFirst()) {
            isdataexist = cursor.getInt(cursor.getColumnIndex("count1"));
            cursor.close();
        }

        db.close();
        return isdataexist;
    }
    public static int insertAllBatchDataSales(String itemid,String batchno,String serialid,String liqty,String checked) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
            //db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where dsp_id = "  + model.get(i).getDspId());
            //db.execSQL("delete from "+ TABLE_TEMP_LOADOUT_SERIAL_IN_DETAILS +" where batch_no = '" + batchno + "' and dsp_serial_id = '" + serialid + "' ");
            db.execSQL("delete from "+ TABLE_TEMP_LOADOUT_SERIAL_IN_DETAILS +" where batch_no = '" + batchno + "'  ");

            values.put(ITEM_ID,itemid);
            values.put(BATCH_NO, batchno);
            values.put(DSP_SERIAL_ID, serialid);
            values.put(LI_QTY, liqty);
            values.put(CHECKED, checked);
            insertNo = (int) db.insert(TABLE_TEMP_LOADOUT_SERIAL_IN_DETAILS, null, values);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }
    public static int insertAllBatchDataSalesBad(String itemid,String batchno,String serialid,String liqty,String checked) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
            //db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where dsp_id = "  + model.get(i).getDspId());
            db.execSQL("delete from "+ TABLE_TEMP_LOADOUT_SERIAL_IN_DETAILS +" where batch_no = '" + batchno +  "' ");
            values.put(ITEM_ID,itemid);
            values.put(BATCH_NO, batchno);
            values.put(DSP_SERIAL_ID, serialid);
            values.put(LI_QTY, liqty);
            values.put(CHECKED, checked);
            insertNo = (int) db.insert(TABLE_TEMP_LOADOUT_SERIAL_IN_DETAILS, null, values);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }
    @SuppressLint("Range")
    public static ArrayList<com.product.sfa.inventory.loadout.batch.BatchArrayList> getAllBatchDataArr(String itemId) {

        ArrayList<com.product.sfa.inventory.loadout.batch.BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_LOADOUT_SERIAL_IN_DETAILS +" WHERE " +  ITEM_ID + "= ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                com.product.sfa.inventory.loadout.batch.BatchArrayList data = new com.product.sfa.inventory.loadout.batch.BatchArrayList();
                data.setItemId((itemId));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(CHECKED)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static void deleteDetaildataserial(String itemid, String batchno, String serialid) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            // Use parameterized queries to prevent SQL injection
            String sql = "DELETE FROM " + TABLE_TEMP_LOADOUT_SERIAL_IN_DETAILS + " WHERE batch_no = ?";
            db.execSQL(sql, new Object[]{batchno});

            db.setTransactionSuccessful();
        } catch (Exception e) {
//            Log.e(TAG, "deleteDetaildataserial exception: " + e.getMessage(), e);
        } finally {
            db.endTransaction();
            db.close();
        }


    }
    public static int getCountNewChecked(String itemId) {
        int isdataexist = 0;

        // Select All Query
        String selectQuery = "SELECT count(*) as 'count1' FROM " + TABLE_TEMP_LOADOUT_SERIAL_IN_DETAILS +" WHERE CHECKED='Y' and " +  ITEM_ID + "= ? ";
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
    public static int getCountNew(String itemId) {
        int isdataexist = 0;

        // Select All Query
        String selectQuery = "SELECT count(*) as 'count1' FROM " + TABLE_TEMP_LOADOUT_SERIAL_IN_DETAILS +" WHERE CHECKED='N' and " +  ITEM_ID + "= ? ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null && cursor.moveToFirst()) {
            isdataexist = cursor.getInt(cursor.getColumnIndex("count1"));
            cursor.close();
        }

        db.close();
        return isdataexist;
    }

}
