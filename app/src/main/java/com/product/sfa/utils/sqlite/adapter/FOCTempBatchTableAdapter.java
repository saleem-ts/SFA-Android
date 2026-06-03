package com.product.sfa.utils.sqlite.adapter;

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

public class FOCTempBatchTableAdapter {
    private static final String TAG = "DBDeliveryBatchAdapters";

    //Table Name
    private static final String TABLE_TEMP_FOC_BATCH = "tb_Temp_Foc_Batch";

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

    //Create table query
    private static final String CREATE_TEMP_FOC_BATCH_BATCH_TABLE = "CREATE TABLE " + TABLE_TEMP_FOC_BATCH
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
        db.execSQL(CREATE_TEMP_FOC_BATCH_BATCH_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TEMP_FOC_BATCH);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_TEMP_FOC_BATCH + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_TEMP_FOC_BATCH);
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
                db.execSQL("delete from "+ TABLE_TEMP_FOC_BATCH +" where dsp_serial_id = " + model.get(i).getDspSerialId());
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
                insertNo = (int) db.insert(TABLE_TEMP_FOC_BATCH, null, values);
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
            db.delete(TABLE_TEMP_FOC_BATCH,null,null);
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
            db.delete(TABLE_TEMP_FOC_BATCH,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static  void deleteBatchTable(SQLiteDatabase db){




            db.delete(TABLE_TEMP_FOC_BATCH,null,null);


        // db.close();
    }

    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchData(String itemId, String spec) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_FOC_BATCH +" WHERE " +  ITEM_ID + "= ? and "+SPEC + "=?";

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
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }


    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataFC(String itemId, String spec) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_FOC_BATCH +" WHERE " +  ITEM_ID + "= ? and ret_type='FC' and "+SPEC + "=?" ;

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
    public static ArrayList<BatchArrayList>getAllBatchDataCheck(String itemId, String spec) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_FOC_BATCH +" WHERE " +  ITEM_ID + "= ? and "+SPEC + "=? and "+LI_QTY + ">0 ";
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
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_FOC_BATCH +" WHERE " +  ITEM_ID + "= ? and   "+SPEC + " = ?";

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
    public static ArrayList<BatchArrayList>getAllBatchDataSerialforFoc(String itemId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_FOC_BATCH +" WHERE " +  ITEM_ID + "= ? and ret_Type='FC'  and "+SPEC + " = ?";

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
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_FOC_BATCH + " WHERE " + LI_QTY + " > 0";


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

    public static void update_Total_qty(String batchCode,String Li_qty,String batchId) {
        int status = -1;
        int insertNo = 0;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(LI_QTY, Li_qty );
        // updating row

        insertNo = (int)db.update(TABLE_TEMP_FOC_BATCH, values, BATCH_NO + " = ? and " +DSP_SERIAL_ID + " = ? " , new String[]{batchCode,batchId});
        db.close();
        //return status;
    }

    public static void update_Total_qtyNw(String batchCode,String Li_qty,String batchId,String retType) {
        int status = -1;
        int insertNo = 0;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(LI_QTY, Li_qty );
        values.put(RET_TYPE, retType );
        // updating row

        insertNo = (int)db.update(TABLE_TEMP_FOC_BATCH, values, BATCH_NO + " = ? and " +DSP_SERIAL_ID + " = ? " , new String[]{batchCode,batchId});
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
                    TABLE_TEMP_FOC_BATCH,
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



    public static void update_Total_qty_serial_promofreegood(String batchCode, String Li_qty, String batchId, String isChecked,String transtype) {
        // Open the database
        final SQLiteDatabase db = open();

        try {
            // Create a ContentValues object to hold the updated values
            ContentValues values = new ContentValues();
            values.put(LI_QTY, Li_qty);
            values.put(IS_CHECKED, isChecked);
            values.put(RET_TYPE, "FG");

            // Update the row in the table where batchCode and batchId match
            int rowsUpdated = db.update(
                    TABLE_TEMP_FOC_BATCH,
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
                    TABLE_TEMP_FOC_BATCH,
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
                    TABLE_TEMP_FOC_BATCH,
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
                    TABLE_TEMP_FOC_BATCH,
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

        insertNo = (int)db.update(TABLE_TEMP_FOC_BATCH, values, BATCH_NO + " = ? and " +DSP_SERIAL_ID + " = ?  and "+IS_CHECKED + " = ?" , new String[]{batchCode,batchId,isChecked});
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

        insertNo = (int)db.update(TABLE_TEMP_FOC_BATCH, values, ITEM_ID + " = ? and " +SPEC + " = ?  and "+IS_CHECKED + " = ?" , new String[]{itemId,spec,checked});
        db.close();
        //return status;
    }


    public static void resetFGdata(String spec,String ret_type) {
        int status = -1;
        int insertNo = 0;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(LI_QTY, "0" );
        values.put(IS_CHECKED, "N");
        // updating row

        insertNo = (int)db.update(TABLE_TEMP_FOC_BATCH, values, SPEC + " = ?  and "+RET_TYPE + " = ?" , new String[]{spec,ret_type});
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

        insertNo = (int)db.update(TABLE_TEMP_FOC_BATCH, values, BATCH_NO + " = ? and " +DSP_SERIAL_ID + " = ? " , new String[]{batchCode,batchId});
        db.close();
        //return status;
    }
    @SuppressLint("Range")
    public static int IsItemExits(String itemId, String lineNumber, String dspId) {

        int isItemExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_FOC_BATCH + " WHERE " + ITEM_ID + " = ? and "+LINE_NUMBER + " =? and "+DSP_ID + " = ?";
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
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_FOC_BATCH +" WHERE " + DSP_ID  + " = ? ";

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


        String selectQuery = "SELECT * FROM " + TABLE_TEMP_FOC_BATCH + " WHERE " + ITEM_ID + " = ? "  ;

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


        String selectQuery = "SELECT * FROM " + TABLE_TEMP_FOC_BATCH + " WHERE " + ITEM_ID + " = ? AND " + LI_QTY + " = '0' AND " + REASON_ID + " IS NULL"  ;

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
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_FOC_BATCH + " WHERE " + ITEM_ID + " = ? AND " + BATCH_NO + " = ? AND " + DSP_SERIAL_ID + " = ?";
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

        String sumQuery = "SELECT SUM(" + LI_QTY + ") TOTAL" + " FROM " + TABLE_TEMP_FOC_BATCH + " WHERE " + ITEM_ID + " = ? ";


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

        db.delete(TABLE_TEMP_FOC_BATCH,ITEM_ID + " = ? and " + RET_TYPE + " = ? and " + SPEC + " = ? " ,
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

        insertNo = (int)db.update(TABLE_TEMP_FOC_BATCH, values, ITEM_ID + " = ? and " + DSP_SERIAL_ID + " = ? and " + BATCH_NO + " = ? and " + SPEC + " = ? " , new String[]{itemid,batchId,batchCode,spec});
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

        insertNo = (int)db.update(TABLE_TEMP_FOC_BATCH, values, ITEM_ID + " = ?  and " + BATCH_NO + " = ? and " + SPEC + " = ? " , new String[]{itemid,batchCode,spec});
        db.close();
        //return status;
    }
    public static void UpdateCheckedStatus(String itemId,String Spec,String isChecked,String transtype) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_CHECKED, isChecked );
        // updating row

        db.update(TABLE_TEMP_FOC_BATCH, values, ITEM_ID + " = ?  and " + SPEC + " = ? and " + RET_TYPE + " = ?"   , new String[]{itemId,Spec,transtype});
//        db.update(TABLE_LOAD_IN_BATCH, values, ITEM_ID + " = ?  and " + SPEC + " = ?"   , new String[]{itemId,transtype,Spec});
        db.close();
        //return status;
    }

    @SuppressLint("Range")
    public static int getCount(String itemId,String transtype) {
        int isdataexist = 0;

        // Select All Query
        String selectQuery = "SELECT count(*) as 'count1' FROM " + TABLE_TEMP_FOC_BATCH +" WHERE is_checked='Y' and  " +  RET_TYPE + "= ? and  " +  ITEM_ID + "= ? ";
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
    public static int getCountfgrem(String itemId,String transtype) {
        int isdataexist = 0;

        // Select All Query
        String selectQuery = "SELECT count(*) as 'count1' FROM " + TABLE_TEMP_FOC_BATCH +" WHERE   " +  RET_TYPE + "= ? and  " +  ITEM_ID + "= ? ";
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
    public static ArrayList<BatchArrayList>getAllBatchDataNewcheckedData(String itemId, String spec, String ret_type) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_FOC_BATCH +" WHERE is_checked='Y'  and ret_type='"+ ret_type +"' and " +  ITEM_ID + "= ? and "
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


    public static ArrayList<BatchArrayList> getAllBatchDataNewcheckedDatas(String itemId, String spec, String ret_type, Context context) {
        DatabaseHelper dbHelper = DatabaseHelper.getInstance(context);
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        ArrayList<BatchArrayList> model = new ArrayList<>();

        if (db.isOpen()) {
            Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_TEMP_FOC_BATCH +" WHERE is_checked='Y'  and ret_type='"+ ret_type +"' and " +  ITEM_ID + "= ? and "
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
        String selectQuery = "SELECT count(*) as 'count1' FROM " + TABLE_TEMP_FOC_BATCH +" WHERE " + ITEM_ID +" = ? and " + SPEC + "= ? ";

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
                "FROM tb_Temp_Foc_Batch sb JOIN temp_stock_batch ts ON sb.batch_no = ts.batch_no AND sb.item_id = ts.item_id " +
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
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_FOC_BATCH + " WHERE " + BATCH_NO + " = ? AND " + DSP_SERIAL_ID + " = ? AND " + RET_TYPE + " = ? ";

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
            insertNo = (int)db.update(TABLE_TEMP_FOC_BATCH, values, BATCH_NO + " = ? and " +DSP_SERIAL_ID + " = ? " , new String[]{batch_list.getBatch_Code(),batch_list.getDspSerialId()});
        else{
            insertNo = (int) db.insert(TABLE_TEMP_FOC_BATCH, null, values);
        }
        db.close();
        //return status;
    }
    public static String getLiQty(String btNumber,String itemId,String batchId,String rettype) {
        String qty = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_FOC_BATCH + " WHERE " + BATCH_NO + "= ? and " + ITEM_ID + " = ? and " + DSP_SERIAL_ID + " = ? and " + SPEC + " = ? and " + RET_TYPE + " = ?";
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
    public static ArrayList<BatchArrayList>getAllBatchDataForFC() {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_FOC_BATCH + " WHERE " + LI_QTY + " > 0";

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
    public static ArrayList<BatchArrayList>getAllBatchDataForFC(SQLiteDatabase db) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_FOC_BATCH + " WHERE " + LI_QTY + " > 0";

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
        return model;
    }

    public static void deleteBatchRecord(String transType,String spec) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_TEMP_FOC_BATCH,RET_TYPE + " = ? and " + SPEC + " = ? " ,
                new String[]{transType,spec});

        db.close();

    }
    public static void deleteBatchRecordItemId(String itemId,String transType,String spec) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_TEMP_FOC_BATCH,ITEM_ID + " = ? and " + RET_TYPE + " = ? and " + SPEC + " = ? " ,
                new String[]{itemId,transType,spec});

        db.close();

    }
    public static int getBatchCount(String itemId,String spec) {
        int count = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_TEMP_FOC_BATCH +" WHERE " +  ITEM_ID + "= ? and "+SPEC+" = ? ";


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

    public static ArrayList<BatchArrayList>getAllBatchDataForFCSummary(String itemId, String spec) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_FOC_BATCH + " WHERE " + LI_QTY + " > 0  AND " +  ITEM_ID + "= ? and "+SPEC + "=?";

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
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayList>getBatchQtyDataForFCSummary(String itemId, String spec) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT li_qty FROM " + TABLE_TEMP_FOC_BATCH + " WHERE " + LI_QTY + " > 0  AND " +  ITEM_ID + "= ? and "+SPEC + "=?";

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

}
