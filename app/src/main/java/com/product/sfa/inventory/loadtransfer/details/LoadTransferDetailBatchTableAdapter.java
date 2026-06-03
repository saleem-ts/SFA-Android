package com.product.sfa.inventory.loadtransfer.details;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.inventory.loadtransfer.batch.LoadTransferBatchDataModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class LoadTransferDetailBatchTableAdapter {
    private static final String TAG = "DBLoadHeaderAdapters";

    // Table Name
    private static final String TABLE_LOAD_TRANSFER_BATCH_DETAIL = "tb_LoadTransfer_batch_detail";

    // Columns
    private static final String ID = "id";
    private static final String ITEM_ID = "item_id";
    private static final String BATCH_DATE = "batch_date";
    private static final String HEADER_ID = "header_id";
    private static final String BATCH_NO = "batch_no";
    private static final String BATCH_UOM = "batch_uom";
    private static final String BATCH_QTY = "batch_qty";
    private static final String SYS_QTY = "sys_qty";
    private static final String VAN_STK_QTY = "van_stk_qty";
    private static final String ADJ_QTY = "adj_qty";
    private static final String LI_QTY = "li_qty";
    private static final String IS_CHECKED = "is_checked";
    private static final String DSP_DETAIL_ID = "dsp_detail_id";
    private static final String DSP_SERIAL_ID = "dsp_serial_id";
    private static final String LINE_NUMBER = "line_number";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";

    // Create table query
    private static final String CREATE_LOAD_HEADER_TABLE = "CREATE TABLE " + TABLE_LOAD_TRANSFER_BATCH_DETAIL
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITEM_ID + " TEXT,"
            + BATCH_DATE + " TEXT,"
            + HEADER_ID + " TEXT,"
            + BATCH_NO + " TEXT,"
            + BATCH_UOM + " TEXT,"
            + BATCH_QTY + " TEXT,"
            + SYS_QTY + " TEXT,"
            + VAN_STK_QTY + " TEXT,"
            + ADJ_QTY + " TEXT,"
            + LI_QTY + " TEXT,"
            + IS_CHECKED + " TEXT,"
            + DSP_DETAIL_ID + " TEXT,"
            + DSP_SERIAL_ID + " TEXT,"
            + LINE_NUMBER + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT"
            + ")";

    private static DatabaseHelper dbHelper = null;

    public static void init(Context context) {
        if (dbHelper == null) {
            dbHelper = DatabaseHelper.getInstance(context);
        }
    }

    private static synchronized SQLiteDatabase open() throws SQLException {
        if (dbHelper == null) {
            throw new IllegalStateException("DatabaseHelper is not initialized. Call init(context) first.");
        }
        return dbHelper.getWritableDatabase();
    }

    public static void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_LOAD_HEADER_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_LOAD_TRANSFER_BATCH_DETAIL);
        onCreate(db);
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_LOAD_TRANSFER_BATCH_DETAIL);
    }

public static int insertAllDetailsData(ArrayList<LoadTransferBatchDataModel> model,int pkey) {
    int insertNo = 0;
    final SQLiteDatabase db = open();
    db.beginTransaction();
    try {
        // Simple check for duplicate item_id
//        db.execSQL("delete from "+ TABLE_LOAD_TRANSFER_BATCH_DETAIL);
        db.execSQL("delete from "+ TABLE_LOAD_TRANSFER_BATCH_DETAIL +" where HEADER_ID = " + pkey);


        for (int i = 0; i < model.size(); i++) {

            ContentValues values = new ContentValues();
            values.put(ITEM_ID, model.get(i).getItem_id());
            values.put(BATCH_NO, model.get(i).getBatch_no());
            values.put(BATCH_DATE, model.get(i).getBatch_date());
            values.put(BATCH_UOM, model.get(i).getBatch_uom());
            values.put(BATCH_QTY, model.get(i).getBatchqty());
            values.put(ADJ_QTY, model.get(i).getAdj_qty());
            values.put(VAN_STK_QTY, model.get(i).getVan_stk_qty());
            values.put(IS_CHECKED, model.get(i).getChecked());
            values.put(HEADER_ID, pkey);
//            values.put(LI_QTY, model.get(i).getBatchQty());
//            values.put(DSP_DETAIL_ID, model.get(i).getDspDetailId());
//            values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            insertNo = (int) db.insert(TABLE_LOAD_TRANSFER_BATCH_DETAIL, null, values);
        }
            db.setTransactionSuccessful();


    } catch (Exception e) {
        Log.e("DBLoadHeaderAdapters", "insertAllLoadDetailsItems exception: " + e.getMessage());
    } finally {
        db.endTransaction();
        db.close();
    }
    return insertNo;
}

    public static int insertAllDetailsData(SQLiteDatabase db,ArrayList<LoadTransferBatchDataModel> model,int pkey) {
        int insertNo = 0;
//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//        try {
            // Simple check for duplicate item_id
//        db.execSQL("delete from "+ TABLE_LOAD_TRANSFER_BATCH_DETAIL);
            db.execSQL("delete from "+ TABLE_LOAD_TRANSFER_BATCH_DETAIL +" where HEADER_ID = " + pkey);


            for (int i = 0; i < model.size(); i++) {

                ContentValues values = new ContentValues();
                values.put(ITEM_ID, model.get(i).getItem_id());
                values.put(BATCH_NO, model.get(i).getBatch_no());
                values.put(BATCH_DATE, model.get(i).getBatch_date());
                values.put(BATCH_UOM, model.get(i).getBatch_uom());
                values.put(BATCH_QTY, model.get(i).getBatchqty());
                values.put(ADJ_QTY, model.get(i).getAdj_qty());
                values.put(VAN_STK_QTY, model.get(i).getVan_stk_qty());
                values.put(IS_CHECKED, model.get(i).getChecked());
                values.put(HEADER_ID, pkey);
//            values.put(LI_QTY, model.get(i).getBatchQty());
//            values.put(DSP_DETAIL_ID, model.get(i).getDspDetailId());
//            values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                insertNo = (int) db.insert(TABLE_LOAD_TRANSFER_BATCH_DETAIL, null, values);
            }
//            db.setTransactionSuccessful();
//
//
//        } catch (Exception e) {
//            Log.e("DBLoadHeaderAdapters", "insertAllLoadDetailsItems exception: " + e.getMessage());
//        } finally {
//            db.endTransaction();
//            db.close();
//        }
        return insertNo;
    }



    public static void deleteTempTable() {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_LOAD_TRANSFER_BATCH_DETAIL, null, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "deleteTempTable exception : " + e.getMessage());
        } finally {
            db.endTransaction();
            db.close();
        }
    }

//    public static void updateTotalQty(String batchCode, String dspId, String adjQty, String liQty, String batchId) {
//        final SQLiteDatabase db = open();
//        ContentValues values = new ContentValues();
//        values.put(ADJ_QTY, adjQty);
//        values.put(LI_QTY, liQty);
//        db.update(TABLE_LOAD_TRANSFER_BATCH, values, BATCH_NO + " = ? and " + DSP_SERIAL_ID + " = ? and " + LIH_ID + " = ?", new String[]{batchCode, dspId, batchId});
//        db.close();
//    }

    @SuppressLint("Range")
    public static ArrayList<LoadTransferBatchDataModel> getAllBatchDataLoad(String itemId, String HeaderId) {
        ArrayList<LoadTransferBatchDataModel> model = new ArrayList<>();
//        String selectQuery = "SELECT * FROM " + TABLE_LOAD_TRANSFER_BATCH_DETAIL + " WHERE " + ITEM_ID + " = ?" + HEADER_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_TRANSFER_BATCH_DETAIL +" WHERE " +  HEADER_ID + "= ? and " + ITEM_ID + " = ? ";
        final SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery(selectQuery, new String[]{HeaderId,itemId});
            Loggable.d(TAG, "Query executed: " + selectQuery);

            if (cursor != null && cursor.moveToFirst()) {
                do {
                    LoadTransferBatchDataModel data = new LoadTransferBatchDataModel();
                    data.setBatch_no(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                    data.setItem_id(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                    data.setAdj_qty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
//                    data.setSys_qty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
//                    data.setLi_qty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                    data.setVan_stk_qty(cursor.getString(cursor.getColumnIndex(VAN_STK_QTY)));
                    data.setBatch_date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                    data.setBatch_uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                    data.setBatchqty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                    data.setDsp_detail_id(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                    data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                    // Add more fields as needed

                    model.add(data);
                } while (cursor.moveToNext());
            } else {
                Loggable.d(TAG, "No data found for itemId: " + itemId);
            }
        } catch (Exception e) {
            Loggable.d(TAG, "getAllBatchDataLoad exception : " + e.getMessage());
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }

        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<LoadTransferBatchDataModel> getAllSerialDataLoad(String itemId, String HeaderId) {
        ArrayList<LoadTransferBatchDataModel> model = new ArrayList<>();
//        String selectQuery = "SELECT * FROM " + TABLE_LOAD_TRANSFER_BATCH_DETAIL + " WHERE " + ITEM_ID + " = ?" + HEADER_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_TRANSFER_BATCH_DETAIL +" WHERE " +  HEADER_ID + "= ? and " + ITEM_ID + " = ? and " + IS_CHECKED + " = 'Y' ";
        final SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery(selectQuery, new String[]{HeaderId,itemId});
            Loggable.d(TAG, "Query executed: " + selectQuery);

            if (cursor != null && cursor.moveToFirst()) {
                do {
                    LoadTransferBatchDataModel data = new LoadTransferBatchDataModel();
                    data.setBatch_no(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                    data.setItem_id(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                    data.setAdj_qty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
//                    data.setSys_qty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
//                    data.setLi_qty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                    data.setVan_stk_qty(cursor.getString(cursor.getColumnIndex(VAN_STK_QTY)));
                    data.setBatch_date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                    data.setBatch_uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                    data.setBatchqty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                    data.setDsp_detail_id(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                    data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                    // Add more fields as needed

                    model.add(data);
                } while (cursor.moveToNext());
            } else {
                Loggable.d(TAG, "No data found for itemId: " + itemId);
            }
        } catch (Exception e) {
            Loggable.d(TAG, "getAllBatchDataLoad exception : " + e.getMessage());
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }

        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<LoadTransferBatchDataModel> getAllSerialDataLoadPagination(String itemId, String HeaderId,int count) {
        ArrayList<LoadTransferBatchDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_TRANSFER_BATCH_DETAIL + " WHERE " +  HEADER_ID + "= ? and " + ITEM_ID + " = ? AND " + IS_CHECKED + " = 'Y' LIMIT 200 OFFSET ("+count+" - 1) * 200 ";
//        String selectQuery = "SELECT * FROM " + TABLE_LOAD_TRANSFER_BATCH_DETAIL + " WHERE " + ITEM_ID + " = ?" + HEADER_ID + " = ?";
//        String selectQuery = "SELECT * FROM " + TABLE_LOAD_TRANSFER_BATCH_DETAIL +" WHERE " +  HEADER_ID + "= ? and " + ITEM_ID + " = ? and " + IS_CHECKED + " = 'Y' ";
        final SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery(selectQuery, new String[]{HeaderId,itemId});
            Loggable.d(TAG, "Query executed: " + selectQuery);

            if (cursor != null && cursor.moveToFirst()) {
                do {
                    LoadTransferBatchDataModel data = new LoadTransferBatchDataModel();
                    data.setBatch_no(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                    data.setItem_id(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                    data.setAdj_qty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
//                    data.setSys_qty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
//                    data.setLi_qty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                    data.setVan_stk_qty(cursor.getString(cursor.getColumnIndex(VAN_STK_QTY)));
                    data.setBatch_date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                    data.setBatch_uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                    data.setBatchqty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                    data.setDsp_detail_id(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                    data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                    // Add more fields as needed

                    model.add(data);
                } while (cursor.moveToNext());
            } else {
                Loggable.d(TAG, "No data found for itemId: " + itemId);
            }
        } catch (Exception e) {
            Loggable.d(TAG, "getAllBatchDataLoad exception : " + e.getMessage());
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }

        return model;
    }

//    public static void update_Total_qty(String batchCode,String AdjQty,String SysQty,String itemId) {
//        int status = -1;
//        final SQLiteDatabase db = open();
//        ContentValues values = new ContentValues();
//        values.put(ADJ_QTY, AdjQty );
//        values.put(SYS_QTY, SysQty );
//        // updating row
//
//        db.update(TABLE_LOAD_TRANSFER_BATCH, values, BATCH_NO + " = ? "   , new String[]{batchCode,itemId});
//        db.close();
//        //return status;
//    }
//
public static void update_Total_qty(String batchCode, String itemId, String AdjQty, String SysQty) {
    SQLiteDatabase db = open();
    ContentValues values = new ContentValues();
    values.put(ADJ_QTY, AdjQty);
    values.put(SYS_QTY, SysQty);
    values.put(LI_QTY, SysQty);
    values.put(ITEM_ID, itemId);
//    values.put(BATCH_QTY, SysQty);

    db.update(TABLE_LOAD_TRANSFER_BATCH_DETAIL, values, BATCH_NO + " = ? and " + ITEM_ID  + " = ? " , new String[]{batchCode,itemId});

    db.close();



}

    @SuppressLint("Range")
    public static ArrayList<LoadTransferBatchDataModel>getAllBatchDataForUpload() {

        ArrayList<LoadTransferBatchDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_TRANSFER_BATCH_DETAIL ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                LoadTransferBatchDataModel data = new LoadTransferBatchDataModel();
                data.setBatch_no(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSys_qty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdj_qty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLi_qty(cursor.getString(cursor.getColumnIndex(LI_QTY)));

                data.setItem_id(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static void update_Batch_qty(String itemid, String SysQty) {
        SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
//        values.put(ADJ_QTY, AdjQty);
//        values.put(SYS_QTY, SysQty);
//        values.put(LI_QTY, SysQty);
        values.put(BATCH_QTY, SysQty);

        String whereClause =  ITEM_ID + " = ?";
        String[] whereArgs = { itemid };

        try {
            int rowsAffected = db.update(TABLE_LOAD_TRANSFER_BATCH_DETAIL, values, whereClause, whereArgs);
//            if (rowsAffected > 0) {
//                Log.d("DBUpdate", "Successfully updated batch: " , "item: " + itemid);
//            } else {
//                Log.d("DBUpdate", "No rows affected for batch: " + batchCode + ", item: " + itemid);
//            }
        } catch (Exception e) {
            Log.e("DBUpdateError", "Error updating values: " + e.getMessage());
        } finally {
            db.close();
        }


    }



}
