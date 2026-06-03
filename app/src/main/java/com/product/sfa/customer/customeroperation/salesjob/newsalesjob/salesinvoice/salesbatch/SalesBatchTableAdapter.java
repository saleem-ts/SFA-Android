package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;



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


public class  SalesBatchTableAdapter {
    private static final String TAG = "DBDeliveryBatchAdapters";

    //Table Name
    private static final String TABLE_SALES_BATCH = "tb_sales_batch";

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
    private static final String PRM_ID = "Prm_Id";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String RET_TYPE = "ret_Type";
    private static final String DEL_TYPE = "del_Type";
    private static final String WEIGHING_ITEM = "weighing_item";

    //Create table query
    private static final String CREATE_SALES_BATCH_TABLE = "CREATE TABLE " + TABLE_SALES_BATCH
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
            + PRM_ID + " TEXT,"
            + DEL_TYPE + " TEXT,"
            + WEIGHING_ITEM + " TEXT,"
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
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SALES_BATCH);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_SALES_BATCH + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_SALES_BATCH);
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
                db.execSQL("delete from "+ TABLE_SALES_BATCH +" where dsp_serial_id = " + model.get(i).getDspSerialId());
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
                insertNo = (int) db.insert(TABLE_SALES_BATCH, null, values);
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
    public static int insertAllSerialData(ArrayList<BatchArrayList> model,String delType) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
                db.execSQL("delete from "+ TABLE_SALES_BATCH +" where dsp_serial_id = " + model.get(i).getDspSerialId());
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(BATCH_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_UOM, model.get(i).getBatchUomId());
                values.put(LI_QTY, model.get(i).getLiQty());
                values.put(SYS_QTY, model.get(i).getSysQty());
                values.put(DSP_DETAIL_ID, model.get(i).getDspDetailId());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(REASON_ID, "");
                values.put(RET_TYPE, "SL");
                if(model.get(i).getSpec().equals("S")){
                    if(model.get(i).getLiQty().equals("1")) {
                        values.put(IS_CHECKED, "Y");
                    }
                    else {
                        values.put(IS_CHECKED, "N");
                    }
                }
                values.put(SPEC, model.get(i).getSpec());
                values.put(DEL_TYPE, delType);
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                insertNo = (int) db.insert(TABLE_SALES_BATCH, null, values);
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
    public static int insertAllDeliveryBatchData(ArrayList<BatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
                db.execSQL("delete from "+ TABLE_SALES_BATCH +" where dsp_serial_id = " + model.get(i).getDspSerialId() +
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
                if(model.get(i).getSpec().equals("S")){
                    if(model.get(i).getLiQty().equals("1")) {
                        values.put(IS_CHECKED, "Y");
                    }
                    else {
                        values.put(IS_CHECKED, "N");
                    }
                }
                values.put(SPEC, model.get(i).getSpec());
                values.put(DEL_TYPE, model.get(i).getDelType());
                values.put(WEIGHING_ITEM, model.get(i).getWeighingItem());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                insertNo = (int) db.insert(TABLE_SALES_BATCH, null, values);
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
            db.delete(TABLE_SALES_BATCH,null,null);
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
            db.delete(TABLE_SALES_BATCH,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static  void deleteBatchTable(SQLiteDatabase db){




            db.delete(TABLE_SALES_BATCH,null,null);


        // db.close();
    }

    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchData(String itemId, String spec) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_BATCH +" WHERE " +  ITEM_ID + "= ? and "+SPEC + "=?";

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
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayList>getBatchQty(String itemId, String spec) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT li_qty FROM " + TABLE_SALES_BATCH +" WHERE " +  ITEM_ID + "= ? and "+SPEC + "=?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,spec});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayList>getBatchQtyNew(String itemId, String spec, String delType) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT li_qty FROM " + TABLE_SALES_BATCH +" WHERE " +  ITEM_ID + "= ? and "+SPEC + "=? and "+ DEL_TYPE + "=?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,spec,delType});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDeliveryData(String itemId, String spec,String delType) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_BATCH +" WHERE " +  ITEM_ID + "= ? and "+SPEC + "=? and "+DEL_TYPE + "=?";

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



    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataFG(String itemId, String spec) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_BATCH +" WHERE " +  ITEM_ID + "= ? and ret_type='FG' and "+SPEC + "=?";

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
    public static ArrayList<BatchArrayList> getAllBatchDataFGNew(String itemId, String spec, String prmId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();

        String selectQuery = "SELECT * FROM " + TABLE_SALES_BATCH +
                " WHERE item_id = ? AND ret_type = 'FG' AND spec = ?" +
                " AND batch_no NOT IN (" +
                "SELECT batch_no FROM " + TABLE_SALES_BATCH +
                " WHERE spec = ? AND is_checked = 'Y' AND (" +
                "ret_type IN ('FC', 'SL') OR (ret_type = 'FG' AND Prm_Id != ?)" +
                ")" +
                ")";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, spec, spec, prmId});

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
    public static ArrayList<BatchArrayList>getAllBatchDataCheck(String itemId, String spec) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_BATCH +" WHERE " +  ITEM_ID + "= ? and "+SPEC + "=? and "+LI_QTY + ">0 ";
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
    public static ArrayList<BatchArrayList>getAllBatchDataSerial(String itemId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_BATCH +" WHERE " +  ITEM_ID + "= ? and   "+SPEC + " = ?";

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
        if (db != null && db.isOpen()) {
            db.close();
        }
//        db.close();
        return model;
    }

    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataSerialforSales(String itemId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_SALES_BATCH +" WHERE " +  ITEM_ID + "= ? and ret_Type='FC'  and  "+SPEC + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_SALES_BATCH +" WHERE " +  ITEM_ID + "= ? and  "+SPEC + " = ?";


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
//        String selectQuery = "SELECT * FROM " + TABLE_SALES_BATCH +" WHERE " +  ITEM_ID + "= ? and  "+SPEC + " = ? LIMIT 200 OFFSET ("+count+" - 1) * 200 ";

//        String selectQuery = "SELECT S.batch_no,S.batch_date,S.batch_uom,S.li_qty,S.sys_qty,S.dsp_detail_id,S.dsp_serial_id,S.ret_type,ifnull(T.checked,S.is_checked) as is_checked,S.item_id FROM  tb_sales_batch S left outer join tb_Temp_Serial_Sales T on "+
//        " T.item_id=S.item_id and T.batch_no=S.batch_no WHERE S.item_id='"+itemId+"' and (S.ret_type = 'SL' OR S.ret_type IS NULL)  and S.spec='S' LIMIT 200 OFFSET ("+count+" - 1) * 200 ";


//        String selectQuery = " SELECT S.batch_no, S.batch_date, S.batch_uom, S.li_qty, S.sys_qty, S.dsp_detail_id, S.dsp_serial_id, S.ret_type, IFNULL(T.checked, S.is_checked) AS is_checked, S.item_id " +
//                " FROM tb_sales_batch S LEFT OUTER JOIN tb_Temp_Serial_Sales T ON T.item_id = S.item_id AND T.batch_no = S.batch_no " +
//                " WHERE S.item_id = '"+itemId+"' " +
//                " AND S.spec = 'S' " +
//                " AND (S.ret_type = 'SL' OR S.ret_type IS NULL OR (S.ret_type = 'FG' AND IFNULL(T.checked, S.is_checked) = 'Y')) " +
//                " AND NOT (S.ret_type = 'FC' AND IFNULL(T.checked, S.is_checked) = 'Y') " +
//                " LIMIT 200 OFFSET ("+count+" - 1) * 200 ";
        String selectQuery = " SELECT S.batch_no, S.batch_date, S.batch_uom, S.li_qty, S.sys_qty, S.dsp_detail_id, S.dsp_serial_id, S.ret_type, IFNULL(T.checked, S.is_checked) AS is_checked, S.item_id " +
                " FROM tb_sales_batch S LEFT OUTER JOIN tb_Temp_Serial_Sales T ON T.item_id = S.item_id AND T.batch_no = S.batch_no " +
                " WHERE S.item_id = '"+itemId+"' " +
                " AND S.spec = 'S' " +
                " AND (S.ret_type = 'SL' OR S.ret_type IS NULL OR (S.ret_type = 'FG' AND IFNULL(T.checked, S.is_checked) = 'Y') OR (S.ret_type = 'FC' AND IFNULL(T.checked, S.is_checked) = 'N')) " +
                " LIMIT 200 OFFSET ("+count+" - 1) * 200 ";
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
                data.setTransType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));
                data.setChecked(cursor.getString(cursor.getColumnIndex("is_checked")));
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
    public static ArrayList<BatchArrayList>getAllBatchDataPaginationSerialfordelivery(String itemId,int count) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_SALES_BATCH +" WHERE " +  ITEM_ID + "= ? and ret_Type='FC'  and  "+SPEC + " = ?";
//        String selectQuery = "SELECT * FROM " + TABLE_SALES_BATCH +" WHERE " +  ITEM_ID + "= ? and  "+SPEC + " = ? LIMIT 200 OFFSET ("+count+" - 1) * 200 ";
        String selectQuery = "SELECT S.batch_no,S.batch_date,S.batch_uom,S.li_qty,S.sys_qty,S.dsp_detail_id,S.dsp_serial_id,S.ret_type,ifnull(T.is_checked,S.is_checked) as is_checked,S.item_id FROM  tb_sales_batch S left outer join tb_Temp_Serial_Adjust_Delivery T on "+
        " T.item_id=S.item_id and T.batch_no=S.batch_no WHERE S.item_id='"+itemId+"' and S.spec='S' LIMIT 200 OFFSET ("+count+" - 1) * 200 ";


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
                data.setTransType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));
                data.setChecked(cursor.getString(cursor.getColumnIndex("is_checked")));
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
    public static ArrayList<BatchArrayList>getAllBatchDataPaginationSerialfordelivery2(String itemId,int count,String delType) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_SALES_BATCH +" WHERE " +  ITEM_ID + "= ? and ret_Type='FC'  and  "+SPEC + " = ?";
//        String selectQuery = "SELECT * FROM " + TABLE_SALES_BATCH +" WHERE " +  ITEM_ID + "= ? and  "+SPEC + " = ? LIMIT 200 OFFSET ("+count+" - 1) * 200 ";
//        String selectQuery = "SELECT S.batch_no,S.batch_date,S.batch_uom,S.li_qty,S.sys_qty,S.dsp_detail_id,S.dsp_serial_id,S.ret_type,S.del_Type,ifnull(T.is_checked,S.is_checked) as is_checked,S.item_id FROM  tb_sales_batch S left outer join tb_Temp_Serial_Adjust_Delivery T on "+
//                " T.item_id=S.item_id and T.batch_no=S.batch_no WHERE S.item_id='"+itemId+"' and S.spec='S' LIMIT 200 OFFSET ("+count+" - 1) * 200 ";
        String selectQuery = "SELECT S.batch_no, S.batch_date, S.batch_uom, S.li_qty, S.sys_qty, S.dsp_detail_id, " +
                "S.dsp_serial_id, S.ret_type, S.del_Type, IFNULL(T.is_checked, S.is_checked) AS is_checked, S.item_id " +
                "FROM tb_sales_batch S " +
                "LEFT OUTER JOIN tb_Temp_Serial_Adjust_Delivery T " +
                "ON T.item_id = S.item_id AND T.batch_no = S.batch_no " +
                "WHERE S.item_id = '" + itemId + "' AND S.spec = 'S' " +
                "AND NOT (S.del_Type != '" + delType + "' AND IFNULL(T.is_checked, S.is_checked) = 'Y') " +
                "LIMIT 200 OFFSET (" + count + " - 1) * 200";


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
                data.setTransType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));
                data.setChecked(cursor.getString(cursor.getColumnIndex("is_checked")));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setDelType(cursor.getString(cursor.getColumnIndex(DEL_TYPE)));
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
        String selectQuery = "SELECT * FROM " + TABLE_SALES_BATCH +" WHERE " +  ITEM_ID + "= ? and ret_Type='FG'  and "+SPEC + " = ?";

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
        //String selectQuery = "SELECT * FROM " + TABLE_SALES_BATCH +" WHERE " +  ITEM_ID + "= ? and ret_Type='FG'  and "+SPEC + " = ? LIMIT 200 OFFSET ("+count+" - 1) * 200";
        String selectQuery = "SELECT S.batch_no,S.batch_date,S.batch_uom,S.li_qty,S.sys_qty,S.dsp_detail_id,S.dsp_serial_id,S.ret_type,ifnull(T.checked,S.is_checked) as is_checked,S.item_id FROM  tb_sales_batch S left outer join tb_Temp_Serial_Sales T on "+
                " T.item_id=S.item_id and T.batch_no=S.batch_no WHERE S.item_id='"+itemId+"'  and S.ret_Type='FG' and S.spec='S' LIMIT 200 OFFSET ("+count+" - 1) * 200 ";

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
                data.setTransType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));
                data.setChecked(cursor.getString(cursor.getColumnIndex("is_checked")));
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
    public static ArrayList<BatchArrayList> getAllFGSerialataPaginationSerialforPromo(String itemId, int count, String spec, String prmId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();

        String selectQuery = "SELECT S.batch_no, S.batch_date, S.batch_uom, S.li_qty, S.sys_qty, S.dsp_detail_id, " +
                "S.dsp_serial_id, S.ret_type, IFNULL(T.checked, S.is_checked) as is_checked, S.item_id " +
                "FROM tb_sales_batch S " +
                "LEFT OUTER JOIN tb_Temp_Serial_Sales T ON T.item_id = S.item_id AND T.batch_no = S.batch_no " +
                "WHERE S.item_id = '" + itemId + "' " +
                "AND S.ret_Type = 'FG' " +
                "AND S.spec = '" + spec + "' " +
                "AND S.batch_no NOT IN (" +
                "SELECT batch_no FROM tb_sales_batch " +
                "WHERE spec = '" + spec + "' " +
                "AND is_checked = 'Y' " +
                "AND (" +
                "ret_Type IN ('FC', 'SL') " +
                "OR (ret_Type = 'FG' AND Prm_Id != '" + prmId + "')" +
                ")" +
                ") " +
                "LIMIT 200 OFFSET (" + count + " - 1) * 200";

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
                data.setTransType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));
                data.setChecked(cursor.getString(cursor.getColumnIndex("is_checked")));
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
    public static ArrayList<BatchArrayList> getAllSerialDataPaginationforPromo(String itemId, String prmId, int count) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        final SQLiteDatabase db = open();

        // Step 1: Check if passed Prm_Id has any is_checked = 'Y'
        boolean hasCheckedPromo = false;
        String checkPromoQuery = "SELECT COUNT(*) FROM tb_sales_batch " +
                "WHERE Prm_Id = ? AND is_checked = 'Y' AND item_id = ? AND ret_type = 'FG' AND spec = 'S'";
        Cursor promoCursor = db.rawQuery(checkPromoQuery, new String[]{prmId, itemId});
        if (promoCursor != null) {
            if (promoCursor.moveToFirst()) {
                hasCheckedPromo = promoCursor.getInt(0) > 0;
            }
            promoCursor.close();
        }

        // Step 2: Write the final select query
        String selectQuery;
        String[] args;

        if (hasCheckedPromo) {
            // ✅ Promo has checked rows
            selectQuery = "SELECT S.batch_no, S.batch_date, S.batch_uom, S.li_qty, S.sys_qty, " +
                    "S.dsp_detail_id, S.dsp_serial_id, S.ret_type, " +
                    "IFNULL(T.checked, S.is_checked) AS is_checked, S.item_id " +
                    "FROM tb_sales_batch S " +
                    "LEFT OUTER JOIN tb_Temp_Serial_Sales T ON T.item_id = S.item_id AND T.batch_no = S.batch_no " +
                    "WHERE S.item_id = ? AND S.ret_type = 'FG' AND S.spec = 'S' AND (" +
                    "(S.Prm_Id = ? AND IFNULL(T.checked, S.is_checked) = 'Y') OR " +
                    "(S.Prm_Id IS NULL OR S.Prm_Id = '') AND IFNULL(T.checked, S.is_checked) = 'N') " +
                    "LIMIT 200 OFFSET (? - 1) * 200";
            args = new String[]{itemId, prmId, String.valueOf(count)};
        } else {
            // ❌ Promo has NO checked rows
            selectQuery = "SELECT S.batch_no, S.batch_date, S.batch_uom, S.li_qty, S.sys_qty, " +
                    "S.dsp_detail_id, S.dsp_serial_id, S.ret_type, " +
                    "IFNULL(T.checked, S.is_checked) AS is_checked, S.item_id " +
                    "FROM tb_sales_batch S " +
                    "LEFT OUTER JOIN tb_Temp_Serial_Sales T ON T.item_id = S.item_id AND T.batch_no = S.batch_no " +
                    "WHERE S.item_id = ? AND S.ret_type = 'FG' AND S.spec = 'S' AND " +
                    "(S.Prm_Id IS NULL OR S.Prm_Id = '') AND IFNULL(T.checked, S.is_checked) = 'N' " +
                    "LIMIT 200 OFFSET (? - 1) * 200";
            args = new String[]{itemId, String.valueOf(count)};
        }

        // Step 3: Execute and collect results
        Cursor cursor = db.rawQuery(selectQuery, args);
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
                data.setChecked(cursor.getString(cursor.getColumnIndex("is_checked")));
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
    public static ArrayList<BatchArrayList>getAllBatchDataSerialforFoc(String itemId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_BATCH +" WHERE " +  ITEM_ID + "= ? and ret_Type='FC'  and "+SPEC + " = ?";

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
    public static ArrayList<BatchArrayList>getAllBatchDataPaginationSerialforFoc(String itemId, int count) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
       // String selectQuery = "SELECT * FROM " + TABLE_SALES_BATCH +" WHERE " +  ITEM_ID + "= ? and ret_Type='FC'  and "+SPEC + " = ? LIMIT 200 OFFSET ("+count+" - 1) * 200";

//        String selectQuery = "SELECT S.batch_no,S.batch_date,S.batch_uom,S.li_qty,S.sys_qty,S.dsp_detail_id,S.dsp_serial_id,S.ret_type,ifnull(T.checked,S.is_checked) as is_checked,S.item_id FROM  tb_sales_batch S left outer join tb_Temp_Serial_Sales T on "+
//                " T.item_id=S.item_id and T.batch_no=S.batch_no WHERE S.item_id='"+itemId+"' and S.spec='S'  AND NOT (S.ret_type = 'SL' AND COALESCE(T.checked, S.is_checked) = 'Y')   "+
//                " LIMIT 200 OFFSET ("+count+" - 1) * 200 ";

        String selectQuery = " SELECT S.batch_no, S.batch_date, S.batch_uom, S.li_qty, S.sys_qty, S.dsp_detail_id, S.dsp_serial_id, S.ret_type, IFNULL(T.checked, S.is_checked) AS is_checked, S.item_id "+
                " FROM tb_sales_batch S LEFT OUTER JOIN tb_Temp_Serial_Sales T ON T.item_id = S.item_id AND T.batch_no = S.batch_no "+
                " WHERE S.item_id = '"+itemId+"' AND S.spec = 'S' " +
                " AND (S.ret_type = 'FC' OR S.ret_type IS NULL OR (S.ret_type = 'SL' AND IFNULL(T.checked, S.is_checked) = 'N') OR (S.ret_type = 'FG' AND IFNULL(T.checked, S.is_checked) = 'N')) "+
                " LIMIT 200 OFFSET ("+count+" - 1) * 200 ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        Log.d("selectQueryFOC",selectQuery);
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
                data.setChecked(cursor.getString(cursor.getColumnIndex("is_checked")));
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
    public static ArrayList<BatchArrayList>getAllBatchDataForInvoice() {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_SALES_BATCH;
        String selectQuery =  "SELECT * FROM " + TABLE_SALES_BATCH +
                " WHERE CAST(" + LI_QTY + " AS REAL) > 0";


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
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataForInvoice(SQLiteDatabase db) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_SALES_BATCH;
        String selectQuery =  "SELECT * FROM " + TABLE_SALES_BATCH +
                " WHERE CAST(" + LI_QTY + " AS REAL) > 0";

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
        // db.close();
        return model;
    }

    public static void update_Total_qty(String batchCode,String Li_qty,String batchId) {
        int status = -1;
        int insertNo = 0;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(LI_QTY, Li_qty );
        // updating row

        insertNo = (int)db.update(TABLE_SALES_BATCH, values, BATCH_NO + " = ? and " +DSP_SERIAL_ID + " = ? " , new String[]{batchCode,batchId});
        db.close();
        //return status;
    }

    public static void update_Total_qtyNw(String batchCode,String Li_qty,String batchId,String retType) {
        int status = -1;
        int insertNo = 0;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(LI_QTY, Li_qty );
        if (Double.parseDouble(Li_qty)>0){
            values.put(RET_TYPE, retType );
        }
        else{
            values.put(RET_TYPE, "" );
        }
        // updating row

        insertNo = (int)db.update(TABLE_SALES_BATCH, values, BATCH_NO + " = ? and " +DSP_SERIAL_ID + " = ? " , new String[]{batchCode,batchId});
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
public static void update_Total_qty_serial_foc(String batchCode, String Li_qty, String batchId, String isChecked,String transtype) {
    // Open the database
    final SQLiteDatabase db = open();

    try {
        // Create a ContentValues object to hold the updated values
        ContentValues values = new ContentValues();
        values.put(LI_QTY, Li_qty);
        values.put(IS_CHECKED, isChecked);
        if (isChecked.equals("Y")){
        values.put(RET_TYPE, "FC");}
        else{
            values.put(RET_TYPE, "");
        }

        // Update the row in the table where batchCode and batchId match
        int rowsUpdated = db.update(
                TABLE_SALES_BATCH,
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



    public static void update_Total_qty_serial_promofreegood(String batchCode, String Li_qty, String batchId, String isChecked,String transtype,String prmId) {
        // Open the database
        final SQLiteDatabase db = open();

        try {
            // Create a ContentValues object to hold the updated values
            ContentValues values = new ContentValues();
            values.put(LI_QTY, Li_qty);
            values.put(IS_CHECKED, isChecked);
            values.put(RET_TYPE, "FG");
            values.put(PRM_ID, prmId);

            // Update the row in the table where batchCode and batchId match
            int rowsUpdated = db.update(
                    TABLE_SALES_BATCH,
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
                TABLE_SALES_BATCH,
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
public static void update_Total_qty_serialNw(String batchCode, String Li_qty, String batchId, String isChecked, String transType) {
    // Open the database
    final SQLiteDatabase db = open();

    try {
        // Create a ContentValues object to hold the updated values
        ContentValues values = new ContentValues();
        values.put(LI_QTY, Li_qty);
        values.put(IS_CHECKED, isChecked);
        if (isChecked.equals("Y")){
            values.put(RET_TYPE, transType);
        }
        else{
            values.put(RET_TYPE, "");
        }

        // Update the row in the table where batchCode and batchId match
        int rowsUpdated = db.update(
                TABLE_SALES_BATCH,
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
    public static void update_Total_qty_serialNwDelivery(String batchCode, String Li_qty, String batchId, String isChecked, String transType,String delType) {
        // Open the database
        final SQLiteDatabase db = open();

        try {
            // Create a ContentValues object to hold the updated values
            ContentValues values = new ContentValues();
            values.put(LI_QTY, Li_qty);
            values.put(IS_CHECKED, isChecked);
            if (isChecked.equals("Y")){
                values.put(RET_TYPE, transType);
            }
            else{
                values.put(RET_TYPE, "");
            }

            // Update the row in the table where batchCode and batchId match
            int rowsUpdated = db.update(
                    TABLE_SALES_BATCH,
                    values,
                    BATCH_NO + " = ? and "+DEL_TYPE + " = ?",
                    new String[]{batchCode,delType}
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


    public static void update_batch_reset() {
        // Open the database
        final SQLiteDatabase db = open();

        try {
            // Create a ContentValues object to hold the updated values
            ContentValues values = new ContentValues();
            values.put(LI_QTY, "0");
            values.put(IS_CHECKED, "N");
            values.put(RET_TYPE, "SL");

            // Update the row in the table where batchCode and batchId match
            int rowsUpdated = db.update(
                    TABLE_SALES_BATCH,
                    values,""
                    ,
                    null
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
        values.put(IS_CHECKED, "Y");
        values.put(RET_TYPE, "FG");
        // updating row

        insertNo = (int)db.update(TABLE_SALES_BATCH, values, BATCH_NO + " = ? and " +DSP_SERIAL_ID + " = ?  and "+IS_CHECKED + " = ?" , new String[]{batchCode,batchId,isChecked});
        db.close();
        //return status;
    }

    public static void resetRemaining(String itemId, String spec,String checked,String ret_type) {
        int status = -1;
        int insertNo = 0;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(LI_QTY, "0" );
        values.put(IS_CHECKED, "N");
        values.put(RET_TYPE, ret_type);
        // updating row

        insertNo = (int)db.update(TABLE_SALES_BATCH, values, ITEM_ID + " = ? and " +SPEC + " = ?  and "+IS_CHECKED + " = ?" , new String[]{itemId,spec,checked});
        db.close();
        //return status;
    }

    public static void resetRemainingSales(String itemId, String spec, String checked, String ret_type) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(LI_QTY, "0");
        values.put(IS_CHECKED, "N");
        values.put(RET_TYPE, ret_type);

        // Updating rows where RET_TYPE is NOT 'FC'
        int insertNo = db.update(TABLE_SALES_BATCH, values,
                ITEM_ID + " = ? AND " + SPEC + " = ? AND " + IS_CHECKED + " = ? AND " + RET_TYPE + " != ?",
                new String[]{itemId, spec, checked, "FC"});

        db.close();
    }


    public static void resetFGdata(String spec,String ret_type) {
        int status = -1;
        int insertNo = 0;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(LI_QTY, "0" );
        values.put(IS_CHECKED, "N");
        // updating row

        insertNo = (int)db.update(TABLE_SALES_BATCH, values, SPEC + " = ?  and "+RET_TYPE + " = ?" , new String[]{spec,ret_type});
        db.close();
        //return status;
    }
    public static void update_Total_qty(String batchCode,String Li_qty,String batchId,String reasonID) {
        int status = -1;
        int insertNo = 0;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(LI_QTY, Li_qty );
        values.put(REASON_ID, reasonID );
        // updating row

        insertNo = (int)db.update(TABLE_SALES_BATCH, values, BATCH_NO + " = ? and " +DSP_SERIAL_ID + " = ? " , new String[]{batchCode,batchId});
        db.close();
        //return status;
    }
    public static void update_delTotal_qty(String batchCode,String Li_qty,String batchId,String reasonID,String delType) {
        int status = -1;
        int insertNo = 0;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(LI_QTY, Li_qty );
        values.put(REASON_ID, reasonID );
        // updating row

        insertNo = (int)db.update(TABLE_SALES_BATCH, values, BATCH_NO + " = ? and " +DSP_SERIAL_ID + " = ? and " +DEL_TYPE + " = ? " , new String[]{batchCode,batchId,delType});
        db.close();
        //return status;
    }
    @SuppressLint("Range")
    public static int IsItemExits(String itemId, String lineNumber, String dspId) {

        int isItemExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_BATCH + " WHERE " + ITEM_ID + " = ? and "+LINE_NUMBER + " =? and "+DSP_ID + " = ?";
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
    public static ArrayList<BatchArrayList>getAllBatchUploadDataForMDI(String dlnID) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT b.*,h.dlnId FROM tb_Delivery_batch b inner join tb_New_Delivery_Header h on h.dsp_id=b.dsp_id " +
                " where h.void_flag='0' and  h.dlnId in("+dlnID+")";




        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setDln_id(cursor.getString(cursor.getColumnIndex("dlnId")));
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
    public static ArrayList<BatchArrayList>getAllBatchUploadData(String dspId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_BATCH +" WHERE " + DSP_ID  + " = ? ";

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


        String selectQuery = "SELECT * FROM " + TABLE_SALES_BATCH + " WHERE " + ITEM_ID + " = ? "  ;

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


        String selectQuery = "SELECT * FROM " + TABLE_SALES_BATCH + " WHERE " + ITEM_ID + " = ? AND " + LI_QTY + " = '0' AND " + REASON_ID + " IS NULL"  ;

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
        String selectQuery = "SELECT * FROM " + TABLE_SALES_BATCH + " WHERE " + ITEM_ID + " = ? AND " + BATCH_NO + " = ? AND " + DSP_SERIAL_ID + " = ?";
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

            String sumQuery = "SELECT SUM(" + LI_QTY + ") TOTAL" + " FROM " + TABLE_SALES_BATCH + " WHERE " + ITEM_ID + " = ? ";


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

        db.delete(TABLE_SALES_BATCH,ITEM_ID + " = ? and " + RET_TYPE + " = ? and " + SPEC + " = ? " ,
                new String[]{itemid,transType,spec});

        db.close();

    }
    public static void deleteBatchRecord(String transType,String spec) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_SALES_BATCH,RET_TYPE + " = ? and " + SPEC + " = ? " ,
                new String[]{transType,spec});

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

        insertNo = (int)db.update(TABLE_SALES_BATCH, values, ITEM_ID + " = ? and " + DSP_SERIAL_ID + " = ? and " + BATCH_NO + " = ? and " + SPEC + " = ? " , new String[]{itemid,batchId,batchCode,spec});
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

        insertNo = (int)db.update(TABLE_SALES_BATCH, values, ITEM_ID + " = ?  and " + BATCH_NO + " = ? and " + SPEC + " = ? " , new String[]{itemid,batchCode,spec});
        db.close();
        //return status;
    }
    public static void UpdateCheckedStatus(String itemId,String Spec,String isChecked,String transtype,String liQty) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_CHECKED, isChecked );
        values.put(LI_QTY, liQty);
        // updating row

        db.update(TABLE_SALES_BATCH, values, ITEM_ID + " = ?  and " + SPEC + " = ? and " + RET_TYPE + " = ?"   , new String[]{itemId,Spec,transtype});
//        db.update(TABLE_LOAD_IN_BATCH, values, ITEM_ID + " = ?  and " + SPEC + " = ?"   , new String[]{itemId,transtype,Spec});
        db.close();
        //return status;
    }
    public static void UpdateFGCheckedStatus(String itemId,String Spec,String isChecked,String transtype,String liQty,String prmId) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_CHECKED, isChecked );
        values.put(LI_QTY, liQty);
        // updating row

        db.update(TABLE_SALES_BATCH, values, ITEM_ID + " = ?  and " + SPEC + " = ? and " + RET_TYPE + " = ? and " + PRM_ID + " = ?"   , new String[]{itemId,Spec,transtype,prmId});
//        db.update(TABLE_LOAD_IN_BATCH, values, ITEM_ID + " = ?  and " + SPEC + " = ?"   , new String[]{itemId,transtype,Spec});
        db.close();
        //return status;
    }
    public static void UpdateCheckedStatusDelivery(String itemId,String Spec,String isChecked,String transtype,String liQty,String delType) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_CHECKED, isChecked );
        values.put(LI_QTY, liQty);
        // updating row

        db.update(TABLE_SALES_BATCH, values, ITEM_ID + " = ?  and " + SPEC + " = ? and " + RET_TYPE + " = ? and " + DEL_TYPE + " = ?"   , new String[]{itemId,Spec,transtype,delType});
//        db.update(TABLE_LOAD_IN_BATCH, values, ITEM_ID + " = ?  and " + SPEC + " = ?"   , new String[]{itemId,transtype,Spec});
        db.close();
        //return status;
    }


    @SuppressLint("Range")
    public static int getCount(String itemId,String transtype) {
        int isdataexist = 0;

        // Select All Query
        String selectQuery = "SELECT count(*) as 'count1' FROM " + TABLE_SALES_BATCH +" WHERE is_checked='Y' and  " +  RET_TYPE + "= ? and  " +  ITEM_ID + "= ? ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transtype,itemId});

        if (cursor != null && cursor.moveToFirst()) {
            isdataexist = cursor.getInt(cursor.getColumnIndex("count1"));
            cursor.close();
        }

        db.close();
        return isdataexist;
    }
    @SuppressLint("Range")
    public static int getFgCount(String itemId,String transtype,String prmId) {
        int isdataexist = 0;

        // Select All Query
        String selectQuery = "SELECT count(*) as 'count1' FROM " + TABLE_SALES_BATCH +" WHERE is_checked='Y' and  " +  RET_TYPE + "= ? and  " +  ITEM_ID + "= ? and  " +  PRM_ID + "= ? ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transtype,itemId,prmId});

        if (cursor != null && cursor.moveToFirst()) {
            isdataexist = cursor.getInt(cursor.getColumnIndex("count1"));
            cursor.close();
        }

        db.close();
        return isdataexist;
    }
    @SuppressLint("Range")
    public static int getCountDelivery(String itemId,String transtype,String delType) {
        int isdataexist = 0;

        // Select All Query
        String selectQuery = "SELECT count(*) as 'count1' FROM " + TABLE_SALES_BATCH +" WHERE is_checked='Y' and  " +  RET_TYPE + "= ? and  " +  ITEM_ID + "= ? and  " +  DEL_TYPE + "= ? ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transtype,itemId,delType});

        if (cursor != null && cursor.moveToFirst()) {
            isdataexist = cursor.getInt(cursor.getColumnIndex("count1"));
            cursor.close();
        }

        db.close();
        return isdataexist;
    }

    @SuppressLint("Range")
    public static int getCountfgrem(String itemId,String transtype) {
        int isdataexist = 0;

        // Select All Query
        String selectQuery = "SELECT count(*) as 'count1' FROM " + TABLE_SALES_BATCH +" WHERE   " +  RET_TYPE + "= ? and  " +  ITEM_ID + "= ? ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transtype,itemId});

        if (cursor != null && cursor.moveToFirst()) {
            isdataexist = cursor.getInt(cursor.getColumnIndex("count1"));
            cursor.close();
        }

        db.close();
        return isdataexist;
    }

    @SuppressLint("Range")
    public static int getCountfgremNew(String itemId, String transtype, String spec, String prmId) {
        int isdataexist = 0;

        // Modified query to include NOT IN clause
        String selectQuery = "SELECT COUNT(*) AS count1 FROM " + TABLE_SALES_BATCH +
                " WHERE ret_type = ? AND item_id = ?" +
                " AND batch_no NOT IN (" +
                "SELECT batch_no FROM " + TABLE_SALES_BATCH +
                " WHERE spec = ? AND is_checked = 'Y' AND (" +
                "ret_type IN ('FC', 'SL') OR (ret_type = 'FG' AND prm_id != ?)" +
                ")" +
                ")";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transtype, itemId, spec, prmId});

        if (cursor != null && cursor.moveToFirst()) {
            isdataexist = cursor.getInt(cursor.getColumnIndex("count1"));
            cursor.close();
        }

        db.close();
        return isdataexist;
    }

    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataNewcheckedData(String itemId, String spec, String ret_type) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_BATCH +" WHERE is_checked='Y'  and ret_type='"+ ret_type +"' and " +  ITEM_ID + "= ? and "
                +  SPEC + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,spec});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                //data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                //data.setLih_id(cursor.getString(cursor.getColumnIndex(LIH_ID)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllFGSerialDataNewcheckedData(String itemId, String spec, String ret_type,String prmId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_BATCH +" WHERE is_checked='Y'  and ret_type='"+ ret_type +"' and " +  ITEM_ID + "= ? and "
                +  SPEC + " = ? and " +  PRM_ID + "= ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,spec,prmId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                //data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                //data.setLih_id(cursor.getString(cursor.getColumnIndex(LIH_ID)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList> getAllSerialDataNewcheckedData(String prmId, String itemId, String spec, String ret_type) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        final SQLiteDatabase db = open();

        // Step 1: Check if this prmId has any is_checked = 'Y'
        boolean hasCheckedPromo = false;
        String checkQuery = "SELECT COUNT(*) FROM tb_sales_batch " +
                "WHERE Prm_Id = ? AND is_checked = 'Y' AND item_id = ? AND ret_type = ? AND spec = ?";
        Cursor checkCursor = db.rawQuery(checkQuery, new String[]{prmId, itemId, ret_type, spec});
        if (checkCursor != null) {
            if (checkCursor.moveToFirst()) {
                hasCheckedPromo = checkCursor.getInt(0) > 0;
            }
            checkCursor.close();
        }

        // Step 2: Final select query
        String selectQuery;
        String[] args;

        if (hasCheckedPromo) {
            // ✅ Case: Promo has is_checked='Y' → Take its 'Y' + null promos with 'N'
            selectQuery = "SELECT * FROM " + TABLE_SALES_BATCH +
                    " WHERE item_id = ? AND ret_type = ? AND spec = ? AND (" +
                    "(Prm_Id = ? AND is_checked = 'Y') OR " +
                    "(Prm_Id IS NULL OR Prm_Id = '') AND is_checked = 'N')";
            args = new String[]{itemId, ret_type, spec, prmId};
        } else {
            // ❌ Case: No promo checked → Take only null promos with 'N'
            selectQuery = "SELECT * FROM " + TABLE_SALES_BATCH +
                    " WHERE item_id = ? AND ret_type = ? AND spec = ? AND " +
                    "(Prm_Id IS NULL OR Prm_Id = '') AND is_checked = 'N'";
            args = new String[]{itemId, ret_type, spec};
        }

        // Step 3: Fetch and add to model
        Cursor cursor = db.rawQuery(selectQuery, args);
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId(itemId);
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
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
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllSerialDeliveryDataNewcheckedData(String itemId, String spec, String ret_type,String delType) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_BATCH +" WHERE is_checked='Y'  and ret_type='"+ ret_type +"' and " +  ITEM_ID + "= ? and "
                +  SPEC + " = ? and " + DEL_TYPE + "= ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,spec,delType});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                //data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                //data.setLih_id(cursor.getString(cursor.getColumnIndex(LIH_ID)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setDelType(cursor.getString(cursor.getColumnIndex(DEL_TYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }


    public static ArrayList<BatchArrayList> getAllBatchDataNewcheckedDatas(String itemId, String spec, String ret_type, Context context) {
        DatabaseHelper dbHelper = DatabaseHelper.getInstance(context);
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        ArrayList<BatchArrayList> model = new ArrayList<>();

        if (db.isOpen()) {
            Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_SALES_BATCH +" WHERE is_checked='Y'  and ret_type='"+ ret_type +"' and " +  ITEM_ID + "= ? and "
                    +  SPEC + " = ?", new String[]{itemId,spec});
            if (cursor.moveToFirst()) {
                do {
                    // Parse data and add to batchList
                    BatchArrayList data = new BatchArrayList();
                    data.setItemId((itemId));
                    data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                    data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                    data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                    data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                    //data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                    data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                    data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                    data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                    data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                    //data.setLih_id(cursor.getString(cursor.getColumnIndex(LIH_ID)));
                    data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                    model.add(data);
                } while (cursor.moveToNext());
            }
            cursor.close();
        } else {
            Log.e("DatabaseError", "Database is closed! Cannot fetch data.");
        }

        return model;
    }
    @SuppressLint("Range")
    public static int getCountNew(String itemId,String spec) {
        int isdataexist = 0;

        // Select All Query
        String selectQuery = "SELECT count(*) as 'count1' FROM " + TABLE_SALES_BATCH +" WHERE " + ITEM_ID +" = ? and " + SPEC + "= ? ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,spec});

        if (cursor != null && cursor.moveToFirst()) {
            isdataexist = cursor.getInt(cursor.getColumnIndex("count1"));
            cursor.close();
        }

        db.close();
        return isdataexist;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList> getAllBatchDataFOC(String itemId, String spec) {
        ArrayList<BatchArrayList> model = new ArrayList<>();
        String firstQuery = "CREATE TEMP TABLE temp_stock_batch AS " +
                "SELECT item_id, batch_date, batch_no, batch_uom, batchQty FROM tb_Stock_batch WHERE item_id = ?";

        String selectQuery = "SELECT sb.batch_no, sb.item_id, sb.batch_date, sb.batch_uom, sb.dsp_detail_id, sb.dsp_serial_id, sb.spec, " +
                "ts.batchQty AS batch_qty, IFNULL(SUM(sb.li_qty), 0) AS total_li_qty, " +
                "(ts.batchQty - IFNULL(SUM(sb.li_qty), 0)) AS calculated_sys_qty, " +
                "SUM(CASE WHEN sb.ret_Type = 'FC' THEN sb.li_qty ELSE 0 END) AS fc_li_qty " +
                "FROM tb_sales_batch sb JOIN temp_stock_batch ts ON sb.batch_no = ts.batch_no AND sb.item_id = ts.item_id " +
                "WHERE sb.item_id = ? GROUP BY sb.batch_no, sb.item_id, ts.batchQty";

        String dropQuery1 = "DROP TABLE IF EXISTS temp_stock_batch";

        final SQLiteDatabase db = open();
        Cursor cursor = null;
        db.beginTransaction();

        try {
            db.execSQL(firstQuery, new Object[]{itemId});
            Log.d("DB_DEBUG", "Temporary table created successfully");

            cursor = db.rawQuery(selectQuery, new String[]{itemId});
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Log.d("exception", String.valueOf(e));
        } finally {
            db.endTransaction();
        }

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                do {
                    BatchArrayList data = new BatchArrayList();
                    data.setBatch_Code(cursor.getString(cursor.getColumnIndex("batch_no")));
                    data.setItemId(cursor.getString(cursor.getColumnIndex("item_id")));
                    data.setBatch_Date(cursor.getString(cursor.getColumnIndex("batch_date")));
                    data.setBatch_Uom(cursor.getString(cursor.getColumnIndex("batch_uom")));
                    data.setLiQty(cursor.getString(cursor.getColumnIndex("fc_li_qty")));
                    data.setSysQty(cursor.getString(cursor.getColumnIndex("calculated_sys_qty")));
                    data.setDspDetailId(cursor.getString(cursor.getColumnIndex("dsp_detail_id")));
                    data.setDspSerialId(cursor.getString(cursor.getColumnIndex("dsp_serial_id")));
                    data.setSpec(cursor.getString(cursor.getColumnIndex("spec")));
                    model.add(data);
                } while (cursor.moveToNext());
            }
            cursor.close();  // ✅ Now closing cursor after reading data
        }

        try {
            db.execSQL(dropQuery1);
        } catch (Exception e) {
            Log.d("DB_DEBUG", "Error dropping temp table: " + e.getMessage());
        }

        db.close();  // ✅ Now closing the database safely
        return model;
    }



    public static int IsExist(String batch,String detail,String retType) {

        int isExits = 0;
        String selectQuery = "SELECT * FROM " + TABLE_SALES_BATCH + " WHERE " + BATCH_NO + " = ? AND " + DSP_SERIAL_ID + " = ? AND " + RET_TYPE + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{batch,detail,retType});


        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }
    public static void update_Total_qtyNwmodel(BatchArrayList batch_list, String retType, String itmId) {
        int status = -1;
        int insertNo = 0;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(ITEM_ID, itmId);
        values.put(BATCH_NO, batch_list.getBatch_Code());
        values.put(BATCH_DATE, batch_list.getBatch_Date());
        values.put(BATCH_UOM, batch_list.getBatch_Uom());
        values.put(LI_QTY, batch_list.getLiQty());
        values.put(SYS_QTY, batch_list.getSysQty());
        values.put(DSP_DETAIL_ID, batch_list.getDspDetailId());
        values.put(DSP_SERIAL_ID, batch_list.getDspSerialId());
        values.put(REASON_ID, "");
        values.put(SPEC, "Y");

        if (Integer.parseInt(batch_list.getLiQty())>0){
            values.put(RET_TYPE, retType );
        }
        else{
            values.put(RET_TYPE, "" );
        }
        // updating row
        if (IsExist(batch_list.getBatch_Code(),batch_list.getDspSerialId(),"FC")>0)
            insertNo = (int)db.update(TABLE_SALES_BATCH, values, BATCH_NO + " = ? and " +DSP_SERIAL_ID + " = ? " , new String[]{batch_list.getBatch_Code(),batch_list.getDspSerialId()});
        else{
            insertNo = (int) db.insert(TABLE_SALES_BATCH, null, values);
        }
        db.close();
        //return status;
    }
    public static String getLiQty(String btNumber,String itemId,String batchId,String rettype) {
        String qty = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_BATCH + " WHERE " + BATCH_NO + "= ? and " + ITEM_ID + " = ? and " + DSP_SERIAL_ID + " = ? and " + SPEC + " = ? and " + RET_TYPE + " = ?";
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

    public static void UpdateIsCheckedStatus(String Spec,String isChecked,String transtype) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.putNull(RET_TYPE); // Set RET_TYPE to NULL
        values.put(IS_CHECKED, "N");
        values.put(LI_QTY, "0");
        // updating row

        db.update(TABLE_SALES_BATCH, values, SPEC + " = ? and " + IS_CHECKED + " = ? and " + RET_TYPE + " = ?"   , new String[]{Spec,isChecked,transtype});
//        db.update(TABLE_LOAD_IN_BATCH, values, ITEM_ID + " = ?  and " + SPEC + " = ?"   , new String[]{itemId,transtype,Spec});
        db.close();
        //return status;
    }
    public static void UpdateIsCheckedAndType(String Spec, String isChecked) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.putNull(RET_TYPE); // Set RET_TYPE to NULL
        values.put(IS_CHECKED, "N");
        values.put(LI_QTY, "0");

        // Updating row where RET_TYPE is 'SL' OR 'FG'
        db.update(TABLE_SALES_BATCH, values, SPEC + " = ? AND " + IS_CHECKED + " = ? AND " + RET_TYPE + " IN ('SL', 'FG')",
                new String[]{Spec, isChecked});

        db.close();
    }
    public static String getDelLiQty(String btNumber,String itemId,String batchId,String rettype,String delType) {
        String qty = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_BATCH + " WHERE " + BATCH_NO + "= ? and " + ITEM_ID + " = ? and " + DSP_SERIAL_ID + " = ? and " + SPEC + " = ? and " + RET_TYPE + " = ? and " + DEL_TYPE + " = ?";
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
    public static int getBatchCount(String itemId,String spec) {
        int count = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_SALES_BATCH +" WHERE " +  ITEM_ID + "= ? and "+SPEC+" = ? ";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{itemId,spec});

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count = cursor.getInt(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return count;


    }

}

