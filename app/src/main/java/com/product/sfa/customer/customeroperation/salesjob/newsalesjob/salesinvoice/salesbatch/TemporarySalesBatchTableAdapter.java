package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch;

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


public class TemporarySalesBatchTableAdapter {
    private static final String TAG = "DBDeliveryBatchAdapters";

    //Table Name
    private static final String TABLE_TEMPORARY_SALES_BATCH = "tb_temp_sales_batch";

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
    private static final String REASON_ID = "reason_id";
    private static final String DSP_DETAIL_ID = "dsp_detail_id";
    private static final String DSP_SERIAL_ID = "dsp_serial_id";
    private static final String LINE_NUMBER = "line_number";
    private static final String IS_CHECKED = "is_checked";
    private static final String SPEC = "spec";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String RET_TYPE = "ret_Type";
    private static final String WEIGHING_ITEM = "weighing_item";

    private static final String DEL_TYPE = "del_Type";



    //Create table query
    private static final String CREATE_SALES_BATCH_TABLE = "CREATE TABLE " + TABLE_TEMPORARY_SALES_BATCH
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
            + REASON_ID + " TEXT,"
            + RET_TYPE + " TEXT,"
            + IS_CHECKED + " TEXT,"
            + SPEC + " TEXT,"
            + WEIGHING_ITEM + " TEXT,"
            + DEL_TYPE + " TEXT,"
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
        db.execSQL(CREATE_SALES_BATCH_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TEMPORARY_SALES_BATCH);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_TEMPORARY_SALES_BATCH + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_TEMPORARY_SALES_BATCH);
    }
    public static  void deleteTempTable(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_TEMPORARY_SALES_BATCH,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static  void deleteBatchTable(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_TEMPORARY_SALES_BATCH,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataAll(String itemId, String spec) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMPORARY_SALES_BATCH +" WHERE " +  ITEM_ID + "= ? and "+SPEC + "=?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,spec});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatchUomId(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setTransType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchData(String itemId, String spec) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMPORARY_SALES_BATCH +" WHERE " +  ITEM_ID + "= ? and "+SPEC + "=?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,spec});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setTransType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayList>getAllBatchDataFG(String itemId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMPORARY_SALES_BATCH +" WHERE " +  ITEM_ID + "= ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataSerialforSales(String itemId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_SALES_BATCH +" WHERE " +  ITEM_ID + "= ? and ret_Type='FC'  and  "+SPEC + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_TEMPORARY_SALES_BATCH +" WHERE " +  ITEM_ID + "= ? and  "+SPEC + " = ?";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,"S"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setTransType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataPaginationSerialforSales(String itemId,int count) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_SALES_BATCH +" WHERE " +  ITEM_ID + "= ? and ret_Type='FC'  and  "+SPEC + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_TEMPORARY_SALES_BATCH +" WHERE " +  ITEM_ID + "= ? and  "+SPEC + " = ? LIMIT 200 OFFSET ("+count+" - 1) * 200 ";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,"S"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setTransType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataSerialforPromo(String itemId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMPORARY_SALES_BATCH +" WHERE " +  ITEM_ID + "= ? and ret_Type='FG'  and "+SPEC + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,"S"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setTransType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataPaginationSerialforPromo(String itemId, int count) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMPORARY_SALES_BATCH +" WHERE " +  ITEM_ID + "= ? and ret_Type='FG'  and "+SPEC + " = ? LIMIT 200 OFFSET ("+count+" - 1) * 200";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,"S"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setTransType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataSerialforFoc(String itemId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMPORARY_SALES_BATCH +" WHERE " +  ITEM_ID + "= ? and ret_Type='FC'  and "+SPEC + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,"S"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setTransType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataForInvoice() {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_SALES_BATCH;
        String selectQuery = "SELECT * FROM " + TABLE_TEMPORARY_SALES_BATCH + " WHERE " + LI_QTY + " > 0";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setTransType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static int insertAllBatchDataSl(ArrayList<BatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
                db.execSQL("delete from "+ TABLE_TEMPORARY_SALES_BATCH +" where dsp_serial_id = " + model.get(i).getDspSerialId());
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(BATCH_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_UOM, model.get(i).getBatchUomId());
                values.put(LI_QTY, model.get(i).getLiQty());
                values.put(SYS_QTY, model.get(i).getSysQty());
                values.put(DSP_DETAIL_ID, model.get(i).getDspDetailId());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(REASON_ID, "");
                values.put(RET_TYPE, model.get(i).getTransType());
                if(model.get(i).getSpec().equals("S")){
                    if(model.get(i).getLiQty().equals("1")) {
                        values.put(IS_CHECKED, "Y");
                    }
                    else {
                        values.put(IS_CHECKED, "N");
                    }
                }
                values.put(SPEC, model.get(i).getSpec());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                insertNo = (int) db.insert(TABLE_TEMPORARY_SALES_BATCH, null, values);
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
    public static int insertAllBatchDataDl(ArrayList<BatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
                db.execSQL("delete from "+ TABLE_TEMPORARY_SALES_BATCH +" where dsp_serial_id = " + model.get(i).getDspSerialId() +
                        " AND del_Type = '" + model.get(i).getDelType() + "'");
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(BATCH_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_UOM, model.get(i).getBatchUomId());
                values.put(LI_QTY, model.get(i).getLiQty());
                values.put(SYS_QTY, model.get(i).getSysQty());
                values.put(DSP_DETAIL_ID, model.get(i).getDspDetailId());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(REASON_ID, "");
                values.put(RET_TYPE, model.get(i).getTransType());
                values.put(DEL_TYPE, model.get(i).getDelType());
                if(model.get(i).getSpec().equals("S")){
                    if(model.get(i).getLiQty().equals("1")) {
                        values.put(IS_CHECKED, "Y");
                    }
                    else {
                        values.put(IS_CHECKED, "N");
                    }
                }
                values.put(SPEC, model.get(i).getSpec());
                values.put(WEIGHING_ITEM, model.get(i).getWeighingItem());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                insertNo = (int) db.insert(TABLE_TEMPORARY_SALES_BATCH, null, values);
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
    public static int insertAllBatchData(ArrayList<BatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
                db.execSQL("delete from "+ TABLE_TEMPORARY_SALES_BATCH +" where dsp_serial_id = " + model.get(i).getDspSerialId());
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(BATCH_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_UOM, model.get(i).getBatch_Uom());
                values.put(LI_QTY, model.get(i).getLiQty());
                values.put(SYS_QTY, model.get(i).getSysQty());
                values.put(DSP_DETAIL_ID, model.get(i).getDspDetailId());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(REASON_ID, "");
                values.put(RET_TYPE, model.get(i).getTransType());
                if(model.get(i).getSpec().equals("S")){
                    if(model.get(i).getLiQty().equals("1")) {
                        values.put(IS_CHECKED, "Y");
                    }
                    else {
                        values.put(IS_CHECKED, "N");
                    }
                }
                values.put(SPEC, model.get(i).getSpec());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                insertNo = (int) db.insert(TABLE_TEMPORARY_SALES_BATCH, null, values);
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
    public static int insertAllBatchDataDL(ArrayList<BatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                 db.execSQL("delete from "+ TABLE_TEMPORARY_SALES_BATCH +" where dsp_serial_id = " + model.get(i).getDspSerialId() +
                        " AND del_Type = '" + model.get(i).getDelType() + "'");
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(BATCH_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_UOM, model.get(i).getBatch_Uom());
                values.put(LI_QTY, model.get(i).getLiQty());
                values.put(SYS_QTY, model.get(i).getSysQty());
                values.put(DSP_DETAIL_ID, model.get(i).getDspDetailId());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(REASON_ID, "");
                values.put(RET_TYPE, model.get(i).getTransType());
                values.put(DEL_TYPE, model.get(i).getDelType());
                if(model.get(i).getSpec().equals("S")){
                    if(model.get(i).getLiQty().equals("1")) {
                        values.put(IS_CHECKED, "Y");
                    }
                    else {
                        values.put(IS_CHECKED, "N");
                    }
                }
                values.put(SPEC, model.get(i).getSpec());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                insertNo = (int) db.insert(TABLE_TEMPORARY_SALES_BATCH, null, values);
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
    public static int insertAllFgBatchData(ArrayList<BatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
                db.execSQL("delete from "+ TABLE_TEMPORARY_SALES_BATCH +" where dsp_serial_id = " + model.get(i).getDspSerialId());
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(BATCH_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_UOM, model.get(i).getBatchUomId());
                values.put(LI_QTY, model.get(i).getLiQty());
                values.put(SYS_QTY, model.get(i).getSysQty());
                values.put(DSP_DETAIL_ID, model.get(i).getDspDetailId());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(REASON_ID, "");
                values.put(RET_TYPE, model.get(i).getTransType());
                if(model.get(i).getSpec().equals("S")){
                    if(model.get(i).getLiQty().equals("1")) {
                        values.put(IS_CHECKED, "Y");
                    }
                    else {
                        values.put(IS_CHECKED, "N");
                    }
                }
                values.put(SPEC, model.get(i).getSpec());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                insertNo = (int) db.insert(TABLE_TEMPORARY_SALES_BATCH, null, values);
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

    public static int insertAllFgBatchDataSingle(BatchArrayList model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            //for (int i = 0; i < model.size(); i++)
            {
                ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
                db.execSQL("delete from "+ TABLE_TEMPORARY_SALES_BATCH +" where dsp_serial_id = " + model.getDspSerialId());
                values.put(ITEM_ID, model.getItemId());
                values.put(BATCH_NO, model.getBatch_Code());
                values.put(BATCH_DATE, model.getBatch_Date());
                values.put(BATCH_UOM, model.getBatchUomId());
                values.put(LI_QTY, model.getLiQty());
                values.put(SYS_QTY, model.getSysQty());
                values.put(DSP_DETAIL_ID, model.getDspDetailId());
                values.put(DSP_SERIAL_ID, model.getDspSerialId());
                values.put(REASON_ID, "");
                values.put(RET_TYPE, model.getTransType());
                if(model.getSpec().equals("S")){
                    if(model.getLiQty().equals("1")) {
                        values.put(IS_CHECKED, "Y");
                    }
                    else {
                        values.put(IS_CHECKED, "N");
                    }
                }
                values.put(SPEC, model.getSpec());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                insertNo = (int) db.insert(TABLE_TEMPORARY_SALES_BATCH, null, values);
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

    public static int insertAllBatchData(String ItemId,String Spec,String batchDate,String batchCode,String batchUom, String Li_qty,String SysQty,String AdjQty,String dsp_id) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            String sql = "DELETE FROM " + TABLE_TEMPORARY_SALES_BATCH + " WHERE batch_no = ? AND item_id = ?";
            db.execSQL(sql, new Object[]{batchCode, ItemId});
            values.put(ITEM_ID, ItemId);
            values.put(SPEC, Spec);
            values.put(BATCH_NO,batchCode);
            values.put(LI_QTY, Li_qty);
            values.put(DSP_SERIAL_ID, dsp_id);
            values.put(BATCH_DATE, batchDate);
            values.put(BATCH_UOM,batchUom );
            values.put(SYS_QTY,SysQty);
            values.put(ADJ_QTY, AdjQty);

            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            insertNo = (int) db.insert(TABLE_TEMPORARY_SALES_BATCH, null, values);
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


    public static void update_Total_qty(String batchCode,String Li_qty,String dsp_id) {
        int status = -1;
        int insertNo = 0;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(LI_QTY, Li_qty );
        values.put(BATCH_NO, batchCode );
        // updating row

        insertNo = (int)db.update(TABLE_TEMPORARY_SALES_BATCH, values, BATCH_NO + " = ? and " +DSP_SERIAL_ID + " = ? " , new String[]{batchCode,dsp_id});
        db.close();
        //return status;
    }
//    public static void update_Total_qty_serial(String batchCode,String Li_qty,String batchId,String isChecked) {
//        int status = -1;
//        int insertNo = 0;
//        final SQLiteDatabase db = open();
//        ContentValues values = new ContentValues();
//        values.put(LI_QTY, Li_qty );
//        values.put(IS_CHECKED, isChecked);
//        // updating row
//
//        insertNo = (int)db.update(TABLE_SALES_BATCH, values, BATCH_NO + " = ? and " +DSP_SERIAL_ID + " = ? " , new String[]{batchCode,batchId});
//        db.close();
//        //return status;
//    }
public static void update_Total_qty_serial(String batchCode, String Li_qty, String batchId, String isChecked) {
    // Open the database
    final SQLiteDatabase db = open();

    try {
        // Create a ContentValues object to hold the updated values
        ContentValues values = new ContentValues();
        values.put(LI_QTY, Li_qty);
        values.put(IS_CHECKED, isChecked);

        // Update the row in the table where batchCode and batchId match
        int rowsUpdated = db.update(
                TABLE_TEMPORARY_SALES_BATCH,
                values,
                BATCH_NO + " = ?",
                new String[]{batchCode}
        );

        // Optionally, log or use the number of rows updated
        Log.d("DatabaseUpdate", "Rows updated: " + rowsUpdated);
    } catch (Exception e) {
        Log.e("DatabaseUpdateError", "Error updating database", e);
    } finally {
        // Ensure the database is closed to avoid leaks
        db.close();
    }
}
    public static void update_Total_qty_serial_promo(String batchCode,String Li_qty,String batchId,String isChecked) {
        int status = -1;
        int insertNo = 0;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(LI_QTY, Li_qty );
        values.put(IS_CHECKED, isChecked);
        values.put(RET_TYPE, "FG");
        // updating row

        insertNo = (int)db.update(TABLE_TEMPORARY_SALES_BATCH, values, BATCH_NO + " = ? and " +DSP_SERIAL_ID + " = ? " , new String[]{batchCode,batchId});
        db.close();
        //return status;
    }

    @SuppressLint("Range")
    public static int IsItemExits(String itemId, String lineNumber, String dspId) {

        int isItemExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMPORARY_SALES_BATCH + " WHERE " + ITEM_ID + " = ? and "+LINE_NUMBER + " =? and "+DSP_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,lineNumber,dspId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isItemExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(ITEM_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        //  db.close();
        return isItemExits;
    }

    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataFC(String itemId, String spec) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMPORARY_SALES_BATCH +" WHERE " +  ITEM_ID + "= ? and ret_type='FC' and "+SPEC + "=?" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,spec});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setTransType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }


    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchUploadData(String dspId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMPORARY_SALES_BATCH +" WHERE " + DSP_ID  + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dspId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setLineNumber(cursor.getString(cursor.getColumnIndex(LINE_NUMBER)));
                data.setTransType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    @SuppressLint("Range")
    public static int IsItemExistsInDb(String prdID) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_TEMPORARY_SALES_BATCH + " WHERE " + ITEM_ID + " = ? "  ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{prdID});


        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(ITEM_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }
    @SuppressLint("Range")
    public static int IsItemExistsInDbReason(String prdID) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_TEMPORARY_SALES_BATCH + " WHERE " + ITEM_ID + " = ? AND " + LI_QTY + " = '0' AND " + REASON_ID + " IS NULL"  ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{prdID});


        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(ITEM_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }

    @SuppressLint("Range")
    public static int getBatchQty(String itemid, String batchno, String batchId) {

        int batch = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMPORARY_SALES_BATCH + " WHERE " + ITEM_ID + " = ? AND " + BATCH_NO + " = ? AND " + DSP_SERIAL_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemid,batchno,batchId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                batch = cursor.getInt(cursor.getColumnIndex(LI_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return batch;
    }


    @SuppressLint("Range")
    public static int getCollectedSum(String itemid) {
        int amount = 0;

            String sumQuery = "SELECT SUM(" + LI_QTY + ") TOTAL" + " FROM " + TABLE_TEMPORARY_SALES_BATCH + " WHERE " + ITEM_ID + " = ? ";


            final SQLiteDatabase db = open();
            Cursor cursor = db.rawQuery(sumQuery, new String[]{itemid});

            if (cursor != null && cursor.getColumnCount() != 0) {
                cursor.moveToFirst();
                while (!cursor.isAfterLast()) {
                    amount = cursor.getInt(cursor.getColumnIndex("TOTAL"));
                    cursor.moveToNext();
                }
                cursor.close();
            }
            db.close();
            return amount;

    }
    public static void deleteSerialRecord(String itemid,String transType,String spec) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_TEMPORARY_SALES_BATCH,ITEM_ID + " = ? and " + RET_TYPE + " = ? and " + SPEC + " = ? " ,
                new String[]{itemid,transType,spec});

        db.close();

    }

    public static void updateSerialChecked(String itemid,String batchCode,String Li_qty,String batchId,String isChecked,String spec) {
        int status = -1;
        int insertNo = 0;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(LI_QTY, Li_qty);
        values.put(IS_CHECKED, isChecked);
        // updating row

        insertNo = (int)db.update(TABLE_TEMPORARY_SALES_BATCH, values, ITEM_ID + " = ? and " + DSP_SERIAL_ID + " = ? and " + BATCH_NO + " = ? and " + SPEC + " = ? " , new String[]{itemid,batchId,batchCode,spec});
        db.close();
        //return status;
    }
    public static void updateSerialCheckednew(String itemid,String batchCode,String Li_qty,String isChecked,String spec) {
        int status = -1;
        int insertNo = 0;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(LI_QTY, Li_qty);
        values.put(IS_CHECKED, isChecked);
        // updating row

        insertNo = (int)db.update(TABLE_TEMPORARY_SALES_BATCH, values, ITEM_ID + " = ?  and " + BATCH_NO + " = ? and " + SPEC + " = ? " , new String[]{itemid,batchCode,spec});
        db.close();
        //return status;
    }
    public static  void deleteDetail(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_TEMPORARY_SALES_BATCH,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static String getLiQty(String btNumber,String itemId,String batchId,String rettype) {
        String qty = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMPORARY_SALES_BATCH + " WHERE " + BATCH_NO + "= ? and " + ITEM_ID + " = ? and " + DSP_SERIAL_ID + " = ? and " + SPEC + " = ? and " + RET_TYPE + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{btNumber,itemId,batchId,"Y",rettype});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(LI_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }
    public static void update_Total_qty(String itemId,String Li_qty,String batchCode,String SerialId) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(LI_QTY, Li_qty);
        // updating row

        db.update(TABLE_TEMPORARY_SALES_BATCH, values, ITEM_ID + " = ? AND " + BATCH_NO + " = ? AND " + DSP_SERIAL_ID + " = ?", new String[]{itemId,batchCode,SerialId});
        db.close();
        //return status;
    }
    public static void update_Total_qtyDl(String itemId,String Li_qty,String batchCode,String SerialId,String delType) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(LI_QTY, Li_qty);
        // updating row

        db.update(TABLE_TEMPORARY_SALES_BATCH, values, ITEM_ID + " = ? AND " + BATCH_NO + " = ? AND " + DSP_SERIAL_ID + " = ? AND " + DEL_TYPE + " = ?", new String[]{itemId,batchCode,SerialId,delType});
        db.close();
        //return status;
    }
    public static String getDelLiQty(String btNumber,String itemId,String batchId,String rettype,String delType) {
        String qty = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMPORARY_SALES_BATCH + " WHERE " + BATCH_NO + "= ? and " + ITEM_ID + " = ? and " + DSP_SERIAL_ID + " = ? and " + SPEC + " = ? and " + RET_TYPE + " = ? and " + DEL_TYPE + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{btNumber,itemId,batchId,"Y",rettype,delType});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(LI_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDeliveryData(String itemId, String spec,String delType) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMPORARY_SALES_BATCH +" WHERE " +  ITEM_ID + "= ? and "+SPEC + "=? and "+DEL_TYPE + "=?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,spec,delType});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setTransType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setDelType(cursor.getString(cursor.getColumnIndex(DEL_TYPE)));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

}

