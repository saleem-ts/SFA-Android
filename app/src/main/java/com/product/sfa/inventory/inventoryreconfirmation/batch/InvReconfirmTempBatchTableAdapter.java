package com.product.sfa.inventory.inventoryreconfirmation.batch;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class InvReconfirmTempBatchTableAdapter {
    private static final String TAG = "DBLoadHeaderAdapters";

    //Table Name
    private static final String TABLE_INV_RECONFIRM_TEMP_BATCH = "tb_Inv_Reconfirm_Temp_Batch";

    //Columns
    private static final String ID = "id";
    private static final String ITEM_ID = "item_id";
    private static final String BATCH_DATE = "batch_date";
    private static final String BATCH_NO = "batch_no";
    private static final String BATCH_UOM = "batch_uom";
    private static final String BATCH_QTY = "batch_qty";

    private static final String PHY_STK = "phy_stk";
    private static final String PHY_STK_H= "phy_stk_h";
    private static final String PHY_STK_H_UOM= "phy_stk_h_uom";
    private static final String PHY_STK_L = "phy_stk_l";
    private static final String PHY_STK_L_UOM = "phy_stk_l_uom";

    private static final String ADJ_QTY = "adj_qty";
    private static final String ADJ_QTY_H_UOM = "adj_qty_h_uom";
    private static final String ADJ_QTY_H = "adj_qty_h";
    private static final String ADJ_QTY_L_UOM= "adj_qty_l_uom";
    private static final String ADJ_QTY_L= "adj_qty_l";

    private static final String DSP_SERIAL_ID= "dsp_serial_id";

    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String IS_CHECKED = "is_checked";
    private static final String SPEC = "spec";
    private static final String NEWLY_ADDED = "newly_added";
    private static final String WEIGHING_ITEM = "weighing_item";

    //Create table query
    private static final String CREATE_INV_RECONFIRM_BATCH = "CREATE TABLE " + TABLE_INV_RECONFIRM_TEMP_BATCH
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITEM_ID + " TEXT,"
            + BATCH_DATE + " TEXT,"
            + BATCH_NO + " TEXT,"
            + BATCH_UOM + " TEXT,"
            + BATCH_QTY + " TEXT,"
            + PHY_STK + " TEXT,"
            + PHY_STK_H + " TEXT,"
            + PHY_STK_H_UOM + " TEXT,"
            + PHY_STK_L + " TEXT,"
            + PHY_STK_L_UOM + " TEXT,"
            + ADJ_QTY + " TEXT,"
            + ADJ_QTY_H + " TEXT,"
            + ADJ_QTY_H_UOM + " TEXT,"
            + ADJ_QTY_L + " TEXT,"
            + ADJ_QTY_L_UOM+ " TEXT,"
            + DSP_SERIAL_ID+ " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + SPEC + " TEXT,"
            + NEWLY_ADDED + " TEXT,"
            + IS_CHECKED + " TEXT,"
            + WEIGHING_ITEM + " TEXT"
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
        db.execSQL(CREATE_INV_RECONFIRM_BATCH);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_INV_RECONFIRM_TEMP_BATCH);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_INV_RECONFIRM_TEMP_BATCH + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_INV_RECONFIRM_TEMP_BATCH);
    }
    public static void deleteBatchItemsData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_INV_RECONFIRM_TEMP_BATCH,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static int insertAllDetailsData(String Item_id,String Batch_no,String Batch_date,String Batch_uom,String Batch_qty) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
//            db.execSQL("delete from "+ TABLE_INV_RECONFIRM_BATCH +" where batch_no = " + Batch_no + " and item_id = "+Item_id);
            String sql = "DELETE FROM " + TABLE_INV_RECONFIRM_TEMP_BATCH + " WHERE batch_no = ? AND item_id = ?";
            db.execSQL(sql, new Object[]{Batch_no, Item_id});
//            db.execSQL("delete from "+ TABLE_INV_RECONFIRM_BATCH );

            ContentValues values = new ContentValues();
            values.put(ITEM_ID, Item_id);
            values.put(BATCH_NO, Batch_no);
            values.put(BATCH_DATE, Batch_date);
            values.put(BATCH_UOM, Batch_uom);
            values.put(BATCH_QTY, Batch_qty);

            values.put(PHY_STK, "0");
            values.put(PHY_STK_H, "0");
            values.put(PHY_STK_H_UOM, "0");
            values.put(PHY_STK_L, "0");
            values.put(PHY_STK_L_UOM, "0");

            values.put(ADJ_QTY, "0");
            values.put(ADJ_QTY_H, "0");
            values.put(ADJ_QTY_H_UOM, "0");
            values.put(ADJ_QTY_L, "0");
            values.put(ADJ_QTY_L_UOM, "0");
            values.put(IS_CHECKED, "Y");

            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            insertNo = (int) db.insert(TABLE_INV_RECONFIRM_TEMP_BATCH, null, values);
            //}
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }
    public static int insertAllDetailsData(ArrayList<BatchArrayList> model) {
    int insertNo = 0;
    final SQLiteDatabase db = open();
    db.beginTransaction();
    try {
        // Simple check for duplicate item_id

        for (int i = 0; i < model.size(); i++) {
            String sql = "DELETE FROM " + TABLE_INV_RECONFIRM_TEMP_BATCH + " WHERE batch_no = ? AND item_id = ?";
            db.execSQL(sql, new Object[]{model.get(i).getBatchNumber(), model.get(i).getItemId()});

            ContentValues values = new ContentValues();
            values.put(ITEM_ID, model.get(i).getItemId());
            values.put(BATCH_NO, model.get(i).getBatchNumber());
            values.put(BATCH_DATE, model.get(i).getBatch_Date());
            values.put(BATCH_UOM, model.get(i).getBatch_Uom());
            values.put(BATCH_QTY, model.get(i).getBatchQty());

            values.put(PHY_STK, model.get(i).getPhy_stk());
            values.put(PHY_STK_H, model.get(i).getPhy_StkH());
            values.put(PHY_STK_L, model.get(i).getPhy_StkL());

            values.put(ADJ_QTY, model.get(i).getAdjQty());
            values.put(ADJ_QTY_H, model.get(i).getAdj_QtyH());
            values.put(ADJ_QTY_L, model.get(i).getAdj_QtyL());
            values.put(SPEC, model.get(i).getSpec());
            values.put(DSP_SERIAL_ID, model.get(i).getDsp_serial_id());
            values.put(WEIGHING_ITEM, model.get(i).getWeighingItem());

            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            insertNo = (int) db.insert(TABLE_INV_RECONFIRM_TEMP_BATCH, null, values);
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
    public static int insertAllDetailsDataTemp(ArrayList<BatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            // Simple check for duplicate item_id

            for (int i = 0; i < model.size(); i++) {
                String sql = "DELETE FROM " + TABLE_INV_RECONFIRM_TEMP_BATCH + " WHERE batch_no = ? AND item_id = ?";
                db.execSQL(sql, new Object[]{model.get(i).getBatchNumber(), model.get(i).getItemId()});

                ContentValues values = new ContentValues();
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatchNumber());
                values.put(BATCH_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_UOM, model.get(i).getBatch_Uom());
                values.put(BATCH_QTY, model.get(i).getBatchQty());

                values.put(PHY_STK, model.get(i).getPhy_stk());
                values.put(PHY_STK_H, model.get(i).getPhy_StkH());
                values.put(PHY_STK_L, model.get(i).getPhy_StkL());

                values.put(ADJ_QTY, model.get(i).getAdjQty());
                values.put(ADJ_QTY_H, model.get(i).getAdj_QtyH());
                values.put(ADJ_QTY_L, model.get(i).getAdj_QtyL());

                values.put(SPEC, model.get(i).getSpec());
                values.put(IS_CHECKED, model.get(i).getIsChecked());

                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                insertNo = (int) db.insert(TABLE_INV_RECONFIRM_TEMP_BATCH, null, values);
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
    public static int updateDetailsData(ArrayList<BatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            // Simple check for duplicate item_id

            db.execSQL("delete from "+ TABLE_INV_RECONFIRM_TEMP_BATCH);

            for (int i = 0; i < model.size(); i++) {

                ContentValues values = new ContentValues();
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatchNumber());
                values.put(BATCH_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_UOM, model.get(i).getBatch_Uom());
                values.put(BATCH_QTY, model.get(i).getBatchQty());
                values.put(PHY_STK, model.get(i).getPhy_stk());
                values.put(ADJ_QTY, model.get(i).getAdj_Qty());
                values.put(SPEC, model.get(i).getSpec());


                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                insertNo = (int) db.insert(TABLE_INV_RECONFIRM_TEMP_BATCH, null, values);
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

public static int insertStkBatchData(String Item_id,String Batch_no,String Batch_date,String Batch_uom,String Batch_qty,String dsp_serial_id,String spec,String newlyadded,String weighingItem) {
    int insertNo = 0;
    final SQLiteDatabase db = open();
    db.beginTransaction();
    try {

        String sql = "DELETE FROM " + TABLE_INV_RECONFIRM_TEMP_BATCH + " WHERE batch_no = ? AND item_id = ?";
        db.execSQL(sql, new Object[]{Batch_no, Item_id});

        ContentValues values = new ContentValues();
        values.put(ITEM_ID, Item_id);
        values.put(BATCH_NO, Batch_no);
        values.put(BATCH_DATE, Batch_date);
        values.put(BATCH_UOM, Batch_uom);
        values.put(BATCH_QTY, "0");

        values.put(PHY_STK, Batch_qty);
        values.put(PHY_STK_H, "0");
        values.put(PHY_STK_H_UOM, "0");
        values.put(PHY_STK_L, "0");
        values.put(PHY_STK_L_UOM, "0");

        values.put(ADJ_QTY, Batch_qty);
        values.put(ADJ_QTY_H, "0");
        values.put(ADJ_QTY_H_UOM, "0");
        values.put(ADJ_QTY_L, "0");
        values.put(ADJ_QTY_L_UOM, "0");
        values.put(SPEC, spec);
        values.put(IS_CHECKED, "Y");
        values.put(NEWLY_ADDED, newlyadded);
        values.put(DSP_SERIAL_ID, dsp_serial_id);
        values.put(WEIGHING_ITEM, weighingItem);

        values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        insertNo = (int) db.insert(TABLE_INV_RECONFIRM_TEMP_BATCH, null, values);
        //}
        db.setTransactionSuccessful();
    } catch (Exception e) {
        Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
    } finally {
        db.endTransaction();
    }
    db.close();
    return insertNo;
}
    public static int insertStkBatchData2(String Item_id,String Batch_no,String Batch_date,String Batch_uom,String Batch_qty,String dsp_serial_id,String spec) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            String sql = "DELETE FROM " + TABLE_INV_RECONFIRM_TEMP_BATCH + " WHERE batch_no = ? AND item_id = ?";
            db.execSQL(sql, new Object[]{Batch_no, Item_id});

            ContentValues values = new ContentValues();
            values.put(ITEM_ID, Item_id);
            values.put(BATCH_NO, Batch_no);
            values.put(BATCH_DATE, Batch_date);
            values.put(BATCH_UOM, Batch_uom);
            values.put(BATCH_QTY, "0");

            values.put(PHY_STK, Batch_qty);
            values.put(PHY_STK_H, "0");
            values.put(PHY_STK_H_UOM, "0");
            values.put(PHY_STK_L, "0");
            values.put(PHY_STK_L_UOM, "0");

            values.put(ADJ_QTY, Batch_qty);
            values.put(ADJ_QTY_H, "0");
            values.put(ADJ_QTY_H_UOM, "0");
            values.put(ADJ_QTY_L, "0");
            values.put(ADJ_QTY_L_UOM, "0");
            values.put(SPEC, spec);
            values.put(IS_CHECKED, "Y");

            values.put(DSP_SERIAL_ID, dsp_serial_id);

            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            insertNo = (int) db.insert(TABLE_INV_RECONFIRM_TEMP_BATCH, null, values);
            //}
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }
    public static int insertStkSerialData(String Item_id,String Batch_no,String Batch_date,String Batch_uom,String Batch_qty,String dsp_serial_id,String spec) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
//            db.execSQL("delete from "+ TABLE_INV_RECONFIRM_BATCH +" where batch_no = " + Batch_no + " and item_id = "+Item_id);
//            db.execSQL("delete from "+ TABLE_INV_RECONFIRM_BATCH +" where batch_no = " + Batch_no);
            String sql = "DELETE FROM " + TABLE_INV_RECONFIRM_TEMP_BATCH + " WHERE batch_no = ? AND item_id = ?";
            db.execSQL(sql, new Object[]{Batch_no, Item_id});
//            db.execSQL("delete from "+ TABLE_INV_RECONFIRM_BATCH );

            ContentValues values = new ContentValues();
            values.put(ITEM_ID, Item_id);
            values.put(BATCH_NO, Batch_no);
            values.put(BATCH_DATE, Batch_date);
            values.put(BATCH_UOM, Batch_uom);
            values.put(BATCH_QTY, Batch_qty);

            values.put(PHY_STK, Batch_qty);
            values.put(PHY_STK_H, "0");
            values.put(PHY_STK_H_UOM, "0");
            values.put(PHY_STK_L, "0");
            values.put(PHY_STK_L_UOM, "0");

            values.put(ADJ_QTY, Batch_qty);
            values.put(ADJ_QTY_H, "0");
            values.put(ADJ_QTY_H_UOM, "0");
            values.put(ADJ_QTY_L, "0");
            values.put(ADJ_QTY_L_UOM, "0");
            values.put(SPEC, spec);
            values.put(IS_CHECKED, "Y");

            values.put(DSP_SERIAL_ID, dsp_serial_id);

            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            insertNo = (int) db.insert(TABLE_INV_RECONFIRM_TEMP_BATCH, null, values);
            //}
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
            db.delete(TABLE_INV_RECONFIRM_TEMP_BATCH,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();


    }
    public static void deleteZeroBatchQty() {
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            // Delete rows where batchQty = 0
            db.delete("tb_Stock_batch", "batchQty = ?", new String[]{"0"});
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Log.e(TAG, "deleteZeroBatchQty exception: " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void deleteSerialRecord(String batchNo) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_INV_RECONFIRM_TEMP_BATCH,BATCH_NO + " = ?" ,
                new String[]{batchNo});

        db.close();

    }

    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchData(String itemId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();

        String selectQuery = "SELECT * FROM " + TABLE_INV_RECONFIRM_TEMP_BATCH
                + " WHERE " + ITEM_ID + " = ? " ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
                data.setBatchNumber(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setPhy_stk(cursor.getString(cursor.getColumnIndex(PHY_STK)));
                data.setPhy_StkH(cursor.getString(cursor.getColumnIndex(PHY_STK_H)));
                data.setPhy_StkH_uom(cursor.getString(cursor.getColumnIndex(PHY_STK_H_UOM)));
                data.setPhy_StkL(cursor.getString(cursor.getColumnIndex(PHY_STK_L)));
                data.setPhy_StkL_uom(cursor.getString(cursor.getColumnIndex(PHY_STK_L_UOM)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setAdj_QtyH(cursor.getString(cursor.getColumnIndex(ADJ_QTY_H)));
                data.setAdj_QtyH_uom(cursor.getString(cursor.getColumnIndex(ADJ_QTY_H_UOM)));
                data.setAdj_QtyL_uom(cursor.getString(cursor.getColumnIndex(ADJ_QTY_L_UOM)));
                data.setAdj_QtyL(cursor.getString(cursor.getColumnIndex(ADJ_QTY_L)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setDsp_serial_id(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllNewlyAddedBatchData(String itemId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();

        String selectQuery = "SELECT * FROM " + TABLE_INV_RECONFIRM_TEMP_BATCH
                + " WHERE " + NEWLY_ADDED + " = 'NEW' ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
                data.setBatchNumber(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setPhy_stk(cursor.getString(cursor.getColumnIndex(PHY_STK)));
                data.setPhy_StkH(cursor.getString(cursor.getColumnIndex(PHY_STK_H)));
                data.setPhy_StkH_uom(cursor.getString(cursor.getColumnIndex(PHY_STK_H_UOM)));
                data.setPhy_StkL(cursor.getString(cursor.getColumnIndex(PHY_STK_L)));
                data.setPhy_StkL_uom(cursor.getString(cursor.getColumnIndex(PHY_STK_L_UOM)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setAdj_QtyH(cursor.getString(cursor.getColumnIndex(ADJ_QTY_H)));
                data.setAdj_QtyH_uom(cursor.getString(cursor.getColumnIndex(ADJ_QTY_H_UOM)));
                data.setAdj_QtyL_uom(cursor.getString(cursor.getColumnIndex(ADJ_QTY_L_UOM)));
                data.setAdj_QtyL(cursor.getString(cursor.getColumnIndex(ADJ_QTY_L)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setDsp_serial_id(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
//    @SuppressLint("Range")
//    public static ArrayList<BatchArrayList>getAllBatchDataPagination(String itemId, int count) {
//
//        ArrayList<BatchArrayList> model = new ArrayList<>();
//        // Select All Query
////        String selectQuery = "SELECT * FROM " + TABLE_INV_RECONFIRM_BATCH
////                + " WHERE " + ITEM_ID + " = ? "
////                + " AND (" + BATCH_QTY + " > 0 OR " + PHY_STK + " <> 0) LIMIT 200 OFFSET ("+count+" - 1) * 200 ";
//        String selectQuery = "SELECT * FROM " + TABLE_INV_RECONFIRM_TEMP_BATCH
//                + " WHERE " + ITEM_ID + " = ? "
//                + " AND (" + BATCH_QTY + " > 0 OR " + PHY_STK + " <> 0) "
//                + "LIMIT 200 OFFSET (" + (count - 1) * 200 + ")";
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                BatchArrayList data = new BatchArrayList();
//                data.setItemId((itemId));
//                data.setBatchNumber(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
//                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
//                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
//                data.setBatchQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
//                data.setPhy_stk(cursor.getString(cursor.getColumnIndex(PHY_STK)));
//                data.setPhy_StkH(cursor.getString(cursor.getColumnIndex(PHY_STK_H)));
//                data.setPhy_StkH_uom(cursor.getString(cursor.getColumnIndex(PHY_STK_H_UOM)));
//                data.setPhy_StkL(cursor.getString(cursor.getColumnIndex(PHY_STK_L)));
//                data.setPhy_StkL_uom(cursor.getString(cursor.getColumnIndex(PHY_STK_L_UOM)));
//                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
//                data.setAdj_QtyH(cursor.getString(cursor.getColumnIndex(ADJ_QTY_H)));
//                data.setAdj_QtyH_uom(cursor.getString(cursor.getColumnIndex(ADJ_QTY_H_UOM)));
//                data.setAdj_QtyL_uom(cursor.getString(cursor.getColumnIndex(ADJ_QTY_L_UOM)));
//                data.setAdj_QtyL(cursor.getString(cursor.getColumnIndex(ADJ_QTY_L)));
//                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
//                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
//
//                model.add(data);
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//        db.close();
//        return model;
//    }
@SuppressLint("Range")
public static ArrayList<BatchArrayList>getAllBatchDataPagination(String itemId, int count) {

    ArrayList<BatchArrayList> model = new ArrayList<>();

//        String selectQuery1 = "SELECT t1.batch_no, t1.item_id, t1.adj_qty, t1.phy_stk, t1.batch_date, t1.batch_uom, t1.batch_qty, ifnull(t1.is_checked,temp.is_checked) AS is_checked, t1.dsp_serial_id,t1.phy_stk_h, " +
//                "FROM tb_LoadTransfer_batch t1 " +
//                "LEFT OUTER JOIN tb_Temp_Serial_Adjust temp ON t1.item_id = temp.item_id AND t1.batch_no = temp.batch_no " +
//                "WHERE t1.item_id = ? AND t1.batch_qty > 0 " +
//                "LIMIT 200 OFFSET (("+count+" - 1) * 200)";


    String selectQuery = "SELECT t1.batch_no, t1.item_id, t1.adj_qty, t1.phy_stk, t1.batch_date, t1.batch_uom, t1.batch_qty, " +
            "ifnull(t1.is_checked,temp.is_checked) as  is_checked, t1.dsp_serial_id, t1.phy_stk_h, t1.phy_stk_h_uom, " +
            "t1.phy_stk_l, t1.phy_stk_l_uom, t1.adj_qty_h_uom, t1.adj_qty_h, t1.adj_qty_l_uom, t1.adj_qty_l, t1.spec " +
            "FROM tb_Inv_Reconfirm_Batch t1 " +
            "LEFT OUTER JOIN tb_Temp_Serial_Adjust temp ON t1.item_id = temp.item_id AND t1.batch_no = temp.batch_no " +
            "WHERE t1.item_id = ? AND (t1.phy_stk > 0 OR t1.batch_qty > 0) " +
            "LIMIT 200 OFFSET ((" + count + " - 1) * 200)";

    // Open database for Read / Write
    final SQLiteDatabase db = open();
    Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

    if (cursor != null) {
        cursor.moveToFirst();
        while (!cursor.isAfterLast()) {
            BatchArrayList data = new BatchArrayList();
            data.setItemId((itemId));
            data.setBatchNumber(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
            data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
            data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
            data.setBatchQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
            data.setPhy_stk(cursor.getString(cursor.getColumnIndex(PHY_STK)));
            data.setPhy_StkH(cursor.getString(cursor.getColumnIndex(PHY_STK_H)));
            data.setPhy_StkH_uom(cursor.getString(cursor.getColumnIndex(PHY_STK_H_UOM)));
            data.setPhy_StkL(cursor.getString(cursor.getColumnIndex(PHY_STK_L)));
            data.setPhy_StkL_uom(cursor.getString(cursor.getColumnIndex(PHY_STK_L_UOM)));
            data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
            data.setAdj_QtyH(cursor.getString(cursor.getColumnIndex(ADJ_QTY_H)));
            data.setAdj_QtyH_uom(cursor.getString(cursor.getColumnIndex(ADJ_QTY_H_UOM)));
            data.setAdj_QtyL_uom(cursor.getString(cursor.getColumnIndex(ADJ_QTY_L_UOM)));
            data.setAdj_QtyL(cursor.getString(cursor.getColumnIndex(ADJ_QTY_L)));
            data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
            data.setIsChecked(cursor.getString(cursor.getColumnIndex("is_checked")));

            model.add(data);
            cursor.moveToNext();
        }
        cursor.close();
    }
    db.close();
    return model;
}
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataToSave() {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INV_RECONFIRM_TEMP_BATCH ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();

                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatchNumber(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setPhy_stk(cursor.getString(cursor.getColumnIndex(PHY_STK)));
                data.setPhy_StkH(cursor.getString(cursor.getColumnIndex(PHY_STK_H)));
                data.setPhy_StkH_uom(cursor.getString(cursor.getColumnIndex(PHY_STK_H_UOM)));
                data.setPhy_StkL(cursor.getString(cursor.getColumnIndex(PHY_STK_L)));
                data.setPhy_StkL_uom(cursor.getString(cursor.getColumnIndex(PHY_STK_L_UOM)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setAdj_QtyH(cursor.getString(cursor.getColumnIndex(ADJ_QTY_H)));
                data.setAdj_QtyH_uom(cursor.getString(cursor.getColumnIndex(ADJ_QTY_H_UOM)));
                data.setAdj_QtyL_uom(cursor.getString(cursor.getColumnIndex(ADJ_QTY_L_UOM)));
                data.setAdj_QtyL(cursor.getString(cursor.getColumnIndex(ADJ_QTY_L)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }


    public static void update_Total_qty(String ItemId,String batchNumber,String PhyStk_h,String PhyStk_l,String AdjQty_h,String AdjQty_l,String PhyStk,String AdjQty,String Phy_Stk_Huom,String Phy_Stk_Luom,String AdjH_uom,String AdjL_uom,String spec,String IsChecked) {    //,String BatchQty
        int status = -1;
        if (PhyStk != null && Double.parseDouble(PhyStk) != 0.0) {
            final SQLiteDatabase db = open();
            ContentValues values = new ContentValues();
            values.put(ITEM_ID, ItemId);
            values.put(BATCH_NO, batchNumber);
            values.put(PHY_STK, PhyStk);
            values.put(PHY_STK_H, PhyStk_h);
            values.put(PHY_STK_H_UOM, Phy_Stk_Huom);
            values.put(PHY_STK_L, PhyStk_l);
            values.put(PHY_STK_L_UOM, Phy_Stk_Luom);
            values.put(ADJ_QTY, AdjQty);
            values.put(ADJ_QTY_H, AdjQty_h);
            values.put(ADJ_QTY_H_UOM, AdjH_uom);
            values.put(ADJ_QTY_L, AdjQty_l);
            values.put(ADJ_QTY_L_UOM, AdjL_uom);
            values.put(SPEC, spec);
            values.put(IS_CHECKED, IsChecked);
            // updating row
            db.update(TABLE_INV_RECONFIRM_TEMP_BATCH, values, BATCH_NO + " = ? and " + ITEM_ID + " = ? ", new String[]{batchNumber, ItemId});

            db.close();
        }
        else
        {
            final SQLiteDatabase db = open();
            db.delete(TABLE_INV_RECONFIRM_TEMP_BATCH,BATCH_NO + " = ? and " + ITEM_ID + " = ? " ,
                    new String[]{batchNumber, ItemId});

            db.close();
        }
        //return status;
    }

    public static void update_Stock_qty(String ItemId,String batchNumber,String PhyStk,String AdjQty) {
        int status = -1;

        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(ITEM_ID, ItemId );
        values.put(BATCH_NO, batchNumber );
//        values.put(BATCH_QTY, BatchQty );
        values.put(PHY_STK, PhyStk );
        values.put(ADJ_QTY, AdjQty );

        // updating row

//        db.update(TABLE_INV_RECONFIRM_BATCH, values, BATCH_NO + " = ? ", new String[]{batchNumber});
        db.update(TABLE_INV_RECONFIRM_TEMP_BATCH, values, BATCH_NO + " = ? AND " + ITEM_ID + " = ?", new String[]{batchNumber, ItemId});

        db.close();
        //return status;
    }
    public static int insertAllBatchData(String ItemId,String batchNumber,String BatchUom,String BatchQty,String PhyStk,String AdjQty,String BatchDate) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            String sql = "DELETE FROM " + TABLE_INV_RECONFIRM_TEMP_BATCH + " WHERE batch_no = ? AND item_id = ?";
            db.execSQL(sql, new Object[]{batchNumber, ItemId});
            values.put(ITEM_ID, ItemId );
            values.put(BATCH_NO, batchNumber );
            values.put(BATCH_UOM, BatchUom );
            values.put(BATCH_DATE, BatchDate );
            values.put(BATCH_QTY, BatchQty );
            values.put(PHY_STK, PhyStk );
            values.put(ADJ_QTY, AdjQty );

            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            insertNo = (int) db.insert(TABLE_INV_RECONFIRM_TEMP_BATCH, null, values);
            //    }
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
    public static int IsBatchNumberExits(String itmId, String BatchNumber) {
        int isExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INV_RECONFIRM_TEMP_BATCH + " WHERE " + ITEM_ID + " = ? AND "+ BATCH_NO + " = ? ";
        Log.d("batch",selectQuery);

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmId, BatchNumber});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                isExits = cursor.getInt(cursor.getColumnIndex(BATCH_NO));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return isExits;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList> getAllBatchDataLoad(String itemId) {
        ArrayList<BatchArrayList> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_INV_RECONFIRM_TEMP_BATCH + " WHERE " + ITEM_ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery(selectQuery, new String[]{itemId});
            Loggable.d(TAG, "Query executed: " + selectQuery);

            if (cursor != null && cursor.moveToFirst()) {
                do {
                    BatchArrayList data = new BatchArrayList();
                    data.setBatchNumber(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                    data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                    data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                    data.setPhy_stk(cursor.getString(cursor.getColumnIndex(PHY_STK)));
//                    data.setLi_qty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                    data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                    data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
//                    data.setBatchQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
//                    data.setDsp_detail_id(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                    data.setDsp_serial_id(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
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
    public static int IsNumberExits(String number, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_INV_RECONFIRM_TEMP_BATCH + " WHERE " + BATCH_NO + " = ?";

        Cursor cursor = db.rawQuery(selectQuery, new String[]{number});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(BATCH_NO)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }
    public static void update_checked_qty(String ItemId,String batchNumber,String ischecked,String PhyStk) {
        int status = -1;

        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();

        values.put(IS_CHECKED, ischecked );
        values.put(PHY_STK, PhyStk );
        values.put(ADJ_QTY, PhyStk );

        // updating row
        db.update(TABLE_INV_RECONFIRM_TEMP_BATCH, values, BATCH_NO + " = ? AND " + ITEM_ID + " = ?", new String[]{batchNumber, ItemId});

        db.close();
        //return status;
    }

    public static void UpdateCheckedStatus(String itemId,String isChecked) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_CHECKED, isChecked );
        // updating row

        db.update(TABLE_INV_RECONFIRM_TEMP_BATCH, values, ITEM_ID + " = ? "   , new String[]{itemId});
        db.close();
        //return status;
    }

    public static void deleteRows(ArrayList<BatchArrayList> model){
        final SQLiteDatabase db = open();
        try {
            for (int i = 0; i < model.size(); i++) {
                // Get the spec and is_checked values from the current model item
                String spec = "S";
                String isChecked ="N";

                // Define the WHERE clause
                String whereClause = SPEC + " = ? AND " + IS_CHECKED + " = ?";
                String[] whereArgs = new String[] { spec, isChecked };

                // Perform the delete operation
                int deletedRows = db.delete(TABLE_INV_RECONFIRM_TEMP_BATCH, whereClause, whereArgs);

                // Log the result
                Log.d(TAG, "Deleted rows for SPEC: " + spec + ", IS_CHECKED: " + isChecked + ", Count: " + deletedRows);
            }
        } catch (Exception e) {
            Log.e(TAG, "Error deleting rows: ", e);
        } finally {
            db.close();
        }
    }
    public static void UpdateQtyfornonselect(String itemId) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(PHY_STK, 0 );
        values.put(ADJ_QTY, -1);
        values.put(PHY_STK_H, 0 );
        values.put(PHY_STK_H_UOM, 0 );
        values.put(PHY_STK_L, 0);
        values.put(PHY_STK_L_UOM, 0);
        // updating row

        db.update(TABLE_INV_RECONFIRM_TEMP_BATCH, values, ITEM_ID + " = ? "   , new String[]{itemId});
//        db.update(TABLE_LOAD_IN_BATCH, values, ITEM_ID + " = ?  and " + SPEC + " = ?"   , new String[]{itemId,Spec});
        db.close();
        //return status;
    }
    public static void UpdateCheckedStatusAll(String itemId,String isChecked,String PhyStock) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_CHECKED, isChecked );
        values.put(PHY_STK, PhyStock);
        values.put(ADJ_QTY, PhyStock);

        // updating row

        db.update(TABLE_INV_RECONFIRM_TEMP_BATCH, values, ITEM_ID + " = ? "   , new String[]{itemId});
//        db.update(TABLE_LOAD_IN_BATCH, values, ITEM_ID + " = ?  and " + SPEC + " = ?"   , new String[]{itemId,Spec});
        db.close();
        //return status;
    }



}

