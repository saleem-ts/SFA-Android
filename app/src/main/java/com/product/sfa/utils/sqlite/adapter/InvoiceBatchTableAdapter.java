package com.product.sfa.utils.sqlite.adapter;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class
InvoiceBatchTableAdapter {
    private static final String TAG = "DBDeliveryBatchAdapters";

    //Table Name
    private static final String TABLE_INVOICE_BATCH = "tb_invoice_batch";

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
    private static final String HEADER_ID = "header_id";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String RET_TYPE = "ret_Type";
    private static final String SPEC = "spec";



    //Create table query
    private static final String CREATE_INVOICE_BATCH_TABLE = "CREATE TABLE " + TABLE_INVOICE_BATCH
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
            + HEADER_ID + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + SPEC + " TEXT,"
            + RET_TYPE + " TEXT"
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
        db.execSQL(CREATE_INVOICE_BATCH_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_INVOICE_BATCH);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_INVOICE_BATCH + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_INVOICE_BATCH);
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
                //  db.execSQL("delete from "+ TABLE_INVOICE_BATCH +" where dsp_serial_id = " + model.get(i).getDspSerialId());
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
//                values.put(BATCH_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_DATE, model.get(i).getBatch_Date() == null ? "" : model.get(i).getBatch_Date());
                values.put(BATCH_UOM, model.get(i).getBatchUomId());
                values.put(LI_QTY, model.get(i).getLiQty());
                values.put(SYS_QTY, model.get(i).getSysQty());
                values.put(DSP_DETAIL_ID, model.get(i).getDspDetailId());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(HEADER_ID, model.get(i).getHeader_id());
                values.put(RET_TYPE, model.get(i).getRetType());
                values.put(SPEC, model.get(i).getSpec());
                values.put(REASON_ID, "");
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                insertNo = (int) db.insert(TABLE_INVOICE_BATCH, null, values);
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
    public static int insertAllBatchData(SQLiteDatabase db, ArrayList<BatchArrayList> model) {
        int insertNo = 0;



            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
                //  db.execSQL("delete from "+ TABLE_INVOICE_BATCH +" where dsp_serial_id = " + model.get(i).getDspSerialId());
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
//                values.put(BATCH_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_DATE, model.get(i).getBatch_Date() == null ? "" : model.get(i).getBatch_Date());
                values.put(BATCH_UOM, model.get(i).getBatchUomId());
                values.put(LI_QTY, model.get(i).getLiQty());
                values.put(SYS_QTY, model.get(i).getSysQty());
                values.put(DSP_DETAIL_ID, model.get(i).getDspDetailId());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(HEADER_ID, model.get(i).getHeader_id());
                values.put(RET_TYPE, model.get(i).getRetType());
                values.put(SPEC, model.get(i).getSpec());
                values.put(REASON_ID, "");
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                insertNo = (int) db.insert(TABLE_INVOICE_BATCH, null, values);
            }


        // db.close();
        return insertNo;
    }

    public static  void deleteTempTable(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_INVOICE_BATCH,null,null);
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
            db.delete(TABLE_INVOICE_BATCH,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchData(String itemId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INVOICE_BATCH +" WHERE " +  ITEM_ID + "= ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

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
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataUsingHeaderr(String itemId, String headId, String type) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INVOICE_BATCH +" WHERE " +  ITEM_ID + "= ? AND "+  HEADER_ID + "= ? AND "+  RET_TYPE + "= ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,headId,type});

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
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    } @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataUsingHeaderrPagination(String itemId, String headId, String type,int count) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_INVOICE_BATCH + " WHERE " + ITEM_ID + " = ? AND " +HEADER_ID + "= ?  AND "+  RET_TYPE + "= ?  LIMIT 200 OFFSET ("+count+" - 1) * 200 ";
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_INVOICE_BATCH +" WHERE " +  ITEM_ID + "= ? AND "+  HEADER_ID + "= ? AND "+  RET_TYPE + "= ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,headId,type});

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
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataUsingHeaderr(String itemId, String headId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INVOICE_BATCH +" WHERE " +  ITEM_ID + "= ? AND "+  HEADER_ID + "= ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,headId});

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
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static void update_Total_qty(String batchCode,String Li_qty,String batchId) {
        int status = -1;
        int insertNo = 0;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(LI_QTY, Li_qty );
        // updating row

        insertNo = (int)db.update(TABLE_INVOICE_BATCH, values, BATCH_NO + " = ? and " +DSP_SERIAL_ID + " = ? " , new String[]{batchCode,batchId});
        db.close();
        //return status;
    }
    public static int IsItemExits(String itemId,String lineNumber,String dspId) {

        int isItemExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INVOICE_BATCH + " WHERE " + ITEM_ID + " = ? and "+LINE_NUMBER + " =? and "+DSP_ID + " = ?";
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
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }


    public static ArrayList<BatchArrayList>getAllBatchUploadData(String headId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INVOICE_BATCH +" WHERE " + HEADER_ID  + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{headId});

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
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setTransType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                //data.setLineNumber(cursor.getString(cursor.getColumnIndex(LINE_NUMBER)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayList>getAllBatchUploadData(SQLiteDatabase db,String headId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INVOICE_BATCH +" WHERE " + HEADER_ID  + " = ? ";

        // Open database for Read / Write
        //final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{headId});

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
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setTransType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                //data.setLineNumber(cursor.getString(cursor.getColumnIndex(LINE_NUMBER)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        //db.close();
        return model;
    }
    public static ArrayList<BatchArrayList>getAllBatchDataForInvoice() {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INVOICE_BATCH;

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
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayList>getAllBatchDataForSpecificInvoice(String headId,String ItmID,String retType) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INVOICE_BATCH +  " WHERE  " + HEADER_ID +" = ? AND " + ITEM_ID +" = ? AND " + RET_TYPE + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{headId,ItmID,retType});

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
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayList>getAllBatchDataForSpecificInvoice(SQLiteDatabase db, String headId,String ItmID,String retType) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INVOICE_BATCH +  " WHERE  " + HEADER_ID +" = ? AND " + ITEM_ID +" = ? AND " + RET_TYPE + " = ?";

        Cursor cursor = db.rawQuery(selectQuery, new String[]{headId,ItmID,retType});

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
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        return model;
    }

    public static void deleteBatch(String itemId,String BatchNo,String headerId,String batchId) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_INVOICE_BATCH, ITEM_ID + " = ? and " + BATCH_NO + " = ? and " + HEADER_ID + " = ? AND "+DSP_SERIAL_ID+ " = ?", new String[]{itemId,BatchNo,headerId,batchId});

        db.close();
    }
    public static ArrayList<BatchArrayList>getAllBatchUploadDataWithHeadr(String headId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INVOICE_BATCH +" WHERE " + HEADER_ID  + " = ?  ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{headId});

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
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setTransType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                //data.setLineNumber(cursor.getString(cursor.getColumnIndex(LINE_NUMBER)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayList>getAllBatchUploadDataWithHeadrSummary(String headId,String itemId,String transType) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INVOICE_BATCH +" WHERE " + HEADER_ID  + " = ?  and " + ITEM_ID + " = ? and " + RET_TYPE + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{headId,itemId,transType});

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
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setTransType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                //data.setLineNumber(cursor.getString(cursor.getColumnIndex(LINE_NUMBER)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

}
