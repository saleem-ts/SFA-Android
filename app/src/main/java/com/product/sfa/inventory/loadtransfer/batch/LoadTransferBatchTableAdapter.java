package com.product.sfa.inventory.loadtransfer.batch;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.LoadInBatchTableAdapter;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.adapter.TempSerialAdjustTableAdapter;

import java.util.ArrayList;

public class LoadTransferBatchTableAdapter {
    private static final String TAG = "DBLoadHeaderAdapters";

    // Table Name
    private static final String TABLE_LOAD_TRANSFER_BATCH = "tb_LoadTransfer_batch";

    // Columns
    private static final String ID = "id";
    private static final String ITEM_ID = "item_id";
    private static final String BATCH_DATE = "batch_date";
    private static final String BATCH_NO = "batch_no";
    private static final String BATCH_UOM = "batch_uom";
    private static final String BATCH_QTY = "batch_qty";
    private static final String BAL_VANSTK = "bal_vanstk";
    private static final String ADJ_QTY = "adj_qty";
    private static final String LI_QTY = "li_qty";
    private static final String DSP_DETAIL_ID = "dsp_detail_id";
    private static final String DSP_SERIAL_ID = "dsp_serial_id";
    private static final String LINE_NUMBER = "line_number";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String IS_CHECKED = "is_checked";
    private static final String SPEC = "spec";

    // Create table query
    private static final String CREATE_LOAD_HEADER_TABLE = "CREATE TABLE " + TABLE_LOAD_TRANSFER_BATCH
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITEM_ID + " TEXT,"
            + BATCH_DATE + " TEXT,"
            + BATCH_NO + " TEXT,"
            + BATCH_UOM + " TEXT,"
            + BATCH_QTY + " TEXT,"
            + BAL_VANSTK + " TEXT,"
            + ADJ_QTY + " TEXT,"
            + LI_QTY + " TEXT,"
            + DSP_DETAIL_ID + " TEXT,"
            + DSP_SERIAL_ID + " TEXT,"
            + LINE_NUMBER + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + SPEC + " TEXT,"
            + IS_CHECKED + " TEXT"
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
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_LOAD_TRANSFER_BATCH);
        onCreate(db);
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_LOAD_TRANSFER_BATCH);
    }

//    public static int insertAllDetailsData(String Item_id,String Batch_no,String Batch_date,String Batch_uom,String Batch_qty) {
//        int insertNo = 0;
//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//        try {
//
//            ContentValues values = new ContentValues();
//            values.put(ITEM_ID, Item_id);
//            values.put(BATCH_NO, Batch_no);
//            values.put(BATCH_DATE, Batch_date);
//            values.put(BATCH_UOM, Batch_uom);
//            values.put(BATCH_QTY, Batch_qty);
//
//
//            values.put(ADJ_QTY, "0");
//
//            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
//            insertNo = (int) db.insert(TABLE_LOAD_TRANSFER_BATCH, null, values);
//            //}
//            db.setTransactionSuccessful();
//        } catch (Exception e) {
//            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
//        return insertNo;
//    }
public static int insertAllDetailsData(ArrayList<BatchArrayList> model) {
    int insertNo = 0;
    final SQLiteDatabase db = open();
    db.beginTransaction();
    try {
        // Simple check for duplicate item_id
        db.execSQL("delete from "+ TABLE_LOAD_TRANSFER_BATCH);

        for (int i = 0; i < model.size(); i++) {

            ContentValues values = new ContentValues();
            values.put(ITEM_ID, model.get(i).getItemId());
            values.put(BATCH_NO, model.get(i).getBatchNumber());
            values.put(BATCH_DATE, model.get(i).getBatch_Date());
            values.put(BATCH_UOM, model.get(i).getBatch_Uom());
            values.put(BATCH_QTY, model.get(i).getBatchQty());
            values.put(ADJ_QTY, "0");
            values.put(BAL_VANSTK, model.get(i).getBatchQty());
//            values.put(LI_QTY, model.get(i).getBatchQty());
            values.put(DSP_DETAIL_ID, model.get(i).getDspDetailId());
            values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
            values.put(SPEC, model.get(i).getSpec());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(IS_CHECKED, "N");
            insertNo = (int) db.insert(TABLE_LOAD_TRANSFER_BATCH, null, values);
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


    public static void deleteTempTable() {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_LOAD_TRANSFER_BATCH, null, null);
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

    public static ArrayList<LoadTransferBatchDataModel> getAllBatchDataLoad(String itemId) {
        ArrayList<LoadTransferBatchDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_TRANSFER_BATCH + " WHERE " + ITEM_ID + " = ? and " + BATCH_QTY +" > 0";

        final SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery(selectQuery, new String[]{itemId});
            Loggable.d(TAG, "Query executed: " + selectQuery);

            if (cursor != null && cursor.moveToFirst()) {
                do {
                    LoadTransferBatchDataModel data = new LoadTransferBatchDataModel();
                    data.setBatch_no(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                    data.setItem_id(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                    data.setAdj_qty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                    data.setVan_stk_qty(cursor.getString(cursor.getColumnIndex(BAL_VANSTK)));
//                    data.setLi_qty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                    data.setBatch_date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                    data.setBatch_uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                    data.setBatchqty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                    data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
//                    data.setDsp_detail_id(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
//                    data.setDsp_serial_id(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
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
    public static ArrayList<LoadTransferBatchDataModel> getAllBatchDataLoad(SQLiteDatabase db,String itemId) {
        ArrayList<LoadTransferBatchDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_TRANSFER_BATCH + " WHERE " + ITEM_ID + " = ? and " + BATCH_QTY +" > 0";

//        final SQLiteDatabase db = open();
        Cursor cursor = null;

//        try {
            cursor = db.rawQuery(selectQuery, new String[]{itemId});
            Loggable.d(TAG, "Query executed: " + selectQuery);

            if (cursor != null && cursor.moveToFirst()) {
                do {
                    LoadTransferBatchDataModel data = new LoadTransferBatchDataModel();
                    data.setBatch_no(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                    data.setItem_id(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                    data.setAdj_qty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                    data.setVan_stk_qty(cursor.getString(cursor.getColumnIndex(BAL_VANSTK)));
//                    data.setLi_qty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                    data.setBatch_date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                    data.setBatch_uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                    data.setBatchqty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                    data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
//                    data.setDsp_detail_id(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
//                    data.setDsp_serial_id(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                    // Add more fields as needed

                    model.add(data);
                } while (cursor.moveToNext());
            } else {
                Loggable.d(TAG, "No data found for itemId: " + itemId);
            }
//        } catch (Exception e) {
//            Loggable.d(TAG, "getAllBatchDataLoad exception : " + e.getMessage());
//        } finally {
//            if (cursor != null) {
//                cursor.close();
//            }
//            db.close();
//        }

        return model;
    }
    public static ArrayList<LoadTransferBatchDataModel> getAllBatchDataLoadnew(String itemId) {
        ArrayList<LoadTransferBatchDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_TRANSFER_BATCH +
                " WHERE " + ITEM_ID + " = ? AND " + BATCH_QTY + " > 0";

        final SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery(selectQuery, new String[]{itemId});
            Loggable.d(TAG, "Query executed: " + selectQuery);

            if (cursor != null && cursor.moveToFirst()) {
                do {
                    LoadTransferBatchDataModel data = new LoadTransferBatchDataModel();
                    data.setBatch_no(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                    data.setItem_id(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                    data.setAdj_qty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                    data.setVan_stk_qty(cursor.getString(cursor.getColumnIndex(BAL_VANSTK)));
                    data.setBatch_date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                    data.setBatch_uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                    data.setBatchqty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                    data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                    data.setDsp_serial_id(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                    // Add any additional fields as needed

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
    public static ArrayList<LoadTransferBatchDataModel> getAllBatchDataLoadForPagination(String itemId,int count) {
        ArrayList<LoadTransferBatchDataModel> model = new ArrayList<>();
//        String selectQuery = "SELECT * FROM " + TABLE_LOAD_TRANSFER_BATCH +
//                " WHERE " + ITEM_ID + " = ? AND " + BATCH_QTY + " > 0 LIMIT 200 OFFSET ("+count+" - 1) * 200 ";
//        String selectQuery1 = "SELECT L.item_id,L.batch_no,L.batch_date,L.batch_uom,L.sys_qty,L.adj_qty,L.li_qty,L.dsp_detail_id,L.dsp_serial_id,L.spec,ifnull(T.is_checked,L.is_checked) as  is_checked FROM tb_LoadIn_batch L left outer join tb_Temp_Serial_Adjust T on L.item_id=T.item_id  "
//                + " and L.batch_no=T.batch_no where L.item_id='"+itemId+"' and L.lih_id='"+dspId+"' and L.spec='"+spec+"' LIMIT 200 OFFSET ("+count+" - 1) * 200";
//

    String selectQuery = "SELECT t1.batch_no, t1.item_id, t1.adj_qty, t1.bal_vanstk, t1.batch_date, t1.batch_uom, t1.batch_qty,ifnull(temp.is_checked,t1.is_checked) as  is_checked, t1.dsp_serial_id " +
                "FROM tb_LoadTransfer_batch t1 " +
                "LEFT OUTER JOIN tb_Temp_Serial_Adjust temp ON t1.item_id = temp.item_id AND t1.batch_no = temp.batch_no " +
                "WHERE t1.item_id = ? AND t1.batch_qty > 0 " +
                "LIMIT 200 OFFSET (("+count+" - 1) * 200)";

        final SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery(selectQuery, new String[]{itemId});
            Loggable.d(TAG, "Query executed: " + selectQuery);

            if (cursor != null && cursor.moveToFirst()) {
                do {
                    LoadTransferBatchDataModel data = new LoadTransferBatchDataModel();
                    data.setBatch_no(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                    data.setItem_id(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                    data.setAdj_qty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                    data.setVan_stk_qty(cursor.getString(cursor.getColumnIndex(BAL_VANSTK)));
                    data.setBatch_date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                    data.setBatch_uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                    data.setBatchqty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                    data.setChecked(cursor.getString(cursor.getColumnIndex("is_checked")));
                    data.setDsp_serial_id(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                    // Add any additional fields as needed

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


    public static ArrayList<LoadTransferBatchDataModel> getAllBatchDataLoad() {
        ArrayList<LoadTransferBatchDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_TRANSFER_BATCH ;

        final SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery(selectQuery,null);
            Loggable.d(TAG, "Query executed: " + selectQuery);

            if (cursor != null && cursor.moveToFirst()) {
                do {
                    LoadTransferBatchDataModel data = new LoadTransferBatchDataModel();
                    data.setBatch_no(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                    data.setItem_id(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                    data.setAdj_qty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                    data.setVan_stk_qty(cursor.getString(cursor.getColumnIndex(BAL_VANSTK)));
//                    data.setLi_qty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                    data.setBatch_date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                    data.setBatch_uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                    data.setBatchqty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                    data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
//                    data.setDsp_detail_id(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
//                    data.setDsp_serial_id(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                    // Add more fields as needed

                    model.add(data);
                } while (cursor.moveToNext());
            } else {
//                Loggable.d(TAG, "No data found for itemId: " + itemId);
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
    public static ArrayList<LoadTransferBatchDataModel> getAllBatchDataLoad(SQLiteDatabase db) {
        ArrayList<LoadTransferBatchDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_TRANSFER_BATCH ;

//        final SQLiteDatabase db = open();
        Cursor cursor = null;

//        try {
            cursor = db.rawQuery(selectQuery,null);
            Loggable.d(TAG, "Query executed: " + selectQuery);

            if (cursor != null && cursor.moveToFirst()) {
                do {
                    LoadTransferBatchDataModel data = new LoadTransferBatchDataModel();
                    data.setBatch_no(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                    data.setItem_id(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                    data.setAdj_qty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                    data.setVan_stk_qty(cursor.getString(cursor.getColumnIndex(BAL_VANSTK)));
//                    data.setLi_qty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                    data.setBatch_date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                    data.setBatch_uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                    data.setBatchqty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                    data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
//                    data.setDsp_detail_id(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
//                    data.setDsp_serial_id(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                    // Add more fields as needed

                    model.add(data);
                } while (cursor.moveToNext());
            } else {
//                Loggable.d(TAG, "No data found for itemId: " + itemId);
            }
//        } catch (Exception e) {
//            Loggable.d(TAG, "getAllBatchDataLoad exception : " + e.getMessage());
//        } finally {
//            if (cursor != null) {
//                cursor.close();
//            }
//            db.close();
//        }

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
    public static void update_Total_qty_serial(String batchCode,String itemId,String Adj_qty,String Van_stk_qty,String isChecked) {
        int status = -1;
        int insertNo = 0;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(ADJ_QTY, Adj_qty );
        values.put(BAL_VANSTK, Van_stk_qty );
//        values.put(LI_QTY, Li_qty );
        values.put(IS_CHECKED, isChecked);
//        insertNo = (int)db.update(TABLE_LOAD_TRANSFER_BATCH, values, BATCH_NO + " = ? and " +DSP_SERIAL_ID + " = ? " , new String[]{batchCode,batchId});
        insertNo = (int)db.update(TABLE_LOAD_TRANSFER_BATCH, values, BATCH_NO + " = ? and " +ITEM_ID + " = ? " , new String[]{batchCode,itemId});
        db.close();
    }
    public static void update_Total_qty(String batchCode, String itemId, String AdjQty, String SysQty) {
        SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(ADJ_QTY, AdjQty);
        values.put(BAL_VANSTK, SysQty);
    //    values.put(LI_QTY, SysQty);
        values.put(ITEM_ID, itemId);
    //    values.put(BATCH_QTY, SysQty);

        db.update(TABLE_LOAD_TRANSFER_BATCH, values, BATCH_NO + " = ? and " + ITEM_ID  + " = ? " , new String[]{batchCode,itemId});

        db.close();
    }

    public static ArrayList<LoadTransferBatchDataModel>getAllBatchDataForUpload() {

        ArrayList<LoadTransferBatchDataModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_LOAD_TRANSFER_BATCH ;
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_TRANSFER_BATCH +
                " WHERE "  + ADJ_QTY + " > 0";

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
                data.setVan_stk_qty(cursor.getString(cursor.getColumnIndex(BAL_VANSTK)));
                data.setAdj_qty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
//                data.setLi_qty(cursor.getString(cursor.getColumnIndex(LI_QTY)));

                data.setItem_id(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static void update_Batch_qty(String itemid, String SysQty, String batchcode) {
        SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BAL_VANSTK, SysQty);
        //    values.put(LI_QTY, SysQty);
        //    values.put(BATCH_QTY, SysQty);

        db.update(TABLE_LOAD_TRANSFER_BATCH, values, BATCH_NO + " = ? and " + ITEM_ID  + " = ? " , new String[]{batchcode,itemid});

        db.close();
    }

    public static void UpdateCheckedStatus(String itemId,String isChecked) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_CHECKED, isChecked );
        values.put(ADJ_QTY, "0" );
        // updating row

        db.update(TABLE_LOAD_TRANSFER_BATCH, values, ITEM_ID + " = ? "   , new String[]{itemId});
//        db.update(TABLE_LOAD_IN_BATCH, values, ITEM_ID + " = ?  and " + SPEC + " = ?"   , new String[]{itemId,Spec});
        db.close();
        //return status;
    }
    public static void UpdateCheckedStatus(String itemId,String lihID,String Spec,String isChecked) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_CHECKED, isChecked );
        // updating row

        db.update(TABLE_LOAD_TRANSFER_BATCH, values, ITEM_ID + " = ? and " + BATCH_NO  + " = ? and " + SPEC + " = ?"   , new String[]{itemId,lihID,Spec});
//        db.update(TABLE_LOAD_IN_BATCH, values, ITEM_ID + " = ?  and " + SPEC + " = ?"   , new String[]{itemId,Spec});
        db.close();
        //return status;
    }
    public static ArrayList<LoadTransferBatchDataModel>getAllBatchDataNewUncheckedData(String itemId,String dspId,String spec) {

        ArrayList<LoadTransferBatchDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_TRANSFER_BATCH +" WHERE is_checked='Y'  and " +  ITEM_ID + "= ? and "+ SPEC + " = ?";
//                + DSP_DETAIL_ID  + " = ? and " + SPEC + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,spec});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                LoadTransferBatchDataModel data = new LoadTransferBatchDataModel();
                data.setBatch_no(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setItem_id(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setAdj_qty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setVan_stk_qty(cursor.getString(cursor.getColumnIndex(BAL_VANSTK)));
//                    data.setLi_qty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setBatch_date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setBatchqty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<LoadTransferBatchDataModel>getAllBatchDataserial(String itemId) {

        ArrayList<LoadTransferBatchDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_TRANSFER_BATCH +" WHERE " +  ITEM_ID + "= ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                LoadTransferBatchDataModel data = new LoadTransferBatchDataModel();
                data.setItem_id((itemId));
                data.setBatch_no(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setDsp_serial_id(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setVan_stk_qty(cursor.getString(cursor.getColumnIndex(BAL_VANSTK)));
                data.setAdj_qty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
}
