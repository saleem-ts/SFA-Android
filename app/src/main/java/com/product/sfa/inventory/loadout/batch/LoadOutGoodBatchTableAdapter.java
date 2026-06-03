package com.product.sfa.inventory.loadout.batch;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.inventory.loadtransfer.batch.LoadTransferBatchDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class LoadOutGoodBatchTableAdapter {
    private static final String TAG = "DBLoadHeaderAdapters";

    //Table Name
    private static final String TABLE_TEMP_LOAD_OUT_GOOD_BATCH = "tb_LoadOutGoodBatch";

    //Columns
    private static final String ID = "id";
    private static final String ITEM_ID = "item_id";
    private static final String BATCH_DATE = "batch_date";
    private static final String BATCH_NO = "batch_no";
    private static final String BATCH_UOM = "batch_uom";
    private static final String LIH_ID = "lih_id";
    private static final String SYS_QTY = "sys_qty";
    private static final String ADJ_QTY = "adj_qty";
    private static final String BATCH_QTY = "btchQty";
    private static final String DSP_DETAIL_ID = "dsp_detail_id";
    private static final String DSP_SERIAL_ID = "dsp_serial_id";
    private static final String LINE_NUMBER = "line_number";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String IS_CHECKED = "is_checked";
    private static final String SPEC = "spec";
    private static final String HEADER_ID = "header_id";


    //Create table query
    private static final String CREATE_LOAD_HEADER_TABLE = "CREATE TABLE " + TABLE_TEMP_LOAD_OUT_GOOD_BATCH
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITEM_ID + " TEXT,"
            + BATCH_DATE + " TEXT,"
            + BATCH_NO + " TEXT,"
            + BATCH_UOM + " TEXT,"
            + SYS_QTY + " TEXT,"
            + ADJ_QTY + " TEXT,"
            + BATCH_QTY + " TEXT,"
            + LIH_ID + " TEXT,"
            + DSP_DETAIL_ID + " TEXT,"
            + DSP_SERIAL_ID + " TEXT,"
            + LINE_NUMBER + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + IS_CHECKED + " TEXT,"
            + SPEC + " TEXT,"
            + HEADER_ID + " TEXT"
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
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TEMP_LOAD_OUT_GOOD_BATCH);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_TEMP_LOAD_OUT_GOOD_BATCH + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_TEMP_LOAD_OUT_GOOD_BATCH);
    }
    public static void delete(){
        final SQLiteDatabase db = open();
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TEMP_LOAD_OUT_GOOD_BATCH);
        onCreate(db);
    }
    public static int insertAllBatchData(String ItemId,String BatchCode,String BatchDate,String BatchUom,String SysQty,String AdjQty,String TrOutQty,String spec) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            //   for (int i = 0; i < model.size(); i++) {
            ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_TROUT_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
            //db.execSQL("delete from "+ TABLE_TROUT_BATCH +" where dsp_id = "  + model.get(i).getDspId());
            //  db.execSQL("delete from "+ TABLE_TEMP_LOAD_OUT_BATCH +" where ITEM_ID = " + ItemId + " and BATCH_NO = "+BatchCode);
            values.put(ITEM_ID, ItemId);
            values.put(BATCH_NO,BatchCode);
            values.put(BATCH_DATE, BatchDate);
            values.put(SYS_QTY,SysQty);
            values.put(ADJ_QTY, AdjQty);
            values.put(BATCH_QTY, TrOutQty);
            values.put(IS_CHECKED, "Y");
            values.put(SPEC, spec);
            if(spec.equals("S"))
                values.put(BATCH_UOM,"2" );
            else
                values.put(BATCH_UOM,BatchUom );



//                values.put(LIH_ID, model.get(i).getLih_id());
//                values.put(DSP_DETAIL_ID, model.get(i).getDspDetailId());
//                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
//                values.put(LINE_NUMBER, model.get(i).getLineNumber());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            insertNo = (int) db.insert(TABLE_TEMP_LOAD_OUT_GOOD_BATCH, null, values);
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
    public static int insertAllDetailsData(ArrayList<BatchArrayList> model, int pkey) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            // Simple check for duplicate item_id
//        db.execSQL("delete from "+ TABLE_LOAD_TRANSFER_BATCH_DETAIL);
            db.execSQL("delete from "+ TABLE_TEMP_LOAD_OUT_GOOD_BATCH +" where HEADER_ID = " + pkey);


            for (int i = 0; i < model.size(); i++) {

                ContentValues values = new ContentValues();
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(BATCH_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_UOM, model.get(i).getBatch_Uom());
                values.put(BATCH_QTY, model.get(i).getLiQty());
                values.put(ADJ_QTY, model.get(i).getAdjQty());
                values.put(SYS_QTY, model.get(i).getSysQty());
                values.put(IS_CHECKED, model.get(i).getChecked());
                values.put(HEADER_ID, pkey);
                values.put(SPEC, model.get(i).getSpec());
//            values.put(LI_QTY, model.get(i).getBatchQty());
//            values.put(DSP_DETAIL_ID, model.get(i).getDspDetailId());
//            values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                insertNo = (int) db.insert(TABLE_TEMP_LOAD_OUT_GOOD_BATCH, null, values);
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
    public static int insertAllDetailsData(SQLiteDatabase db,ArrayList<BatchArrayList> model, int pkey) {
        int insertNo = 0;
//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//        try {
            // Simple check for duplicate item_id
//        db.execSQL("delete from "+ TABLE_LOAD_TRANSFER_BATCH_DETAIL);
            db.execSQL("delete from "+ TABLE_TEMP_LOAD_OUT_GOOD_BATCH +" where HEADER_ID = " + pkey);


            for (int i = 0; i < model.size(); i++) {

                ContentValues values = new ContentValues();
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(BATCH_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_UOM, model.get(i).getBatch_Uom());
                values.put(BATCH_QTY, model.get(i).getLiQty());
                values.put(ADJ_QTY, model.get(i).getAdjQty());
                values.put(SYS_QTY, model.get(i).getSysQty());
                values.put(IS_CHECKED, model.get(i).getChecked());
                values.put(HEADER_ID, pkey);
                values.put(SPEC, model.get(i).getSpec());
//            values.put(LI_QTY, model.get(i).getBatchQty());
//            values.put(DSP_DETAIL_ID, model.get(i).getDspDetailId());
//            values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                insertNo = (int) db.insert(TABLE_TEMP_LOAD_OUT_GOOD_BATCH, null, values);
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

    public static ArrayList<BatchArrayList>getAllBatchData(String itemId,String HeaderId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_LOAD_OUT_GOOD_BATCH +" WHERE "  + ITEM_ID + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId(itemId);
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayList>getAllserialDataPagination(String itemId,int count) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query

        String selectQuery = "SELECT * FROM tb_LoadOutGoodBatch WHERE item_id = ?  AND spec='S' AND adj_qty = 0 LIMIT 200 OFFSET (1 - 1) * 200 ";
//        String selectQuery = "SELECT * FROM " + TABLE_TEMP_LOAD_OUT_BATCH +" WHERE spec='S' and  " +  ITEM_ID + "= ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId(itemId);
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
}
