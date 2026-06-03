package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.inventory.loadout.batch.BatchArrayList;
import com.product.sfa.lmd.Inventory.lmdloadout.notprocessed.batch.NPBatchArrayList;
import com.product.sfa.lmd.Inventory.lmdloadout.partiallydelivered.partiallydelivereddetail.batch.PartiallyDeliveredBatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class LoadOutBatchTableAdapter {
    private static final String TAG = "DBLoadHeaderAdapters";

    //Table Name
    private static final String TABLE_LOAD_OUT_BATCH = "tb_load_out_batch";

    //Columns
    private static final String ID = "id";
    private static final String ITEM_ID = "item_id";
    private static final String BATCH_DATE = "batch_date";
    private static final String BATCH_NO = "batch_no";
    private static final String BATCH_UOM = "batch_uom";
    private static final String DSP_ID = "dsp_id";
    private static final String SYS_QTY = "sys_qty";
    private static final String ADJ_QTY = "adj_qty";
    private static final String LI_QTY = "li_qty";
    private static final String DSP_DETAIL_ID = "dsp_detail_id";
    private static final String DSP_SERIAL_ID = "dsp_serial_id";
    private static final String LINE_NUMBER = "line_number";
    private static final String FLAG = "flag";
    private static final String REASON_ID = "reason_id";
    private static final String TRANS_TYPE = "trans_type";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";

    //Create table query
    private static final String CREATE_LOAD_HEADER_TABLE = "CREATE TABLE " + TABLE_LOAD_OUT_BATCH
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITEM_ID + " TEXT,"
            + BATCH_DATE + " TEXT,"
            + BATCH_NO + " TEXT,"
            + BATCH_UOM + " TEXT,"
            + SYS_QTY + " TEXT,"
            + ADJ_QTY + " TEXT,"
            + LI_QTY + " TEXT,"
            + DSP_ID + " TEXT,"
            + DSP_DETAIL_ID + " TEXT,"
            + DSP_SERIAL_ID + " TEXT,"
            + LINE_NUMBER + " TEXT,"
            + FLAG + " TEXT,"
            + REASON_ID + " TEXT,"
            + TRANS_TYPE + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT"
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
        db.execSQL(CREATE_LOAD_HEADER_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_LOAD_OUT_BATCH);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_LOAD_OUT_BATCH + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_LOAD_OUT_BATCH);
    }
    public static int insertAllBatchData(ArrayList<BatchArrayList> model, String flag,String itemId,String dspId) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
//            db.execSQL("DELETE FROM " + TABLE_LOAD_OUT_BATCH);
            db.execSQL("DELETE FROM " + TABLE_LOAD_OUT_BATCH +" where item_id = " + itemId + " and dsp_id = "+dspId);
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_LOAD_OUT_BATCH +" where dsp_serial_id = " + model.get(i).getDspSerialId() + " and dsp_id = "+model.get(i).getDspId());

                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(BATCH_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_UOM, model.get(i).getBatch_Uom());
                values.put(SYS_QTY, model.get(i).getSysQty());
                values.put(ADJ_QTY, model.get(i).getAdjQty());
                values.put(LI_QTY, model.get(i).getLiQty());
                values.put(DSP_ID, model.get(i).getDspId());
                values.put(DSP_DETAIL_ID, model.get(i).getDspDetailId());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
//                values.put(LINE_NUMBER, model.get(i).getLineNumber());
                values.put(FLAG, flag);
                values.put(REASON_ID, "");
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                values.put(TRANS_TYPE, model.get(i).getTransType());
                insertNo = (int) db.insert(TABLE_LOAD_OUT_BATCH, null, values);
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
    public static int insertAllBatchData(ArrayList<BatchArrayList> model, String flag,String itemId,String dspId,String TransType) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            String sql = "DELETE FROM " + TABLE_LOAD_OUT_BATCH + " WHERE item_id = ? AND dsp_id = ? AND trans_type = ?";
            db.execSQL(sql, new Object[]{itemId, dspId,TransType});
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_LOAD_OUT_BATCH +" where dsp_serial_id = " + model.get(i).getDspSerialId() + " and dsp_id = "+model.get(i).getDspId());

                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(BATCH_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_UOM, model.get(i).getBatch_Uom());
                values.put(SYS_QTY, model.get(i).getSysQty());
                values.put(ADJ_QTY, model.get(i).getAdjQty());
                values.put(LI_QTY, model.get(i).getLiQty());
                values.put(DSP_ID, model.get(i).getDspId());
                values.put(DSP_DETAIL_ID, model.get(i).getDspDetailId());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(TRANS_TYPE, model.get(i).getTransType());
//                values.put(LINE_NUMBER, model.get(i).getLineNumber());
                values.put(FLAG, flag);
                values.put(REASON_ID, "");
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                insertNo = (int) db.insert(TABLE_LOAD_OUT_BATCH, null, values);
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

    public static int insertAllReturnBatchData(ArrayList<BatchArrayList> model, String flag,String itemId,String dspId,String trans_type) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
//            db.execSQL("DELETE FROM " + TABLE_LOAD_OUT_BATCH);
            String sql = "DELETE FROM " + TABLE_LOAD_OUT_BATCH + " WHERE item_id = ? AND dsp_id = ? AND trans_type = ?";
            db.execSQL(sql, new Object[]{itemId, dspId,trans_type});
//            db.execSQL("DELETE FROM " + TABLE_LOAD_OUT_BATCH +" where item_id = " + itemId + " and dsp_id = "+dspId + " and trans_type = "+ trans_type);
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
//                db.execSQL("delete from "+ TABLE_LOAD_OUT_BATCH +" where dsp_detail_id = "+model.get(i).getDspDetailId()+" and dsp_serial_id = "  + model.get(i).getDspSerialId()
//                        +" and dsp_id = "  + model.get(i).getDspId());
//                db.execSQL("delete from "+ TABLE_LOAD_OUT_BATCH +" where dsp_serial_id = " + model.get(i).getDspSerialId() + " and dsp_id = "+model.get(i).getDspId());

                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(BATCH_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_UOM, model.get(i).getBatch_Uom());
                values.put(SYS_QTY, model.get(i).getSysQty());
                values.put(ADJ_QTY, model.get(i).getAdjQty());
                values.put(LI_QTY, model.get(i).getLiQty());
                values.put(DSP_ID, model.get(i).getDspId());
                values.put(DSP_DETAIL_ID, model.get(i).getDspDetailId());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(TRANS_TYPE, model.get(i).getTransType());
                values.put(LINE_NUMBER, "0");
                values.put(FLAG, flag);
                values.put(REASON_ID, "");
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                insertNo = (int) db.insert(TABLE_LOAD_OUT_BATCH, null, values);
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
    public static int insertAllReturnBatchData(ArrayList<BatchArrayList> model, String flag,String itemId,String dspId) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
//            db.execSQL("DELETE FROM " + TABLE_LOAD_OUT_BATCH);
            db.execSQL("DELETE FROM " + TABLE_LOAD_OUT_BATCH +" where item_id = " + itemId + " and dsp_id = "+dspId);
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
//                db.execSQL("delete from "+ TABLE_LOAD_OUT_BATCH +" where dsp_detail_id = "+model.get(i).getDspDetailId()+" and dsp_serial_id = "  + model.get(i).getDspSerialId()
//                        +" and dsp_id = "  + model.get(i).getDspId());
//                db.execSQL("delete from "+ TABLE_LOAD_OUT_BATCH +" where dsp_serial_id = " + model.get(i).getDspSerialId() + " and dsp_id = "+model.get(i).getDspId());

                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(BATCH_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_UOM, model.get(i).getBatch_Uom());
                values.put(SYS_QTY, model.get(i).getSysQty());
                values.put(ADJ_QTY, model.get(i).getAdjQty());
                values.put(LI_QTY, model.get(i).getLiQty());
                values.put(DSP_ID, model.get(i).getDspId());
                values.put(DSP_DETAIL_ID, model.get(i).getDspDetailId());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(LINE_NUMBER, "0");
                values.put(FLAG, flag);
                values.put(REASON_ID, "");
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                insertNo = (int) db.insert(TABLE_LOAD_OUT_BATCH, null, values);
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
            db.delete(TABLE_LOAD_OUT_BATCH,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<BatchArrayList>getAllBatchData(String itemId,String dspId,String lineNumber) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_OUT_BATCH +" WHERE " +  ITEM_ID + "= ? and " + DSP_ID  + " = ? and "+LINE_NUMBER + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,dspId,lineNumber});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static ArrayList<BatchArrayList>getAllBatchDataForRtn(String itemId,String dspId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_OUT_BATCH +" WHERE " +  ITEM_ID + "= ? and " + DSP_ID  + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,dspId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static ArrayList<BatchArrayList>getAllBatchDataForRtn(String itemId,String dspId,String trans_type) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_OUT_BATCH +" WHERE " +  ITEM_ID + "= ? and " + DSP_ID  + " = ? and " + TRANS_TYPE + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,dspId,trans_type});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setTransType(cursor.getString(cursor.getColumnIndex(TRANS_TYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static ArrayList<PartiallyDeliveredBatchArrayList>getAllBatchDataForPDLoadOut(String itemId, String dspId) {

        ArrayList<PartiallyDeliveredBatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_OUT_BATCH +" WHERE " +  ITEM_ID + "= ? and " + DSP_ID  + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,dspId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                PartiallyDeliveredBatchArrayList data = new PartiallyDeliveredBatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static void update_Total_qty(String batchCode,String dspId,String AdjQty,String Li_qty,String lineNumber,String batchId,String reasonId,String transType) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(ADJ_QTY, AdjQty );
        values.put(LI_QTY, Li_qty );
        values.put(REASON_ID, reasonId);
        // updating row

//        db.update(TABLE_LOAD_OUT_BATCH, values, BATCH_NO + " = ? and " + LINE_NUMBER + " = ?"   , new String[]{batchCode,lineNumber});
        db.update(TABLE_LOAD_OUT_BATCH, values, BATCH_NO + " = ? and " + DSP_ID +" = ? and "  + DSP_SERIAL_ID + " = ? and " + TRANS_TYPE + " = ?"  , new String[]{batchCode,dspId,batchId,transType});

        db.close();
        //return status;
    }
    public static void update_Total_qty_return(String batchCode,String dspId,String AdjQty,String Li_qty,String itemId,String batchId,String reasonId) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(ADJ_QTY, AdjQty );
        values.put(LI_QTY, Li_qty );
        values.put(REASON_ID, reasonId);
        // updating row

//        db.update(TABLE_LOAD_OUT_BATCH, values, BATCH_NO + " = ? and " + LINE_NUMBER + " = ?"   , new String[]{batchCode,lineNumber});
        db.update(TABLE_LOAD_OUT_BATCH, values, BATCH_NO + " = ? and " + DSP_ID +" = ? and " + ITEM_ID + " = ? and " + DSP_SERIAL_ID + " = ?"   , new String[]{batchCode,dspId,itemId,batchId});

        db.close();
        //return status;
    }
    public static ArrayList<NPBatchArrayList>getAllBatchDataForNPLoadOut(String itemId, String dspId, String lineNumber,String transType) {

        ArrayList<NPBatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_OUT_BATCH +" WHERE " +  ITEM_ID + "= ? and " + DSP_ID  + " = ?  and " + TRANS_TYPE + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,dspId,transType});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                NPBatchArrayList data = new NPBatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setType(cursor.getString(cursor.getColumnIndex(TRANS_TYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static ArrayList<BatchArrayList>getAllBatchDataForLoadOutND(String itemId,String dspId,String transType) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_OUT_BATCH +" WHERE " +  ITEM_ID + "= ? and " + DSP_ID  + " = ? and " + TRANS_TYPE + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,dspId,transType});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setTransType(cursor.getString(cursor.getColumnIndex(TRANS_TYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static ArrayList<BatchArrayList>getAllBatchDataForUpload(String dspId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_OUT_BATCH +" WHERE " + DSP_ID  + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dspId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setLineNumber(cursor.getString(cursor.getColumnIndex(LINE_NUMBER)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }


//    public static ArrayList<GoodReturnBatchArrayList>getAllBatchDataGDOut(String itemId, String dspId, String lineNumber) {
//
//        ArrayList<GoodReturnBatchArrayList> model = new ArrayList<>();
//        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_LOAD_OUT_BATCH +" WHERE " +  ITEM_ID + "= ? and " + DSP_ID  + " = ? and "+LINE_NUMBER + " = ?";
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,dspId,lineNumber});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                GoodReturnBatchArrayList data = new GoodReturnBatchArrayList();
//                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
//                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
//                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
//                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
//                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
//                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
//                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
//                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
//                model.add(data);
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//        db.close();
//        return model;
//    }



    public static void update_Total_qty(String batchCode,String dspId,String AdjQty,String Li_qty,String lineNumber,String batchId) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(ADJ_QTY, AdjQty );
        values.put(LI_QTY, Li_qty );
        // updating row

        db.update(TABLE_LOAD_OUT_BATCH, values, BATCH_NO + " = ? and " + DSP_ID +" = ? and " + LINE_NUMBER + " = ? and " + DSP_SERIAL_ID + " = ?"   , new String[]{batchCode,dspId,lineNumber,batchId});
        db.close();
        //return status;
    }
    public static void update_Total_qtyND(String batchCode,String dspId,String AdjQty,String Li_qty,String batchId,String reasonId) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(ADJ_QTY, AdjQty );
        values.put(LI_QTY, Li_qty );
        values.put(REASON_ID, reasonId);
        // updating row

        db.update(TABLE_LOAD_OUT_BATCH, values, BATCH_NO + " = ? and " + DSP_ID +" = ? and " + DSP_SERIAL_ID + " = ?"   , new String[]{batchCode,dspId,batchId});
        db.close();
        //return status;
    }
    public static void update_Total_qtyND(String batchCode,String dspId,String AdjQty,String Li_qty,String batchId,String reasonId,String transType) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(ADJ_QTY, AdjQty );
        values.put(LI_QTY, Li_qty );
        values.put(REASON_ID, reasonId);
        // updating row

        db.update(TABLE_LOAD_OUT_BATCH, values, BATCH_NO + " = ? and " + DSP_ID +" = ? and " + DSP_SERIAL_ID + " = ? and " + TRANS_TYPE + " =  ? "  , new String[]{batchCode,dspId,batchId,transType});
        db.close();
        //return status;
    }
    public static ArrayList<PartiallyDeliveredBatchArrayList>getAllBatchDataForPDLoadOut(String itemId, String dspId,String transType) {

        ArrayList<PartiallyDeliveredBatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_OUT_BATCH +" WHERE " +  ITEM_ID + "= ? and " + DSP_ID  + " = ?  and " + TRANS_TYPE + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,dspId,transType});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                PartiallyDeliveredBatchArrayList data = new PartiallyDeliveredBatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setTransType(cursor.getString(cursor.getColumnIndex(TRANS_TYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

}
